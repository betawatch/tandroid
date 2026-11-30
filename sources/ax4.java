// default package

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ax4 extends ChatActivityEnterView {
    public final /* synthetic */ ex4 Y7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ax4(ex4 ex4Var, Activity activity, zw4 zw4Var) {
        super(activity, zw4Var, null, false, null);
        this.Y7 = ex4Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void F0(Menu menu) {
        cv1.D6(menu, null, false, false, false, false);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void f1(float f) {
        ex4 ex4Var = this.Y7;
        ex4Var.p1.setInputBubbleHeight(f);
        ex4Var.E0();
    }
}
