// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class kya extends ga6 {
    public final Paint q;
    public int r;
    public final ewb s;

    public kya(wl1 wl1Var, ewb ewbVar) {
        super(wl1Var, false, null);
        Paint paint = new Paint();
        this.q = paint;
        this.r = 0;
        this.s = ewbVar;
        this.c.setStrokeWidth(am.O(1.0f));
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override // ga6
    public final void a() {
        super.a();
        this.r = vo2.f(0.3f, jwb.w0(jwb.d6, this.s), this.m);
    }
}
