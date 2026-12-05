// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class jc extends ec {
    public int n;
    public int r;
    public boolean s;

    @Override // v3d
    public final void D(Canvas canvas, j3d j3dVar) {
        d(j3dVar);
        int e = j3dVar.e();
        if (!this.s || this.n != j3dVar.j || this.r != e) {
            this.s = true;
            int i = j3dVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, j3dVar);
    }
}
