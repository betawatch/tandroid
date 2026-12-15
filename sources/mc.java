// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class mc extends hc {
    public int n;
    public int r;
    public boolean s;

    @Override // s6d
    public final void H(Canvas canvas, g6d g6dVar) {
        d(g6dVar);
        int e = g6dVar.e();
        if (!this.s || this.n != g6dVar.j || this.r != e) {
            this.s = true;
            int i = g6dVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, g6dVar);
    }
}
