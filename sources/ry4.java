// default package

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ry4 extends ChatActivityEnterView {
    public final /* synthetic */ vy4 Y7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ry4(vy4 vy4Var, Activity activity, qy4 qy4Var) {
        super(activity, qy4Var, null, false, null);
        this.Y7 = vy4Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void F0(Menu menu) {
        ov1.E6(menu, null, false, false, false, false);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void f1(float f) {
        vy4 vy4Var = this.Y7;
        vy4Var.l1.setInputBubbleHeight(f);
        vy4Var.y0();
    }
}
