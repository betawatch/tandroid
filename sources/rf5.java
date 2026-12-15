// default package

import android.content.Context;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class rf5 extends eg5 {
    public final /* synthetic */ byte h = 1;
    public final /* synthetic */ fg9 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rf5(fi5 fi5Var, Context context) {
        super(context, true);
        this.n = fi5Var;
    }

    @Override // eg5, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        byte b = this.h;
        fg9 fg9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                xf5 xf5Var = ((sf5) fg9Var).N;
                if (xf5Var.F1.getVisibility() == 0 && xf5Var.B4) {
                    xf5Var.z0(this, true);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                fi5 fi5Var = (fi5) fg9Var;
                if (fi5Var.r && getParticipant() != null) {
                    fi5Var.E(this, true);
                    break;
                }
                break;
        }
    }

    @Override // eg5, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        byte b = this.h;
        fg9 fg9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                xf5 xf5Var = ((sf5) fg9Var).N;
                xf5 xf5Var2 = xf5.o5;
                xf5Var.z0(this, false);
                break;
            default:
                super.onDetachedFromWindow();
                ((fi5) fg9Var).E(this, false);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rf5(sf5 sf5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = sf5Var;
    }
}
