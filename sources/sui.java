// default package

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sui {
    public final /* synthetic */ ie1 a;

    public sui(ie1 ie1Var) {
        this.a = ie1Var;
    }

    public final void a() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((sui) it.next()).a();
        }
    }

    public final void b(int i) {
        ie1 ie1Var = this.a;
        ie1.g(ie1Var, i);
        ie1Var.d(i);
        Iterator it = new HashSet(ie1Var.d).iterator();
        while (it.hasNext()) {
            ((sui) it.next()).b(i);
        }
    }

    public final void c() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((sui) it.next()).c();
        }
    }

    public final void d() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((sui) it.next()).d();
        }
    }

    public final void e() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((sui) it.next()).e();
        }
    }

    public final void f() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((sui) it.next()).f();
        }
    }
}
