// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
