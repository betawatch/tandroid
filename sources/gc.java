// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class gc extends ec {
    public int n;
    public boolean r;

    @Override // f2d
    public final void F(Canvas canvas, t1d t1dVar) {
        c(t1dVar);
        int b = t1dVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, t1dVar);
    }
}
