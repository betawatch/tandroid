// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ma1 extends FragmentContextView {
    public final /* synthetic */ byte X0 = 0;
    public final /* synthetic */ e Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma1(z9c z9cVar, Context context, z9c z9cVar2) {
        super(context, z9cVar2, null, false, null);
        this.Y0 = z9cVar;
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
                z9c z9cVar = (z9c) eVar;
                z9cVar.V0.j(z9cVar.G0, i == 0, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma1(wa1 wa1Var, Context context, wa1 wa1Var2, ka1 ka1Var, yxb yxbVar) {
        super(context, wa1Var2, ka1Var, false, yxbVar);
        this.Y0 = wa1Var;
    }
}
