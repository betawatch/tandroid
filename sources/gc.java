// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class gc extends ec {
    public int n;
    public boolean r;

    @Override // f2d
    public final void F(Canvas canvas, t1d t1dVar) {
        d(t1dVar);
        int b = t1dVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, t1dVar);
    }
}
