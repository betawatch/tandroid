// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class mc extends hc {
    public int n;
    public int r;
    public boolean s;

    @Override // u6d
    public final void H(Canvas canvas, i6d i6dVar) {
        d(i6dVar);
        int e = i6dVar.e();
        if (!this.s || this.n != i6dVar.j || this.r != e) {
            this.s = true;
            int i = i6dVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, i6dVar);
    }
}
