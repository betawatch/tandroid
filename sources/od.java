// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class od extends jd {
    public int n;
    public int r;
    public boolean s;

    @Override // y2f
    public final void j0(Canvas canvas, m2f m2fVar) {
        d(m2fVar);
        int e = m2fVar.e();
        if (!this.s || this.n != m2fVar.j || this.r != e) {
            this.s = true;
            int i = m2fVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, m2fVar);
    }
}
