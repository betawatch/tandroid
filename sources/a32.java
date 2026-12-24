// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class a32 extends FragmentContextView {
    public final /* synthetic */ FrameLayout X0;
    public final /* synthetic */ e32 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a32(e32 e32Var, Context context, e eVar, FrameLayout frameLayout, k0c k0cVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, k0cVar);
        this.Y0 = e32Var;
        this.X0 = frameLayout2;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        this.Y0.O.j(this.X0, i == 0, true);
    }
}
