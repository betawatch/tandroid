// default package

import android.content.Context;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ol5 extends bm5 {
    public final /* synthetic */ byte h = 1;
    public final /* synthetic */ tn9 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ol5(bo5 bo5Var, Context context) {
        super(context, true);
        this.n = bo5Var;
    }

    @Override // bm5, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        byte b = this.h;
        tn9 tn9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                ul5 ul5Var = ((pl5) tn9Var).Q;
                if (ul5Var.I1.getVisibility() == 0 && ul5Var.E4) {
                    ul5Var.A0(this, true);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                bo5 bo5Var = (bo5) tn9Var;
                if (bo5Var.r && getParticipant() != null) {
                    bo5Var.E(this, true);
                    break;
                }
                break;
        }
    }

    @Override // bm5, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        byte b = this.h;
        tn9 tn9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                ul5 ul5Var = ((pl5) tn9Var).Q;
                ul5 ul5Var2 = ul5.r5;
                ul5Var.A0(this, false);
                break;
            default:
                super.onDetachedFromWindow();
                ((bo5) tn9Var).E(this, false);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ol5(pl5 pl5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = pl5Var;
    }
}
