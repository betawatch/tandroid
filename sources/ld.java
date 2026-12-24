// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ld extends jd {
    public int n;
    public boolean r;

    @Override // rjd
    public final void u0(Canvas canvas, fjd fjdVar) {
        d(fjdVar);
        int b = fjdVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, fjdVar);
    }
}
