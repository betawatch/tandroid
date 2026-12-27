// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class mih {
    public static /* synthetic */ boolean a(Unsafe unsafe, nnh nnhVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(nnhVar, j, obj, obj2)) {
            if (unsafe.getObject(nnhVar, j) != obj && unsafe.getObject(nnhVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
