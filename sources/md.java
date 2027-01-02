// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class md extends hd {
    public int n;
    public int r;
    public boolean s;

    @Override // v4g
    public final void L(Canvas canvas, i4g i4gVar) {
        d(i4gVar);
        int e = i4gVar.e();
        if (!this.s || this.n != i4gVar.j || this.r != e) {
            this.s = true;
            int i = i4gVar.j;
            this.n = i;
            this.r = e;
            this.b.setColorUniform("colorGradient", i);
            this.b.setColorUniform("colorSoftLight", e);
        }
        a(canvas, i4gVar);
    }
}
