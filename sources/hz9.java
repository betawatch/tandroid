// default package

import android.view.Surface;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class hz9 implements n0a {
    public final iz9 a;
    public final n0a b;

    public hz9(iz9 iz9Var, n0a n0aVar) {
        this.a = iz9Var;
        this.b = n0aVar;
    }

    @Override // n0a
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            bm.f3(new iv9(this, (byte) 7));
        }
        this.b.a(i, i2);
    }

    @Override // n0a
    public final boolean b() {
        return this.b.b();
    }

    @Override // n0a
    public final Surface getSurface() {
        return this.b.getSurface();
    }
}
