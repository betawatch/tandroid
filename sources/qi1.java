// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qi1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kj1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ qi1(kj1 kj1Var, int i, byte b) {
        this.a = b;
        this.b = kj1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long f;
        byte b = this.a;
        int i = this.c;
        kj1 kj1Var = this.b;
        switch (b) {
            case 0:
                n01.u(kj1Var.getContext(), sc6.M0(i, null));
                break;
            case 1:
                qi1 qi1Var = kj1Var.f1;
                xs0 xs0Var = kj1Var.O0;
                w21.e();
                if (kj1Var.D0.amount < ce7.s1(i).l4.y2.f()) {
                    kj1Var.M0 = true;
                    f = kj1Var.D0.amount;
                    kj1Var.N0 = f;
                } else {
                    kj1Var.M0 = false;
                    f = ce7.s1(i).l4.y2.f();
                    kj1Var.N0 = f;
                }
                kj1Var.L0 = true;
                xs0Var.setText(Long.toString(f));
                xs0Var.setSelection(xs0Var.getText().length());
                kj1Var.L0 = false;
                gl.r(qi1Var);
                qi1Var.run();
                break;
            default:
                qi1 qi1Var2 = kj1Var.f1;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                zi1 zi1Var = kj1Var.G0;
                zi1Var.setEnabled(kj1Var.N0 > 0 || kj1Var.B0 > currentTime);
                if (currentTime >= kj1Var.B0) {
                    zi1Var.g(null, true);
                    zi1Var.i(b2b.Y0(false, kj1Var.M0 ? sc6.M0(2131748114, null) : sc6.H(' ', "MonetizationStarsWithdraw", (int) kj1Var.N0), kj1Var.H0), true, true);
                    break;
                } else {
                    zi1Var.i(sc6.M0(2131748113, null), true, true);
                    if (kj1Var.e1 == null) {
                        kj1Var.e1 = new SpannableStringBuilder("l");
                        fn2 fn2Var = new fn2(R.drawable.mini_switch_lock, 0);
                        fn2Var.n = 1;
                        kj1Var.e1.setSpan(fn2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) kj1Var.e1).append((CharSequence) at0.w0(kj1Var.B0 - currentTime));
                    zi1Var.g(spannableStringBuilder, true);
                    w21 w21Var = kj1Var.P0;
                    if (w21Var != null) {
                        a21 a21Var = w21Var.e;
                        if ((a21Var instanceof d21) && a21Var.isAttachedToWindow()) {
                            ck9.r(null, null, 2131752925, new Object[]{at0.w0(kj1Var.B0 - currentTime)}, ((d21) kj1Var.P0.e).b);
                        }
                    }
                    gl.r(qi1Var2);
                    gl.e3(qi1Var2, 1000L);
                    break;
                }
                break;
        }
    }
}
