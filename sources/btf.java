// default package

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class btf {
    public final /* synthetic */ me1 a;

    public btf(me1 me1Var) {
        this.a = me1Var;
    }

    public final void a() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((btf) it.next()).a();
        }
    }

    public final void b(int i) {
        me1 me1Var = this.a;
        me1.g(me1Var, i);
        me1Var.d(i);
        Iterator it = new HashSet(me1Var.d).iterator();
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
