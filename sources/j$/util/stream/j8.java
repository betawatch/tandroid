package j$.util.stream;

import java.security.AccessController;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes4.dex */
public abstract class j8 {
    public static final boolean a = ((Boolean) AccessController.doPrivileged(new j$.util.t1((byte) 2))).booleanValue();

    public static void a(Class cls, String str) {
        throw new UnsupportedOperationException(cls + " tripwire tripped but logging not supported: " + str);
    }
}
