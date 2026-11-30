// default package

import android.view.Surface;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class au9 implements iv9 {
    public final bu9 a;
    public final iv9 b;

    public au9(bu9 bu9Var, iv9 iv9Var) {
        this.a = bu9Var;
        this.b = iv9Var;
    }

    @Override // iv9
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            hl.d3(new j99(this, (byte) 22));
        }
        this.b.a(i, i2);
    }

    @Override // iv9
    public final boolean b() {
        return this.b.b();
    }

    @Override // iv9
    public final Surface getSurface() {
        return this.b.getSurface();
    }
}
