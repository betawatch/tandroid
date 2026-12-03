// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class lma extends FragmentContextView {
    public final /* synthetic */ toa X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lma(toa toaVar, Context context, e eVar, toa toaVar2, rtb rtbVar) {
        super(context, eVar, toaVar2, false, rtbVar);
        this.X0 = toaVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        toa toaVar = this.X0;
        toaVar.S0.j(toaVar.T0, i == 0, true);
    }
}
