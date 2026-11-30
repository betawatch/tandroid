// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class lja extends FragmentContextView {
    public final /* synthetic */ sla X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lja(sla slaVar, Context context, e eVar, sla slaVar2, kqb kqbVar) {
        super(context, eVar, slaVar2, false, kqbVar);
        this.X0 = slaVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        sla slaVar = this.X0;
        slaVar.S0.j(slaVar.T0, i == 0, true);
    }
}
