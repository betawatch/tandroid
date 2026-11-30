// default package

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d10 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i20 b;
    public final /* synthetic */ a77 c;
    public final /* synthetic */ jw5 d;

    public /* synthetic */ d10(i20 i20Var, jw5 jw5Var, a77 a77Var, byte b) {
        this.a = b;
        this.b = i20Var;
        this.d = jw5Var;
        this.c = a77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList u;
        TLRPC.TL_document tL_document;
        byte b = this.a;
        jw5 jw5Var = this.d;
        a77 a77Var = this.c;
        i20 i20Var = this.b;
        switch (b) {
            case 0:
                i20Var.M0(a77Var, true, new c10(i20Var, jw5Var, (byte) 4), false);
                break;
            case 1:
                long e = wec.h(i20Var.a).e();
                int i = wec.t0;
                int i2 = i20Var.a;
                if (i != i2) {
                    i20Var.z2.N0(i2);
                }
                if (a77Var.e1() < 0) {
                    if (a77Var.F0() instanceof TLRPC.TL_document) {
                        tL_document = (TLRPC.TL_document) a77Var.F0();
                        u = null;
                    }
                    jw5Var.v();
                    ls2.u(null, 2131753894, new e31((FrameLayout) i20Var.b, i20Var.J0), R.raw.saved_messages, 36);
                    break;
                } else {
                    u = se4.u(a77Var);
                    tL_document = null;
                }
                int i3 = i20Var.a;
                if (u != null) {
                    kba.B(i3).p0(u, e, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                } else {
                    kba B = kba.B(i3);
                    iba e2 = iba.e(tL_document, null, a77Var.k.attachPath, e, null, null, null, null, null, true, 0, 0, 0, i20Var.p2, false);
                    e = e;
                    B.q0(e2);
                }
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    e31.b0(Q).Q(R.raw.forward, 36, e == wec.h(i20Var.a).e() ? xd6.M0(2131750451, null) : e > 0 ? xd6.a0(null, null, 2131750450, ig3.s(e)) : xd6.a0(null, null, 2131750455, ig3.s(e))).j();
                }
                jw5Var.v();
                ls2.u(null, 2131753894, new e31((FrameLayout) i20Var.b, i20Var.J0), R.raw.saved_messages, 36);
            case 2:
                i20Var.L0(a77Var);
                jw5Var.v();
                break;
            case 3:
                jw5Var.v();
                i20Var.H0(a77Var);
                break;
            case 4:
                jw5Var.v();
                i20Var.Q0(a77Var);
                break;
            case 5:
                i20Var.M0(a77Var, false, new d10(i20Var, a77Var, jw5Var, (byte) 8), false);
                break;
            case 6:
                jw5Var.v();
                i20Var.H0(a77Var);
                break;
            case 7:
                jw5Var.v();
                i20Var.Q0(a77Var);
                break;
            default:
                ze7 ze7Var = i20Var.p2;
                TLRPC.Document a = ze7Var.a();
                ze7Var.c.remove(a77Var);
                if (ze7Var.a() != a) {
                    ze7Var.e();
                }
                i20Var.q2.remove(a77Var);
                i20Var.t1.f();
                jw5Var.v();
                i20Var.P0(false);
                ls2.u(null, 2131753896, new e31((FrameLayout) i20Var.b, i20Var.J0), R.raw.ic_delete, 36);
                break;
        }
    }

    public /* synthetic */ d10(i20 i20Var, a77 a77Var, jw5 jw5Var, byte b) {
        this.a = b;
        this.b = i20Var;
        this.c = a77Var;
        this.d = jw5Var;
    }
}
