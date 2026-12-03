package j$.util.stream;

import java.security.AccessController;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes4.dex */
public abstract class j8 {
    public static final boolean a = ((Boolean) AccessController.doPrivileged(new j$.util.t1((byte) 2))).booleanValue();

    public static void a(Class cls, String str) {
        throw new UnsupportedOperationException(cls + " tripwire tripped but logging not supported: " + str);
    }
}
