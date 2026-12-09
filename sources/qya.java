// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qya extends ia6 {
    public final Paint q;
    public int r;
    public final iwb s;

    public qya(zl1 zl1Var, iwb iwbVar) {
        super(zl1Var, false, null);
        Paint paint = new Paint();
        this.q = paint;
        this.r = 0;
        this.s = iwbVar;
        this.c.setStrokeWidth(bm.O(1.0f));
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override // ia6
    public final void a() {
        super.a();
        this.r = vo2.f(0.3f, nwb.w0(nwb.d6, this.s), this.m);
    }
}
