// default package

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class kxf {
    public final /* synthetic */ af1 a;

    public kxf(af1 af1Var) {
        this.a = af1Var;
    }

    public final void a() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((kxf) it.next()).a();
        }
    }

    public final void b(int i) {
        af1 af1Var = this.a;
        af1.g(af1Var, i);
        af1Var.d(i);
        Iterator it = new HashSet(af1Var.d).iterator();
        while (it.hasNext()) {
            ((kxf) it.next()).b(i);
        }
    }

    public final void c() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((kxf) it.next()).c();
        }
    }

    public final void d() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((kxf) it.next()).d();
        }
    }

    public final void e() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((kxf) it.next()).e();
        }
    }

    public final void f() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((kxf) it.next()).f();
        }
    }
}
