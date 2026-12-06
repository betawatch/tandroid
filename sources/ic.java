// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ic extends gc {
    public int n;
    public boolean r;

    @Override // c4d
    public final void B(Canvas canvas, q3d q3dVar) {
        d(q3dVar);
        int b = q3dVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, q3dVar);
    }
}
