// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class uza extends cb6 {
    public final Paint q;
    public int r;
    public final rxb s;

    public uza(zl1 zl1Var, rxb rxbVar) {
        super(zl1Var, false, null);
        Paint paint = new Paint();
        this.q = paint;
        this.r = 0;
        this.s = rxbVar;
        this.c.setStrokeWidth(bm.O(1.0f));
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override // cb6
    public final void a() {
        super.a();
        this.r = hp2.f(0.3f, vxb.u0(vxb.X5, this.s), this.m);
    }
}
