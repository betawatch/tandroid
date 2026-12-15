// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
