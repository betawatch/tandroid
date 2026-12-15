// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class kqa extends FragmentContextView {
    public final /* synthetic */ tsa X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kqa(tsa tsaVar, Context context, e eVar, tsa tsaVar2, cyb cybVar) {
        super(context, eVar, tsaVar2, false, cybVar);
        this.X0 = tsaVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        tsa tsaVar = this.X0;
        tsaVar.S0.j(tsaVar.T0, i == 0, true);
    }
}
