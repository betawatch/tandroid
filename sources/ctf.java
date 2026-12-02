// default package

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
