// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
