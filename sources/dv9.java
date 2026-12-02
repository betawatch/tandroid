// default package

import android.view.Surface;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class dv9 implements lw9 {
    public final ev9 a;
    public final lw9 b;

    public dv9(ev9 ev9Var, lw9 lw9Var) {
        this.a = ev9Var;
        this.b = lw9Var;
    }

    @Override // lw9
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            gl.d3(new v89(this, (byte) 26));
        }
        this.b.a(i, i2);
    }

    @Override // lw9
    public final boolean b() {
        return this.b.b();
    }

    @Override // lw9
    public final Surface getSurface() {
        return this.b.getSurface();
    }
}
