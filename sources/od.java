// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class od extends jd {
    public int n;
    public int r;
    public boolean s;

    @Override // rjd
    public final void u0(Canvas canvas, fjd fjdVar) {
        d(fjdVar);
        int e = fjdVar.e();
        if (!this.s || this.n != fjdVar.j || this.r != e) {
            this.s = true;
            int i = fjdVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, fjdVar);
    }
}
