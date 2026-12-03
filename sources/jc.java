// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class jc extends ec {
    public int n;
    public int r;
    public boolean s;

    @Override // f2d
    public final void F(Canvas canvas, t1d t1dVar) {
        d(t1dVar);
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
