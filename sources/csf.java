// default package

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class csf {
    public final /* synthetic */ ae1 a;

    public csf(ae1 ae1Var) {
        this.a = ae1Var;
    }

    public final void a() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((csf) it.next()).a();
        }
    }

    public final void b(int i) {
        ae1 ae1Var = this.a;
        ae1.g(ae1Var, i);
        ae1Var.d(i);
        Iterator it = new HashSet(ae1Var.d).iterator();
        while (it.hasNext()) {
            ((csf) it.next()).b(i);
        }
    }

    public final void c() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((csf) it.next()).c();
        }
    }

    public final void d() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((csf) it.next()).d();
        }
    }

    public final void e() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((csf) it.next()).e();
        }
    }

    public final void f() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((csf) it.next()).f();
        }
    }
}
