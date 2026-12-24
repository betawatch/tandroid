// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sib extends k11 implements f38 {
    public final long R1;
    public final au0 S1;
    public final FrameLayout T1;
    public final ps4 U1;
    public Runnable V1;
    public final TLRPC.InputPeer W1;
    public final boolean X1;
    public suc Y1;
    public boolean Z1;

    public sib(Context context, h8c h8cVar, long j, int i, String str, Runnable runnable, long j2) {
        super(context, (e) null, false, false, h8cVar);
        String str2;
        String str3;
        this.t1 = 0.2f;
        this.V1 = runnable;
        TLRPC.InputPeer m1 = j2 == 0 ? null : pq7.v1(this.a).m1(j2);
        this.W1 = m1;
        boolean j3 = (m1 == null || !pq7.v1(ygb.v(this.a, false).a).r4.z0.f) ? true : yk0.h().j();
        this.X1 = j3;
        E();
        uo9 uo9Var = this.m1;
        int i2 = this.v0;
        uo9Var.setPadding(i2, 0, i2, 0);
        this.m1.setOnItemClickListener(new ng9(this, (byte) 15));
        this.m1.z1();
        th3 th3Var = new th3();
        th3Var.m = false;
        th3Var.C = false;
        th3Var.o(m93.h);
        th3Var.n(350L);
        this.m1.setItemAnimator(th3Var);
        p0(l8c.c5);
        this.R1 = j;
        au0 au0Var = new au0(this.a, h8cVar, context);
        TextView textView = (TextView) au0Var.e;
        this.S1 = au0Var;
        ((TextView) au0Var.b).setText(xo6.G((int) Math.max(0L, j - ygb.v(this.a, false).m().amount), "StarsNeededTitle", new Object[0]));
        byte b = 9;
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
                        String N0 = xo6.N0(str3);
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
            String a0 = xo6.a0(str2, null, 0, str);
            a0 = a0.startsWith("LOC_ERR") ? null : a0;
            textView.setText(cn.W2(a0 == null ? xo6.N0(str2) : a0));
            textView.setMaxWidth(ws5.a(textView.getText(), textView.getPaint()));
        }
        this.n1.setTitle(F0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.T1 = frameLayout;
        vj6 vj6Var = new vj6(context, h8cVar);
        frameLayout.setPadding(0, cn.M(11.0f), 0, cn.M(11.0f));
        vj6Var.setTextSize(1, 12.0f);
        n9c.X(vj6Var, l8c.v6, h8cVar);
        n9c.G(vj6Var, l8c.Rc, h8cVar);
        if (j3) {
            vj6Var.setText(cn.R2(xo6.M0(2131744417, null), -1, 0, new adb(this, b), null));
        } else {
            vj6Var.setText(cn.W2(xo6.M0(2131744499, null)));
        }
        vj6Var.setGravity(17);
        vj6Var.setMaxWidth(ws5.a(vj6Var.getText(), vj6Var.getPaint()));
        frameLayout.addView(vj6Var, mgf.e(-2, -1, 17));
        n9c.h(l8c.b5, h8cVar, frameLayout);
        ps4 ps4Var = new ps4(getContext());
        this.U1 = ps4Var;
        this.b.addView(ps4Var, mgf.c(-1.0f, -1));
        suc sucVar = this.Y1;
        if (sucVar != null) {
            sucVar.O(false);
        }
    }

    @Override // k11
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(this.m1, getContext(), this.a, 0, true, new mz8(this, (byte) 28), this.K0);
        this.Y1 = sucVar;
        return sucVar;
    }

    @Override // i01
    public final void D() {
        super.D();
        j38.f(this.a).n(this, j38.B3);
        j38.f(this.a).n(this, j38.E3);
    }

    @Override // k11
    public final CharSequence F0() {
        au0 au0Var = this.S1;
        if (au0Var == null) {
            return null;
        }
        return ((TextView) au0Var.b).getText();
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == j38.B3 || i == j38.E3) {
            suc sucVar = this.Y1;
            if (sucVar != null) {
                sucVar.O(true);
            }
            long j = ygb.v(this.a, false).m().amount;
            TextView textView = (TextView) this.S1.b;
            long j2 = this.R1;
            textView.setText(xo6.H(',', "StarsNeededTitle", (int) (j2 - j)));
            g11 g11Var = this.n1;
            if (g11Var != null) {
                g11Var.setTitle(F0());
            }
            if (j < j2 || (runnable = this.V1) == null) {
                return;
            }
            runnable.run();
            this.V1 = null;
            dismiss();
        }
    }

    @Override // i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        au0 au0Var = this.S1;
        if (au0Var != null) {
            ((q25) au0Var.c).setPaused(true);
        }
    }

    @Override // i01, android.app.Dialog
    public final void show() {
        lu1 lu1Var;
        if (!this.X1) {
            ax2.v(null, 2131746959, new d61(p41.a(getContext()), this.K0), R.raw.stars_topup, 36);
            return;
        }
        if (ygb.v(this.a, false).m().amount >= this.R1) {
            Runnable runnable = this.V1;
            if (runnable != null) {
                runnable.run();
                this.V1 = null;
                return;
            }
            return;
        }
        e R = LaunchActivity.R();
        if (R instanceof yx1) {
            yx1 yx1Var = (yx1) R;
            if (yx1Var.c8() && (lu1Var = yx1Var.e0) != null) {
                lu1Var.W();
            }
        }
        super.show();
        j38.f(this.a).b(this, j38.B3);
        j38.f(this.a).b(this, j38.E3);
    }
}
