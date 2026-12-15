package j$.util.stream;

import java.security.AccessController;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes4.dex */
public abstract class j8 {
    public static final boolean a = ((Boolean) AccessController.doPrivileged(new j$.util.t1((byte) 2))).booleanValue();

    public static void a(Class cls, String str) {
        throw new UnsupportedOperationException(cls + " tripwire tripped but logging not supported: " + str);
    }
}
