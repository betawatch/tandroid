// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class op {
    public static final int a = -100;
    public static final qt b = new qt(0);
    public static final Object c = new Object();

    public static void b(aq aqVar) {
        synchronized (c) {
            qt qtVar = b;
            qtVar.getClass();
            lt ltVar = new lt(qtVar);
            while (ltVar.hasNext()) {
                op opVar = (op) ((WeakReference) ltVar.next()).get();
                if (opVar == aqVar || opVar == null) {
                    ltVar.remove();
                }
            }
        }
    }

    public abstract void a();

    public abstract boolean c(int i);
}
