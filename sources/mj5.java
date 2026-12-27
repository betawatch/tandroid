// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mj5 extends la9 {
    public final /* synthetic */ pl5 w1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mj5(pl5 pl5Var, LaunchActivity launchActivity, ik5 ik5Var, yk5 yk5Var, lj5 lj5Var) {
        super(launchActivity, ik5Var, yk5Var, lj5Var);
        this.w1 = pl5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.w1.b.invalidate();
    }
}
