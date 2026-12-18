// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class oi5 extends f99 {
    public final /* synthetic */ rk5 w1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oi5(rk5 rk5Var, LaunchActivity launchActivity, kj5 kj5Var, zj5 zj5Var, ni5 ni5Var) {
        super(launchActivity, kj5Var, zj5Var, ni5Var);
        this.w1 = rk5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.w1.b.invalidate();
    }
}
