// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class mc extends hc {
    public int n;
    public int r;
    public boolean s;

    @Override // q6d
    public final void H(Canvas canvas, e6d e6dVar) {
        d(e6dVar);
        int e = e6dVar.e();
        if (!this.s || this.n != e6dVar.j || this.r != e) {
            this.s = true;
            int i = e6dVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, e6dVar);
    }
}
