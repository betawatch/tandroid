// default package

import android.app.Activity;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class lk2 extends LinearLayout {
    public final /* synthetic */ ok2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk2(ok2 ok2Var, Activity activity) {
        super(activity);
        this.a = ok2Var;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.y0();
    }
}
