// default package

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qvf {
    public final /* synthetic */ xe1 a;

    public qvf(xe1 xe1Var) {
        this.a = xe1Var;
    }

    public final void a() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((qvf) it.next()).a();
        }
    }

    public final void b(int i) {
        xe1 xe1Var = this.a;
        xe1.g(xe1Var, i);
        xe1Var.d(i);
        Iterator it = new HashSet(xe1Var.d).iterator();
        while (it.hasNext()) {
            ((qvf) it.next()).b(i);
        }
    }

    public final void c() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((qvf) it.next()).c();
        }
    }

    public final void d() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((qvf) it.next()).d();
        }
    }

    public final void e() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((qvf) it.next()).e();
        }
    }

    public final void f() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((qvf) it.next()).f();
        }
    }
}
