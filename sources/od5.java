// default package

import android.view.TextureView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class od5 implements bm8 {
    public final /* synthetic */ xe5 a;

    public od5(xe5 xe5Var) {
        this.a = xe5Var;
    }

    @Override // bm8
    public final void b(pa7 pa7Var) {
        xe5 xe5Var = this.a;
        xe5Var.F1.N0(true);
        xe5Var.R3.f.r0(bm.M(13.0f), bm.M(13.0f), 0, 0);
        xe5Var.b.invalidate();
    }

    @Override // bm8
    public final TextureView j() {
        return null;
    }

    @Override // bm8
    public final void l(pa7 pa7Var) {
        this.a.b.invalidate();
    }
}
