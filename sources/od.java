// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class od extends jd {
    public int n;
    public int r;
    public boolean s;

    @Override // iid
    public final void t0(Canvas canvas, vhd vhdVar) {
        d(vhdVar);
        int e = vhdVar.e();
        if (!this.s || this.n != vhdVar.j || this.r != e) {
            this.s = true;
            int i = vhdVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, vhdVar);
    }
}
