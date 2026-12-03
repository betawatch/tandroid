// default package

import java.util.Iterator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
