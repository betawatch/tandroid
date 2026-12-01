// default package

import android.view.TextureView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ab5 implements oi8 {
    public final /* synthetic */ jc5 a;

    public ab5(jc5 jc5Var) {
        this.a = jc5Var;
    }

    @Override // oi8
    public final TextureView B() {
        return null;
    }

    @Override // oi8
    public final void c0(a87 a87Var) {
        this.a.b.invalidate();
    }

    @Override // oi8
    public final void o(a87 a87Var) {
        jc5 jc5Var = this.a;
        jc5Var.F1.M0(true);
        jc5Var.R3.f.r0(gl.M(13.0f), gl.M(13.0f), 0, 0);
        jc5Var.b.invalidate();
    }
}
