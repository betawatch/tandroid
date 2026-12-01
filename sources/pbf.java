// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
