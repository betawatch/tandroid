// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ld extends jd {
    public int n;
    public boolean r;

    @Override // y2f
    public final void j0(Canvas canvas, m2f m2fVar) {
        d(m2fVar);
        int b = m2fVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, m2fVar);
    }
}
