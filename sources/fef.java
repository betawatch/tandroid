// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class fef {
    public static /* synthetic */ boolean a(Unsafe unsafe, zwd zwdVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(zwdVar, j, obj, obj2)) {
            if (unsafe.getObject(zwdVar, j) != obj && unsafe.getObject(zwdVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
