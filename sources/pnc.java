// default package

import java.util.Iterator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
