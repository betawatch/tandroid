// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class p22 extends FragmentContextView {
    public final /* synthetic */ FrameLayout X0;
    public final /* synthetic */ t22 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p22(t22 t22Var, Context context, e eVar, FrameLayout frameLayout, atb atbVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, atbVar);
        this.Y0 = t22Var;
        this.X0 = frameLayout2;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        this.Y0.O.j(this.X0, i == 0, true);
    }
}
