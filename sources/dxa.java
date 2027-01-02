// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dxa extends nz0 implements fq7 {
    public final long R1;
    public final ls0 S1;
    public final FrameLayout T1;
    public final gk4 U1;
    public Runnable V1;
    public final r2c W1;
    public final boolean X1;
    public jgf Y1;
    public boolean Z1;

    public dxa(Context context, ave aveVar, long j, int i, String str, Runnable runnable, long j2) {
        super(context, (e) null, false, false, aveVar);
        String str2;
        String str3;
        this.t1 = 0.2f;
        this.V1 = runnable;
        r2c n1 = j2 == 0 ? null : rd7.w1(this.a).n1(j2);
        this.W1 = n1;
        boolean j3 = (n1 == null || !rd7.w1(nva.v(this.a, false).a).r4.B0.f) ? true : vj0.h().j();
        this.X1 = j3;
        D();
        a89 a89Var = this.m1;
        int i2 = this.v0;
        a89Var.setPadding(i2, 0, i2, 0);
        this.m1.setOnItemClickListener(new k09(this, (byte) 15));
        this.m1.z1();
        wb3 wb3Var = new wb3();
        wb3Var.m = false;
        wb3Var.C = false;
        wb3Var.o(q33.h);
        wb3Var.n(350L);
        this.m1.setItemAnimator(wb3Var);
        q0(eve.c5);
        this.R1 = j;
        ls0 ls0Var = new ls0(this.a, aveVar, context);
        TextView textView = (TextView) ls0Var.e;
        this.S1 = ls0Var;
        ((TextView) ls0Var.b).setText(md6.G((int) Math.max(0L, j - nva.v(this.a, false).m().amount), "StarsNeededTitle", new Object[0]));
        byte b = 10;
        if (i == 1) {
            str2 = "StarsNeededTextBuySubscription";
        } else {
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
                        String N0 = md6.N0(str3);
                        if ((N0.startsWith("LOC_ERR") ? null : N0) != null) {
                            str2 = str3;
                        }
                    } else {
                        str2 = i == 5 ? "StarsNeededTextReactions" : i == 6 ? "StarsNeededTextGift" : i == 12 ? "StarsNeededTextGiftChannel" : i == 13 ? "StarsNeededTextPrivateMessage" : i == 10 ? "StarsNeededTextGiftUpgrade" : i == 11 ? "StarsNeededTextGiftTransfer" : i == 9 ? "StarsNeededBizText" : i == 14 ? "StarsNeededTextGiftBuyResale" : i == 15 ? "StarsNeededTextSearch" : i == 16 ? "StarsNeededRemoveGiftDescription" : i == 17 ? "StarsNeededLiveComments" : "StarsNeededText";
                    }
                }
            }
            str2 = "StarsNeededTextKeepSubscription";
        }
        if (TextUtils.isEmpty(str2)) {
            textView.setText("");
        } else {
            String a0 = md6.a0(str2, null, 0, str);
            a0 = a0.startsWith("LOC_ERR") ? null : a0;
            textView.setText(pm.X2(a0 == null ? md6.N0(str2) : a0));
            textView.setMaxWidth(yh5.a(textView.getText(), textView.getPaint()));
        }
        this.n1.setTitle(F0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.T1 = frameLayout;
        x76 x76Var = new x76(context, aveVar);
        frameLayout.setPadding(0, pm.M(11.0f), 0, pm.M(11.0f));
        x76Var.setTextSize(1, 12.0f);
        fwe.X(x76Var, eve.v6, aveVar);
        fwe.G(x76Var, eve.Rc, aveVar);
        if (j3) {
            x76Var.setText(pm.S2(md6.M0(2131744381, null), -1, 0, new kqa(this, b), null));
        } else {
            x76Var.setText(pm.X2(md6.M0(2131744463, null)));
        }
        x76Var.setGravity(17);
        x76Var.setMaxWidth(yh5.a(x76Var.getText(), x76Var.getPaint()));
        frameLayout.addView(x76Var, f2i.e(-2, -1, 17));
        fwe.h(eve.b5, aveVar, frameLayout);
        gk4 gk4Var = new gk4(getContext());
        this.U1 = gk4Var;
        this.b.addView(gk4Var, f2i.c(-1.0f, -1));
        jgf jgfVar = this.Y1;
        if (jgfVar != null) {
            jgfVar.O(false);
        }
    }

    @Override // ny0
    public final void C() {
        super.C();
        jq7.f(this.a).n(this, jq7.B3);
        jq7.f(this.a).n(this, jq7.E3);
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(this.m1, getContext(), this.a, 0, true, new uk8(this, (byte) 28), this.K0);
        this.Y1 = jgfVar;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        ls0 ls0Var = this.S1;
        if (ls0Var == null) {
            return null;
        }
        return ((TextView) ls0Var.b).getText();
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == jq7.B3 || i == jq7.E3) {
            jgf jgfVar = this.Y1;
            if (jgfVar != null) {
                jgfVar.O(true);
            }
            long j = nva.v(this.a, false).m().amount;
            TextView textView = (TextView) this.S1.b;
            long j2 = this.R1;
            textView.setText(md6.H(',', "StarsNeededTitle", (int) (j2 - j)));
            kz0 kz0Var = this.n1;
            if (kz0Var != null) {
                kz0Var.setTitle(F0());
            }
            if (j < j2 || (runnable = this.V1) == null) {
                return;
            }
            runnable.run();
            this.V1 = null;
            dismiss();
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        super.dismiss();
        ls0 ls0Var = this.S1;
        if (ls0Var != null) {
            ((bu4) ls0Var.c).setPaused(true);
        }
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        pr1 pr1Var;
        if (!this.X1) {
            sr2.u(null, 2131746929, new d41(r21.a(getContext()), this.K0), R.raw.stars_topup, 36);
            return;
        }
        if (nva.v(this.a, false).m().amount >= this.R1) {
            Runnable runnable = this.V1;
            if (runnable != null) {
                runnable.run();
                this.V1 = null;
                return;
            }
            return;
        }
        e R = LaunchActivity.R();
        if (R instanceof ku1) {
            ku1 ku1Var = (ku1) R;
            if (ku1Var.g8() && (pr1Var = ku1Var.e0) != null) {
                pr1Var.W();
            }
        }
        super.show();
        jq7.f(this.a).b(this, jq7.B3);
        jq7.f(this.a).b(this, jq7.E3);
    }
}
