// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class lc extends gc {
    public int n;
    public int r;
    public boolean s;

    @Override // c4d
    public final void B(Canvas canvas, q3d q3dVar) {
        d(q3dVar);
        int e = q3dVar.e();
        if (!this.s || this.n != q3dVar.j || this.r != e) {
            this.s = true;
            int i = q3dVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, q3dVar);
    }
}
