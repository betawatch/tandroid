// default package

import android.content.Context;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class fb5 extends sb5 {
    public final /* synthetic */ byte h = 0;
    public final /* synthetic */ qa9 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb5(ud5 ud5Var, Context context) {
        super(context, true);
        this.n = ud5Var;
    }

    @Override // sb5, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        byte b = this.h;
        qa9 qa9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                lb5 lb5Var = ((gb5) qa9Var).N;
                if (lb5Var.J1.getVisibility() == 0 && lb5Var.F4) {
                    lb5Var.F0(this, true);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                ud5 ud5Var = (ud5) qa9Var;
                if (ud5Var.r && getParticipant() != null) {
                    ud5Var.E(this, true);
                    break;
                }
                break;
        }
    }

    @Override // sb5, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        byte b = this.h;
        qa9 qa9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                lb5 lb5Var = ((gb5) qa9Var).N;
                lb5 lb5Var2 = lb5.s5;
                lb5Var.F0(this, false);
                break;
            default:
                super.onDetachedFromWindow();
                ((ud5) qa9Var).E(this, false);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb5(gb5 gb5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = gb5Var;
    }
}
