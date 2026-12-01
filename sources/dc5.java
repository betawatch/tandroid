// default package

import android.content.Context;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class dc5 extends rc5 {
    public final /* synthetic */ byte h = 0;
    public final /* synthetic */ sb9 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc5(te5 te5Var, Context context) {
        super(context, true);
        this.n = te5Var;
    }

    @Override // rc5, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        byte b = this.h;
        sb9 sb9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                jc5 jc5Var = ((ec5) sb9Var).N;
                if (jc5Var.F1.getVisibility() == 0 && jc5Var.B4) {
                    jc5Var.z0(this, true);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                te5 te5Var = (te5) sb9Var;
                if (te5Var.r && getParticipant() != null) {
                    te5Var.E(this, true);
                    break;
                }
                break;
        }
    }

    @Override // rc5, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        byte b = this.h;
        sb9 sb9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                jc5 jc5Var = ((ec5) sb9Var).N;
                jc5 jc5Var2 = jc5.o5;
                jc5Var.z0(this, false);
                break;
            default:
                super.onDetachedFromWindow();
                ((te5) sb9Var).E(this, false);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc5(ec5 ec5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = ec5Var;
    }
}
