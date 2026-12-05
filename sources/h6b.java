// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class h6b extends mz0 implements nt7 {
    public final long O1;
    public final bs0 P1;
    public final FrameLayout Q1;
    public final vm4 R1;
    public Runnable S1;
    public final TLRPC.InputPeer T1;
    public final boolean U1;
    public ahc V1;
    public boolean W1;

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0103, code lost:
    
        if ((r8.startsWith("LOC_ERR") ? null : r8) != null) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h6b(Context context, hvb hvbVar, long j, int i, String str, Runnable runnable, long j2) {
        super(context, null, false, false, hvbVar);
        String str2;
        this.q1 = 0.2f;
        this.S1 = runnable;
        TLRPC.InputPeer j1 = j2 == 0 ? null : kh7.s1(this.a).j1(j2);
        this.T1 = j1;
        boolean j3 = (j1 == null || !kh7.s1(o4b.v(this.a, false).a).n4.v0.f) ? true : bj0.h().j();
        this.U1 = j3;
        F();
        td9 td9Var = this.j1;
        int i2 = this.s0;
        td9Var.setPadding(i2, 0, i2, 0);
        this.j1.setOnItemClickListener(new la9(this, (byte) 13));
        this.j1.x1();
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        this.j1.setItemAnimator(yd3Var);
        p0(lvb.i5);
        this.O1 = j;
        bs0 bs0Var = new bs0(this.a, hvbVar, context);
        TextView textView = (TextView) bs0Var.e;
        this.P1 = bs0Var;
        ((TextView) bs0Var.b).setText(ag6.G((int) Math.max(0L, j - o4b.v(this.a, false).m().amount), "StarsNeededTitle", new Object[0]));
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
                        String N0 = ag6.N0(str3);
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
            String a0 = ag6.a0(str2, null, 0, str);
            a0 = a0.startsWith("LOC_ERR") ? null : a0;
            textView.setText(pl.U2(a0 == null ? ag6.N0(str2) : a0));
            textView.setMaxWidth(ok5.a(textView.getText(), textView.getPaint()));
        }
        this.k1.setTitle(E0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q1 = frameLayout;
        ya6 ya6Var = new ya6(context, hvbVar);
        frameLayout.setPadding(0, pl.M(11.0f), 0, pl.M(11.0f));
        ya6Var.setTextSize(1, 12.0f);
        jwb.X(ya6Var, lvb.B6, hvbVar);
        jwb.G(ya6Var, lvb.Xc, hvbVar);
        if (j3) {
            ya6Var.setText(pl.P2(ag6.M0(2131744565, null), -1, 0, new yma((Object) this, (byte) 23), null));
        } else {
            ya6Var.setText(pl.U2(ag6.M0(2131744647, null)));
        }
        ya6Var.setGravity(17);
        ya6Var.setMaxWidth(ok5.a(ya6Var.getText(), ya6Var.getPaint()));
        frameLayout.addView(ya6Var, j0f.e(-2, -1, 17));
        jwb.h(lvb.h5, hvbVar, frameLayout);
        vm4 vm4Var = new vm4(getContext());
        this.R1 = vm4Var;
        this.b.addView(vm4Var, j0f.c(-1.0f, -1));
        ahc ahcVar = this.V1;
        if (ahcVar != null) {
            ahcVar.O(false);
        }
    }

    @Override // mz0
    public final sd9 B0(td9 td9Var) {
        ahc ahcVar = new ahc(this.j1, getContext(), this.a, 0, true, new zo8(this, (byte) 28), this.H0);
        this.V1 = ahcVar;
        return ahcVar;
    }

    @Override // ly0
    public final void E() {
        super.E();
        rt7.f(this.a).n(this, rt7.y3);
        rt7.f(this.a).n(this, rt7.B3);
    }

    @Override // mz0
    public final CharSequence E0() {
        bs0 bs0Var = this.P1;
        if (bs0Var == null) {
            return null;
        }
        return ((TextView) bs0Var.b).getText();
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == rt7.y3 || i == rt7.B3) {
            ahc ahcVar = this.V1;
            if (ahcVar != null) {
                ahcVar.O(true);
            }
            long j = o4b.v(this.a, false).m().amount;
            TextView textView = (TextView) this.P1.b;
            long j2 = this.O1;
            textView.setText(ag6.H(',', "StarsNeededTitle", (int) (j2 - j)));
            iz0 iz0Var = this.k1;
            if (iz0Var != null) {
                iz0Var.setTitle(E0());
            }
            if (j < j2 || (runnable = this.S1) == null) {
                return;
            }
            runnable.run();
            this.S1 = null;
            dismiss();
        }
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        super.dismiss();
        bs0 bs0Var = this.P1;
        if (bs0Var != null) {
            ((jw4) bs0Var.c).setPaused(true);
        }
    }

    @Override // ly0, android.app.Dialog
    public final void show() {
        ns1 ns1Var;
        if (!this.U1) {
            zt2.u(null, 2131747071, new c41(n21.a(getContext()), this.H0), R.raw.stars_topup, 36);
            return;
        }
        if (o4b.v(this.a, false).m().amount >= this.O1) {
            Runnable runnable = this.S1;
            if (runnable != null) {
                runnable.run();
                this.S1 = null;
                return;
            }
            return;
        }
        e Q = LaunchActivity.Q();
        if (Q instanceof bw1) {
            bw1 bw1Var = (bw1) Q;
            if (bw1Var.X7() && (ns1Var = bw1Var.a0) != null) {
                ns1Var.V();
            }
        }
        super.show();
        rt7.f(this.a).b(this, rt7.y3);
        rt7.f(this.a).b(this, rt7.B3);
    }
}
