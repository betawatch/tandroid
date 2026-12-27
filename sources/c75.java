// default package

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class c75 extends ChatActivityEnterView {
    public final /* synthetic */ g75 A9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c75(g75 g75Var, Activity activity, b75 b75Var) {
        super(activity, b75Var, null, false, null);
        this.A9 = g75Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void H0(Menu menu) {
        rx1.M6(menu, null, false, false, false, false);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void l1(float f) {
        g75 g75Var = this.A9;
        g75Var.p1.setInputBubbleHeight(f);
        g75Var.z0();
    }
}
