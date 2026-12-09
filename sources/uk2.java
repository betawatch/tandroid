// default package

import android.app.Activity;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class uk2 extends LinearLayout {
    public final /* synthetic */ xk2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk2(xk2 xk2Var, Activity activity) {
        super(activity);
        this.a = xk2Var;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.y0();
    }
}
