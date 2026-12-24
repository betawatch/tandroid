// default package

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class i75 extends ChatActivityEnterView {
    public final /* synthetic */ m75 A9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i75(m75 m75Var, Activity activity, h75 h75Var) {
        super(activity, h75Var, null, false, null);
        this.A9 = m75Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void H0(Menu menu) {
        yx1.L6(menu, null, false, false, false, false);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void l1(float f) {
        m75 m75Var = this.A9;
        m75Var.o1.setInputBubbleHeight(f);
        m75Var.z0();
    }
}
