// default package

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
