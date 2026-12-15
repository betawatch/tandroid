// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class jc extends hc {
    public int n;
    public boolean r;

    @Override // s6d
    public final void H(Canvas canvas, g6d g6dVar) {
        d(g6dVar);
        int b = g6dVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, g6dVar);
    }
}
