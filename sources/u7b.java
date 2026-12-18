// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class u7b extends lg6 {
    public final Paint q;
    public int r;
    public final f6c s;

    public u7b(vm1 vm1Var, f6c f6cVar) {
        super(vm1Var, false, null);
        Paint paint = new Paint();
        this.q = paint;
        this.r = 0;
        this.s = f6cVar;
        this.c.setStrokeWidth(cm.O(1.0f));
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override // lg6
    public final void a() {
        super.a();
        this.r = lq2.f(0.3f, j6c.u0(j6c.X5, this.s), this.m);
    }
}
