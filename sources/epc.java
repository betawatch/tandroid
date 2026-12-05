// default package

import java.util.Iterator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class epc {
    public final fpc a = new fpc();

    public final void a() {
        fpc fpcVar = this.a;
        if (!fpcVar.d) {
            fpcVar.d = true;
            synchronized (fpcVar.a) {
                Iterator it = fpcVar.b.values().iterator();
                while (it.hasNext()) {
                    fpc.a((AutoCloseable) it.next());
                }
                Iterator it2 = fpcVar.c.iterator();
                while (it2.hasNext()) {
                    fpc.a((AutoCloseable) it2.next());
                }
                fpcVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
