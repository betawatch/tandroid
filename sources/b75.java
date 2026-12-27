// default package

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class b75 extends ChatActivityEnterView {
    public final /* synthetic */ f75 A9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b75(f75 f75Var, Activity activity, a75 a75Var) {
        super(activity, a75Var, null, false, null);
        this.A9 = f75Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void H0(Menu menu) {
        qx1.M6(menu, null, false, false, false, false);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void l1(float f) {
        f75 f75Var = this.A9;
        f75Var.p1.setInputBubbleHeight(f);
        f75Var.z0();
    }
}
