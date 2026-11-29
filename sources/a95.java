// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class a95 extends tv8 {
    public final /* synthetic */ db5 t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a95(db5 db5Var, LaunchActivity launchActivity, w95 w95Var, la5 la5Var, z85 z85Var) {
        super(launchActivity, w95Var, la5Var, z85Var);
        this.t1 = db5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
