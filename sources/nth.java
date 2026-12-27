// default package

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class nth {
    public final /* synthetic */ lg1 a;

    public nth(lg1 lg1Var) {
        this.a = lg1Var;
    }

    public final void a() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((nth) it.next()).a();
        }
    }

    public final void b(int i) {
        lg1 lg1Var = this.a;
        lg1.g(lg1Var, i);
        lg1Var.d(i);
        Iterator it = new HashSet(lg1Var.d).iterator();
        while (it.hasNext()) {
            ((nth) it.next()).b(i);
        }
    }

    public final void c() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((nth) it.next()).c();
        }
    }

    public final void d() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((nth) it.next()).d();
        }
    }

    public final void e() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((nth) it.next()).e();
        }
    }

    public final void f() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((nth) it.next()).f();
        }
    }
}
