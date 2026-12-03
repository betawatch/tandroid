// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class bp {
    public static final int a = -100;
    public static final dt b = new dt(0);
    public static final Object c = new Object();

    public static void b(np npVar) {
        synchronized (c) {
            dt dtVar = b;
            dtVar.getClass();
            ys ysVar = new ys(dtVar);
            while (ysVar.hasNext()) {
                bp bpVar = (bp) ((WeakReference) ysVar.next()).get();
                if (bpVar == npVar || bpVar == null) {
                    ysVar.remove();
                }
            }
        }
    }

    public abstract void a();

    public abstract boolean c(int i);
}
