// default package

import android.view.Surface;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class iy9 implements oz9 {
    public final jy9 a;
    public final oz9 b;

    public iy9(jy9 jy9Var, oz9 oz9Var) {
        this.a = jy9Var;
        this.b = oz9Var;
    }

    @Override // oz9
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            bm.f3(new ku9(this, (byte) 6));
        }
        this.b.a(i, i2);
    }

    @Override // oz9
    public final boolean b() {
        return this.b.b();
    }

    @Override // oz9
    public final Surface getSurface() {
        return this.b.getSurface();
    }
}
