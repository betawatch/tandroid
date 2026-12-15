// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class dhf {
    public static /* synthetic */ boolean a(Unsafe unsafe, uzd uzdVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(uzdVar, j, obj, obj2)) {
            if (unsafe.getObject(uzdVar, j) != obj && unsafe.getObject(uzdVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
