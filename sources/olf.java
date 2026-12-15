// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class olf {
    public static /* synthetic */ boolean a(Unsafe unsafe, prf prfVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(prfVar, j, obj, obj2)) {
            if (unsafe.getObject(prfVar, j) != obj && unsafe.getObject(prfVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
