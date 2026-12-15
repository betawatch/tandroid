// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class td5 extends l29 {
    public final /* synthetic */ vf5 t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td5(vf5 vf5Var, LaunchActivity launchActivity, pe5 pe5Var, ef5 ef5Var, sd5 sd5Var) {
        super(launchActivity, pe5Var, ef5Var, sd5Var);
        this.t1 = vf5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
