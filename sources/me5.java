// default package

import android.view.TextureView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class me5 implements vm8 {
    public final /* synthetic */ vf5 a;

    public me5(vf5 vf5Var) {
        this.a = vf5Var;
    }

    @Override // vm8
    public final void h(bb7 bb7Var) {
        vf5 vf5Var = this.a;
        vf5Var.F1.O0(true);
        vf5Var.R3.f.r0(bm.M(13.0f), bm.M(13.0f), 0, 0);
        vf5Var.b.invalidate();
    }

    @Override // vm8
    public final TextureView m0() {
        return null;
    }

    @Override // vm8
    public final void w0(bb7 bb7Var) {
        this.a.b.invalidate();
    }
}
