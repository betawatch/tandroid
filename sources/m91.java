// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class m91 extends FragmentContextView {
    public final /* synthetic */ byte X0 = 0;
    public final /* synthetic */ e Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m91(y4c y4cVar, Context context, y4c y4cVar2) {
        super(context, y4cVar2, null, false, null);
        this.Y0 = y4cVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        e eVar = this.Y0;
        switch (b) {
            case 0:
                w91 w91Var = (w91) eVar;
                w91Var.I.j(w91Var.J, i == 0, true);
                break;
            default:
                y4c y4cVar = (y4c) eVar;
                y4cVar.V0.j(y4cVar.G0, i == 0, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m91(w91 w91Var, Context context, w91 w91Var2, k91 k91Var, atb atbVar) {
        super(context, w91Var2, k91Var, false, atbVar);
        this.Y0 = w91Var;
    }
}
