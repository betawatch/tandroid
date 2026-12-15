// default package

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class axf {
    public final /* synthetic */ af1 a;

    public axf(af1 af1Var) {
        this.a = af1Var;
    }

    public final void a() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((axf) it.next()).a();
        }
    }

    public final void b(int i) {
        af1 af1Var = this.a;
        af1.g(af1Var, i);
        af1Var.d(i);
        Iterator it = new HashSet(af1Var.d).iterator();
        while (it.hasNext()) {
            ((axf) it.next()).b(i);
        }
    }

    public final void c() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((axf) it.next()).c();
        }
    }

    public final void d() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((axf) it.next()).d();
        }
    }

    public final void e() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((axf) it.next()).e();
        }
    }

    public final void f() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((axf) it.next()).f();
        }
    }
}
