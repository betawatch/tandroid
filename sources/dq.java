// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class dq {
    public static final int a = -100;
    public static final eu b = new eu(0);
    public static final Object c = new Object();

    public static void b(pq pqVar) {
        synchronized (c) {
            eu euVar = b;
            euVar.getClass();
            zt ztVar = new zt(euVar);
            while (ztVar.hasNext()) {
                dq dqVar = (dq) ((WeakReference) ztVar.next()).get();
                if (dqVar == pqVar || dqVar == null) {
                    ztVar.remove();
                }
            }
        }
    }

    public abstract void a();

    public abstract boolean c(int i);
}
