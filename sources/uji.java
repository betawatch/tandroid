// default package

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class uji {
    public final /* synthetic */ cf1 a;

    public uji(cf1 cf1Var) {
        this.a = cf1Var;
    }

    public final void a() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((uji) it.next()).a();
        }
    }

    public final void b(int i) {
        cf1 cf1Var = this.a;
        cf1.g(cf1Var, i);
        cf1Var.d(i);
        Iterator it = new HashSet(cf1Var.d).iterator();
        while (it.hasNext()) {
            ((uji) it.next()).b(i);
        }
    }

    public final void c() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((uji) it.next()).c();
        }
    }

    public final void d() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((uji) it.next()).d();
        }
    }

    public final void e() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((uji) it.next()).e();
        }
    }

    public final void f() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((uji) it.next()).f();
        }
    }
}
