// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class me0 extends v66 {
    public final trb q;
    public final Paint r;
    public int s;

    public me0(pk1 pk1Var, trb trbVar) {
        super(pk1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = trbVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override // v66
    public final void a() {
        super.a();
        this.s = fn2.f(0.3f, xrb.v0(xrb.d6, this.q), this.m);
    }
}
