// default package

import android.app.Activity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fc0 extends nc0 {
    public final /* synthetic */ ec0 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc0(oc0 oc0Var, Activity activity, ec0 ec0Var) {
        super(oc0Var, activity);
        this.H = ec0Var;
    }

    @Override // nc0, android.view.View
    public final void invalidate() {
        super.invalidate();
        this.H.invalidate();
    }
}
