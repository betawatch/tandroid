// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class fff {
    public static /* synthetic */ boolean a(Unsafe unsafe, xxd xxdVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(xxdVar, j, obj, obj2)) {
            if (unsafe.getObject(xxdVar, j) != obj && unsafe.getObject(xxdVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
