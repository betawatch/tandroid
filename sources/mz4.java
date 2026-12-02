// default package

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class mz4 extends ChatActivityEnterView {
    public final /* synthetic */ qz4 Z7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mz4(qz4 qz4Var, Activity activity, lz4 lz4Var) {
        super(activity, lz4Var, null, false, null);
        this.Z7 = qz4Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void F0(Menu menu) {
        bw1.E6(menu, null, false, false, false, false);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void f1(float f) {
        qz4 qz4Var = this.Z7;
        qz4Var.l1.setInputBubbleHeight(f);
        qz4Var.y0();
    }
}
