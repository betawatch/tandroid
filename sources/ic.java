// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class ic extends ec {
    public int n;
    public int r;
    public boolean s;

    @Override // f2d
    public final void F(Canvas canvas, t1d t1dVar) {
        c(t1dVar);
        int e = t1dVar.e();
        if (!this.s || this.n != t1dVar.j || this.r != e) {
            this.s = true;
            int i = t1dVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, t1dVar);
    }
}
