// default package

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ax3 {
    public final int a;
    public final sb7 b;
    public final CopyOnWriteArrayList c;

    public ax3(CopyOnWriteArrayList copyOnWriteArrayList, int i, sb7 sb7Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = sb7Var;
    }

    public final void a(c5g c5gVar) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            zw3 zw3Var = (zw3) it.next();
            ovc.c0(zw3Var.a, new l43(this, zw3Var.b, c5gVar, (byte) 13));
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            zw3 zw3Var = (zw3) it.next();
            ovc.c0(zw3Var.a, new yw3(this, zw3Var.b, (byte) 1));
        }
    }

    public final void c(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            zw3 zw3Var = (zw3) it.next();
            ovc.c0(zw3Var.a, new fj4((Object) this, (Object) zw3Var.b, i, (byte) 2));
        }
    }

    public final void d(Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            zw3 zw3Var = (zw3) it.next();
            ovc.c0(zw3Var.a, new l43(this, zw3Var.b, exc, (byte) 12));
        }
    }

    public final void e() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            zw3 zw3Var = (zw3) it.next();
            ovc.c0(zw3Var.a, new yw3(this, zw3Var.b, (byte) 0));
        }
    }
}
