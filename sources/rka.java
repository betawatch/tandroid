// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class rka extends FragmentContextView {
    public final /* synthetic */ yma X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rka(yma ymaVar, Context context, e eVar, yma ymaVar2, trb trbVar) {
        super(context, eVar, ymaVar2, false, trbVar);
        this.X0 = ymaVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        yma ymaVar = this.X0;
        ymaVar.S0.j(ymaVar.T0, i == 0, true);
    }
}
