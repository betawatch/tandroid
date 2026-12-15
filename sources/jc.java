// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class jc extends hc {
    public int n;
    public boolean r;

    @Override // g6d
    public final void H(Canvas canvas, u5d u5dVar) {
        d(u5dVar);
        int b = u5dVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, u5dVar);
    }
}
