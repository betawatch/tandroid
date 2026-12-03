// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
