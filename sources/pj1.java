// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jk1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ pj1(jk1 jk1Var, int i, byte b) {
        this.a = b;
        this.b = jk1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long f;
        byte b = this.a;
        int i = this.c;
        jk1 jk1Var = this.b;
        switch (b) {
            case 0:
                k11.u(jk1Var.getContext(), pf6.M0(i, null));
                break;
            case 1:
                pj1 pj1Var = jk1Var.f1;
                vt0 vt0Var = jk1Var.O0;
                t31.e();
                if (jk1Var.D0.amount < zg7.s1(i).l4.z2.f()) {
                    jk1Var.M0 = true;
                    f = jk1Var.D0.amount;
                    jk1Var.N0 = f;
                } else {
                    jk1Var.M0 = false;
                    f = zg7.s1(i).l4.z2.f();
                    jk1Var.N0 = f;
                }
                jk1Var.L0 = true;
                vt0Var.setText(Long.toString(f));
                vt0Var.setSelection(vt0Var.getText().length());
                jk1Var.L0 = false;
                ol.r(pj1Var);
                pj1Var.run();
                break;
            default:
                pj1 pj1Var2 = jk1Var.f1;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                yj1 yj1Var = jk1Var.G0;
                yj1Var.setEnabled(jk1Var.N0 > 0 || jk1Var.B0 > currentTime);
                if (currentTime >= jk1Var.B0) {
                    yj1Var.g(null, true);
                    yj1Var.i(f5b.Z0(false, jk1Var.M0 ? pf6.M0(2131748111, null) : pf6.H(' ', "MonetizationStarsWithdraw", (int) jk1Var.N0), jk1Var.H0), true, true);
                    break;
                } else {
                    yj1Var.i(pf6.M0(2131748110, null), true, true);
                    if (jk1Var.e1 == null) {
                        jk1Var.e1 = new SpannableStringBuilder("l");
                        mo2 mo2Var = new mo2(R.drawable.mini_switch_lock, 0);
                        mo2Var.n = 1;
                        jk1Var.e1.setSpan(mo2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) jk1Var.e1).append((CharSequence) yt0.x0(jk1Var.B0 - currentTime));
                    yj1Var.g(spannableStringBuilder, true);
                    t31 t31Var = jk1Var.P0;
                    if (t31Var != null) {
                        x21 x21Var = t31Var.e;
                        if ((x21Var instanceof a31) && x21Var.isAttachedToWindow()) {
                            dn9.r(null, null, 2131752925, new Object[]{yt0.x0(jk1Var.B0 - currentTime)}, ((a31) jk1Var.P0.e).b);
                        }
                    }
                    ol.r(pj1Var2);
                    ol.e3(pj1Var2, 1000L);
                    break;
                }
                break;
        }
    }
}
