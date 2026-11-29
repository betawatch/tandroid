// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class pp {
    public static final int a = -100;
    public static final st b = new st(0);
    public static final Object c = new Object();

    public static void b(bq bqVar) {
        synchronized (c) {
            st stVar = b;
            stVar.getClass();
            nt ntVar = new nt(stVar);
            while (ntVar.hasNext()) {
                pp ppVar = (pp) ((WeakReference) ntVar.next()).get();
                if (ppVar == bqVar || ppVar == null) {
                    ntVar.remove();
                }
            }
        }
    }

    public abstract void a();

    public abstract boolean c(int i);
}
