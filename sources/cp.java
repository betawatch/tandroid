// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
