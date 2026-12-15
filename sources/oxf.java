// default package

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class oxf {
    public final /* synthetic */ af1 a;

    public oxf(af1 af1Var) {
        this.a = af1Var;
    }

    public final void a() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((oxf) it.next()).a();
        }
    }

    public final void b(int i) {
        af1 af1Var = this.a;
        af1.g(af1Var, i);
        af1Var.d(i);
        Iterator it = new HashSet(af1Var.d).iterator();
        while (it.hasNext()) {
            ((oxf) it.next()).b(i);
        }
    }

    public final void c() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((oxf) it.next()).c();
        }
    }

    public final void d() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((oxf) it.next()).d();
        }
    }

    public final void e() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((oxf) it.next()).e();
        }
    }

    public final void f() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((oxf) it.next()).f();
        }
    }
}
