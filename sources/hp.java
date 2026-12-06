// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class hp {
    public static final int a = -100;
    public static final kt b = new kt(0);
    public static final Object c = new Object();

    public static void b(tp tpVar) {
        synchronized (c) {
            kt ktVar = b;
            ktVar.getClass();
            et etVar = new et(ktVar);
            while (etVar.hasNext()) {
                hp hpVar = (hp) ((WeakReference) etVar.next()).get();
                if (hpVar == tpVar || hpVar == null) {
                    etVar.remove();
                }
            }
        }
    }

    public abstract void a();

    public abstract boolean c(int i);
}
