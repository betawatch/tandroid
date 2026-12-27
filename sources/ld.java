// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ld extends jd {
    public int n;
    public boolean r;

    @Override // j1f
    public final void i0(Canvas canvas, x0f x0fVar) {
        d(x0fVar);
        int b = x0fVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, x0fVar);
    }
}
