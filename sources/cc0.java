// default package

import android.app.Activity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class cc0 extends kc0 {
    public final /* synthetic */ bc0 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc0(lc0 lc0Var, Activity activity, bc0 bc0Var) {
        super(lc0Var, activity);
        this.H = bc0Var;
    }

    @Override // kc0, android.view.View
    public final void invalidate() {
        super.invalidate();
        this.H.invalidate();
    }
}
