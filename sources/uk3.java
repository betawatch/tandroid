// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class uk3 extends FragmentContextView {
    public final /* synthetic */ byte X0;
    public final /* synthetic */ om3 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk3(om3 om3Var, Context context, om3 om3Var2, byte b) {
        super(context, om3Var2, true);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = om3Var;
                super(context, om3Var2, false);
                break;
            default:
                this.Y0 = om3Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        om3 om3Var = this.Y0;
        switch (b) {
            case 0:
                om3Var.L1.j(om3Var.I1, i == 0, true);
                break;
            default:
                om3Var.L1.j(om3Var.K1, i == 0, true);
                break;
        }
    }
}
