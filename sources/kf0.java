// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class kf0 extends x86 {
    public final hvb q;
    public final Paint r;
    public int s;

    public kf0(ol1 ol1Var, hvb hvbVar) {
        super(ol1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = hvbVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override // x86
    public final void a() {
        super.a();
        this.s = mo2.f(0.3f, lvb.v0(lvb.d6, this.q), this.m);
    }
}
