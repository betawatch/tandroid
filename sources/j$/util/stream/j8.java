package j$.util.stream;

import java.security.AccessController;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes4.dex */
public abstract class j8 {
    public static final boolean a = ((Boolean) AccessController.doPrivileged(new j$.util.t1((byte) 2))).booleanValue();

    public static void a(Class cls, String str) {
        throw new UnsupportedOperationException(cls + " tripwire tripped but logging not supported: " + str);
    }
}
