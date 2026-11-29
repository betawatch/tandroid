// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bta extends m66 {
    public final Paint q;
    public int r;
    public final wqb s;

    public bta(nl1 nl1Var, wqb wqbVar) {
        super(nl1Var, false, null);
        Paint paint = new Paint();
        this.q = paint;
        this.r = 0;
        this.s = wqbVar;
        this.c.setStrokeWidth(hm.N(1.0f));
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override // m66
    public final void a() {
        super.a();
        this.r = co2.f(0.3f, brb.v0(brb.d6, this.s), this.m);
    }
}
