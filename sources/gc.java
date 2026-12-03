// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class gc extends ec {
    public int n;
    public boolean r;

    @Override // e2d
    public final void F(Canvas canvas, s1d s1dVar) {
        c(s1dVar);
        int b = s1dVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, s1dVar);
    }
}
