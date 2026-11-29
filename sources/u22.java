// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class u22 extends FragmentContextView {
    public final /* synthetic */ FrameLayout X0;
    public final /* synthetic */ y22 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u22(y22 y22Var, Context context, e eVar, FrameLayout frameLayout, wqb wqbVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, wqbVar);
        this.Y0 = y22Var;
        this.X0 = frameLayout2;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        this.Y0.y.j(this.X0, i == 0, true);
    }
}
