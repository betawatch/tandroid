// default package

import android.view.TextureView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class dc5 implements nk8 {
    public final /* synthetic */ nd5 a;

    public dc5(nd5 nd5Var) {
        this.a = nd5Var;
    }

    @Override // nk8
    public final void J(e97 e97Var) {
        this.a.b.invalidate();
    }

    @Override // nk8
    public final void q(e97 e97Var) {
        nd5 nd5Var = this.a;
        nd5Var.F1.M0(true);
        nd5Var.R3.f.r0(pl.M(13.0f), pl.M(13.0f), 0, 0);
        nd5Var.b.invalidate();
    }

    @Override // nk8
    public final TextureView w() {
        return null;
    }
}
