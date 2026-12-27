// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mhb extends e11 implements m28 {
    public final long R1;
    public final vt0 S1;
    public final FrameLayout T1;
    public final gs4 U1;
    public Runnable V1;
    public final TLRPC.InputPeer W1;
    public final boolean X1;
    public kce Y1;
    public boolean Z1;

    public mhb(Context context, bqd bqdVar, long j, int i, String str, Runnable runnable, long j2) {
        super(context, (e) null, false, false, bqdVar);
        String str2;
        String str3;
        this.t1 = 0.2f;
        this.V1 = runnable;
        TLRPC.InputPeer n1 = j2 == 0 ? null : wp7.w1(this.a).n1(j2);
        this.W1 = n1;
        boolean j3 = (n1 == null || !wp7.w1(tfb.v(this.a, false).a).r4.A0.f) ? true : vk0.h().j();
        this.X1 = j3;
        D();
        pn9 pn9Var = this.m1;
        int i2 = this.v0;
        pn9Var.setPadding(i2, 0, i2, 0);
        this.m1.setOnItemClickListener(new if9(this, (byte) 15));
        this.m1.z1();
        kh3 kh3Var = new kh3();
        kh3Var.m = false;
        kh3Var.C = false;
        kh3Var.o(c93.h);
        kh3Var.n(350L);
        this.m1.setItemAnimator(kh3Var);
        q0(fqd.c5);
        this.R1 = j;
        vt0 vt0Var = new vt0(this.a, bqdVar, context);
        TextView textView = (TextView) vt0Var.e;
        this.S1 = vt0Var;
        ((TextView) vt0Var.b).setText(oo6.G((int) Math.max(0L, j - tfb.v(this.a, false).m().amount), "StarsNeededTitle", new Object[0]));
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
                        String N0 = oo6.N0(str3);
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
            String a0 = oo6.a0(str2, null, 0, str);
            a0 = a0.startsWith("LOC_ERR") ? null : a0;
            textView.setText(an.X2(a0 == null ? oo6.N0(str2) : a0));
            textView.setMaxWidth(ls5.a(textView.getText(), textView.getPaint()));
        }
        this.n1.setTitle(F0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.T1 = frameLayout;
        nj6 nj6Var = new nj6(context, bqdVar);
        frameLayout.setPadding(0, an.M(11.0f), 0, an.M(11.0f));
        nj6Var.setTextSize(1, 12.0f);
        hrd.X(nj6Var, fqd.v6, bqdVar);
        hrd.G(nj6Var, fqd.Rc, bqdVar);
        if (j3) {
            nj6Var.setText(an.S2(oo6.M0(2131744420, null), -1, 0, new ubb(this, b), null));
        } else {
            nj6Var.setText(an.X2(oo6.M0(2131744502, null)));
        }
        nj6Var.setGravity(17);
        nj6Var.setMaxWidth(ls5.a(nj6Var.getText(), nj6Var.getPaint()));
        frameLayout.addView(nj6Var, hyg.e(-2, -1, 17));
        hrd.h(fqd.b5, bqdVar, frameLayout);
        gs4 gs4Var = new gs4(getContext());
        this.U1 = gs4Var;
        this.b.addView(gs4Var, hyg.c(-1.0f, -1));
        kce kceVar = this.Y1;
        if (kceVar != null) {
            kceVar.O(false);
        }
    }

    @Override // d01
    public final void C() {
        super.C();
        q28.f(this.a).n(this, q28.B3);
        q28.f(this.a).n(this, q28.E3);
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        kce kceVar = new kce(this.m1, getContext(), this.a, 0, true, new hy8(this, (byte) 28), this.K0);
        this.Y1 = kceVar;
        return kceVar;
    }

    @Override // e11
    public final CharSequence F0() {
        vt0 vt0Var = this.S1;
        if (vt0Var == null) {
            return null;
        }
        return ((TextView) vt0Var.b).getText();
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == q28.B3 || i == q28.E3) {
            kce kceVar = this.Y1;
            if (kceVar != null) {
                kceVar.O(true);
            }
            long j = tfb.v(this.a, false).m().amount;
            TextView textView = (TextView) this.S1.b;
            long j2 = this.R1;
            textView.setText(oo6.H(',', "StarsNeededTitle", (int) (j2 - j)));
            a11 a11Var = this.n1;
            if (a11Var != null) {
                a11Var.setTitle(F0());
            }
            if (j < j2 || (runnable = this.V1) == null) {
                return;
            }
            runnable.run();
            this.V1 = null;
            dismiss();
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        vt0 vt0Var = this.S1;
        if (vt0Var != null) {
            ((j25) vt0Var.c).setPaused(true);
        }
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        du1 du1Var;
        if (!this.X1) {
            rw2.v(null, 2131746962, new w51(i41.a(getContext()), this.K0), R.raw.stars_topup, 36);
            return;
        }
        if (tfb.v(this.a, false).m().amount >= this.R1) {
            Runnable runnable = this.V1;
            if (runnable != null) {
                runnable.run();
                this.V1 = null;
                return;
            }
            return;
        }
        e R = LaunchActivity.R();
        if (R instanceof qx1) {
            qx1 qx1Var = (qx1) R;
            if (qx1Var.g8() && (du1Var = qx1Var.e0) != null) {
                du1Var.W();
            }
        }
        super.show();
        q28.f(this.a).b(this, q28.B3);
        q28.f(this.a).b(this, q28.E3);
    }
}
