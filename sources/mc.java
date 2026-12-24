// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class mc extends hc {
    public int n;
    public int r;
    public boolean s;

    @Override // bad
    public final void D0(Canvas canvas, p9d p9dVar) {
        d(p9dVar);
        int e = p9dVar.e();
        if (!this.s || this.n != p9dVar.j || this.r != e) {
            this.s = true;
            int i = p9dVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, p9dVar);
    }
}
