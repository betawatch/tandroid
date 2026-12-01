// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ga5 extends xx8 {
    public final /* synthetic */ jc5 t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga5(jc5 jc5Var, LaunchActivity launchActivity, cb5 cb5Var, rb5 rb5Var, fa5 fa5Var) {
        super(launchActivity, cb5Var, rb5Var, fa5Var);
        this.t1 = jc5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
