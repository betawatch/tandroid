// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class rj5 extends q99 {
    public final /* synthetic */ ul5 w1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj5(ul5 ul5Var, LaunchActivity launchActivity, nk5 nk5Var, dl5 dl5Var, qj5 qj5Var) {
        super(launchActivity, nk5Var, dl5Var, qj5Var);
        this.w1 = ul5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.w1.b.invalidate();
    }
}
