// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class iuf {
    public static /* synthetic */ boolean a(Unsafe unsafe, rce rceVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(rceVar, j, obj, obj2)) {
            if (unsafe.getObject(rceVar, j) != obj && unsafe.getObject(rceVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
