// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ga5 extends xx8 {
    public final /* synthetic */ jc5 t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga5(jc5 jc5Var, LaunchActivity launchActivity, cb5 cb5Var, rb5 rb5Var, fa5 fa5Var) {
        super(launchActivity, cb5Var, rb5Var, fa5Var);
        this.t1 = jc5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
