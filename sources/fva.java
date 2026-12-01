// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class fva extends r76 {
    public final Paint q;
    public int r;
    public final atb s;

    public fva(bl1 bl1Var, atb atbVar) {
        super(bl1Var, false, null);
        Paint paint = new Paint();
        this.q = paint;
        this.r = 0;
        this.s = atbVar;
        this.c.setStrokeWidth(gl.O(1.0f));
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override // r76
    public final void a() {
        super.a();
        this.r = yn2.f(0.3f, etb.v0(etb.d6, this.s), this.m);
    }
}
