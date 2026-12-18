// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ugb extends k01 implements r18 {
    public final long R1;
    public final at0 S1;
    public final FrameLayout T1;
    public final jr4 U1;
    public Runnable V1;
    public final TLRPC.InputPeer W1;
    public final boolean X1;
    public ksc Y1;
    public boolean Z1;

    public ugb(Context context, f6c f6cVar, long j, int i, String str, Runnable runnable, long j2) {
        super(context, null, false, false, f6cVar);
        String str2;
        String str3;
        this.t1 = 0.2f;
        this.V1 = runnable;
        TLRPC.InputPeer j1 = j2 == 0 ? null : ep7.s1(this.a).j1(j2);
        this.W1 = j1;
        boolean j3 = (j1 == null || !ep7.s1(afb.v(this.a, false).a).q4.v0.f) ? true : yj0.h().j();
        this.X1 = j3;
        D();
        bn9 bn9Var = this.m1;
        int i2 = this.v0;
        bn9Var.setPadding(i2, 0, i2, 0);
        this.m1.setOnItemClickListener(new fj9(this, (byte) 14));
        this.m1.y1();
        pg3 pg3Var = new pg3();
        pg3Var.m = false;
        pg3Var.C = false;
        pg3Var.o(i83.h);
        pg3Var.n(350L);
        this.m1.setItemAnimator(pg3Var);
        o0(j6c.c5);
        this.R1 = j;
        at0 at0Var = new at0(this.a, f6cVar, context);
        TextView textView = (TextView) at0Var.e;
        this.S1 = at0Var;
        ((TextView) at0Var.b).setText(on6.G((int) Math.max(0L, j - afb.v(this.a, false).m().amount), "StarsNeededTitle", new Object[0]));
        byte b = 6;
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
                        String N0 = on6.N0(str3);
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
            String a0 = on6.a0(str2, null, 0, str);
            a0 = a0.startsWith("LOC_ERR") ? null : a0;
            textView.setText(cm.V2(a0 == null ? on6.N0(str2) : a0));
            textView.setMaxWidth(pr5.a(textView.getText(), textView.getPaint()));
        }
        this.n1.setTitle(E0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.T1 = frameLayout;
        mi6 mi6Var = new mi6(context, f6cVar);
        frameLayout.setPadding(0, cm.M(11.0f), 0, cm.M(11.0f));
        mi6Var.setTextSize(1, 12.0f);
        m7c.X(mi6Var, j6c.v6, f6cVar);
        m7c.G(mi6Var, j6c.Rc, f6cVar);
        if (j3) {
            mi6Var.setText(cm.Q2(on6.M0(2131744491, null), -1, 0, new ibb(this, b), null));
        } else {
            mi6Var.setText(cm.V2(on6.M0(2131744573, null)));
        }
        mi6Var.setGravity(17);
        mi6Var.setMaxWidth(pr5.a(mi6Var.getText(), mi6Var.getPaint()));
        frameLayout.addView(mi6Var, zdf.e(-2, -1, 17));
        m7c.h(j6c.b5, f6cVar, frameLayout);
        jr4 jr4Var = new jr4(getContext());
        this.U1 = jr4Var;
        this.b.addView(jr4Var, zdf.c(-1.0f, -1));
        ksc kscVar = this.Y1;
        if (kscVar != null) {
            kscVar.O(false);
        }
    }

    @Override // k01
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(this.m1, getContext(), this.a, 0, true, new zx8(this, (byte) 28), this.K0);
        this.Y1 = kscVar;
        return kscVar;
    }

    @Override // jz0
    public final void C() {
        super.C();
        v18.f(this.a).n(this, v18.y3);
        v18.f(this.a).n(this, v18.B3);
    }

    @Override // k01
    public final CharSequence E0() {
        at0 at0Var = this.S1;
        if (at0Var == null) {
            return null;
        }
        return ((TextView) at0Var.b).getText();
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == v18.y3 || i == v18.B3) {
            ksc kscVar = this.Y1;
            if (kscVar != null) {
                kscVar.O(true);
            }
            long j = afb.v(this.a, false).m().amount;
            TextView textView = (TextView) this.S1.b;
            long j2 = this.R1;
            textView.setText(on6.H(',', "StarsNeededTitle", (int) (j2 - j)));
            g01 g01Var = this.n1;
            if (g01Var != null) {
                g01Var.setTitle(E0());
            }
            if (j < j2 || (runnable = this.V1) == null) {
                return;
            }
            runnable.run();
            this.V1 = null;
            dismiss();
        }
    }

    @Override // jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        super.dismiss();
        at0 at0Var = this.S1;
        if (at0Var != null) {
            ((m15) at0Var.c).setPaused(true);
        }
    }

    @Override // jz0, android.app.Dialog
    public final void show() {
        ot1 ot1Var;
        if (!this.X1) {
            xv2.v(null, 2131747003, new d51(p31.a(getContext()), this.K0), R.raw.stars_topup, 36);
            return;
        }
        if (afb.v(this.a, false).m().amount >= this.R1) {
            Runnable runnable = this.V1;
            if (runnable != null) {
                runnable.run();
                this.V1 = null;
                return;
            }
            return;
        }
        e Q = LaunchActivity.Q();
        if (Q instanceof zw1) {
            zw1 zw1Var = (zw1) Q;
            if (zw1Var.b8() && (ot1Var = zw1Var.d0) != null) {
                ot1Var.V();
            }
        }
        super.show();
        v18.f(this.a).b(this, v18.y3);
        v18.f(this.a).b(this, v18.B3);
    }
}
