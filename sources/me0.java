// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class me0 extends r56 {
    public final kqb q;
    public final Paint r;
    public int s;

    public me0(pk1 pk1Var, kqb kqbVar) {
        super(pk1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = kqbVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override // r56
    public final void a() {
        super.a();
        this.s = en2.f(0.3f, pqb.v0(pqb.d6, this.q), this.m);
    }
}
