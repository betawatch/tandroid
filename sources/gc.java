// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class gc extends ec {
    public int n;
    public boolean r;

    @Override // v3d
    public final void D(Canvas canvas, j3d j3dVar) {
        d(j3dVar);
        int b = j3dVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, j3dVar);
    }
}
