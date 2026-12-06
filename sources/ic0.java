// default package

import android.app.Activity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ic0 extends qc0 {
    public final /* synthetic */ hc0 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic0(rc0 rc0Var, Activity activity, hc0 hc0Var) {
        super(rc0Var, activity);
        this.H = hc0Var;
    }

    @Override // qc0, android.view.View
    public final void invalidate() {
        super.invalidate();
        this.H.invalidate();
    }
}
