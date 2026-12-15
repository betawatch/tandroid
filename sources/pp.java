// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
