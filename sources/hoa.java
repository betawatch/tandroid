// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hoa extends FragmentContextView {
    public final /* synthetic */ oqa X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hoa(oqa oqaVar, Context context, e eVar, oqa oqaVar2, nvb nvbVar) {
        super(context, eVar, oqaVar2, false, nvbVar);
        this.X0 = oqaVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        oqa oqaVar = this.X0;
        oqaVar.S0.j(oqaVar.T0, i == 0, true);
    }
}
