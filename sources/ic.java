// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
