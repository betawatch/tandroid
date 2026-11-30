// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class a91 extends FragmentContextView {
    public final /* synthetic */ byte X0 = 1;
    public final /* synthetic */ e Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a91(k2c k2cVar, Context context, k2c k2cVar2) {
        super(context, k2cVar2, null, false, null);
        this.Y0 = k2cVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        e eVar = this.Y0;
        switch (b) {
            case 0:
                k91 k91Var = (k91) eVar;
                k91Var.I.j(k91Var.J, i == 0, true);
                break;
            default:
                k2c k2cVar = (k2c) eVar;
                k2cVar.V0.j(k2cVar.G0, i == 0, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a91(k91 k91Var, Context context, k91 k91Var2, y81 y81Var, kqb kqbVar) {
        super(context, k91Var2, y81Var, false, kqbVar);
        this.Y0 = k91Var;
    }
}
