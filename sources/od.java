// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class od extends jd {
    public int n;
    public int r;
    public boolean s;

    @Override // j1f
    public final void i0(Canvas canvas, x0f x0fVar) {
        d(x0fVar);
        int e = x0fVar.e();
        if (!this.s || this.n != x0fVar.j || this.r != e) {
            this.s = true;
            int i = x0fVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, x0fVar);
    }
}
