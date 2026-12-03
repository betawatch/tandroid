// default package

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class nz4 extends ChatActivityEnterView {
    public final /* synthetic */ rz4 Z7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz4(rz4 rz4Var, Activity activity, mz4 mz4Var) {
        super(activity, mz4Var, null, false, null);
        this.Z7 = rz4Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void E0(Menu menu) {
        cw1.E6(menu, null, false, false, false, false);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void e1(float f) {
        rz4 rz4Var = this.Z7;
        rz4Var.l1.setInputBubbleHeight(f);
        rz4Var.y0();
    }
}
