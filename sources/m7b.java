// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class m7b extends wz0 implements zu7 {
    public final long O1;
    public final ls0 P1;
    public final FrameLayout Q1;
    public final bn4 R1;
    public Runnable S1;
    public final TLRPC.InputPeer T1;
    public final boolean U1;
    public bic V1;
    public boolean W1;

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0103, code lost:
    
        if ((r8.startsWith("LOC_ERR") ? null : r8) != null) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m7b(Context context, iwb iwbVar, long j, int i, String str, Runnable runnable, long j2) {
        super(context, null, false, false, iwbVar);
        String str2;
        this.q1 = 0.2f;
        this.S1 = runnable;
        TLRPC.InputPeer j1 = j2 == 0 ? null : xi7.s1(this.a).j1(j2);
        this.T1 = j1;
        boolean j3 = (j1 == null || !xi7.s1(s5b.v(this.a, false).a).n4.v0.f) ? true : lj0.h().j();
        this.U1 = j3;
        G();
        hf9 hf9Var = this.j1;
        int i2 = this.s0;
        hf9Var.setPadding(i2, 0, i2, 0);
        this.j1.setOnItemClickListener(new lb9(this, (byte) 14));
        this.j1.y1();
        je3 je3Var = new je3();
        je3Var.m = false;
        je3Var.C = false;
        je3Var.o(t63.h);
        je3Var.n(350L);
        this.j1.setItemAnimator(je3Var);
        p0(nwb.i5);
        this.O1 = j;
        ls0 ls0Var = new ls0(this.a, iwbVar, context);
        TextView textView = (TextView) ls0Var.e;
        this.P1 = ls0Var;
        ((TextView) ls0Var.b).setText(kh6.G((int) Math.max(0L, j - s5b.v(this.a, false).m().amount), "StarsNeededTitle", new Object[0]));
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
                        String N0 = kh6.N0(str3);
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
            String a0 = kh6.a0(str2, null, 0, str);
            a0 = a0.startsWith("LOC_ERR") ? null : a0;
            textView.setText(bm.V2(a0 == null ? kh6.N0(str2) : a0));
            textView.setMaxWidth(yl5.a(textView.getText(), textView.getPaint()));
        }
        this.k1.setTitle(E0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q1 = frameLayout;
        ic6 ic6Var = new ic6(context, iwbVar);
        frameLayout.setPadding(0, bm.M(11.0f), 0, bm.M(11.0f));
        ic6Var.setTextSize(1, 12.0f);
        lxb.X(ic6Var, nwb.B6, iwbVar);
        lxb.G(ic6Var, nwb.Xc, iwbVar);
        if (j3) {
            ic6Var.setText(bm.Q2(kh6.M0(2131744557, null), -1, 0, new jea(this, (byte) 29), null));
        } else {
            ic6Var.setText(bm.V2(kh6.M0(2131744639, null)));
        }
        ic6Var.setGravity(17);
        ic6Var.setMaxWidth(yl5.a(ic6Var.getText(), ic6Var.getPaint()));
        frameLayout.addView(ic6Var, k1f.e(-2, -1, 17));
        lxb.h(nwb.h5, iwbVar, frameLayout);
        bn4 bn4Var = new bn4(getContext());
        this.R1 = bn4Var;
        this.b.addView(bn4Var, k1f.c(-1.0f, -1));
        bic bicVar = this.V1;
        if (bicVar != null) {
            bicVar.O(false);
        }
    }

    @Override // wz0
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(this.j1, getContext(), this.a, 0, true, new mq8(this, (byte) 28), this.H0);
        this.V1 = bicVar;
        return bicVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        ls0 ls0Var = this.P1;
        if (ls0Var == null) {
            return null;
        }
        return ((TextView) ls0Var.b).getText();
    }

    @Override // vy0
    public final void F() {
        super.F();
        dv7.f(this.a).n(this, dv7.y3);
        dv7.f(this.a).n(this, dv7.B3);
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == dv7.y3 || i == dv7.B3) {
            bic bicVar = this.V1;
            if (bicVar != null) {
                bicVar.O(true);
            }
            long j = s5b.v(this.a, false).m().amount;
            TextView textView = (TextView) this.P1.b;
            long j2 = this.O1;
            textView.setText(kh6.H(',', "StarsNeededTitle", (int) (j2 - j)));
            sz0 sz0Var = this.k1;
            if (sz0Var != null) {
                sz0Var.setTitle(E0());
            }
            if (j < j2 || (runnable = this.S1) == null) {
                return;
            }
            runnable.run();
            this.S1 = null;
            dismiss();
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, ih0
    public final void dismiss() {
        super.dismiss();
        ls0 ls0Var = this.P1;
        if (ls0Var != null) {
            ((tw4) ls0Var.c).setPaused(true);
        }
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        ys1 ys1Var;
        if (!this.U1) {
            lu2.u(null, 2131747063, new m41(x21.a(getContext()), this.H0), R.raw.stars_topup, 36);
            return;
        }
        if (s5b.v(this.a, false).m().amount >= this.O1) {
            Runnable runnable = this.S1;
            if (runnable != null) {
                runnable.run();
                this.S1 = null;
                return;
            }
            return;
        }
        e Q = LaunchActivity.Q();
        if (Q instanceof kw1) {
            kw1 kw1Var = (kw1) Q;
            if (kw1Var.X7() && (ys1Var = kw1Var.a0) != null) {
                ys1Var.V();
            }
        }
        super.show();
        dv7.f(this.a).b(this, dv7.y3);
        dv7.f(this.a).b(this, dv7.B3);
    }
}
