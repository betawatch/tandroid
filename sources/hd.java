// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class hd extends fd {
    public int n;
    public boolean r;

    @Override // jtf
    public final void a0(Canvas canvas, xsf xsfVar) {
        d(xsfVar);
        int b = xsfVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, xsfVar);
    }
}
