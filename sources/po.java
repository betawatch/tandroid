// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class po {
    public static final int a = -100;
    public static final rs b = new rs(0);
    public static final Object c = new Object();

    public static void b(bp bpVar) {
        synchronized (c) {
            rs rsVar = b;
            rsVar.getClass();
            ms msVar = new ms(rsVar);
            while (msVar.hasNext()) {
                po poVar = (po) ((WeakReference) msVar.next()).get();
                if (poVar == bpVar || poVar == null) {
                    msVar.remove();
                }
            }
        }
    }

    public abstract void a();

    public abstract boolean c(int i);
}
