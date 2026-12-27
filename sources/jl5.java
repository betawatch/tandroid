// default package

import android.content.Context;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jl5 extends wl5 {
    public final /* synthetic */ byte h = 0;
    public final /* synthetic */ no9 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jl5(wn5 wn5Var, Context context) {
        super(context, true);
        this.n = wn5Var;
    }

    @Override // wl5, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        byte b = this.h;
        no9 no9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                pl5 pl5Var = ((kl5) no9Var).Q;
                if (pl5Var.I1.getVisibility() == 0 && pl5Var.E4) {
                    pl5Var.A0(this, true);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                wn5 wn5Var = (wn5) no9Var;
                if (wn5Var.r && getParticipant() != null) {
                    wn5Var.E(this, true);
                    break;
                }
                break;
        }
    }

    @Override // wl5, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        byte b = this.h;
        no9 no9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                pl5 pl5Var = ((kl5) no9Var).Q;
                pl5 pl5Var2 = pl5.r5;
                pl5Var.A0(this, false);
                break;
            default:
                super.onDetachedFromWindow();
                ((wn5) no9Var).E(this, false);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jl5(kl5 kl5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = kl5Var;
    }
}
