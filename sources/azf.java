// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class azf {
    public static /* synthetic */ boolean a(Unsafe unsafe, h4g h4gVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(h4gVar, j, obj, obj2)) {
            if (unsafe.getObject(h4gVar, j) != obj && unsafe.getObject(h4gVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
