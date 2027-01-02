// default package

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ry4 extends ChatActivityEnterView {
    public final /* synthetic */ uy4 A9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ry4(uy4 uy4Var, Activity activity, qy4 qy4Var) {
        super(activity, qy4Var, null, false, null);
        this.A9 = uy4Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void H0(Menu menu) {
        ku1.M6(menu, null, false, false, false, false);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void m1(float f) {
        uy4 uy4Var = this.A9;
        uy4Var.p1.setInputBubbleHeight(f);
        uy4Var.z0();
    }
}
