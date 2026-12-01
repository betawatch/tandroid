// default package

import android.app.Activity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
