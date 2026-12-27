// default package

import android.content.Context;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hl5 extends ul5 {
    public final /* synthetic */ byte h = 0;
    public final /* synthetic */ on9 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hl5(un5 un5Var, Context context) {
        super(context, true);
        this.n = un5Var;
    }

    @Override // ul5, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        byte b = this.h;
        on9 on9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                nl5 nl5Var = ((il5) on9Var).Q;
                if (nl5Var.I1.getVisibility() == 0 && nl5Var.E4) {
                    nl5Var.A0(this, true);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                un5 un5Var = (un5) on9Var;
                if (un5Var.r && getParticipant() != null) {
                    un5Var.E(this, true);
                    break;
                }
                break;
        }
    }

    @Override // ul5, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        byte b = this.h;
        on9 on9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                nl5 nl5Var = ((il5) on9Var).Q;
                nl5 nl5Var2 = nl5.r5;
                nl5Var.A0(this, false);
                break;
            default:
                super.onDetachedFromWindow();
                ((un5) on9Var).E(this, false);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hl5(il5 il5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = il5Var;
    }
}
