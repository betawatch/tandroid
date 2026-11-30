// default package

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d10 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i20 b;
    public final /* synthetic */ y57 c;
    public final /* synthetic */ gv5 d;

    public /* synthetic */ d10(i20 i20Var, gv5 gv5Var, y57 y57Var, byte b) {
        this.a = b;
        this.b = i20Var;
        this.d = gv5Var;
        this.c = y57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList t;
        TLRPC.TL_document tL_document;
        byte b = this.a;
        gv5 gv5Var = this.d;
        y57 y57Var = this.c;
        i20 i20Var = this.b;
        switch (b) {
            case 0:
                i20Var.M0(y57Var, true, new c10(i20Var, gv5Var, (byte) 4), false);
                break;
            case 1:
                long e = pdc.h(i20Var.a).e();
                int i = pdc.t0;
                int i2 = i20Var.a;
                if (i != i2) {
                    i20Var.z2.N0(i2);
                }
                if (y57Var.e1() < 0) {
                    if (y57Var.F0() instanceof TLRPC.TL_document) {
                        tL_document = (TLRPC.TL_document) y57Var.F0();
                        t = null;
                    }
                    gv5Var.v();
                    ks2.v(null, 2131753894, new e31((FrameLayout) i20Var.b, i20Var.J0), R.raw.saved_messages, 36);
                    break;
                } else {
                    t = me4.t(y57Var);
                    tL_document = null;
                }
                int i3 = i20Var.a;
                if (t != null) {
                    eaa.B(i3).p0(t, e, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                } else {
                    eaa B = eaa.B(i3);
                    caa e2 = caa.e(tL_document, null, y57Var.k.attachPath, e, null, null, null, null, null, true, 0, 0, 0, i20Var.p2, false);
                    e = e;
                    B.q0(e2);
                }
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    e31.b0(Q).Q(R.raw.forward, 36, e == pdc.h(i20Var.a).e() ? sc6.M0(2131750451, null) : e > 0 ? sc6.a0(null, null, 2131750450, fg3.s(e)) : sc6.a0(null, null, 2131750455, fg3.s(e))).j();
                }
                gv5Var.v();
                ks2.v(null, 2131753894, new e31((FrameLayout) i20Var.b, i20Var.J0), R.raw.saved_messages, 36);
            case 2:
                i20Var.L0(y57Var);
                gv5Var.v();
                break;
            case 3:
                gv5Var.v();
                i20Var.H0(y57Var);
                break;
            case 4:
                gv5Var.v();
                i20Var.Q0(y57Var);
                break;
            case 5:
                i20Var.M0(y57Var, false, new d10(i20Var, y57Var, gv5Var, (byte) 8), false);
                break;
            case 6:
                gv5Var.v();
                i20Var.H0(y57Var);
                break;
            case 7:
                gv5Var.v();
                i20Var.Q0(y57Var);
                break;
            default:
                xd7 xd7Var = i20Var.p2;
                TLRPC.Document a = xd7Var.a();
                xd7Var.c.remove(y57Var);
                if (xd7Var.a() != a) {
                    xd7Var.e();
                }
                i20Var.q2.remove(y57Var);
                i20Var.t1.f();
                gv5Var.v();
                i20Var.P0(false);
                ks2.v(null, 2131753896, new e31((FrameLayout) i20Var.b, i20Var.J0), R.raw.ic_delete, 36);
                break;
        }
    }

    public /* synthetic */ d10(i20 i20Var, y57 y57Var, gv5 gv5Var, byte b) {
        this.a = b;
        this.b = i20Var;
        this.c = y57Var;
        this.d = gv5Var;
    }
}
