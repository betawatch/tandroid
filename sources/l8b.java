// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class l8b extends lh6 {
    public final Paint q;
    public int r;
    public final bqd s;

    public l8b(mn1 mn1Var, bqd bqdVar) {
        super(mn1Var, false, null);
        Paint paint = new Paint();
        this.q = paint;
        this.r = 0;
        this.s = bqdVar;
        this.c.setStrokeWidth(an.O(1.0f));
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override // lh6
    public final void a() {
        super.a();
        this.r = fr2.f(0.3f, fqd.u0(fqd.X5, this.s), this.m);
    }
}
