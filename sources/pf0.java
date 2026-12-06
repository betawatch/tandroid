// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class pf0 extends c96 {
    public final nvb q;
    public final Paint r;
    public int s;

    public pf0(ul1 ul1Var, nvb nvbVar) {
        super(ul1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = nvbVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override // c96
    public final void a() {
        super.a();
        this.s = qo2.f(0.3f, svb.w0(svb.d6, this.q), this.m);
    }
}
