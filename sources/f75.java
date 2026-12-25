// default package

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class f75 extends ChatActivityEnterView {
    public final /* synthetic */ j75 A9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f75(j75 j75Var, Activity activity, e75 e75Var) {
        super(activity, e75Var, null, false, null);
        this.A9 = j75Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void H0(Menu menu) {
        wx1.L6(menu, null, false, false, false, false);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void l1(float f) {
        j75 j75Var = this.A9;
        j75Var.p1.setInputBubbleHeight(f);
        j75Var.z0();
    }
}
