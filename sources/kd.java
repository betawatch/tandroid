// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class kd extends fd {
    public int n;
    public int r;
    public boolean s;

    @Override // jtf
    public final void a0(Canvas canvas, xsf xsfVar) {
        d(xsfVar);
        int e = xsfVar.e();
        if (!this.s || this.n != xsfVar.j || this.r != e) {
            this.s = true;
            int i = xsfVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, xsfVar);
    }
}
