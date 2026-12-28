// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class m4i {
    public static /* synthetic */ boolean a(Unsafe unsafe, gmg gmgVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(gmgVar, j, obj, obj2)) {
            if (unsafe.getObject(gmgVar, j) != obj && unsafe.getObject(gmgVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
