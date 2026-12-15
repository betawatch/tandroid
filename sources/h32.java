// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class h32 extends FragmentContextView {
    public final /* synthetic */ FrameLayout X0;
    public final /* synthetic */ l32 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h32(l32 l32Var, Context context, e eVar, FrameLayout frameLayout, ayb aybVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, aybVar);
        this.Y0 = l32Var;
        this.X0 = frameLayout2;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        this.Y0.O.j(this.X0, i == 0, true);
    }
}
