// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class kaf {
    public static /* synthetic */ boolean a(Unsafe unsafe, gtd gtdVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(gtdVar, j, obj, obj2)) {
            if (unsafe.getObject(gtdVar, j) != obj && unsafe.getObject(gtdVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
