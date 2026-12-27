// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class oq {
    public static final int a = -100;
    public static final ru b = new ru(0);
    public static final Object c = new Object();

    public static void b(ar arVar) {
        synchronized (c) {
            ru ruVar = b;
            ruVar.getClass();
            mu muVar = new mu(ruVar);
            while (muVar.hasNext()) {
                oq oqVar = (oq) ((WeakReference) muVar.next()).get();
                if (oqVar == arVar || oqVar == null) {
                    muVar.remove();
                }
            }
        }
    }

    public abstract void a();

    public abstract boolean c(int i);
}
