// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gk3 extends FragmentContextView {
    public final /* synthetic */ byte X0;
    public final /* synthetic */ am3 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gk3(am3 am3Var, Context context, am3 am3Var2, byte b) {
        super(context, am3Var2, true);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = am3Var;
                super(context, am3Var2, false);
                break;
            default:
                this.Y0 = am3Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        am3 am3Var = this.Y0;
        switch (b) {
            case 0:
                am3Var.L1.j(am3Var.I1, i == 0, true);
                break;
            default:
                am3Var.L1.j(am3Var.K1, i == 0, true);
                break;
        }
    }
}
