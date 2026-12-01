// default package

import android.view.Surface;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class cv9 implements kw9 {
    public final dv9 a;
    public final kw9 b;

    public cv9(dv9 dv9Var, kw9 kw9Var) {
        this.a = dv9Var;
        this.b = kw9Var;
    }

    @Override // kw9
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            gl.d3(new ba9(this, (byte) 24));
        }
        this.b.a(i, i2);
    }

    @Override // kw9
    public final boolean b() {
        return this.b.b();
    }

    @Override // kw9
    public final Surface getSurface() {
        return this.b.getSurface();
    }
}
