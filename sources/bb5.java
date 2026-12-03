// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class bb5 extends oy8 {
    public final /* synthetic */ ed5 t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb5(ed5 ed5Var, LaunchActivity launchActivity, xb5 xb5Var, mc5 mc5Var, ab5 ab5Var) {
        super(launchActivity, xb5Var, mc5Var, ab5Var);
        this.t1 = ed5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
