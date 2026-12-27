// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ol1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ im1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ol1(im1 im1Var, int i, byte b) {
        this.a = b;
        this.b = im1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long f;
        byte b = this.a;
        int i = this.c;
        im1 im1Var = this.b;
        switch (b) {
            case 0:
                f31.u(im1Var.getContext(), oo6.M0(i, null));
                break;
            case 1:
                ol1 ol1Var = im1Var.i1;
                ad adVar = im1Var.R0;
                p51.e();
                if (im1Var.G0.amount < wp7.w1(i).r4.G2.f()) {
                    im1Var.P0 = true;
                    f = im1Var.G0.amount;
                    im1Var.Q0 = f;
                } else {
                    im1Var.P0 = false;
                    f = wp7.w1(i).r4.G2.f();
                    im1Var.Q0 = f;
                }
                im1Var.O0 = true;
                adVar.setText(Long.toString(f));
                adVar.setSelection(adVar.getText().length());
                im1Var.O0 = false;
                an.r(ol1Var);
                ol1Var.run();
                break;
            default:
                ol1 ol1Var2 = im1Var.i1;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                xl1 xl1Var = im1Var.J0;
                xl1Var.setEnabled(im1Var.Q0 > 0 || im1Var.E0 > currentTime);
                if (currentTime >= im1Var.E0) {
                    xl1Var.g(null, true);
                    xl1Var.i(xhb.h1(false, im1Var.P0 ? oo6.M0(2131748002, null) : oo6.H(' ', "MonetizationStarsWithdraw", (int) im1Var.Q0), im1Var.K0), true, true);
                    break;
                } else {
                    xl1Var.i(oo6.M0(2131748001, null), true, true);
                    if (im1Var.h1 == null) {
                        im1Var.h1 = new SpannableStringBuilder("l");
                        gr2 gr2Var = new gr2(R.drawable.mini_switch_lock, 0);
                        gr2Var.n = 1;
                        im1Var.h1.setSpan(gr2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) im1Var.h1).append((CharSequence) rv0.F0(im1Var.E0 - currentTime));
                    xl1Var.g(spannableStringBuilder, true);
                    p51 p51Var = im1Var.S0;
                    if (p51Var != null) {
                        t41 t41Var = p51Var.e;
                        if ((t41Var instanceof w41) && t41Var.isAttachedToWindow()) {
                            dd9.q(null, null, 2131752895, new Object[]{rv0.F0(im1Var.E0 - currentTime)}, ((w41) im1Var.S0.e).b);
                        }
                    }
                    an.r(ol1Var2);
                    an.i3(ol1Var2, 1000L);
                    break;
                }
                break;
        }
    }
}
