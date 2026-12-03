// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jf0 extends l86 {
    public final rtb q;
    public final Paint r;
    public int s;

    public jf0(ol1 ol1Var, rtb rtbVar) {
        super(ol1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = rtbVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override // l86
    public final void a() {
        super.a();
        this.s = lo2.f(0.3f, wtb.v0(wtb.d6, this.q), this.m);
    }
}
