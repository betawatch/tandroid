// default package

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cs3 {
    public final int a;
    public final c17 b;
    public final CopyOnWriteArrayList c;

    public cs3(CopyOnWriteArrayList copyOnWriteArrayList, int i, c17 c17Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = c17Var;
    }

    public final void a(hjh hjhVar) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            bs3 bs3Var = (bs3) it.next();
            ojf.c0(bs3Var.a, new qu2(this, bs3Var.b, hjhVar, (byte) 15));
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            bs3 bs3Var = (bs3) it.next();
            ojf.c0(bs3Var.a, new as3(this, bs3Var.b, (byte) 1));
        }
    }

    public final void c(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            bs3 bs3Var = (bs3) it.next();
            ojf.c0(bs3Var.a, new oc4((Object) this, (Object) bs3Var.b, i, (byte) 2));
        }
    }

    public final void d(Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            bs3 bs3Var = (bs3) it.next();
            ojf.c0(bs3Var.a, new qu2(this, bs3Var.b, exc, (byte) 14));
        }
    }

    public final void e() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            bs3 bs3Var = (bs3) it.next();
            ojf.c0(bs3Var.a, new as3(this, bs3Var.b, (byte) 0));
        }
    }
}
