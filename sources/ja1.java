// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ja1 extends FragmentContextView {
    public final /* synthetic */ byte X0 = 1;
    public final /* synthetic */ e Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja1(scc sccVar, Context context, scc sccVar2) {
        super(context, sccVar2, null, false, null);
        this.Y0 = sccVar;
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
                scc sccVar = (scc) eVar;
                sccVar.V0.j(sccVar.G0, i == 0, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja1(ta1 ta1Var, Context context, ta1 ta1Var2, ha1 ha1Var, k0c k0cVar) {
        super(context, ta1Var2, ha1Var, false, k0cVar);
        this.Y0 = ta1Var;
    }
}
