// default package

import java.util.Iterator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
