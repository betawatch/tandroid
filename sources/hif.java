// default package

import java.util.Iterator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class hif {
    public final iif a = new iif();

    public final void a() {
        iif iifVar = this.a;
        if (!iifVar.d) {
            iifVar.d = true;
            synchronized (iifVar.a) {
                Iterator it = iifVar.b.values().iterator();
                while (it.hasNext()) {
                    iif.a((AutoCloseable) it.next());
                }
                Iterator it2 = iifVar.c.iterator();
                while (it2.hasNext()) {
                    iif.a((AutoCloseable) it2.next());
                }
                iifVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
