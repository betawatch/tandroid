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
public final class uab extends sz0 implements tw7 {
    public final long O1;
    public final is0 P1;
    public final FrameLayout Q1;
    public final on4 R1;
    public Runnable S1;
    public final TLRPC.InputPeer T1;
    public final boolean U1;
    public jmc V1;
    public boolean W1;

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0103, code lost:
    
        if ((r8.startsWith("LOC_ERR") ? null : r8) != null) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public uab(Context context, k0c k0cVar, long j, int i, String str, Runnable runnable, long j2) {
        super(context, (e) null, false, false, k0cVar);
        String str2;
        this.q1 = 0.2f;
        this.S1 = runnable;
        TLRPC.InputPeer l1 = j2 == 0 ? null : pk7.u1(this.a).l1(j2);
        this.T1 = l1;
        boolean j3 = (l1 == null || !pk7.u1(a9b.v(this.a, false).a).n4.z0.f) ? true : mj0.h().j();
        this.U1 = j3;
        F();
        bi9 bi9Var = this.j1;
        int i2 = this.s0;
        bi9Var.setPadding(i2, 0, i2, 0);
        this.j1.setOnItemClickListener(new fe9(this, (byte) 14));
        this.j1.z1();
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(a73.h);
        qe3Var.n(350L);
        this.j1.setItemAnimator(qe3Var);
        q0(p0c.c5);
        this.O1 = j;
        is0 is0Var = new is0(this.a, k0cVar, context);
        TextView textView = (TextView) is0Var.e;
        this.P1 = is0Var;
        ((TextView) is0Var.b).setText(wi6.G((int) Math.max(0L, j - a9b.v(this.a, false).m().amount), "StarsNeededTitle", new Object[0]));
        if (i == 1) {
            str2 = "StarsNeededTextBuySubscription";
        } else {
            String str3 = "StarsNeededTextKeepSubscription";
            if (i != 2) {
                if (i == 7) {
                    str2 = "StarsNeededTextKeepBotSubscription";
                } else if (i == 8) {
                    str2 = "StarsNeededTextKeepBizSubscription";
                } else if (i != 3) {
                    if (i == 4) {
                        str2 = "StarsNeededTextLink";
                        if (str == null) {
                            str3 = "StarsNeededTextLink";
                        } else {
                            str3 = "StarsNeededTextLink_" + str.toLowerCase();
                        }
                        String N0 = wi6.N0(str3);
                    } else {
                        str2 = i == 5 ? "StarsNeededTextReactions" : i == 6 ? "StarsNeededTextGift" : i == 12 ? "StarsNeededTextGiftChannel" : i == 13 ? "StarsNeededTextPrivateMessage" : i == 10 ? "StarsNeededTextGiftUpgrade" : i == 11 ? "StarsNeededTextGiftTransfer" : i == 9 ? "StarsNeededBizText" : i == 14 ? "StarsNeededTextGiftBuyResale" : i == 15 ? "StarsNeededTextSearch" : i == 16 ? "StarsNeededRemoveGiftDescription" : i == 17 ? "StarsNeededLiveComments" : "StarsNeededText";
                    }
                }
            }
            str2 = str3;
        }
        if (TextUtils.isEmpty(str2)) {
            textView.setText("");
        } else {
            String a0 = wi6.a0(str2, null, 0, str);
            a0 = a0.startsWith("LOC_ERR") ? null : a0;
            textView.setText(bm.W2(a0 == null ? wi6.N0(str2) : a0));
            textView.setMaxWidth(in5.a(textView.getText(), textView.getPaint()));
        }
        this.k1.setTitle(F0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q1 = frameLayout;
        ud6 ud6Var = new ud6(context, k0cVar);
        frameLayout.setPadding(0, bm.M(11.0f), 0, bm.M(11.0f));
        ud6Var.setTextSize(1, 12.0f);
        r1c.X(ud6Var, p0c.v6, k0cVar);
        r1c.G(ud6Var, p0c.Rc, k0cVar);
        if (j3) {
            ud6Var.setText(bm.R2(wi6.M0(2131744448, null), -1, 0, new jha(this, (byte) 28), null));
        } else {
            ud6Var.setText(bm.W2(wi6.M0(2131744530, null)));
        }
        ud6Var.setGravity(17);
        ud6Var.setMaxWidth(in5.a(ud6Var.getText(), ud6Var.getPaint()));
        frameLayout.addView(ud6Var, o6f.e(-2, -1, 17));
        r1c.h(p0c.b5, k0cVar, frameLayout);
        on4 on4Var = new on4(getContext());
        this.R1 = on4Var;
        this.b.addView(on4Var, o6f.c(-1.0f, -1));
        jmc jmcVar = this.V1;
        if (jmcVar != null) {
            jmcVar.O(false);
        }
    }

    @Override // sz0
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(this.j1, getContext(), this.a, 0, true, new ys8(this, (byte) 28), this.H0);
        this.V1 = jmcVar;
        return jmcVar;
    }

    @Override // ry0
    public final void E() {
        super.E();
        xw7.f(this.a).n(this, xw7.B3);
        xw7.f(this.a).n(this, xw7.E3);
    }

    @Override // sz0
    public final CharSequence F0() {
        is0 is0Var = this.P1;
        if (is0Var == null) {
            return null;
        }
        return ((TextView) is0Var.b).getText();
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == xw7.B3 || i == xw7.E3) {
            jmc jmcVar = this.V1;
            if (jmcVar != null) {
                jmcVar.O(true);
            }
            long j = a9b.v(this.a, false).m().amount;
            TextView textView = (TextView) this.P1.b;
            long j2 = this.O1;
            textView.setText(wi6.H(',', "StarsNeededTitle", (int) (j2 - j)));
            oz0 oz0Var = this.k1;
            if (oz0Var != null) {
                oz0Var.setTitle(F0());
            }
            if (j < j2 || (runnable = this.S1) == null) {
                return;
            }
            runnable.run();
            this.S1 = null;
            dismiss();
        }
    }

    @Override // ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        is0 is0Var = this.P1;
        if (is0Var != null) {
            ((ox4) is0Var.c).setPaused(true);
        }
    }

    @Override // ry0, android.app.Dialog
    public final void show() {
        ps1 ps1Var;
        if (!this.U1) {
            xu2.u(null, 2131746990, new j41(u21.a(getContext()), this.H0), R.raw.stars_topup, 36);
            return;
        }
        if (a9b.v(this.a, false).m().amount >= this.O1) {
            Runnable runnable = this.S1;
            if (runnable != null) {
                runnable.run();
                this.S1 = null;
                return;
            }
            return;
        }
        e R = LaunchActivity.R();
        if (R instanceof zv1) {
            zv1 zv1Var = (zv1) R;
            if (zv1Var.V7() && (ps1Var = zv1Var.b0) != null) {
                ps1Var.V();
            }
        }
        super.show();
        xw7.f(this.a).b(this, xw7.B3);
        xw7.f(this.a).b(this, xw7.E3);
    }
}
