// default package

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class sy4 extends ChatActivityEnterView {
    public final /* synthetic */ wy4 Y7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sy4(wy4 wy4Var, Activity activity, ry4 ry4Var) {
        super(activity, ry4Var, null, false, null);
        this.Y7 = wy4Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void F0(Menu menu) {
        ov1.D6(menu, null, false, false, false, false);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void f1(float f) {
        wy4 wy4Var = this.Y7;
        wy4Var.l1.setInputBubbleHeight(f);
        wy4Var.y0();
    }
}
