// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class kkf {
    public static /* synthetic */ boolean a(Unsafe unsafe, g3e g3eVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(g3eVar, j, obj, obj2)) {
            if (unsafe.getObject(g3eVar, j) != obj && unsafe.getObject(g3eVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
