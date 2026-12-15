// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ht9 extends zs9 {
    public final Paint Z;

    public ht9(du9 du9Var, Rect rect, int i) {
        super(du9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override // zs9
    public final int J() {
        Rect rect = this.b;
        return bm.M(12.0f) + rect.top + rect.bottom;
    }

    @Override // zs9
    public final int L() {
        return bm.M(32.0f);
    }

    @Override // zs9
    public final void X(Canvas canvas) {
        du9 du9Var = this.a;
        int i = du9Var.C;
        int i2 = du9Var.S;
        int i3 = i + i2 + du9Var.T;
        Rect rect = this.b;
        int i4 = rect.left;
        int i5 = ((i3 - i4) - rect.right) / 2;
        float f = (((r1 - i5) / 2.0f) - i2) + i4;
        float M = (bm.M(12.0f) - bm.M(1.0f)) / 2.0f;
        int u0 = eyb.u0(du9Var.D() ? eyb.fl : eyb.el, du9Var.D);
        Paint paint = this.Z;
        paint.setColor(u0);
        RectF rectF = bm.P;
        rectF.set(f, M, i5 + f, bm.M(1.0f) + M);
        canvas.drawRoundRect(rectF, bm.M(0.5f), bm.M(0.5f), paint);
    }
}
