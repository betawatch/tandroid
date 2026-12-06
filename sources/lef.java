// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class lef {
    public static /* synthetic */ boolean a(Unsafe unsafe, exd exdVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(exdVar, j, obj, obj2)) {
            if (unsafe.getObject(exdVar, j) != obj && unsafe.getObject(exdVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
