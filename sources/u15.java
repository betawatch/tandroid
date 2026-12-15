// default package

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class u15 extends ChatActivityEnterView {
    public final /* synthetic */ y15 V7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u15(y15 y15Var, Activity activity, t15 t15Var) {
        super(activity, t15Var, null, false, null);
        this.V7 = y15Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void E0(Menu menu) {
        gw1.D6(menu, null, false, false, false, false);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void e1(float f) {
        y15 y15Var = this.V7;
        y15Var.l1.setInputBubbleHeight(f);
        y15Var.y0();
    }
}
