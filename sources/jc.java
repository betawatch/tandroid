// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class jc extends hc {
    public int n;
    public boolean r;

    @Override // u6d
    public final void H(Canvas canvas, i6d i6dVar) {
        d(i6dVar);
        int b = i6dVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, i6dVar);
    }
}
