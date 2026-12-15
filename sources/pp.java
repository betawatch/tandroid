// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
