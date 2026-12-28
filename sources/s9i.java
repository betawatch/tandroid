// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class s9i {
    public static /* synthetic */ boolean a(Unsafe unsafe, vdi vdiVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(vdiVar, j, obj, obj2)) {
            if (unsafe.getObject(vdiVar, j) != obj && unsafe.getObject(vdiVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
