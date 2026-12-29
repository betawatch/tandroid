// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class hd extends fd {
    public int n;
    public boolean r;

    @Override // exf
    public final void Z(Canvas canvas, rwf rwfVar) {
        d(rwfVar);
        int b = rwfVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, rwfVar);
    }
}
