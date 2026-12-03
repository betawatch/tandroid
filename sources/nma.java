// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class nma extends FragmentContextView {
    public final /* synthetic */ uoa X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nma(uoa uoaVar, Context context, e eVar, uoa uoaVar2, stb stbVar) {
        super(context, eVar, uoaVar2, false, stbVar);
        this.X0 = uoaVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        uoa uoaVar = this.X0;
        uoaVar.S0.j(uoaVar.T0, i == 0, true);
    }
}
