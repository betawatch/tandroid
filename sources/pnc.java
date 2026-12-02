// default package

import java.util.Iterator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
