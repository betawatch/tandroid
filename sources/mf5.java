// default package

import android.content.Context;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class mf5 extends zf5 {
    public final /* synthetic */ byte h = 1;
    public final /* synthetic */ zf9 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mf5(ai5 ai5Var, Context context) {
        super(context, true);
        this.n = ai5Var;
    }

    @Override // zf5, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        byte b = this.h;
        zf9 zf9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                sf5 sf5Var = ((nf5) zf9Var).N;
                if (sf5Var.F1.getVisibility() == 0 && sf5Var.B4) {
                    sf5Var.z0(this, true);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                ai5 ai5Var = (ai5) zf9Var;
                if (ai5Var.r && getParticipant() != null) {
                    ai5Var.E(this, true);
                    break;
                }
                break;
        }
    }

    @Override // zf5, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        byte b = this.h;
        zf9 zf9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                sf5 sf5Var = ((nf5) zf9Var).N;
                sf5 sf5Var2 = sf5.o5;
                sf5Var.z0(this, false);
                break;
            default:
                super.onDetachedFromWindow();
                ((ai5) zf9Var).E(this, false);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mf5(nf5 nf5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = nf5Var;
    }
}
