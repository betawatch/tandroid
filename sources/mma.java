// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class mma extends FragmentContextView {
    public final /* synthetic */ uoa X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mma(uoa uoaVar, Context context, e eVar, uoa uoaVar2, stb stbVar) {
        super(context, eVar, uoaVar2, false, stbVar);
        this.X0 = uoaVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        uoa uoaVar = this.X0;
        uoaVar.S0.j(uoaVar.T0, i == 0, true);
    }
}
