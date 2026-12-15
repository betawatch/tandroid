// default package

import android.app.Activity;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class gl2 extends LinearLayout {
    public final /* synthetic */ jl2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gl2(jl2 jl2Var, Activity activity) {
        super(activity);
        this.a = jl2Var;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.y0();
    }
}
