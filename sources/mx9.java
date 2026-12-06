// default package

import android.view.Surface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class mx9 implements ty9 {
    public final nx9 a;
    public final ty9 b;

    public mx9(nx9 nx9Var, ty9 ty9Var) {
        this.a = nx9Var;
        this.b = ty9Var;
    }

    @Override // ty9
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            ul.e3(new lx9(this, (byte) 0));
        }
        this.b.a(i, i2);
    }

    @Override // ty9
    public final boolean b() {
        return this.b.b();
    }

    @Override // ty9
    public final Surface getSurface() {
        return this.b.getSurface();
    }
}
