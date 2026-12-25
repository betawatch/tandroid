// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class atf {
    public static /* synthetic */ boolean a(Unsafe unsafe, jbe jbeVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(jbeVar, j, obj, obj2)) {
            if (unsafe.getObject(jbeVar, j) != obj && unsafe.getObject(jbeVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
