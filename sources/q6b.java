// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class q6b extends rz0 implements ut7 {
    public final long O1;
    public final gs0 P1;
    public final FrameLayout Q1;
    public final xm4 R1;
    public Runnable S1;
    public final TLRPC.InputPeer T1;
    public final boolean U1;
    public hhc V1;
    public boolean W1;

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0103, code lost:
    
        if ((r8.startsWith("LOC_ERR") ? null : r8) != null) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public q6b(Context context, nvb nvbVar, long j, int i, String str, Runnable runnable, long j2) {
        super(context, null, false, false, nvbVar);
        String str2;
        this.q1 = 0.2f;
        this.S1 = runnable;
        TLRPC.InputPeer j1 = j2 == 0 ? null : qh7.s1(this.a).j1(j2);
        this.T1 = j1;
        boolean j3 = (j1 == null || !qh7.s1(x4b.v(this.a, false).a).n4.v0.f) ? true : gj0.h().j();
        this.U1 = j3;
        F();
        ce9 ce9Var = this.j1;
        int i2 = this.s0;
        ce9Var.setPadding(i2, 0, i2, 0);
        this.j1.setOnItemClickListener(new ua9(this, (byte) 13));
        this.j1.y1();
        ee3 ee3Var = new ee3();
        ee3Var.m = false;
        ee3Var.C = false;
        ee3Var.o(n63.h);
        ee3Var.n(350L);
        this.j1.setItemAnimator(ee3Var);
        p0(svb.i5);
        this.O1 = j;
        gs0 gs0Var = new gs0(this.a, nvbVar, context);
        TextView textView = (TextView) gs0Var.e;
        this.P1 = gs0Var;
        ((TextView) gs0Var.b).setText(fg6.G((int) Math.max(0L, j - x4b.v(this.a, false).m().amount), "StarsNeededTitle", new Object[0]));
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
                        String N0 = fg6.N0(str3);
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
            String a0 = fg6.a0(str2, null, 0, str);
            a0 = a0.startsWith("LOC_ERR") ? null : a0;
            textView.setText(ul.U2(a0 == null ? fg6.N0(str2) : a0));
            textView.setMaxWidth(uk5.a(textView.getText(), textView.getPaint()));
        }
        this.k1.setTitle(E0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q1 = frameLayout;
        db6 db6Var = new db6(context, nvbVar);
        frameLayout.setPadding(0, ul.M(11.0f), 0, ul.M(11.0f));
        db6Var.setTextSize(1, 12.0f);
        qwb.X(db6Var, svb.B6, nvbVar);
        qwb.G(db6Var, svb.Xc, nvbVar);
        if (j3) {
            db6Var.setText(ul.P2(fg6.M0(2131744566, null), -1, 0, new kna((Object) this, (byte) 23), null));
        } else {
            db6Var.setText(ul.U2(fg6.M0(2131744648, null)));
        }
        db6Var.setGravity(17);
        db6Var.setMaxWidth(uk5.a(db6Var.getText(), db6Var.getPaint()));
        frameLayout.addView(db6Var, n0f.e(-2, -1, 17));
        qwb.h(svb.h5, nvbVar, frameLayout);
        xm4 xm4Var = new xm4(getContext());
        this.R1 = xm4Var;
        this.b.addView(xm4Var, n0f.c(-1.0f, -1));
        hhc hhcVar = this.V1;
        if (hhcVar != null) {
            hhcVar.O(false);
        }
    }

    @Override // rz0
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(this.j1, getContext(), this.a, 0, true, new hp8(this, (byte) 28), this.H0);
        this.V1 = hhcVar;
        return hhcVar;
    }

    @Override // qy0
    public final void E() {
        super.E();
        yt7.f(this.a).n(this, yt7.y3);
        yt7.f(this.a).n(this, yt7.B3);
    }

    @Override // rz0
    public final CharSequence E0() {
        gs0 gs0Var = this.P1;
        if (gs0Var == null) {
            return null;
        }
        return ((TextView) gs0Var.b).getText();
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == yt7.y3 || i == yt7.B3) {
            hhc hhcVar = this.V1;
            if (hhcVar != null) {
                hhcVar.O(true);
            }
            long j = x4b.v(this.a, false).m().amount;
            TextView textView = (TextView) this.P1.b;
            long j2 = this.O1;
            textView.setText(fg6.H(',', "StarsNeededTitle", (int) (j2 - j)));
            nz0 nz0Var = this.k1;
            if (nz0Var != null) {
                nz0Var.setTitle(E0());
            }
            if (j < j2 || (runnable = this.S1) == null) {
                return;
            }
            runnable.run();
            this.S1 = null;
            dismiss();
        }
    }

    @Override // qy0, android.app.Dialog, android.content.DialogInterface, dh0
    public final void dismiss() {
        super.dismiss();
        gs0 gs0Var = this.P1;
        if (gs0Var != null) {
            ((ow4) gs0Var.c).setPaused(true);
        }
    }

    @Override // qy0, android.app.Dialog
    public final void show() {
        ts1 ts1Var;
        if (!this.U1) {
            gu2.u(null, 2131747072, new h41(s21.a(getContext()), this.H0), R.raw.stars_topup, 36);
            return;
        }
        if (x4b.v(this.a, false).m().amount >= this.O1) {
            Runnable runnable = this.S1;
            if (runnable != null) {
                runnable.run();
                this.S1 = null;
                return;
            }
            return;
        }
        e Q = LaunchActivity.Q();
        if (Q instanceof gw1) {
            gw1 gw1Var = (gw1) Q;
            if (gw1Var.X7() && (ts1Var = gw1Var.a0) != null) {
                ts1Var.V();
            }
        }
        super.show();
        yt7.f(this.a).b(this, yt7.y3);
        yt7.f(this.a).b(this, yt7.B3);
    }
}
