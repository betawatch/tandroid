// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hh0 extends uh6 {
    public final h8c q;
    public final Paint r;
    public int s;

    public hh0(tn1 tn1Var, h8c h8cVar) {
        super(tn1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = h8cVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override // uh6
    public final void a() {
        super.a();
        this.s = or2.f(0.3f, l8c.u0(l8c.X5, this.q), this.m);
    }
}
