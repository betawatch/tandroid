// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
