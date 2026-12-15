// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class iqa extends FragmentContextView {
    public final /* synthetic */ rsa X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iqa(rsa rsaVar, Context context, e eVar, rsa rsaVar2, ayb aybVar) {
        super(context, eVar, rsaVar2, false, aybVar);
        this.X0 = rsaVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        rsa rsaVar = this.X0;
        rsaVar.S0.j(rsaVar.T0, i == 0, true);
    }
}
