// default package

import android.view.TextureView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class oe5 implements xm8 {
    public final /* synthetic */ xf5 a;

    public oe5(xf5 xf5Var) {
        this.a = xf5Var;
    }

    @Override // xm8
    public final void h(db7 db7Var) {
        xf5 xf5Var = this.a;
        xf5Var.F1.O0(true);
        xf5Var.R3.f.r0(bm.M(13.0f), bm.M(13.0f), 0, 0);
        xf5Var.b.invalidate();
    }

    @Override // xm8
    public final TextureView m0() {
        return null;
    }

    @Override // xm8
    public final void w0(db7 db7Var) {
        this.a.b.invalidate();
    }
}
