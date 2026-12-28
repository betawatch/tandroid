package j$.util;

import java.security.AccessController;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes4.dex */
public abstract class u1 {
    public static final boolean a = ((Boolean) AccessController.doPrivileged(new t1((byte) 0))).booleanValue();

    public static void a(Class cls, String str) {
        throw new UnsupportedOperationException(cls + " tripwire tripped but logging not supported: " + str);
    }
}
