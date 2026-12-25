// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class s8b extends sh6 {
    public final Paint q;
    public int r;
    public final z6c s;

    public s8b(rn1 rn1Var, z6c z6cVar) {
        super(rn1Var, false, null);
        Paint paint = new Paint();
        this.q = paint;
        this.r = 0;
        this.s = z6cVar;
        this.c.setStrokeWidth(cn.O(1.0f));
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override // sh6
    public final void a() {
        super.a();
        this.r = mr2.f(0.3f, d7c.u0(d7c.X5, this.s), this.m);
    }
}
