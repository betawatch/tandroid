// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class kb5 extends wz8 {
    public final /* synthetic */ nd5 t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb5(nd5 nd5Var, LaunchActivity launchActivity, gc5 gc5Var, vc5 vc5Var, jb5 jb5Var) {
        super(launchActivity, gc5Var, vc5Var, jb5Var);
        this.t1 = nd5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
