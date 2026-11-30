// default package

import android.content.Context;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ba5 extends oa5 {
    public final /* synthetic */ byte h = 0;
    public final /* synthetic */ k99 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba5(qc5 qc5Var, Context context) {
        super(context, true);
        this.n = qc5Var;
    }

    @Override // oa5, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        byte b = this.h;
        k99 k99Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                ha5 ha5Var = ((ca5) k99Var).N;
                if (ha5Var.J1.getVisibility() == 0 && ha5Var.F4) {
                    ha5Var.F0(this, true);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                qc5 qc5Var = (qc5) k99Var;
                if (qc5Var.r && getParticipant() != null) {
                    qc5Var.E(this, true);
                    break;
                }
                break;
        }
    }

    @Override // oa5, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        byte b = this.h;
        k99 k99Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                ha5 ha5Var = ((ca5) k99Var).N;
                ha5 ha5Var2 = ha5.s5;
                ha5Var.F0(this, false);
                break;
            default:
                super.onDetachedFromWindow();
                ((qc5) k99Var).E(this, false);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba5(ca5 ca5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = ca5Var;
    }
}
