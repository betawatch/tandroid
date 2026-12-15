// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ma1 extends FragmentContextView {
    public final /* synthetic */ byte X0 = 1;
    public final /* synthetic */ e Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma1(s9c s9cVar, Context context, s9c s9cVar2) {
        super(context, s9cVar2, null, false, null);
        this.Y0 = s9cVar;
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
                s9c s9cVar = (s9c) eVar;
                s9cVar.V0.j(s9cVar.G0, i == 0, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma1(wa1 wa1Var, Context context, wa1 wa1Var2, ka1 ka1Var, rxb rxbVar) {
        super(context, wa1Var2, ka1Var, false, rxbVar);
        this.Y0 = wa1Var;
    }
}
