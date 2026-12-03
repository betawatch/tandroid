// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class cp {
    public static final int a = -100;
    public static final et b = new et(0);
    public static final Object c = new Object();

    public static void b(op opVar) {
        synchronized (c) {
            et etVar = b;
            etVar.getClass();
            zs zsVar = new zs(etVar);
            while (zsVar.hasNext()) {
                cp cpVar = (cp) ((WeakReference) zsVar.next()).get();
                if (cpVar == opVar || cpVar == null) {
                    zsVar.remove();
                }
            }
        }
    }

    public abstract void a();

    public abstract boolean c(int i);
}
