// default package

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class btf {
    public final /* synthetic */ ne1 a;

    public btf(ne1 ne1Var) {
        this.a = ne1Var;
    }

    public final void a() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((btf) it.next()).a();
        }
    }

    public final void b(int i) {
        ne1 ne1Var = this.a;
        ne1.g(ne1Var, i);
        ne1Var.d(i);
        Iterator it = new HashSet(ne1Var.d).iterator();
        while (it.hasNext()) {
            ((btf) it.next()).b(i);
        }
    }

    public final void c() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((btf) it.next()).c();
        }
    }

    public final void d() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((btf) it.next()).d();
        }
    }

    public final void e() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((btf) it.next()).e();
        }
    }

    public final void f() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((btf) it.next()).f();
        }
    }
}
