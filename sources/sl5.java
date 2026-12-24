// default package

import android.content.Context;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sl5 extends fm5 {
    public final /* synthetic */ byte h = 1;
    public final /* synthetic */ to9 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sl5(fo5 fo5Var, Context context) {
        super(context, true);
        this.n = fo5Var;
    }

    @Override // fm5, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        byte b = this.h;
        to9 to9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                yl5 yl5Var = ((tl5) to9Var).Q;
                if (yl5Var.I1.getVisibility() == 0 && yl5Var.E4) {
                    yl5Var.A0(this, true);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                fo5 fo5Var = (fo5) to9Var;
                if (fo5Var.r && getParticipant() != null) {
                    fo5Var.E(this, true);
                    break;
                }
                break;
        }
    }

    @Override // fm5, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        byte b = this.h;
        to9 to9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                yl5 yl5Var = ((tl5) to9Var).Q;
                yl5 yl5Var2 = yl5.r5;
                yl5Var.A0(this, false);
                break;
            default:
                super.onDetachedFromWindow();
                ((fo5) to9Var).E(this, false);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sl5(tl5 tl5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = tl5Var;
    }
}
