// default package

import android.content.Context;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class hd5 extends ud5 {
    public final /* synthetic */ byte h = 0;
    public final /* synthetic */ sd9 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd5(vf5 vf5Var, Context context) {
        super(context, true);
        this.n = vf5Var;
    }

    @Override // ud5, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        byte b = this.h;
        sd9 sd9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                nd5 nd5Var = ((id5) sd9Var).N;
                if (nd5Var.F1.getVisibility() == 0 && nd5Var.B4) {
                    nd5Var.z0(this, true);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                vf5 vf5Var = (vf5) sd9Var;
                if (vf5Var.r && getParticipant() != null) {
                    vf5Var.E(this, true);
                    break;
                }
                break;
        }
    }

    @Override // ud5, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        byte b = this.h;
        sd9 sd9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                nd5 nd5Var = ((id5) sd9Var).N;
                nd5 nd5Var2 = nd5.o5;
                nd5Var.z0(this, false);
                break;
            default:
                super.onDetachedFromWindow();
                ((vf5) sd9Var).E(this, false);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd5(id5 id5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = id5Var;
    }
}
