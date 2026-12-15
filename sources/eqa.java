// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class eqa extends FragmentContextView {
    public final /* synthetic */ nsa X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eqa(nsa nsaVar, Context context, e eVar, nsa nsaVar2, rxb rxbVar) {
        super(context, eVar, nsaVar2, false, rxbVar);
        this.X0 = nsaVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        nsa nsaVar = this.X0;
        nsaVar.S0.j(nsaVar.T0, i == 0, true);
    }
}
