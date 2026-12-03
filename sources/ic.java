// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class ic extends ec {
    public int n;
    public int r;
    public boolean s;

    @Override // e2d
    public final void F(Canvas canvas, s1d s1dVar) {
        c(s1dVar);
        int e = s1dVar.e();
        if (!this.s || this.n != s1dVar.j || this.r != e) {
            this.s = true;
            int i = s1dVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, s1dVar);
    }
}
