// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gg0 extends lg6 {
    public final f6c q;
    public final Paint r;
    public int s;

    public gg0(vm1 vm1Var, f6c f6cVar) {
        super(vm1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = f6cVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override // lg6
    public final void a() {
        super.a();
        this.s = lq2.f(0.3f, j6c.u0(j6c.X5, this.q), this.m);
    }
}
