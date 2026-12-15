// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class u8b extends wz0 implements ov7 {
    public final cj2 O1;
    public final FrameLayout P1;
    public final TLRPC.User Q1;
    public final Runnable R1;
    public tjc S1;
    public boolean T1;

    public u8b(Context context, ayb aybVar, TLRPC.User user, Runnable runnable) {
        super(context, null, false, false, aybVar);
        this.Q1 = user;
        this.R1 = runnable;
        this.q1 = 0.2f;
        sv7.f(this.a).b(this, sv7.z3);
        sv7.f(this.a).b(this, sv7.B3);
        G();
        eg9 eg9Var = this.j1;
        int i = this.s0;
        final byte b = 0;
        eg9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new hc9(this, (byte) 13));
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.j1.setItemAnimator(ve3Var);
        p0(eyb.c5);
        cj2 cj2Var = new cj2(context, aybVar, (byte) 6);
        this.O1 = cj2Var;
        ((TextView) cj2Var.c).setText(ii6.M0(2131749345, null));
        gd6 gd6Var = (gd6) cj2Var.d;
        final byte b2 = 1;
        gd6Var.setText(TextUtils.concat(bm.V2(ii6.a0(null, null, 2131749347, tlc.l(user))), " ", bm.G2(bm.S2(ii6.M0(2131749346, null).replace(' ', (char) 160), new Runnable(this) { // from class: t8b
            public final /* synthetic */ u8b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                e eVar;
                byte b3 = b;
                u8b u8bVar = this.b;
                switch (b3) {
                    case 0:
                        o0b o0bVar = new o0b(u8bVar.getContext());
                        if (!bm.R1() && !bm.v1(u8bVar.f1) && (eVar = u8bVar.f1) != null) {
                            o0bVar.U(eVar);
                        }
                        o0bVar.show();
                        break;
                    default:
                        v11.u(u8bVar.getContext(), ii6.M0(2131744526, null));
                        break;
                }
            }
        }), true)));
        gd6Var.setMaxWidth(vm5.a(gd6Var.getText(), gd6Var.getPaint()) + 1);
        this.k1.setTitle(E0());
        ad0 ad0Var = new ad0((ayb) null);
        ad0Var.q(user);
        ((mf0) cj2Var.b).g(user, ad0Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P1 = frameLayout;
        gd6 gd6Var2 = new gd6(context, aybVar);
        frameLayout.setPadding(0, bm.M(11.0f), 0, bm.M(11.0f));
        gd6Var2.setTextSize(1, 12.0f);
        gzb.X(gd6Var2, eyb.v6, aybVar);
        gzb.G(gd6Var2, eyb.Rc, aybVar);
        gd6Var2.setText(bm.Q2(ii6.M0(2131744527, null), -1, 0, new Runnable(this) { // from class: t8b
            public final /* synthetic */ u8b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                e eVar;
                byte b3 = b2;
                u8b u8bVar = this.b;
                switch (b3) {
                    case 0:
                        o0b o0bVar = new o0b(u8bVar.getContext());
                        if (!bm.R1() && !bm.v1(u8bVar.f1) && (eVar = u8bVar.f1) != null) {
                            o0bVar.U(eVar);
                        }
                        o0bVar.show();
                        break;
                    default:
                        v11.u(u8bVar.getContext(), ii6.M0(2131744526, null));
                        break;
                }
            }
        }, null));
        gd6Var2.setGravity(17);
        gd6Var2.setMaxWidth(vm5.a(gd6Var2.getText(), gd6Var2.getPaint()));
        frameLayout.addView(gd6Var2, j3f.e(-2, -1, 17));
        gzb.h(eyb.b5, aybVar, frameLayout);
        this.b.addView(new rn4(getContext()), j3f.c(-1.0f, -1));
        tjc tjcVar = this.S1;
        if (tjcVar != null) {
            tjcVar.O(false);
        }
    }

    @Override // wz0
    public final dg9 B0(eg9 eg9Var) {
        tjc tjcVar = new tjc(this.j1, getContext(), this.a, 0, true, new gr8(this, (byte) 27), this.H0);
        this.S1 = tjcVar;
        return tjcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        cj2 cj2Var = this.O1;
        if (cj2Var == null) {
            return null;
        }
        return ((TextView) cj2Var.c).getText();
    }

    @Override // vy0
    public final void F() {
        super.F();
        sv7.f(this.a).n(this, sv7.z3);
        sv7.f(this.a).n(this, sv7.B3);
    }

    public final void T0(iic iicVar, long j, Boolean bool, String str) {
        Runnable runnable;
        if (getContext() != null) {
            if ((bool.booleanValue() || str != null) && (runnable = this.R1) != null) {
                runnable.run();
            }
            super.dismiss();
            e S = LaunchActivity.S();
            o86 o86Var = LaunchActivity.I1.w0;
            if (S != null) {
                if (!bool.booleanValue()) {
                    if (str != null) {
                        m41.b0(S).Q(R.raw.error, 36, ii6.a0(null, null, 2131743436, str)).j();
                    }
                } else {
                    e41 L = m41.b0(S).L(R.raw.stars_send, ii6.M0(2131744660, null), bm.V2(ii6.G((int) iicVar.C, "StarsGiftSentPopupInfo", tlc.l(this.Q1))), ii6.M0(2131743107, null), new y57((byte) 4, j));
                    L.j = 5000;
                    L.k(true);
                    if (o86Var != null) {
                        o86Var.c(true);
                    }
                    e7b.v(this.a, false).Q(true);
                }
            }
        }
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tjc tjcVar;
        if ((i == sv7.z3 || i == sv7.B3) && (tjcVar = this.S1) != null) {
            tjcVar.O(true);
        }
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        ws1 ws1Var;
        e Q = LaunchActivity.Q();
        if (Q instanceof gw1) {
            gw1 gw1Var = (gw1) Q;
            if (gw1Var.U7() && (ws1Var = gw1Var.a0) != null) {
                ws1Var.V();
            }
        }
        super.show();
    }
}
