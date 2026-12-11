// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class ic extends gc {
    public int n;
    public boolean r;

    @Override // n4d
    public final void E(Canvas canvas, b4d b4dVar) {
        d(b4dVar);
        int b = b4dVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, b4dVar);
    }
}
