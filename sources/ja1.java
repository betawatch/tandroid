// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ja1 extends FragmentContextView {
    public final /* synthetic */ byte X0 = 0;
    public final /* synthetic */ e Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja1(z7c z7cVar, Context context, z7c z7cVar2) {
        super(context, z7cVar2, null, false, null);
        this.Y0 = z7cVar;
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
                z7c z7cVar = (z7c) eVar;
                z7cVar.V0.j(z7cVar.G0, i == 0, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja1(ta1 ta1Var, Context context, ta1 ta1Var2, ha1 ha1Var, ewb ewbVar) {
        super(context, ta1Var2, ha1Var, false, ewbVar);
        this.Y0 = ta1Var;
    }
}
