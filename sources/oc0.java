// default package

import android.app.Activity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
