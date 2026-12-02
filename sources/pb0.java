// default package

import android.app.Activity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
