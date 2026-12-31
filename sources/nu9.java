// default package

import android.view.Surface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class nu9 implements pv9 {
    public final ou9 a;
    public final pv9 b;

    public nu9(ou9 ou9Var, pv9 pv9Var) {
        this.a = ou9Var;
        this.b = pv9Var;
    }

    @Override // pv9
    public final void a(int i, int i2) {
        if (this.a.Z != i || this.a.a0 != i2) {
            this.a.Z = i;
            this.a.a0 = i2;
            pm.h3(new jj9(this, (byte) 16));
        }
        this.b.a(i, i2);
    }

    @Override // pv9
    public final boolean b() {
        return this.b.b();
    }

    @Override // pv9
    public final Surface getSurface() {
        return this.b.getSurface();
    }
}
