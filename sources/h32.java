// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class h32 extends FragmentContextView {
    public final /* synthetic */ FrameLayout X0;
    public final /* synthetic */ l32 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h32(l32 l32Var, Context context, e eVar, FrameLayout frameLayout, yxb yxbVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, yxbVar);
        this.Y0 = l32Var;
        this.X0 = frameLayout2;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        this.Y0.O.j(this.X0, i == 0, true);
    }
}
