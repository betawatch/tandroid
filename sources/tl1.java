// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class tl1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nm1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ tl1(nm1 nm1Var, int i, byte b) {
        this.a = b;
        this.b = nm1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long f;
        byte b = this.a;
        int i = this.c;
        nm1 nm1Var = this.b;
        switch (b) {
            case 0:
                k31.u(nm1Var.getContext(), uo6.M0(i, null));
                break;
            case 1:
                tl1 tl1Var = nm1Var.i1;
                ad adVar = nm1Var.R0;
                u51.e();
                if (nm1Var.G0.amount < cq7.w1(i).r4.F2.f()) {
                    nm1Var.P0 = true;
                    f = nm1Var.G0.amount;
                    nm1Var.Q0 = f;
                } else {
                    nm1Var.P0 = false;
                    f = cq7.w1(i).r4.F2.f();
                    nm1Var.Q0 = f;
                }
                nm1Var.O0 = true;
                adVar.setText(Long.toString(f));
                adVar.setSelection(adVar.getText().length());
                nm1Var.O0 = false;
                cn.r(tl1Var);
                tl1Var.run();
                break;
            default:
                tl1 tl1Var2 = nm1Var.i1;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                cm1 cm1Var = nm1Var.J0;
                cm1Var.setEnabled(nm1Var.Q0 > 0 || nm1Var.E0 > currentTime);
                if (currentTime >= nm1Var.E0) {
                    cm1Var.g(null, true);
                    cm1Var.i(eib.h1(false, nm1Var.P0 ? uo6.M0(2131748002, null) : uo6.H(' ', "MonetizationStarsWithdraw", (int) nm1Var.Q0), nm1Var.K0), true, true);
                    break;
                } else {
                    cm1Var.i(uo6.M0(2131748001, null), true, true);
                    if (nm1Var.h1 == null) {
                        nm1Var.h1 = new SpannableStringBuilder("l");
                        nr2 nr2Var = new nr2(R.drawable.mini_switch_lock, 0);
                        nr2Var.n = 1;
                        nm1Var.h1.setSpan(nr2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) nm1Var.h1).append((CharSequence) vv0.F0(nm1Var.E0 - currentTime));
                    cm1Var.g(spannableStringBuilder, true);
                    u51 u51Var = nm1Var.S0;
                    if (u51Var != null) {
                        y41 y41Var = u51Var.e;
                        if ((y41Var instanceof b51) && y41Var.isAttachedToWindow()) {
                            hd9.q(null, null, 2131752895, new Object[]{vv0.F0(nm1Var.E0 - currentTime)}, ((b51) nm1Var.S0.e).b);
                        }
                    }
                    cn.r(tl1Var2);
                    cn.h3(tl1Var2, 1000L);
                    break;
                }
                break;
        }
    }
}
