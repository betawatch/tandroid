// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class qp {
    public static final int a = -100;
    public static final tt b = new tt(0);
    public static final Object c = new Object();

    public static void b(cq cqVar) {
        synchronized (c) {
            tt ttVar = b;
            ttVar.getClass();
            ot otVar = new ot(ttVar);
            while (otVar.hasNext()) {
                qp qpVar = (qp) ((WeakReference) otVar.next()).get();
                if (qpVar == cqVar || qpVar == null) {
                    otVar.remove();
                }
            }
        }
    }

    public abstract void a();

    public abstract boolean c(int i);
}
