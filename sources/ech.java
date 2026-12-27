// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class ech {
    public static c9h a;

    public static synchronized kbh a(oah oahVar) {
        kbh kbhVar;
        synchronized (ech.class) {
            c9h c9hVar = a;
            if (c9hVar == null) {
                c9hVar = new c9h((byte) 1);
                a = c9hVar;
            }
            kbhVar = (kbh) c9hVar.c(oahVar);
        }
        return kbhVar;
    }

    public static /* synthetic */ boolean b(Unsafe unsafe, kuf kufVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(kufVar, j, obj, obj2)) {
            if (unsafe.getObject(kufVar, j) != obj && unsafe.getObject(kufVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
