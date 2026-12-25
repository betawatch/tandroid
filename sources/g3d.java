// default package

import java.util.Iterator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class g3d {
    public final h3d a = new h3d();

    public final void a() {
        h3d h3dVar = this.a;
        if (!h3dVar.d) {
            h3dVar.d = true;
            synchronized (h3dVar.a) {
                Iterator it = h3dVar.b.values().iterator();
                while (it.hasNext()) {
                    h3d.a((AutoCloseable) it.next());
                }
                Iterator it2 = h3dVar.c.iterator();
                while (it2.hasNext()) {
                    h3d.a((AutoCloseable) it2.next());
                }
                h3dVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
