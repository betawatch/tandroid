// default package

import android.app.Activity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class pb0 extends xb0 {
    public final /* synthetic */ ob0 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb0(yb0 yb0Var, Activity activity, ob0 ob0Var) {
        super(yb0Var, activity);
        this.H = ob0Var;
    }

    @Override // xb0, android.view.View
    public final void invalidate() {
        super.invalidate();
        this.H.invalidate();
    }
}
