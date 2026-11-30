// default package

import android.app.Activity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class at1 extends jh5 {
    public final /* synthetic */ cv1 X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public at1(cv1 cv1Var, Activity activity) {
        super(activity, 3);
        this.X0 = cv1Var;
    }

    @Override // jh5, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - gl.M(120.0f)) + this.X0.R1);
    }
}
