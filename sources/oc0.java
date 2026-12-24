// default package

import android.app.Activity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class oc0 extends wc0 {
    public final /* synthetic */ nc0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oc0(xc0 xc0Var, Activity activity, nc0 nc0Var) {
        super(xc0Var, activity);
        this.Q = nc0Var;
    }

    @Override // wc0, android.view.View
    public final void invalidate() {
        super.invalidate();
        this.Q.invalidate();
    }
}
