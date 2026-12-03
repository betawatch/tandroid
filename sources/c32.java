// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class c32 extends FragmentContextView {
    public final /* synthetic */ FrameLayout X0;
    public final /* synthetic */ g32 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c32(g32 g32Var, Context context, e eVar, FrameLayout frameLayout, rtb rtbVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, rtbVar);
        this.Y0 = g32Var;
        this.X0 = frameLayout2;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        this.Y0.O.j(this.X0, i == 0, true);
    }
}
