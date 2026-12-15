// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qs1 extends FragmentContextView {
    public final /* synthetic */ byte X0;
    public final /* synthetic */ gw1 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qs1(gw1 gw1Var, Context context, gw1 gw1Var2, yxb yxbVar, byte b) {
        super(context, gw1Var2, null, true, yxbVar);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = gw1Var;
                super(context, gw1Var2, null, false, yxbVar);
                break;
            default:
                this.Y0 = gw1Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        gw1 gw1Var = this.Y0;
        switch (b) {
            case 0:
                gw1Var.b1.j(gw1Var.p2, i == 0, true);
                break;
            default:
                gw1Var.b1.j(gw1Var.n2, i == 0, true);
                break;
        }
    }
}
