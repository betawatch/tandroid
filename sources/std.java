// default package

import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class std {
    public static final cl6 i = new cl6("SessionTransController", null);
    public final ze1 a;
    public hja f;
    public hb1 g;
    public oja h;
    public final Set b = DesugarCollections.synchronizedSet(new HashSet());
    public byte e = 0;
    public final bi9 c = new bi9(Looper.getMainLooper(), (byte) 3);
    public final etd d = new etd(this, 0);

    public std(ze1 ze1Var) {
        this.a = ze1Var;
    }

    public final vi9 a() {
        hja hjaVar = this.f;
        cl6 cl6Var = i;
        if (hjaVar == null) {
            cl6Var.b("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        af1 c = hjaVar.c();
        if (c == null) {
            cl6Var.b("skip transferring as CastSession is null", new Object[0]);
            return null;
        }
        l7f.e("Must be called from the main thread.");
        return c.j;
    }

    public final void b(int i2) {
        hb1 hb1Var = this.g;
        if (hb1Var != null) {
            hb1Var.d = true;
            jb1 jb1Var = hb1Var.b;
            if (jb1Var != null && jb1Var.b.cancel(true)) {
                hb1Var.a = null;
                hb1Var.b = null;
                hb1Var.c = null;
            }
        }
        i.b("notify failed transfer with type = %d, reason = %d", Integer.valueOf(this.e), Integer.valueOf(i2));
        Iterator it = new HashSet(this.b).iterator();
        while (it.hasNext()) {
            q2f q2fVar = (q2f) it.next();
            byte b = this.e;
            switch (q2fVar.a) {
                case 0:
                    w7f.j.b("onTransferFailed with type = %d and reason = %d", Integer.valueOf(b), Integer.valueOf(i2));
                    w7f w7fVar = (w7f) q2fVar.b;
                    w7fVar.c();
                    pjf b2 = w7fVar.c.b(w7fVar.g);
                    djf m = ejf.m(b2.d());
                    m.c();
                    ejf.v((ejf) m.b, b);
                    m.c();
                    ejf.w((ejf) m.b, i2);
                    b2.e((ejf) m.a());
                    w7fVar.a.a((rjf) b2.a(), sv7.H3);
                    w7fVar.i = false;
                    break;
                default:
                    kn8 kn8Var = new kn8(11);
                    kn8Var.b = Integer.valueOf(i2);
                    mo2 mo2Var = (mo2) q2fVar.b;
                    kn8Var.c = Boolean.valueOf(((kmd) mo2Var.c).c == 2);
                    mo2.L(mo2Var, new pxf(kn8Var));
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
