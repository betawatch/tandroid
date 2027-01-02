// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class jd extends hd {
    public int n;
    public boolean r;

    @Override // v4g
    public final void L(Canvas canvas, i4g i4gVar) {
        d(i4gVar);
        int b = i4gVar.b();
        if (!this.r || this.n != b) {
            this.r = true;
            this.n = b;
            this.b.setColorUniform("color", b);
        }
        a(canvas, i4gVar);
    }
}
