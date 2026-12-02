// default package

import android.content.Context;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class dc5 extends qc5 {
    public final /* synthetic */ byte h = 0;
    public final /* synthetic */ tb9 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc5(se5 se5Var, Context context) {
        super(context, true);
        this.n = se5Var;
    }

    @Override // qc5, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        byte b = this.h;
        tb9 tb9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                jc5 jc5Var = ((ec5) tb9Var).N;
                if (jc5Var.F1.getVisibility() == 0 && jc5Var.B4) {
                    jc5Var.z0(this, true);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                se5 se5Var = (se5) tb9Var;
                if (se5Var.r && getParticipant() != null) {
                    se5Var.E(this, true);
                    break;
                }
                break;
        }
    }

    @Override // qc5, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        byte b = this.h;
        tb9 tb9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                jc5 jc5Var = ((ec5) tb9Var).N;
                jc5 jc5Var2 = jc5.o5;
                jc5Var.z0(this, false);
                break;
            default:
                super.onDetachedFromWindow();
                ((se5) tb9Var).E(this, false);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc5(ec5 ec5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = ec5Var;
    }
}
