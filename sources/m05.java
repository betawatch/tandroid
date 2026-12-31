// default package

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class m05 extends ChatActivityEnterView {
    public final /* synthetic */ q05 A9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m05(q05 q05Var, Activity activity, l05 l05Var) {
        super(activity, l05Var, null, false, null);
        this.A9 = q05Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void H0(Menu menu) {
        wu1.M6(menu, null, false, false, false, false);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void m1(float f) {
        q05 q05Var = this.A9;
        q05Var.p1.setInputBubbleHeight(f);
        q05Var.y0();
    }
}
