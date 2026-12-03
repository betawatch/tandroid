// default package

import java.util.Iterator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class pnc {
    public final qnc a = new qnc();

    public final void a() {
        qnc qncVar = this.a;
        if (!qncVar.d) {
            qncVar.d = true;
            synchronized (qncVar.a) {
                Iterator it = qncVar.b.values().iterator();
                while (it.hasNext()) {
                    qnc.a((AutoCloseable) it.next());
                }
                Iterator it2 = qncVar.c.iterator();
                while (it2.hasNext()) {
                    qnc.a((AutoCloseable) it2.next());
                }
                qncVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
