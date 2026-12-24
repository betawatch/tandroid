// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class jc extends hc {
    public int n;
    public boolean r;

    @Override // bad
    public final void D0(Canvas canvas, p9d p9dVar) {
        d(p9dVar);
        int b = p9dVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, p9dVar);
    }
}
