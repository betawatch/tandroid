// default package

import android.view.Surface;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class iz9 implements o0a {
    public final jz9 a;
    public final o0a b;

    public iz9(jz9 jz9Var, o0a o0aVar) {
        this.a = jz9Var;
        this.b = o0aVar;
    }

    @Override // o0a
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            bm.f3(new jv9(this, (byte) 7));
        }
        this.b.a(i, i2);
    }

    @Override // o0a
    public final boolean b() {
        return this.b.b();
    }

    @Override // o0a
    public final Surface getSurface() {
        return this.b.getSurface();
    }
}
