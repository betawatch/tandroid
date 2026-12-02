// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
