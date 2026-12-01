// default package

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class us3 {
    public final int a;
    public final z27 b;
    public final CopyOnWriteArrayList c;

    public us3(CopyOnWriteArrayList copyOnWriteArrayList, int i, z27 z27Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = z27Var;
    }

    public final void a(tk2 tk2Var) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ts3 ts3Var = (ts3) it.next();
            jhc.X(ts3Var.a, new kw2(this, ts3Var.b, tk2Var, (byte) 15));
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ts3 ts3Var = (ts3) it.next();
            jhc.X(ts3Var.a, new ss3(this, ts3Var.b, (byte) 1));
        }
    }

    public final void c(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ts3 ts3Var = (ts3) it.next();
            jhc.X(ts3Var.a, new qd4((Object) this, (Object) ts3Var.b, i, (byte) 2));
        }
    }

    public final void d(Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ts3 ts3Var = (ts3) it.next();
            jhc.X(ts3Var.a, new kw2(this, ts3Var.b, exc, (byte) 14));
        }
    }

    public final void e() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ts3 ts3Var = (ts3) it.next();
            jhc.X(ts3Var.a, new ss3(this, ts3Var.b, (byte) 0));
        }
    }
}
