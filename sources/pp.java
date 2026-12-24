// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
