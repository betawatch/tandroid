// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class mc extends hc {
    public int n;
    public int r;
    public boolean s;

    @Override // chd
    public final void v(Canvas canvas, qgd qgdVar) {
        d(qgdVar);
        int e = qgdVar.e();
        if (!this.s || this.n != qgdVar.j || this.r != e) {
            this.s = true;
            int i = qgdVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, qgdVar);
    }
}
