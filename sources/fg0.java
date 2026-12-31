// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fg0 extends c86 {
    public final wue q;
    public final Paint r;
    public int s;

    public fg0(kl1 kl1Var, wue wueVar) {
        super(kl1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = wueVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override // c86
    public final void a() {
        super.a();
        this.s = en2.f(0.3f, ave.u0(ave.X5, this.q), this.m);
    }
}
