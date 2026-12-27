// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kj5 extends m99 {
    public final /* synthetic */ nl5 w1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj5(nl5 nl5Var, LaunchActivity launchActivity, gk5 gk5Var, wk5 wk5Var, jj5 jj5Var) {
        super(launchActivity, gk5Var, wk5Var, jj5Var);
        this.w1 = nl5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.w1.b.invalidate();
    }
}
