// default package

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class bv3 {
    public final int a;
    public final a67 b;
    public final CopyOnWriteArrayList c;

    public bv3(CopyOnWriteArrayList copyOnWriteArrayList, int i, a67 a67Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = a67Var;
    }

    public final void a(gn7 gn7Var) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            av3 av3Var = (av3) it.next();
            t7f.c0(av3Var.a, new u03(this, av3Var.b, gn7Var, (byte) 14));
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            av3 av3Var = (av3) it.next();
            t7f.c0(av3Var.a, new zu3(this, av3Var.b, (byte) 1));
        }
    }

    public final void c(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            av3 av3Var = (av3) it.next();
            t7f.c0(av3Var.a, new kg4((Object) this, (Object) av3Var.b, i, (byte) 2));
        }
    }

    public final void d(Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            av3 av3Var = (av3) it.next();
            t7f.c0(av3Var.a, new u03(this, av3Var.b, exc, (byte) 13));
        }
    }

    public final void e() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            av3 av3Var = (av3) it.next();
            t7f.c0(av3Var.a, new zu3(this, av3Var.b, (byte) 0));
        }
    }
}
