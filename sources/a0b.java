// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class a0b extends hb6 {
    public final Paint q;
    public int r;
    public final cyb s;

    public a0b(zl1 zl1Var, cyb cybVar) {
        super(zl1Var, false, null);
        Paint paint = new Paint();
        this.q = paint;
        this.r = 0;
        this.s = cybVar;
        this.c.setStrokeWidth(bm.O(1.0f));
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override // hb6
    public final void a() {
        super.a();
        this.r = hp2.f(0.3f, gyb.u0(gyb.X5, this.s), this.m);
    }
}
