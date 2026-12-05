// default package

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class pt3 {
    public final int a;
    public final d47 b;
    public final CopyOnWriteArrayList c;

    public pt3(CopyOnWriteArrayList copyOnWriteArrayList, int i, d47 d47Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = d47Var;
    }

    public final void a(gl2 gl2Var) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ot3 ot3Var = (ot3) it.next();
            wjc.X(ot3Var.a, new dx2(this, ot3Var.b, gl2Var, (byte) 15));
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ot3 ot3Var = (ot3) it.next();
            wjc.X(ot3Var.a, new nt3(this, ot3Var.b, (byte) 1));
        }
    }

    public final void c(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ot3 ot3Var = (ot3) it.next();
            wjc.X(ot3Var.a, new ue4((Object) this, (Object) ot3Var.b, i, (byte) 2));
        }
    }

    public final void d(Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ot3 ot3Var = (ot3) it.next();
            wjc.X(ot3Var.a, new dx2(this, ot3Var.b, exc, (byte) 14));
        }
    }

    public final void e() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ot3 ot3Var = (ot3) it.next();
            wjc.X(ot3Var.a, new nt3(this, ot3Var.b, (byte) 0));
        }
    }
}
