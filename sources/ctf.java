// default package

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ctf {
    public final /* synthetic */ me1 a;

    public ctf(me1 me1Var) {
        this.a = me1Var;
    }

    public final void a() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((ctf) it.next()).a();
        }
    }

    public final void b(int i) {
        me1 me1Var = this.a;
        me1.g(me1Var, i);
        me1Var.d(i);
        Iterator it = new HashSet(me1Var.d).iterator();
        while (it.hasNext()) {
            ((ctf) it.next()).b(i);
        }
    }

    public final void c() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((ctf) it.next()).c();
        }
    }

    public final void d() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((ctf) it.next()).d();
        }
    }

    public final void e() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((ctf) it.next()).e();
        }
    }

    public final void f() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((ctf) it.next()).f();
        }
    }
}
