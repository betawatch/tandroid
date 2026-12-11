// default package

import android.app.Activity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class nc0 extends vc0 {
    public final /* synthetic */ mc0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nc0(wc0 wc0Var, Activity activity, mc0 mc0Var) {
        super(wc0Var, activity);
        this.Q = mc0Var;
    }

    @Override // vc0, android.view.View
    public final void invalidate() {
        super.invalidate();
        this.Q.invalidate();
    }
}
