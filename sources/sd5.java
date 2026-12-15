// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class sd5 extends k29 {
    public final /* synthetic */ uf5 t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd5(uf5 uf5Var, LaunchActivity launchActivity, oe5 oe5Var, df5 df5Var, rd5 rd5Var) {
        super(launchActivity, oe5Var, df5Var, rd5Var);
        this.t1 = uf5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
