// default package

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class gag {
    public final /* synthetic */ rg1 a;

    public gag(rg1 rg1Var) {
        this.a = rg1Var;
    }

    public final void a() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((gag) it.next()).a();
        }
    }

    public final void b(int i) {
        rg1 rg1Var = this.a;
        rg1.g(rg1Var, i);
        rg1Var.d(i);
        Iterator it = new HashSet(rg1Var.d).iterator();
        while (it.hasNext()) {
            ((gag) it.next()).b(i);
        }
    }

    public final void c() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((gag) it.next()).c();
        }
    }

    public final void d() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((gag) it.next()).d();
        }
    }

    public final void e() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((gag) it.next()).e();
        }
    }

    public final void f() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((gag) it.next()).f();
        }
    }
}
