// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class e8i {
    public static /* synthetic */ boolean a(Unsafe unsafe, aqg aqgVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(aqgVar, j, obj, obj2)) {
            if (unsafe.getObject(aqgVar, j) != obj && unsafe.getObject(aqgVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
