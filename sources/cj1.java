// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wj1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ cj1(wj1 wj1Var, int i, byte b) {
        this.a = b;
        this.b = wj1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long f;
        byte b = this.a;
        int i = this.c;
        wj1 wj1Var = this.b;
        switch (b) {
            case 0:
                y01.u(wj1Var.getContext(), ue6.M0(i, null));
                break;
            case 1:
                cj1 cj1Var = wj1Var.f1;
                jt0 jt0Var = wj1Var.O0;
                h31.e();
                if (wj1Var.D0.amount < fg7.s1(i).l4.z2.f()) {
                    wj1Var.M0 = true;
                    f = wj1Var.D0.amount;
                    wj1Var.N0 = f;
                } else {
                    wj1Var.M0 = false;
                    f = fg7.s1(i).l4.z2.f();
                    wj1Var.N0 = f;
                }
                wj1Var.L0 = true;
                jt0Var.setText(Long.toString(f));
                jt0Var.setSelection(jt0Var.getText().length());
                wj1Var.L0 = false;
                gl.r(cj1Var);
                cj1Var.run();
                break;
            default:
                cj1 cj1Var2 = wj1Var.f1;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                lj1 lj1Var = wj1Var.G0;
                lj1Var.setEnabled(wj1Var.N0 > 0 || wj1Var.B0 > currentTime);
                if (currentTime >= wj1Var.B0) {
                    lj1Var.g(null, true);
                    lj1Var.i(m4b.Z0(false, wj1Var.M0 ? ue6.M0(2131748111, null) : ue6.H(' ', "MonetizationStarsWithdraw", (int) wj1Var.N0), wj1Var.H0), true, true);
                    break;
                } else {
                    lj1Var.i(ue6.M0(2131748110, null), true, true);
                    if (wj1Var.e1 == null) {
                        wj1Var.e1 = new SpannableStringBuilder("l");
                        zn2 zn2Var = new zn2(R.drawable.mini_switch_lock, 0);
                        zn2Var.n = 1;
                        wj1Var.e1.setSpan(zn2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) wj1Var.e1).append((CharSequence) mt0.x0(wj1Var.B0 - currentTime));
                    lj1Var.g(spannableStringBuilder, true);
                    h31 h31Var = wj1Var.P0;
                    if (h31Var != null) {
                        l21 l21Var = h31Var.e;
                        if ((l21Var instanceof o21) && l21Var.isAttachedToWindow()) {
                            nm9.q(null, null, 2131752925, new Object[]{mt0.x0(wj1Var.B0 - currentTime)}, ((o21) wj1Var.P0.e).b);
                        }
                    }
                    gl.r(cj1Var2);
                    gl.e3(cj1Var2, 1000L);
                    break;
                }
                break;
        }
    }
}
