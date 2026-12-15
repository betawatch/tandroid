// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class klf {
    public static /* synthetic */ boolean a(Unsafe unsafe, lrf lrfVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(lrfVar, j, obj, obj2)) {
            if (unsafe.getObject(lrfVar, j) != obj && unsafe.getObject(lrfVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
