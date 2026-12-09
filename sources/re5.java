// default package

import android.content.Context;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class re5 extends ef5 {
    public final /* synthetic */ byte h = 1;
    public final /* synthetic */ gf9 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public re5(fh5 fh5Var, Context context) {
        super(context, true);
        this.n = fh5Var;
    }

    @Override // ef5, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        byte b = this.h;
        gf9 gf9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                xe5 xe5Var = ((se5) gf9Var).N;
                if (xe5Var.F1.getVisibility() == 0 && xe5Var.B4) {
                    xe5Var.z0(this, true);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                fh5 fh5Var = (fh5) gf9Var;
                if (fh5Var.r && getParticipant() != null) {
                    fh5Var.E(this, true);
                    break;
                }
                break;
        }
    }

    @Override // ef5, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        byte b = this.h;
        gf9 gf9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                xe5 xe5Var = ((se5) gf9Var).N;
                xe5 xe5Var2 = xe5.o5;
                xe5Var.z0(this, false);
                break;
            default:
                super.onDetachedFromWindow();
                ((fh5) gf9Var).E(this, false);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public re5(se5 se5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = se5Var;
    }
}
