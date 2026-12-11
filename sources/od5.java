// default package

import android.view.TextureView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class od5 implements rl8 {
    public final /* synthetic */ xe5 a;

    public od5(xe5 xe5Var) {
        this.a = xe5Var;
    }

    @Override // rl8
    public final void B(ca7 ca7Var) {
        this.a.b.invalidate();
    }

    @Override // rl8
    public final void l(ca7 ca7Var) {
        xe5 xe5Var = this.a;
        xe5Var.F1.N0(true);
        xe5Var.R3.f.r0(am.M(13.0f), am.M(13.0f), 0, 0);
        xe5Var.b.invalidate();
    }

    @Override // rl8
    public final TextureView v() {
        return null;
    }
}
