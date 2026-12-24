// default package

import android.view.Surface;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class d1a implements j2a {
    public final e1a a;
    public final j2a b;

    public d1a(e1a e1aVar, j2a j2aVar) {
        this.a = e1aVar;
        this.b = j2aVar;
    }

    @Override // j2a
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            bm.g3(new gx9(this, (byte) 7));
        }
        this.b.a(i, i2);
    }

    @Override // j2a
    public final boolean b() {
        return this.b.b();
    }

    @Override // j2a
    public final Surface getSurface() {
        return this.b.getSurface();
    }
}
