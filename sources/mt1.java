// default package

import android.app.Activity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class mt1 extends kj5 {
    public final /* synthetic */ ov1 X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mt1(ov1 ov1Var, Activity activity) {
        super(activity, 3);
        this.X0 = ov1Var;
    }

    @Override // kj5, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - gl.M(120.0f)) + this.X0.R1);
    }
}
