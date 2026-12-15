// default package

import android.view.Surface;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class ez9 implements k0a {
    public final fz9 a;
    public final k0a b;

    public ez9(fz9 fz9Var, k0a k0aVar) {
        this.a = fz9Var;
        this.b = k0aVar;
    }

    @Override // k0a
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            bm.f3(new fv9(this, (byte) 7));
        }
        this.b.a(i, i2);
    }

    @Override // k0a
    public final boolean b() {
        return this.b.b();
    }

    @Override // k0a
    public final Surface getSurface() {
        return this.b.getSurface();
    }
}
