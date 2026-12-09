// default package

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class f15 extends ChatActivityEnterView {
    public final /* synthetic */ j15 X7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f15(j15 j15Var, Activity activity, e15 e15Var) {
        super(activity, e15Var, null, false, null);
        this.X7 = j15Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void E0(Menu menu) {
        kw1.E6(menu, null, false, false, false, false);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void e1(float f) {
        j15 j15Var = this.X7;
        j15Var.l1.setInputBubbleHeight(f);
        j15Var.y0();
    }
}
