// default package

import android.app.Activity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class cd0 extends kd0 {
    public final /* synthetic */ bd0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cd0(ld0 ld0Var, Activity activity, bd0 bd0Var) {
        super(ld0Var, activity);
        this.T = bd0Var;
    }

    @Override // kd0, android.view.View
    public final void invalidate() {
        super.invalidate();
        this.T.invalidate();
    }
}
