// default package

import android.app.Activity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mt1 extends lj5 {
    public final /* synthetic */ ov1 X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mt1(ov1 ov1Var, Activity activity) {
        super(activity, 3);
        this.X0 = ov1Var;
    }

    @Override // lj5, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - gl.M(120.0f)) + this.X0.R1);
    }
}
