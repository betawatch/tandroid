// default package

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class by3 {
    public final int a;
    public final jc7 b;
    public final CopyOnWriteArrayList c;

    public by3(CopyOnWriteArrayList copyOnWriteArrayList, int i, jc7 jc7Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = jc7Var;
    }

    public final void a(gph gphVar) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ay3 ay3Var = (ay3) it.next();
            ufe.c0(ay3Var.a, new o33(this, ay3Var.b, gphVar, (byte) 14));
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ay3 ay3Var = (ay3) it.next();
            ufe.c0(ay3Var.a, new zx3(this, ay3Var.b, (byte) 1));
        }
    }

    public final void c(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ay3 ay3Var = (ay3) it.next();
            ufe.c0(ay3Var.a, new bk4((Object) this, (Object) ay3Var.b, i, (byte) 2));
        }
    }

    public final void d(Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ay3 ay3Var = (ay3) it.next();
            ufe.c0(ay3Var.a, new o33(this, ay3Var.b, exc, (byte) 13));
        }
    }

    public final void e() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ay3 ay3Var = (ay3) it.next();
            ufe.c0(ay3Var.a, new zx3(this, ay3Var.b, (byte) 0));
        }
    }
}
