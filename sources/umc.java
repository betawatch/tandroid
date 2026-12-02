// default package

import java.util.Iterator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class umc {
    public final vmc a = new vmc();

    public final void a() {
        vmc vmcVar = this.a;
        if (!vmcVar.d) {
            vmcVar.d = true;
            synchronized (vmcVar.a) {
                Iterator it = vmcVar.b.values().iterator();
                while (it.hasNext()) {
                    vmc.a((AutoCloseable) it.next());
                }
                Iterator it2 = vmcVar.c.iterator();
                while (it2.hasNext()) {
                    vmc.a((AutoCloseable) it2.next());
                }
                vmcVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
