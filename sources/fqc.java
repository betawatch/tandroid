// default package

import java.util.Iterator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class fqc {
    public final gqc a = new gqc();

    public final void a() {
        gqc gqcVar = this.a;
        if (!gqcVar.d) {
            gqcVar.d = true;
            synchronized (gqcVar.a) {
                Iterator it = gqcVar.b.values().iterator();
                while (it.hasNext()) {
                    gqc.a((AutoCloseable) it.next());
                }
                Iterator it2 = gqcVar.c.iterator();
                while (it2.hasNext()) {
                    gqc.a((AutoCloseable) it2.next());
                }
                gqcVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
