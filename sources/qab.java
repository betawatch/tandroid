// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class qab extends sz0 implements tw7 {
    public final cj2 O1;
    public final FrameLayout P1;
    public final TLRPC.User Q1;
    public final Runnable R1;
    public jmc S1;
    public boolean T1;

    public qab(Context context, k0c k0cVar, TLRPC.User user, Runnable runnable) {
        super(context, (e) null, false, false, k0cVar);
        this.Q1 = user;
        this.R1 = runnable;
        this.q1 = 0.2f;
        xw7.f(this.a).b(this, xw7.C3);
        xw7.f(this.a).b(this, xw7.E3);
        F();
        bi9 bi9Var = this.j1;
        int i = this.s0;
        final byte b = 0;
        bi9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new fe9(this, (byte) 13));
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(a73.h);
        qe3Var.n(350L);
        this.j1.setItemAnimator(qe3Var);
        q0(p0c.c5);
        cj2 cj2Var = new cj2(context, k0cVar, (byte) 6);
        this.O1 = cj2Var;
        ((TextView) cj2Var.c).setText(wi6.M0(2131749308, null));
        ud6 ud6Var = (ud6) cj2Var.d;
        final byte b2 = 1;
        ud6Var.setText(TextUtils.concat(bm.W2(wi6.a0(null, null, 2131749310, moc.l(user))), " ", bm.H2(bm.T2(wi6.M0(2131749309, null).replace(' ', (char) 160), new Runnable(this) { // from class: pab
            public final /* synthetic */ qab b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                e eVar;
                byte b3 = b;
                qab qabVar = this.b;
                switch (b3) {
                    case 0:
                        k2b k2bVar = new k2b(qabVar.getContext());
                        if (!bm.S1() && !bm.w1(qabVar.f1) && (eVar = qabVar.f1) != null) {
                            k2bVar.U(eVar);
                        }
                        k2bVar.show();
                        break;
                    default:
                        s11.u(qabVar.getContext(), wi6.M0(2131744447, null));
                        break;
                }
            }
        }), true)));
        ud6Var.setMaxWidth(in5.a(ud6Var.getText(), ud6Var.getPaint()) + 1);
        this.k1.setTitle(F0());
        ad0 ad0Var = new ad0((k0c) null);
        ad0Var.q(user);
        ((mf0) cj2Var.b).g(user, ad0Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P1 = frameLayout;
        ud6 ud6Var2 = new ud6(context, k0cVar);
        frameLayout.setPadding(0, bm.M(11.0f), 0, bm.M(11.0f));
        ud6Var2.setTextSize(1, 12.0f);
        r1c.X(ud6Var2, p0c.v6, k0cVar);
        r1c.G(ud6Var2, p0c.Rc, k0cVar);
        ud6Var2.setText(bm.R2(wi6.M0(2131744448, null), -1, 0, new Runnable(this) { // from class: pab
            public final /* synthetic */ qab b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                e eVar;
                byte b3 = b2;
                qab qabVar = this.b;
                switch (b3) {
                    case 0:
                        k2b k2bVar = new k2b(qabVar.getContext());
                        if (!bm.S1() && !bm.w1(qabVar.f1) && (eVar = qabVar.f1) != null) {
                            k2bVar.U(eVar);
                        }
                        k2bVar.show();
                        break;
                    default:
                        s11.u(qabVar.getContext(), wi6.M0(2131744447, null));
                        break;
                }
            }
        }, null));
        ud6Var2.setGravity(17);
        ud6Var2.setMaxWidth(in5.a(ud6Var2.getText(), ud6Var2.getPaint()));
        frameLayout.addView(ud6Var2, o6f.e(-2, -1, 17));
        r1c.h(p0c.b5, k0cVar, frameLayout);
        this.b.addView(new on4(getContext()), o6f.c(-1.0f, -1));
        jmc jmcVar = this.S1;
        if (jmcVar != null) {
            jmcVar.O(false);
        }
    }

    @Override // sz0
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(this.j1, getContext(), this.a, 0, true, new ys8(this, (byte) 27), this.H0);
        this.S1 = jmcVar;
        return jmcVar;
    }

    @Override // ry0
    public final void E() {
        super.E();
        xw7.f(this.a).n(this, xw7.C3);
        xw7.f(this.a).n(this, xw7.E3);
    }

    @Override // sz0
    public final CharSequence F0() {
        cj2 cj2Var = this.O1;
        if (cj2Var == null) {
            return null;
        }
        return ((TextView) cj2Var.c).getText();
    }

    public final void U0(ykc ykcVar, long j, Boolean bool, String str) {
        Runnable runnable;
        if (getContext() != null) {
            if ((bool.booleanValue() || str != null) && (runnable = this.R1) != null) {
                runnable.run();
            }
            super.dismiss();
            e T = LaunchActivity.T();
            d96 d96Var = LaunchActivity.L1.w0;
            if (T != null) {
                if (!bool.booleanValue()) {
                    if (str != null) {
                        j41.b0(T).Q(R.raw.error, 36, wi6.a0(null, null, 2131743355, str)).j();
                    }
                } else {
                    b41 L = j41.b0(T).L(R.raw.stars_send, wi6.M0(2131744581, null), bm.W2(wi6.G((int) ykcVar.C, "StarsGiftSentPopupInfo", moc.l(this.Q1))), wi6.M0(2131743026, null), new d77((byte) 4, j));
                    L.j = 5000;
                    L.k(true);
                    if (d96Var != null) {
                        d96Var.c(true);
                    }
                    a9b.v(this.a, false).Q(true);
                }
            }
        }
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jmc jmcVar;
        if ((i == xw7.C3 || i == xw7.E3) && (jmcVar = this.S1) != null) {
            jmcVar.O(true);
        }
    }

    @Override // ry0, android.app.Dialog
    public final void show() {
        ps1 ps1Var;
        e R = LaunchActivity.R();
        if (R instanceof zv1) {
            zv1 zv1Var = (zv1) R;
            if (zv1Var.V7() && (ps1Var = zv1Var.b0) != null) {
                ps1Var.V();
            }
        }
        super.show();
    }
}
