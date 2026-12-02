// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class pbf {
    public static /* synthetic */ boolean a(Unsafe unsafe, lud ludVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(ludVar, j, obj, obj2)) {
            if (unsafe.getObject(ludVar, j) != obj && unsafe.getObject(ludVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
