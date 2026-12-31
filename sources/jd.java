// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class jd extends hd {
    public int n;
    public boolean r;

    @Override // x4g
    public final void o0(Canvas canvas, l4g l4gVar) {
        d(l4gVar);
        int b = l4gVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, l4gVar);
    }
}
