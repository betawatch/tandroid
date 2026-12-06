// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ea1 extends FragmentContextView {
    public final /* synthetic */ byte X0 = 1;
    public final /* synthetic */ e Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea1(l7c l7cVar, Context context, l7c l7cVar2) {
        super(context, l7cVar2, null, false, null);
        this.Y0 = l7cVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        e eVar = this.Y0;
        switch (b) {
            case 0:
                oa1 oa1Var = (oa1) eVar;
                oa1Var.I.j(oa1Var.J, i == 0, true);
                break;
            default:
                l7c l7cVar = (l7c) eVar;
                l7cVar.V0.j(l7cVar.G0, i == 0, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea1(oa1 oa1Var, Context context, oa1 oa1Var2, ca1 ca1Var, nvb nvbVar) {
        super(context, oa1Var2, ca1Var, false, nvbVar);
        this.Y0 = oa1Var;
    }
}
