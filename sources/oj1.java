// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jk1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ oj1(jk1 jk1Var, int i, byte b) {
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
                m11.u(jk1Var.getContext(), nd6.M0(i, null));
                break;
            case 1:
                oj1 oj1Var = jk1Var.f1;
                wc wcVar = jk1Var.O0;
                v31.e();
                if (jk1Var.D0.amount < ye7.t1(i).m4.y2.f()) {
                    jk1Var.M0 = true;
                    f = jk1Var.D0.amount;
                    jk1Var.N0 = f;
                } else {
                    jk1Var.M0 = false;
                    f = ye7.t1(i).m4.y2.f();
                    jk1Var.N0 = f;
                }
                jk1Var.L0 = true;
                wcVar.setText(Long.toString(f));
                wcVar.setSelection(wcVar.getText().length());
                jk1Var.L0 = false;
                hm.r(oj1Var);
                oj1Var.run();
                break;
            default:
                oj1 oj1Var2 = jk1Var.f1;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                yj1 yj1Var = jk1Var.G0;
                yj1Var.setEnabled(jk1Var.N0 > 0 || jk1Var.B0 > currentTime);
                if (currentTime >= jk1Var.B0) {
                    yj1Var.g(null, true);
                    yj1Var.i(h2b.Z0(false, jk1Var.M0 ? nd6.M0(2131748090, null) : nd6.H(' ', "MonetizationStarsWithdraw", (int) jk1Var.N0), jk1Var.H0), true, true);
                    break;
                } else {
                    yj1Var.i(nd6.M0(2131748089, null), true, true);
                    if (jk1Var.e1 == null) {
                        jk1Var.e1 = new SpannableStringBuilder("l");
                        do2 do2Var = new do2(R.drawable.mini_switch_lock, 0);
                        do2Var.n = 1;
                        jk1Var.e1.setSpan(do2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) jk1Var.e1).append((CharSequence) au0.x0(jk1Var.B0 - currentTime));
                    yj1Var.g(spannableStringBuilder, true);
                    v31 v31Var = jk1Var.P0;
                    if (v31Var != null) {
                        z21 z21Var = v31Var.e;
                        if ((z21Var instanceof c31) && z21Var.isAttachedToWindow()) {
                            mk9.r(null, null, 2131752901, new Object[]{au0.x0(jk1Var.B0 - currentTime)}, ((c31) jk1Var.P0.e).b);
                        }
                    }
                    hm.r(oj1Var2);
                    hm.d3(oj1Var2, 1000L);
                    break;
                }
                break;
        }
    }
}
