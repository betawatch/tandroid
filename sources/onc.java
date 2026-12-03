// default package

import java.util.Iterator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class onc {
    public final pnc a = new pnc();

    public final void a() {
        pnc pncVar = this.a;
        if (!pncVar.d) {
            pncVar.d = true;
            synchronized (pncVar.a) {
                Iterator it = pncVar.b.values().iterator();
                while (it.hasNext()) {
                    pnc.a((AutoCloseable) it.next());
                }
                Iterator it2 = pncVar.c.iterator();
                while (it2.hasNext()) {
                    pnc.a((AutoCloseable) it2.next());
                }
                pncVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
