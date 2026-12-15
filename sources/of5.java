// default package

import android.content.Context;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class of5 extends bg5 {
    public final /* synthetic */ byte h = 1;
    public final /* synthetic */ cg9 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public of5(ci5 ci5Var, Context context) {
        super(context, true);
        this.n = ci5Var;
    }

    @Override // bg5, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        byte b = this.h;
        cg9 cg9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                uf5 uf5Var = ((pf5) cg9Var).N;
                if (uf5Var.F1.getVisibility() == 0 && uf5Var.B4) {
                    uf5Var.z0(this, true);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                ci5 ci5Var = (ci5) cg9Var;
                if (ci5Var.r && getParticipant() != null) {
                    ci5Var.E(this, true);
                    break;
                }
                break;
        }
    }

    @Override // bg5, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        byte b = this.h;
        cg9 cg9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                uf5 uf5Var = ((pf5) cg9Var).N;
                uf5 uf5Var2 = uf5.o5;
                uf5Var.z0(this, false);
                break;
            default:
                super.onDetachedFromWindow();
                ((ci5) cg9Var).E(this, false);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public of5(pf5 pf5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = pf5Var;
    }
}
