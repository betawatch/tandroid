// default package

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class hpf {
    public final /* synthetic */ od1 a;

    public hpf(od1 od1Var) {
        this.a = od1Var;
    }

    public final void a() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((hpf) it.next()).a();
        }
    }

    public final void b(int i) {
        od1 od1Var = this.a;
        od1.g(od1Var, i);
        od1Var.d(i);
        Iterator it = new HashSet(od1Var.d).iterator();
        while (it.hasNext()) {
            ((hpf) it.next()).b(i);
        }
    }

    public final void c() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((hpf) it.next()).c();
        }
    }

    public final void d() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((hpf) it.next()).d();
        }
    }

    public final void e() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((hpf) it.next()).e();
        }
    }

    public final void f() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((hpf) it.next()).f();
        }
    }
}
