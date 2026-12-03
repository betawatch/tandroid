// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class jf0 extends m86 {
    public final stb q;
    public final Paint r;
    public int s;

    public jf0(ol1 ol1Var, stb stbVar) {
        super(ol1Var, false, null);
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

    @Override // m86
    public final void a() {
        super.a();
        this.s = lo2.f(0.3f, xtb.v0(xtb.d6, this.q), this.m);
    }
}
