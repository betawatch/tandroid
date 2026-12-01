// default package

import java.util.Iterator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
