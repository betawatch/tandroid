// default package

import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class grg {
    public static final dg6 i = new dg6("SessionTransController", null);
    public final he1 a;
    public g9a f;
    public pa1 g;
    public m9a h;
    public final Set b = DesugarCollections.synchronizedSet(new HashSet());
    public byte e = 0;
    public final v99 c = new v99(Looper.getMainLooper(), (byte) 3);
    public final sqg d = new sqg(this, 0);

    public grg(he1 he1Var) {
        this.a = he1Var;
    }

    public final pa9 a() {
        g9a g9aVar = this.f;
        dg6 dg6Var = i;
        if (g9aVar == null) {
            dg6Var.b("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        ie1 c = g9aVar.c();
        if (c == null) {
            dg6Var.b("skip transferring as CastSession is null", new Object[0]);
            return null;
        }
        c7i.e("Must be called from the main thread.");
        return c.j;
    }

    public final void b(int i2) {
        pa1 pa1Var = this.g;
        if (pa1Var != null) {
            pa1Var.d = true;
            ra1 ra1Var = pa1Var.b;
            if (ra1Var != null && ra1Var.b.cancel(true)) {
                pa1Var.a = null;
                pa1Var.b = null;
                pa1Var.c = null;
            }
        }
        i.b("notify failed transfer with type = %d, reason = %d", Integer.valueOf(this.e), Integer.valueOf(i2));
        Iterator it = new HashSet(this.b).iterator();
        while (it.hasNext()) {
            a0i a0iVar = (a0i) it.next();
            byte b = this.e;
            switch (a0iVar.a) {
                case 0:
                    g5i.j.b("onTransferFailed with type = %d and reason = %d", Integer.valueOf(b), Integer.valueOf(i2));
                    g5i g5iVar = (g5i) a0iVar.b;
                    g5iVar.c();
                    ygi b2 = g5iVar.c.b(g5iVar.g);
                    mgi m = ngi.m(b2.d());
                    m.c();
                    ngi.v((ngi) m.b, b);
                    m.c();
                    ngi.w((ngi) m.b, i2);
                    b2.e((ngi) m.a());
                    g5iVar.a.a((ahi) b2.a(), jq7.I3);
                    g5iVar.i = false;
                    break;
                default:
                    eh8 eh8Var = new eh8(11);
                    eh8Var.b = Integer.valueOf(i2);
                    ll2 ll2Var = (ll2) a0iVar.b;
                    eh8Var.c = Boolean.valueOf(((bkg) ll2Var.c).c == 2);
                    ll2.P(ll2Var, new vui(eh8Var));
                    break;
            }
        }
        c();
    }

    public final void c() {
        this.c.removeCallbacks(this.d);
        this.e = (byte) 0;
        this.h = null;
    }
}
