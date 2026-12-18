// default package

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class u7g {
    public final /* synthetic */ rf1 a;

    public u7g(rf1 rf1Var) {
        this.a = rf1Var;
    }

    public final void a() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((u7g) it.next()).a();
        }
    }

    public final void b(int i) {
        rf1 rf1Var = this.a;
        rf1.g(rf1Var, i);
        rf1Var.d(i);
        Iterator it = new HashSet(rf1Var.d).iterator();
        while (it.hasNext()) {
            ((u7g) it.next()).b(i);
        }
    }

    public final void c() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((u7g) it.next()).c();
        }
    }

    public final void d() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((u7g) it.next()).d();
        }
    }

    public final void e() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((u7g) it.next()).e();
        }
    }

    public final void f() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((u7g) it.next()).f();
        }
    }
}
