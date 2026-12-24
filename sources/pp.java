// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class pp {
    public static final int a = -100;
    public static final rt b = new rt(0);
    public static final Object c = new Object();

    public static void b(bq bqVar) {
        synchronized (c) {
            rt rtVar = b;
            rtVar.getClass();
            mt mtVar = new mt(rtVar);
            while (mtVar.hasNext()) {
                pp ppVar = (pp) ((WeakReference) mtVar.next()).get();
                if (ppVar == bqVar || ppVar == null) {
                    mtVar.remove();
                }
            }
        }
    }

    public abstract void a();

    public abstract boolean c(int i);
}
