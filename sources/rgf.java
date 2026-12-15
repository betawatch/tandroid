// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class rgf {
    public static /* synthetic */ boolean a(Unsafe unsafe, izd izdVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(izdVar, j, obj, obj2)) {
            if (unsafe.getObject(izdVar, j) != obj && unsafe.getObject(izdVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
