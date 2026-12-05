// default package

import android.view.Surface;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class bx9 implements iy9 {
    public final cx9 a;
    public final iy9 b;

    public bx9(cx9 cx9Var, iy9 iy9Var) {
        this.a = cx9Var;
        this.b = iy9Var;
    }

    @Override // iy9
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            pl.e3(new ax9(this, (byte) 0));
        }
        this.b.a(i, i2);
    }

    @Override // iy9
    public final boolean b() {
        return this.b.b();
    }

    @Override // iy9
    public final Surface getSurface() {
        return this.b.getSurface();
    }
}
