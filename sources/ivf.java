// default package

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ivf {
    public final /* synthetic */ we1 a;

    public ivf(we1 we1Var) {
        this.a = we1Var;
    }

    public final void a() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((ivf) it.next()).a();
        }
    }

    public final void b(int i) {
        we1 we1Var = this.a;
        we1.g(we1Var, i);
        we1Var.d(i);
        Iterator it = new HashSet(we1Var.d).iterator();
        while (it.hasNext()) {
            ((ivf) it.next()).b(i);
        }
    }

    public final void c() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((ivf) it.next()).c();
        }
    }

    public final void d() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((ivf) it.next()).d();
        }
    }

    public final void e() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((ivf) it.next()).e();
        }
    }

    public final void f() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((ivf) it.next()).f();
        }
    }
}
