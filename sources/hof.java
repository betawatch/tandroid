// default package

import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hof {
    public static final jr6 i = new jr6("SessionTransController", null);
    public final jg1 a;
    public qra f;
    public qc1 g;
    public wra h;
    public final Set b = DesugarCollections.synchronizedSet(new HashSet());
    public byte e = 0;
    public final mp9 c = new mp9(Looper.getMainLooper(), (byte) 3);
    public final tnf d = new tnf(this, 0);

    public hof(jg1 jg1Var) {
        this.a = jg1Var;
    }

    public final gq9 a() {
        qra qraVar = this.f;
        jr6 jr6Var = i;
        if (qraVar == null) {
            jr6Var.b("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        kg1 c = qraVar.c();
        if (c == null) {
            jr6Var.b("skip transferring as CastSession is null", new Object[0]);
            return null;
        }
        t2h.e("Must be called from the main thread.");
        return c.j;
    }

    public final void b(int i2) {
        qc1 qc1Var = this.g;
        if (qc1Var != null) {
            qc1Var.d = true;
            sc1 sc1Var = qc1Var.b;
            if (sc1Var != null && sc1Var.b.cancel(true)) {
                qc1Var.a = null;
                qc1Var.b = null;
                qc1Var.c = null;
            }
        }
        i.b("notify failed transfer with type = %d, reason = %d", Integer.valueOf(this.e), Integer.valueOf(i2));
        Iterator it = new HashSet(this.b).iterator();
        while (it.hasNext()) {
            dxg dxgVar = (dxg) it.next();
            byte b = this.e;
            switch (dxgVar.a) {
                case 0:
                    j2h.j.b("onTransferFailed with type = %d and reason = %d", Integer.valueOf(b), Integer.valueOf(i2));
                    j2h j2hVar = (j2h) dxgVar.b;
                    j2hVar.c();
                    beh b2 = j2hVar.c.b(j2hVar.g);
                    pdh m = qdh.m(b2.d());
                    m.c();
                    qdh.v((qdh) m.b, b);
                    m.c();
                    qdh.w((qdh) m.b, i2);
                    b2.e((qdh) m.a());
                    j2hVar.a.a((deh) b2.a(), q28.I3);
                    j2hVar.i = false;
                    break;
                default:
                    ku8 ku8Var = new ku8(11);
                    ku8Var.b = Integer.valueOf(i2);
                    iq2 iq2Var = (iq2) dxgVar.b;
                    ku8Var.c = Boolean.valueOf(((chf) iq2Var.c).c == 2);
                    iq2.K(iq2Var, new bsh(ku8Var));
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
