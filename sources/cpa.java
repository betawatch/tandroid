// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class cpa extends FragmentContextView {
    public final /* synthetic */ kra X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cpa(kra kraVar, Context context, e eVar, kra kraVar2, iwb iwbVar) {
        super(context, eVar, kraVar2, false, iwbVar);
        this.X0 = kraVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        kra kraVar = this.X0;
        kraVar.S0.j(kraVar.T0, i == 0, true);
    }
}
