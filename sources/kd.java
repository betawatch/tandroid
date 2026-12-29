// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class kd extends fd {
    public int n;
    public int r;
    public boolean s;

    @Override // exf
    public final void Z(Canvas canvas, rwf rwfVar) {
        d(rwfVar);
        int e = rwfVar.e();
        if (!this.s || this.n != rwfVar.j || this.r != e) {
            this.s = true;
            int i = rwfVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, rwfVar);
    }
}
