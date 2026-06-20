package android.security.kaorios;

import android.content.Context;
import java.security.KeyPair;
import java.security.cert.Certificate;

public final class KaoriosHook {

    public static void initContext(Context context) {}

    public static void initSystemServer() {}

    public static Boolean hasSystemFeature(String feature, int version) {
        return null;
    }

    public static KeyPair initGenerateSoftwareKeyPair(Object spi) {
        return null;
    }

    public static Certificate[] CertificateChainIfNeeded(
            Certificate[] chain) {
        return chain;
    }
}
