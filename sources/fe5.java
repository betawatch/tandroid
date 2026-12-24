// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class fe5 extends y39 {
    public final /* synthetic */ jg5 t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe5(jg5 jg5Var, LaunchActivity launchActivity, bf5 bf5Var, rf5 rf5Var, ee5 ee5Var) {
        super(launchActivity, bf5Var, rf5Var, ee5Var);
        this.t1 = jg5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
