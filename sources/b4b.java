// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class b4b extends zy0 implements jr7 {
    public final long O1;
    public final or0 P1;
    public final FrameLayout Q1;
    public final sl4 R1;
    public Runnable S1;
    public final TLRPC.InputPeer T1;
    public final boolean U1;
    public oec V1;
    public boolean W1;

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0103, code lost:
    
        if ((r8.startsWith("LOC_ERR") ? null : r8) != null) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b4b(Context context, ysb ysbVar, long j, int i, String str, Runnable runnable, long j2) {
        super(context, null, false, false, ysbVar);
        String str2;
        this.q1 = 0.2f;
        this.S1 = runnable;
        TLRPC.InputPeer j1 = j2 == 0 ? null : fg7.s1(this.a).j1(j2);
        this.T1 = j1;
        boolean j3 = (j1 == null || !fg7.s1(i2b.v(this.a, false).a).l4.t0.f) ? true : ni0.h().j();
        this.U1 = j3;
        G();
        tb9 tb9Var = this.j1;
        int i2 = this.s0;
        tb9Var.setPadding(i2, 0, i2, 0);
        this.j1.setOnItemClickListener(new k89(this, (byte) 13));
        this.j1.x1();
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53.h);
        fd3Var.n(350L);
        this.j1.setItemAnimator(fd3Var);
        p0(ctb.i5);
        this.O1 = j;
        or0 or0Var = new or0(this.a, ysbVar, context);
        TextView textView = (TextView) or0Var.e;
        this.P1 = or0Var;
        ((TextView) or0Var.b).setText(ve6.G((int) Math.max(0L, j - i2b.v(this.a, false).m().amount), "StarsNeededTitle", new Object[0]));
        byte b = 17;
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
                        String N0 = ve6.N0(str3);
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
            String a0 = ve6.a0(str2, null, 0, str);
            a0 = a0.startsWith("LOC_ERR") ? null : a0;
            textView.setText(gl.T2(a0 == null ? ve6.N0(str2) : a0));
            textView.setMaxWidth(lj5.a(textView.getText(), textView.getPaint()));
        }
        this.k1.setTitle(E0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q1 = frameLayout;
        t96 t96Var = new t96(context, ysbVar);
        frameLayout.setPadding(0, gl.M(11.0f), 0, gl.M(11.0f));
        t96Var.setTextSize(1, 12.0f);
        aub.X(t96Var, ctb.B6, ysbVar);
        aub.G(t96Var, ctb.Xc, ysbVar);
        if (j3) {
            t96Var.setText(gl.O2(ve6.M0(2131744616, null), -1, 0, new hoa(this, b), null));
        } else {
            t96Var.setText(gl.T2(ve6.M0(2131744698, null)));
        }
        t96Var.setGravity(17);
        t96Var.setMaxWidth(lj5.a(t96Var.getText(), t96Var.getPaint()));
        frameLayout.addView(t96Var, uxe.e(-2, -1, 17));
        aub.h(ctb.h5, ysbVar, frameLayout);
        sl4 sl4Var = new sl4(getContext());
        this.R1 = sl4Var;
        this.b.addView(sl4Var, uxe.c(-1.0f, -1));
        oec oecVar = this.V1;
        if (oecVar != null) {
            oecVar.O(false);
        }
    }

    @Override // zy0
    public final sb9 B0(tb9 tb9Var) {
        oec oecVar = new oec(this.j1, getContext(), this.a, 0, true, new bn8(this, (byte) 27), this.H0);
        this.V1 = oecVar;
        return oecVar;
    }

    @Override // zy0
    public final CharSequence E0() {
        or0 or0Var = this.P1;
        if (or0Var == null) {
            return null;
        }
        return ((TextView) or0Var.b).getText();
    }

    @Override // yx0
    public final void F() {
        super.F();
        nr7.f(this.a).n(this, nr7.w3);
        nr7.f(this.a).n(this, nr7.z3);
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == nr7.w3 || i == nr7.z3) {
            oec oecVar = this.V1;
            if (oecVar != null) {
                oecVar.O(true);
            }
            long j = i2b.v(this.a, false).m().amount;
            TextView textView = (TextView) this.P1.b;
            long j2 = this.O1;
            textView.setText(ve6.H(',', "StarsNeededTitle", (int) (j2 - j)));
            vy0 vy0Var = this.k1;
            if (vy0Var != null) {
                vy0Var.setTitle(E0());
            }
            if (j < j2 || (runnable = this.S1) == null) {
                return;
            }
            runnable.run();
            this.S1 = null;
            dismiss();
        }
    }

    @Override // yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        super.dismiss();
        or0 or0Var = this.P1;
        if (or0Var != null) {
            ((hv4) or0Var.c).setPaused(true);
        }
    }

    @Override // yx0, android.app.Dialog
    public final void show() {
        as1 as1Var;
        if (!this.U1) {
            et2.u(null, 2131747116, new p31(a21.a(getContext()), this.H0), R.raw.stars_topup, 36);
            return;
        }
        if (i2b.v(this.a, false).m().amount >= this.O1) {
            Runnable runnable = this.S1;
            if (runnable != null) {
                runnable.run();
                this.S1 = null;
                return;
            }
            return;
        }
        e Q = LaunchActivity.Q();
        if (Q instanceof ov1) {
            ov1 ov1Var = (ov1) Q;
            if (ov1Var.W7() && (as1Var = ov1Var.a0) != null) {
                as1Var.V();
            }
        }
        super.show();
        nr7.f(this.a).b(this, nr7.w3);
        nr7.f(this.a).b(this, nr7.z3);
    }
}
