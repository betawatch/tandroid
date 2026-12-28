// default package

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class b35 extends ChatActivityEnterView {
    public final /* synthetic */ f35 A9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b35(f35 f35Var, Activity activity, a35 a35Var) {
        super(activity, a35Var, null, false, null);
        this.A9 = f35Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void H0(Menu menu) {
        yv1.M6(menu, null, false, false, false, false);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void l1(float f) {
        f35 f35Var = this.A9;
        f35Var.p1.setInputBubbleHeight(f);
        f35Var.z0();
    }
}
