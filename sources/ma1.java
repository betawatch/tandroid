// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ma1 extends FragmentContextView {
    public final /* synthetic */ byte X0 = 1;
    public final /* synthetic */ e Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma1(dac dacVar, Context context, dac dacVar2) {
        super(context, dacVar2, null, false, null);
        this.Y0 = dacVar;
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
                dac dacVar = (dac) eVar;
                dacVar.V0.j(dacVar.G0, i == 0, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma1(wa1 wa1Var, Context context, wa1 wa1Var2, ka1 ka1Var, cyb cybVar) {
        super(context, wa1Var2, ka1Var, false, cybVar);
        this.Y0 = wa1Var;
    }
}
