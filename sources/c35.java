// default package

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class c35 extends ChatActivityEnterView {
    public final /* synthetic */ g35 A9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c35(g35 g35Var, Activity activity, b35 b35Var) {
        super(activity, b35Var, null, false, null);
        this.A9 = g35Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void H0(Menu menu) {
        yv1.M6(menu, null, false, false, false, false);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void l1(float f) {
        g35 g35Var = this.A9;
        g35Var.p1.setInputBubbleHeight(f);
        g35Var.z0();
    }
}
