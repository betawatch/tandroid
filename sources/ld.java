// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ld extends jd {
    public int n;
    public boolean r;

    @Override // iid
    public final void t0(Canvas canvas, vhd vhdVar) {
        d(vhdVar);
        int b = vhdVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, vhdVar);
    }
}
