// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ac1 extends FragmentContextView {
    public final /* synthetic */ byte a1 = 1;
    public final /* synthetic */ e b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac1(gjc gjcVar, Context context, gjc gjcVar2) {
        super(context, gjcVar2, null, false, null);
        this.b1 = gjcVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.a1;
        e eVar = this.b1;
        switch (b) {
            case 0:
                kc1 kc1Var = (kc1) eVar;
                kc1Var.L.j(kc1Var.M, i == 0, true);
                break;
            default:
                gjc gjcVar = (gjc) eVar;
                gjcVar.Y0.j(gjcVar.J0, i == 0, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac1(kc1 kc1Var, Context context, kc1 kc1Var2, yb1 yb1Var, z6c z6cVar) {
        super(context, kc1Var2, yb1Var, false, z6cVar);
        this.b1 = kc1Var;
    }
}
