// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class i7b extends wz0 implements nu7 {
    public final long O1;
    public final ms0 P1;
    public final FrameLayout Q1;
    public final an4 R1;
    public Runnable S1;
    public final TLRPC.InputPeer T1;
    public final boolean U1;
    public rhc V1;
    public boolean W1;

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0103, code lost:
    
        if ((r8.startsWith("LOC_ERR") ? null : r8) != null) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public i7b(Context context, ewb ewbVar, long j, int i, String str, Runnable runnable, long j2) {
        super(context, null, false, false, ewbVar);
        String str2;
        this.q1 = 0.2f;
        this.S1 = runnable;
        TLRPC.InputPeer j1 = j2 == 0 ? null : li7.s1(this.a).j1(j2);
        this.T1 = j1;
        boolean j3 = (j1 == null || !li7.s1(o5b.v(this.a, false).a).n4.u0.f) ? true : mj0.h().j();
        this.U1 = j3;
        F();
        ye9 ye9Var = this.j1;
        int i2 = this.s0;
        ye9Var.setPadding(i2, 0, i2, 0);
        this.j1.setOnItemClickListener(new cb9(this, (byte) 14));
        this.j1.y1();
        he3 he3Var = new he3();
        he3Var.m = false;
        he3Var.C = false;
        he3Var.o(r63.h);
        he3Var.n(350L);
        this.j1.setItemAnimator(he3Var);
        p0(jwb.i5);
        this.O1 = j;
        ms0 ms0Var = new ms0(this.a, ewbVar, context);
        TextView textView = (TextView) ms0Var.e;
        this.P1 = ms0Var;
        ((TextView) ms0Var.b).setText(jh6.G((int) Math.max(0L, j - o5b.v(this.a, false).m().amount), "StarsNeededTitle", new Object[0]));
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
                        String N0 = jh6.N0(str3);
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
            String a0 = jh6.a0(str2, null, 0, str);
            a0 = a0.startsWith("LOC_ERR") ? null : a0;
            textView.setText(am.V2(a0 == null ? jh6.N0(str2) : a0));
            textView.setMaxWidth(xl5.a(textView.getText(), textView.getPaint()));
        }
        this.k1.setTitle(E0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q1 = frameLayout;
        hc6 hc6Var = new hc6(context, ewbVar);
        frameLayout.setPadding(0, am.M(11.0f), 0, am.M(11.0f));
        hc6Var.setTextSize(1, 12.0f);
        hxb.X(hc6Var, jwb.B6, ewbVar);
        hxb.G(hc6Var, jwb.Xc, ewbVar);
        if (j3) {
            hc6Var.setText(am.Q2(jh6.M0(2131744543, null), -1, 0, new jia(this, (byte) 27), null));
        } else {
            hc6Var.setText(am.V2(jh6.M0(2131744625, null)));
        }
        hc6Var.setGravity(17);
        hc6Var.setMaxWidth(xl5.a(hc6Var.getText(), hc6Var.getPaint()));
        frameLayout.addView(hc6Var, b1f.e(-2, -1, 17));
        hxb.h(jwb.h5, ewbVar, frameLayout);
        an4 an4Var = new an4(getContext());
        this.R1 = an4Var;
        this.b.addView(an4Var, b1f.c(-1.0f, -1));
        rhc rhcVar = this.V1;
        if (rhcVar != null) {
            rhcVar.O(false);
        }
    }

    @Override // wz0
    public final xe9 B0(ye9 ye9Var) {
        rhc rhcVar = new rhc(this.j1, getContext(), this.a, 0, true, new cq8(this, (byte) 28), this.H0);
        this.V1 = rhcVar;
        return rhcVar;
    }

    @Override // vy0
    public final void E() {
        super.E();
        ru7.f(this.a).n(this, ru7.y3);
        ru7.f(this.a).n(this, ru7.B3);
    }

    @Override // wz0
    public final CharSequence E0() {
        ms0 ms0Var = this.P1;
        if (ms0Var == null) {
            return null;
        }
        return ((TextView) ms0Var.b).getText();
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == ru7.y3 || i == ru7.B3) {
            rhc rhcVar = this.V1;
            if (rhcVar != null) {
                rhcVar.O(true);
            }
            long j = o5b.v(this.a, false).m().amount;
            TextView textView = (TextView) this.P1.b;
            long j2 = this.O1;
            textView.setText(jh6.H(',', "StarsNeededTitle", (int) (j2 - j)));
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

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        ms0 ms0Var = this.P1;
        if (ms0Var != null) {
            ((rw4) ms0Var.c).setPaused(true);
        }
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        ws1 ws1Var;
        if (!this.U1) {
            ku2.u(null, 2131747055, new m41(x21.a(getContext()), this.H0), R.raw.stars_topup, 36);
            return;
        }
        if (o5b.v(this.a, false).m().amount >= this.O1) {
            Runnable runnable = this.S1;
            if (runnable != null) {
                runnable.run();
                this.S1 = null;
                return;
            }
            return;
        }
        e Q = LaunchActivity.Q();
        if (Q instanceof hw1) {
            hw1 hw1Var = (hw1) Q;
            if (hw1Var.Y7() && (ws1Var = hw1Var.a0) != null) {
                ws1Var.V();
            }
        }
        super.show();
        ru7.f(this.a).b(this, ru7.y3);
        ru7.f(this.a).b(this, ru7.B3);
    }
}
