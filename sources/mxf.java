// default package

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class mxf {
    public final /* synthetic */ af1 a;

    public mxf(af1 af1Var) {
        this.a = af1Var;
    }

    public final void a() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((mxf) it.next()).a();
        }
    }

    public final void b(int i) {
        af1 af1Var = this.a;
        af1.g(af1Var, i);
        af1Var.d(i);
        Iterator it = new HashSet(af1Var.d).iterator();
        while (it.hasNext()) {
            ((mxf) it.next()).b(i);
        }
    }

    public final void c() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((mxf) it.next()).c();
        }
    }

    public final void d() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((mxf) it.next()).d();
        }
    }

    public final void e() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((mxf) it.next()).e();
        }
    }

    public final void f() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((mxf) it.next()).f();
        }
    }
}
