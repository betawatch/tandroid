// default package

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ts3 {
    public final int a;
    public final y27 b;
    public final CopyOnWriteArrayList c;

    public ts3(CopyOnWriteArrayList copyOnWriteArrayList, int i, y27 y27Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = y27Var;
    }

    public final void a(tk2 tk2Var) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ss3 ss3Var = (ss3) it.next();
            mhc.X(ss3Var.a, new kw2(this, ss3Var.b, tk2Var, (byte) 15));
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ss3 ss3Var = (ss3) it.next();
            mhc.X(ss3Var.a, new rs3(this, ss3Var.b, (byte) 1));
        }
    }

    public final void c(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ss3 ss3Var = (ss3) it.next();
            mhc.X(ss3Var.a, new pd4((Object) this, (Object) ss3Var.b, i, (byte) 2));
        }
    }

    public final void d(Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ss3 ss3Var = (ss3) it.next();
            mhc.X(ss3Var.a, new kw2(this, ss3Var.b, exc, (byte) 14));
        }
    }

    public final void e() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ss3 ss3Var = (ss3) it.next();
            mhc.X(ss3Var.a, new rs3(this, ss3Var.b, (byte) 0));
        }
    }
}
