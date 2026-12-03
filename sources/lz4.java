// default package

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class lz4 extends ChatActivityEnterView {
    public final /* synthetic */ pz4 Z7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lz4(pz4 pz4Var, Activity activity, kz4 kz4Var) {
        super(activity, kz4Var, null, false, null);
        this.Z7 = pz4Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void F0(Menu menu) {
        bw1.E6(menu, null, false, false, false, false);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void f1(float f) {
        pz4 pz4Var = this.Z7;
        pz4Var.l1.setInputBubbleHeight(f);
        pz4Var.y0();
    }
}
