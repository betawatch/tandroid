// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class f85 extends kv8 {
    public final /* synthetic */ ha5 t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f85(ha5 ha5Var, LaunchActivity launchActivity, b95 b95Var, q95 q95Var, e85 e85Var) {
        super(launchActivity, b95Var, q95Var, e85Var);
        this.t1 = ha5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
