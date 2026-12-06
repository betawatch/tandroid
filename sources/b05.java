// default package

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class b05 extends ChatActivityEnterView {
    public final /* synthetic */ f05 X7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b05(f05 f05Var, Activity activity, a05 a05Var) {
        super(activity, a05Var, null, false, null);
        this.X7 = f05Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void E0(Menu menu) {
        gw1.E6(menu, null, false, false, false, false);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void e1(float f) {
        f05 f05Var = this.X7;
        f05Var.l1.setInputBubbleHeight(f);
        f05Var.y0();
    }
}
