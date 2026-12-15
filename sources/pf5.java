// default package

import android.content.Context;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class pf5 extends cg5 {
    public final /* synthetic */ byte h = 1;
    public final /* synthetic */ dg9 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pf5(di5 di5Var, Context context) {
        super(context, true);
        this.n = di5Var;
    }

    @Override // cg5, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        byte b = this.h;
        dg9 dg9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                vf5 vf5Var = ((qf5) dg9Var).N;
                if (vf5Var.F1.getVisibility() == 0 && vf5Var.B4) {
                    vf5Var.z0(this, true);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                di5 di5Var = (di5) dg9Var;
                if (di5Var.r && getParticipant() != null) {
                    di5Var.E(this, true);
                    break;
                }
                break;
        }
    }

    @Override // cg5, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        byte b = this.h;
        dg9 dg9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                vf5 vf5Var = ((qf5) dg9Var).N;
                vf5 vf5Var2 = vf5.o5;
                vf5Var.z0(this, false);
                break;
            default:
                super.onDetachedFromWindow();
                ((di5) dg9Var).E(this, false);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pf5(qf5 qf5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = qf5Var;
    }
}
