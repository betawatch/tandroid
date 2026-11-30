// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class a91 extends FragmentContextView {
    public final /* synthetic */ byte X0 = 0;
    public final /* synthetic */ e Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a91(r3c r3cVar, Context context, r3c r3cVar2) {
        super(context, r3cVar2, null, false, null);
        this.Y0 = r3cVar;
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
                r3c r3cVar = (r3c) eVar;
                r3cVar.V0.j(r3cVar.G0, i == 0, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a91(k91 k91Var, Context context, k91 k91Var2, y81 y81Var, trb trbVar) {
        super(context, k91Var2, y81Var, false, trbVar);
        this.Y0 = k91Var;
    }
}
