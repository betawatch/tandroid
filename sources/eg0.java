// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class eg0 extends x56 {
    public final ave q;
    public final Paint r;
    public int s;

    public eg0(dl1 dl1Var, ave aveVar) {
        super(dl1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = aveVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override // x56
    public final void a() {
        super.a();
        this.s = im2.f(0.3f, eve.u0(eve.X5, this.q), this.m);
    }
}
