// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class poa extends x56 {
    public final Paint q;
    public int r;
    public final ave s;

    public poa(dl1 dl1Var, ave aveVar) {
        super(dl1Var, false, null);
        Paint paint = new Paint();
        this.q = paint;
        this.r = 0;
        this.s = aveVar;
        this.c.setStrokeWidth(pm.O(1.0f));
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override // x56
    public final void a() {
        super.a();
        this.r = im2.f(0.3f, eve.u0(eve.X5, this.s), this.m);
    }
}
