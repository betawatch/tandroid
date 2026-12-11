// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class lc extends gc {
    public int n;
    public int r;
    public boolean s;

    @Override // n4d
    public final void E(Canvas canvas, b4d b4dVar) {
        d(b4dVar);
        int e = b4dVar.e();
        if (!this.s || this.n != b4dVar.j || this.r != e) {
            this.s = true;
            int i = b4dVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, b4dVar);
    }
}
