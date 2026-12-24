// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class esa extends FragmentContextView {
    public final /* synthetic */ kua X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public esa(kua kuaVar, Context context, e eVar, kua kuaVar2, k0c k0cVar) {
        super(context, eVar, kuaVar2, false, k0cVar);
        this.X0 = kuaVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        kua kuaVar = this.X0;
        kuaVar.D0.j(kuaVar.E0, i == 0, true);
    }
}
