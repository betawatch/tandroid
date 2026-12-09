// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ja1 extends FragmentContextView {
    public final /* synthetic */ byte X0 = 1;
    public final /* synthetic */ e Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja1(f8c f8cVar, Context context, f8c f8cVar2) {
        super(context, f8cVar2, null, false, null);
        this.Y0 = f8cVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        e eVar = this.Y0;
        switch (b) {
            case 0:
                ta1 ta1Var = (ta1) eVar;
                ta1Var.I.j(ta1Var.J, i == 0, true);
                break;
            default:
                f8c f8cVar = (f8c) eVar;
                f8cVar.V0.j(f8cVar.G0, i == 0, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja1(ta1 ta1Var, Context context, ta1 ta1Var2, ha1 ha1Var, iwb iwbVar) {
        super(context, ta1Var2, ha1Var, false, iwbVar);
        this.Y0 = ta1Var;
    }
}
