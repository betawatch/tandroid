// default package

import android.view.Surface;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ts9 implements zt9 {
    public final us9 a;
    public final zt9 b;

    public ts9(us9 us9Var, zt9 zt9Var) {
        this.a = us9Var;
        this.b = zt9Var;
    }

    @Override // zt9
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            gl.d3(new d89(this, (byte) 22));
        }
        this.b.a(i, i2);
    }

    @Override // zt9
    public final boolean b() {
        return this.b.b();
    }

    @Override // zt9
    public final Surface getSurface() {
        return this.b.getSurface();
    }
}
