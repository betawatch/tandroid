// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class bq {
    public static final int a = -100;
    public static final du b = new du(0);
    public static final Object c = new Object();

    public static void b(nq nqVar) {
        synchronized (c) {
            du duVar = b;
            duVar.getClass();
            yt ytVar = new yt(duVar);
            while (ytVar.hasNext()) {
                bq bqVar = (bq) ((WeakReference) ytVar.next()).get();
                if (bqVar == nqVar || bqVar == null) {
                    ytVar.remove();
                }
            }
        }
    }

    public abstract void a();

    public abstract boolean c(int i);
}
