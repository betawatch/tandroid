// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ha5 extends wx8 {
    public final /* synthetic */ jc5 t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha5(jc5 jc5Var, LaunchActivity launchActivity, db5 db5Var, sb5 sb5Var, ga5 ga5Var) {
        super(launchActivity, db5Var, sb5Var, ga5Var);
        this.t1 = jc5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
