// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class m91 extends FragmentContextView {
    public final /* synthetic */ byte X0 = 1;
    public final /* synthetic */ e Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m91(w4c w4cVar, Context context, w4c w4cVar2) {
        super(context, w4cVar2, null, false, null);
        this.Y0 = w4cVar;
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
                w4c w4cVar = (w4c) eVar;
                w4cVar.V0.j(w4cVar.G0, i == 0, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m91(w91 w91Var, Context context, w91 w91Var2, k91 k91Var, ysb ysbVar) {
        super(context, w91Var2, k91Var, false, ysbVar);
        this.Y0 = w91Var;
    }
}
