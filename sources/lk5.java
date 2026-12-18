// default package

import android.content.Context;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class lk5 extends yk5 {
    public final /* synthetic */ byte h = 0;
    public final /* synthetic */ an9 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk5(ym5 ym5Var, Context context) {
        super(context, true);
        this.n = ym5Var;
    }

    @Override // yk5, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        byte b = this.h;
        an9 an9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                rk5 rk5Var = ((mk5) an9Var).Q;
                if (rk5Var.I1.getVisibility() == 0 && rk5Var.E4) {
                    rk5Var.y0(this, true);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                ym5 ym5Var = (ym5) an9Var;
                if (ym5Var.r && getParticipant() != null) {
                    ym5Var.E(this, true);
                    break;
                }
                break;
        }
    }

    @Override // yk5, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        byte b = this.h;
        an9 an9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                rk5 rk5Var = ((mk5) an9Var).Q;
                rk5 rk5Var2 = rk5.r5;
                rk5Var.y0(this, false);
                break;
            default:
                super.onDetachedFromWindow();
                ((ym5) an9Var).E(this, false);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk5(mk5 mk5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = mk5Var;
    }
}
