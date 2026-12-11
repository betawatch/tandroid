// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class h32 extends FragmentContextView {
    public final /* synthetic */ FrameLayout X0;
    public final /* synthetic */ l32 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h32(l32 l32Var, Context context, e eVar, FrameLayout frameLayout, ewb ewbVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, ewbVar);
        this.Y0 = l32Var;
        this.X0 = frameLayout2;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        this.Y0.O.j(this.X0, i == 0, true);
    }
}
