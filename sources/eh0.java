// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class eh0 extends lh6 {
    public final bqd q;
    public final Paint r;
    public int s;

    public eh0(mn1 mn1Var, bqd bqdVar) {
        super(mn1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = bqdVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override // lh6
    public final void a() {
        super.a();
        this.s = fr2.f(0.3f, fqd.u0(fqd.X5, this.q), this.m);
    }
}
