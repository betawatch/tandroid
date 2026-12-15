// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ma1 extends FragmentContextView {
    public final /* synthetic */ byte X0 = 1;
    public final /* synthetic */ e Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma1(bac bacVar, Context context, bac bacVar2) {
        super(context, bacVar2, null, false, null);
        this.Y0 = bacVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        e eVar = this.Y0;
        switch (b) {
            case 0:
                wa1 wa1Var = (wa1) eVar;
                wa1Var.I.j(wa1Var.J, i == 0, true);
                break;
            default:
                bac bacVar = (bac) eVar;
                bacVar.V0.j(bacVar.G0, i == 0, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma1(wa1 wa1Var, Context context, wa1 wa1Var2, ka1 ka1Var, ayb aybVar) {
        super(context, wa1Var2, ka1Var, false, aybVar);
        this.Y0 = wa1Var;
    }
}
