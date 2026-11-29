// default package

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class tpf {
    public final /* synthetic */ ne1 a;

    public tpf(ne1 ne1Var) {
        this.a = ne1Var;
    }

    public final void a() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((tpf) it.next()).a();
        }
    }

    public final void b(int i) {
        ne1 ne1Var = this.a;
        ne1.g(ne1Var, i);
        ne1Var.d(i);
        Iterator it = new HashSet(ne1Var.d).iterator();
        while (it.hasNext()) {
            ((tpf) it.next()).b(i);
        }
    }

    public final void c() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((tpf) it.next()).c();
        }
    }

    public final void d() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((tpf) it.next()).d();
        }
    }

    public final void e() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((tpf) it.next()).e();
        }
    }

    public final void f() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((tpf) it.next()).f();
        }
    }
}
