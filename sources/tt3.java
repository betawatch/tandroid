// default package

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tt3 {
    public final int a;
    public final j47 b;
    public final CopyOnWriteArrayList c;

    public tt3(CopyOnWriteArrayList copyOnWriteArrayList, int i, j47 j47Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = j47Var;
    }

    public final void a(ll2 ll2Var) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            st3 st3Var = (st3) it.next();
            dkc.X(st3Var.a, new ix2(this, st3Var.b, ll2Var, (byte) 15));
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            st3 st3Var = (st3) it.next();
            dkc.X(st3Var.a, new rt3(this, st3Var.b, (byte) 1));
        }
    }

    public final void c(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            st3 st3Var = (st3) it.next();
            dkc.X(st3Var.a, new ye4((Object) this, (Object) st3Var.b, i, (byte) 2));
        }
    }

    public final void d(Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            st3 st3Var = (st3) it.next();
            dkc.X(st3Var.a, new ix2(this, st3Var.b, exc, (byte) 14));
        }
    }

    public final void e() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            st3 st3Var = (st3) it.next();
            dkc.X(st3Var.a, new rt3(this, st3Var.b, (byte) 0));
        }
    }
}
