// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class mc extends hc {
    public int n;
    public int r;
    public boolean s;

    @Override // x4d
    public final void G(Canvas canvas, l4d l4dVar) {
        d(l4dVar);
        int e = l4dVar.e();
        if (!this.s || this.n != l4dVar.j || this.r != e) {
            this.s = true;
            int i = l4dVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, l4dVar);
    }
}
