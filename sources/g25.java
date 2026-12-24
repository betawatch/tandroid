// default package

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class g25 extends ChatActivityEnterView {
    public final /* synthetic */ k25 W7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g25(k25 k25Var, Activity activity, f25 f25Var) {
        super(activity, f25Var, null, false, null);
        this.W7 = k25Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void F0(Menu menu) {
        zv1.D6(menu, null, false, false, false, false);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void f1(float f) {
        k25 k25Var = this.W7;
        k25Var.l1.setInputBubbleHeight(f);
        k25Var.z0();
    }
}
