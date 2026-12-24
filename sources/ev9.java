// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ev9 extends wu9 {
    public final Paint Z;

    public ev9(aw9 aw9Var, Rect rect, int i) {
        super(aw9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override // wu9
    public final int J() {
        Rect rect = this.b;
        return bm.M(12.0f) + rect.top + rect.bottom;
    }

    @Override // wu9
    public final int L() {
        return bm.M(32.0f);
    }

    @Override // wu9
    public final void X(Canvas canvas) {
        aw9 aw9Var = this.a;
        int i = aw9Var.C;
        int i2 = aw9Var.S;
        int i3 = i + i2 + aw9Var.T;
        Rect rect = this.b;
        int i4 = rect.left;
        int i5 = ((i3 - i4) - rect.right) / 2;
        float f = (((r1 - i5) / 2.0f) - i2) + i4;
        float M = (bm.M(12.0f) - bm.M(1.0f)) / 2.0f;
        int u0 = p0c.u0(aw9Var.D() ? p0c.fl : p0c.el, aw9Var.D);
        Paint paint = this.Z;
        paint.setColor(u0);
        RectF rectF = bm.P;
        rectF.set(f, M, i5 + f, bm.M(1.0f) + M);
        canvas.drawRoundRect(rectF, bm.M(0.5f), bm.M(0.5f), paint);
    }
}
