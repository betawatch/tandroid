// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class l32 extends FragmentContextView {
    public final /* synthetic */ FrameLayout X0;
    public final /* synthetic */ p32 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l32(p32 p32Var, Context context, e eVar, FrameLayout frameLayout, iwb iwbVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, iwbVar);
        this.Y0 = p32Var;
        this.X0 = frameLayout2;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        this.Y0.O.j(this.X0, i == 0, true);
    }
}
