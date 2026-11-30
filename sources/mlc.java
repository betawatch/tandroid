// default package

import java.util.Iterator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class mlc {
    public final nlc a = new nlc();

    public final void a() {
        nlc nlcVar = this.a;
        if (!nlcVar.d) {
            nlcVar.d = true;
            synchronized (nlcVar.a) {
                Iterator it = nlcVar.b.values().iterator();
                while (it.hasNext()) {
                    nlc.a((AutoCloseable) it.next());
                }
                Iterator it2 = nlcVar.c.iterator();
                while (it2.hasNext()) {
                    nlc.a((AutoCloseable) it2.next());
                }
                nlcVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
