// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qs1 extends FragmentContextView {
    public final /* synthetic */ byte X0;
    public final /* synthetic */ hw1 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qs1(hw1 hw1Var, Context context, hw1 hw1Var2, ewb ewbVar, byte b) {
        super(context, hw1Var2, null, true, ewbVar);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = hw1Var;
                super(context, hw1Var2, null, false, ewbVar);
                break;
            default:
                this.Y0 = hw1Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        hw1 hw1Var = this.Y0;
        switch (b) {
            case 0:
                hw1Var.b1.j(hw1Var.p2, i == 0, true);
                break;
            default:
                hw1Var.b1.j(hw1Var.n2, i == 0, true);
                break;
        }
    }
}
