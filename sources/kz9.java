// default package

import android.view.Surface;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class kz9 implements q0a {
    public final lz9 a;
    public final q0a b;

    public kz9(lz9 lz9Var, q0a q0aVar) {
        this.a = lz9Var;
        this.b = q0aVar;
    }

    @Override // q0a
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            bm.f3(new du9(this, (byte) 8));
        }
        this.b.a(i, i2);
    }

    @Override // q0a
    public final boolean b() {
        return this.b.b();
    }

    @Override // q0a
    public final Surface getSurface() {
        return this.b.getSurface();
    }
}
