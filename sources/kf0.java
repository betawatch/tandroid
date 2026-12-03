// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class kf0 extends n86 {
    public final stb q;
    public final Paint r;
    public int s;

    public kf0(pl1 pl1Var, stb stbVar) {
        super(pl1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = stbVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override // n86
    public final void a() {
        super.a();
        this.s = mo2.f(0.3f, wtb.v0(wtb.d6, this.q), this.m);
    }
}
