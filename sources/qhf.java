// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class qhf {
    public static /* synthetic */ boolean a(Unsafe unsafe, rof rofVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(rofVar, j, obj, obj2)) {
            if (unsafe.getObject(rofVar, j) != obj && unsafe.getObject(rofVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
