// default package

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ruf {
    public final /* synthetic */ ne1 a;

    public ruf(ne1 ne1Var) {
        this.a = ne1Var;
    }

    public final void a() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((ruf) it.next()).a();
        }
    }

    public final void b(int i) {
        ne1 ne1Var = this.a;
        ne1.g(ne1Var, i);
        ne1Var.d(i);
        Iterator it = new HashSet(ne1Var.d).iterator();
        while (it.hasNext()) {
            ((ruf) it.next()).b(i);
        }
    }

    public final void c() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((ruf) it.next()).c();
        }
    }

    public final void d() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((ruf) it.next()).d();
        }
    }

    public final void e() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((ruf) it.next()).e();
        }
    }

    public final void f() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((ruf) it.next()).f();
        }
    }
}
