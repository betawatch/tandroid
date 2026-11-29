// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gj3 extends FragmentContextView {
    public final /* synthetic */ byte X0;
    public final /* synthetic */ bl3 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gj3(bl3 bl3Var, Context context, bl3 bl3Var2, byte b) {
        super(context, bl3Var2, true);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = bl3Var;
                super(context, bl3Var2, false);
                break;
            default:
                this.Y0 = bl3Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        bl3 bl3Var = this.Y0;
        switch (b) {
            case 0:
                bl3Var.L1.j(bl3Var.I1, i == 0, true);
                break;
            default:
                bl3Var.L1.j(bl3Var.K1, i == 0, true);
                break;
        }
    }
}
