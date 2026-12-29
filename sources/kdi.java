// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class kdi {
    public static /* synthetic */ boolean a(Unsafe unsafe, phi phiVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(phiVar, j, obj, obj2)) {
            if (unsafe.getObject(phiVar, j) != obj && unsafe.getObject(phiVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
