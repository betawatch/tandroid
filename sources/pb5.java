// default package

import android.content.Context;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pb5 extends bc5 {
    public final /* synthetic */ byte h = 0;
    public final /* synthetic */ z79 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb5(sd5 sd5Var, Context context) {
        super(context, true);
        this.n = sd5Var;
    }

    @Override // bc5, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        byte b = this.h;
        z79 z79Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                vb5 vb5Var = ((qb5) z79Var).Q;
                if (vb5Var.I1.getVisibility() == 0 && vb5Var.E4) {
                    vb5Var.A0(this, true);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                sd5 sd5Var = (sd5) z79Var;
                if (sd5Var.r && getParticipant() != null) {
                    sd5Var.E(this, true);
                    break;
                }
                break;
        }
    }

    @Override // bc5, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        byte b = this.h;
        z79 z79Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                vb5 vb5Var = ((qb5) z79Var).Q;
                vb5 vb5Var2 = vb5.r5;
                vb5Var.A0(this, false);
                break;
            default:
                super.onDetachedFromWindow();
                ((sd5) z79Var).E(this, false);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb5(qb5 qb5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = qb5Var;
    }
}
