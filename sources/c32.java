// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class c32 extends FragmentContextView {
    public final /* synthetic */ FrameLayout X0;
    public final /* synthetic */ g32 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c32(g32 g32Var, Context context, e eVar, FrameLayout frameLayout, hvb hvbVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, hvbVar);
        this.Y0 = g32Var;
        this.X0 = frameLayout2;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        this.Y0.O.j(this.X0, i == 0, true);
    }
}
