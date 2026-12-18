// default package

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class a65 extends ChatActivityEnterView {
    public final /* synthetic */ e65 r9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a65(e65 e65Var, Activity activity, z55 z55Var) {
        super(activity, z55Var, null, false, null);
        this.r9 = e65Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void G0(Menu menu) {
        zw1.K6(menu, null, false, false, false, false);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void h1(float f) {
        e65 e65Var = this.r9;
        e65Var.o1.setInputBubbleHeight(f);
        e65Var.x0();
    }
}
