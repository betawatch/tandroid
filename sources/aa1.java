// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class aa1 extends FragmentContextView {
    public final /* synthetic */ byte X0 = 0;
    public final /* synthetic */ e Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa1(u2c u2cVar, Context context, u2c u2cVar2) {
        super(context, u2cVar2, null, false, null);
        this.Y0 = u2cVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        e eVar = this.Y0;
        switch (b) {
            case 0:
                ka1 ka1Var = (ka1) eVar;
                ka1Var.I.j(ka1Var.J, i == 0, true);
                break;
            default:
                u2c u2cVar = (u2c) eVar;
                u2cVar.V0.j(u2cVar.G0, i == 0, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa1(ka1 ka1Var, Context context, ka1 ka1Var2, y91 y91Var, wqb wqbVar) {
        super(context, ka1Var2, y91Var, false, wqbVar);
        this.Y0 = ka1Var;
    }
}
