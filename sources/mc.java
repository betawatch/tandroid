// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class mc extends hc {
    public int n;
    public int r;
    public boolean s;

    @Override // g6d
    public final void H(Canvas canvas, u5d u5dVar) {
        d(u5dVar);
        int e = u5dVar.e();
        if (!this.s || this.n != u5dVar.j || this.r != e) {
            this.s = true;
            int i = u5dVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, u5dVar);
    }
}
