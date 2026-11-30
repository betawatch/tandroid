// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ssa extends r56 {
    public final Paint q;
    public int r;
    public final kqb s;

    public ssa(pk1 pk1Var, kqb kqbVar) {
        super(pk1Var, false, null);
        Paint paint = new Paint();
        this.q = paint;
        this.r = 0;
        this.s = kqbVar;
        this.c.setStrokeWidth(gl.O(1.0f));
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override // r56
    public final void a() {
        super.a();
        this.r = en2.f(0.3f, pqb.v0(pqb.d6, this.s), this.m);
    }
}
