// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class nwf {
    public static /* synthetic */ boolean a(Unsafe unsafe, v1g v1gVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(v1gVar, j, obj, obj2)) {
            if (unsafe.getObject(v1gVar, j) != obj && unsafe.getObject(v1gVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
