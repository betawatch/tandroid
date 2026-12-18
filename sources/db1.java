// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class db1 extends FragmentContextView {
    public final /* synthetic */ byte a1 = 1;
    public final /* synthetic */ e b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db1(lic licVar, Context context, lic licVar2) {
        super(context, licVar2, null, false, null);
        this.b1 = licVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.a1;
        e eVar = this.b1;
        switch (b) {
            case 0:
                nb1 nb1Var = (nb1) eVar;
                nb1Var.L.j(nb1Var.M, i == 0, true);
                break;
            default:
                lic licVar = (lic) eVar;
                licVar.Y0.j(licVar.J0, i == 0, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db1(nb1 nb1Var, Context context, nb1 nb1Var2, bb1 bb1Var, f6c f6cVar) {
        super(context, nb1Var2, bb1Var, false, f6cVar);
        this.b1 = nb1Var;
    }
}
