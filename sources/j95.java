// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class j95 extends tw8 {
    public final /* synthetic */ lb5 t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j95(lb5 lb5Var, LaunchActivity launchActivity, fa5 fa5Var, ua5 ua5Var, i95 i95Var) {
        super(launchActivity, fa5Var, ua5Var, i95Var);
        this.t1 = lb5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
