// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class sdh {
    public static /* synthetic */ boolean a(Unsafe unsafe, zvf zvfVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(zvfVar, j, obj, obj2)) {
            if (unsafe.getObject(zvfVar, j) != obj && unsafe.getObject(zvfVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
