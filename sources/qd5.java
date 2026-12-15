// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qd5 extends h29 {
    public final /* synthetic */ sf5 t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd5(sf5 sf5Var, LaunchActivity launchActivity, me5 me5Var, bf5 bf5Var, pd5 pd5Var) {
        super(launchActivity, me5Var, bf5Var, pd5Var);
        this.t1 = sf5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
