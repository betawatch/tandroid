// default package

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ju3 {
    public final int a;
    public final w57 b;
    public final CopyOnWriteArrayList c;

    public ju3(CopyOnWriteArrayList copyOnWriteArrayList, int i, w57 w57Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = w57Var;
    }

    public final void a(bm2 bm2Var) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            iu3 iu3Var = (iu3) it.next();
            gmc.X(iu3Var.a, new g33(this, iu3Var.b, bm2Var, (byte) 13));
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            iu3 iu3Var = (iu3) it.next();
            gmc.X(iu3Var.a, new hu3(this, iu3Var.b, (byte) 1));
        }
    }

    public final void c(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            iu3 iu3Var = (iu3) it.next();
            gmc.X(iu3Var.a, new pf4((Object) this, (Object) iu3Var.b, i, (byte) 2));
        }
    }

    public final void d(Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            iu3 iu3Var = (iu3) it.next();
            gmc.X(iu3Var.a, new g33(this, iu3Var.b, exc, (byte) 12));
        }
    }

    public final void e() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            iu3 iu3Var = (iu3) it.next();
            gmc.X(iu3Var.a, new hu3(this, iu3Var.b, (byte) 0));
        }
    }
}
