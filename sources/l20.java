// default package

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p30 b;
    public final /* synthetic */ db7 c;
    public final /* synthetic */ v06 d;

    public /* synthetic */ l20(p30 p30Var, v06 v06Var, db7 db7Var, byte b) {
        this.a = b;
        this.b = p30Var;
        this.d = v06Var;
        this.c = db7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList t;
        TLRPC.TL_document tL_document;
        byte b = this.a;
        v06 v06Var = this.d;
        db7 db7Var = this.c;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                p30Var.G0(db7Var, true, new k20(p30Var, v06Var, (byte) 4), false);
                break;
            case 1:
                long e = ilc.h(p30Var.a).e();
                int i = ilc.t0;
                int i2 = p30Var.a;
                if (i != i2) {
                    p30Var.v2.N0(i2);
                }
                if (db7Var.f1() < 0) {
                    if (db7Var.F0() instanceof TLRPC.TL_document) {
                        tL_document = (TLRPC.TL_document) db7Var.F0();
                        t = null;
                    }
                    v06Var.v();
                    zu2.u(null, 2131753895, new m41((FrameLayout) p30Var.b, p30Var.H0), R.raw.saved_messages, 36);
                    break;
                } else {
                    t = jo4.t(db7Var);
                    tL_document = null;
                }
                int i3 = p30Var.a;
                if (t != null) {
                    tga.B(i3).p0(t, e, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                } else {
                    tga B = tga.B(i3);
                    rga e2 = rga.e(tL_document, null, db7Var.k.attachPath, e, null, null, null, null, null, true, 0, 0, 0, p30Var.l2, false);
                    e = e;
                    B.q0(e2);
                }
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    m41.b0(Q).Q(R.raw.forward, 36, e == ilc.h(p30Var.a).e() ? ki6.M0(2131750449, null) : e > 0 ? ki6.a0(null, null, 2131750448, si3.s(e)) : ki6.a0(null, null, 2131750453, si3.s(e))).j();
                }
                v06Var.v();
                zu2.u(null, 2131753895, new m41((FrameLayout) p30Var.b, p30Var.H0), R.raw.saved_messages, 36);
            case 2:
                p30Var.F0(db7Var);
                v06Var.v();
                break;
            case 3:
                v06Var.v();
                p30Var.B0(db7Var);
                break;
            case 4:
                v06Var.v();
                p30Var.K0(db7Var);
                break;
            case 5:
                p30Var.G0(db7Var, false, new l20(p30Var, db7Var, v06Var, (byte) 8), false);
                break;
            case 6:
                v06Var.v();
                p30Var.B0(db7Var);
                break;
            case 7:
                v06Var.v();
                p30Var.K0(db7Var);
                break;
            default:
                jj7 jj7Var = p30Var.l2;
                TLRPC.Document a = jj7Var.a();
                jj7Var.c.remove(db7Var);
                if (jj7Var.a() != a) {
                    jj7Var.e();
                }
                p30Var.m2.remove(db7Var);
                p30Var.p1.f();
                v06Var.v();
                p30Var.J0(false);
                zu2.u(null, 2131753897, new m41((FrameLayout) p30Var.b, p30Var.H0), R.raw.ic_delete, 36);
                break;
        }
    }

    public /* synthetic */ l20(p30 p30Var, db7 db7Var, v06 v06Var, byte b) {
        this.a = b;
        this.b = p30Var;
        this.c = db7Var;
        this.d = v06Var;
    }
}
