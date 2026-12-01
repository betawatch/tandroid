// default package

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class bsf {
    public final /* synthetic */ ae1 a;

    public bsf(ae1 ae1Var) {
        this.a = ae1Var;
    }

    public final void a() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((bsf) it.next()).a();
        }
    }

    public final void b(int i) {
        ae1 ae1Var = this.a;
        ae1.g(ae1Var, i);
        ae1Var.d(i);
        Iterator it = new HashSet(ae1Var.d).iterator();
        while (it.hasNext()) {
            ((bsf) it.next()).b(i);
        }
    }

    public final void c() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((bsf) it.next()).c();
        }
    }

    public final void d() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((bsf) it.next()).d();
        }
    }

    public final void e() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((bsf) it.next()).e();
        }
    }

    public final void f() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((bsf) it.next()).f();
        }
    }
}
