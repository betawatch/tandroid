// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class jc extends hc {
    public int n;
    public boolean r;

    @Override // chd
    public final void v(Canvas canvas, qgd qgdVar) {
        d(qgdVar);
        int b = qgdVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, qgdVar);
    }
}
