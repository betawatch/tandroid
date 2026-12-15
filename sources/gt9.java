// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class gt9 extends ys9 {
    public final Paint Z;

    public gt9(cu9 cu9Var, Rect rect, int i) {
        super(cu9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override // ys9
    public final int J() {
        Rect rect = this.b;
        return bm.M(12.0f) + rect.top + rect.bottom;
    }

    @Override // ys9
    public final int L() {
        return bm.M(32.0f);
    }

    @Override // ys9
    public final void X(Canvas canvas) {
        cu9 cu9Var = this.a;
        int i = cu9Var.C;
        int i2 = cu9Var.S;
        int i3 = i + i2 + cu9Var.T;
        Rect rect = this.b;
        int i4 = rect.left;
        int i5 = ((i3 - i4) - rect.right) / 2;
        float f = (((r1 - i5) / 2.0f) - i2) + i4;
        float M = (bm.M(12.0f) - bm.M(1.0f)) / 2.0f;
        int u0 = cyb.u0(cu9Var.D() ? cyb.fl : cyb.el, cu9Var.D);
        Paint paint = this.Z;
        paint.setColor(u0);
        RectF rectF = bm.P;
        rectF.set(f, M, i5 + f, bm.M(1.0f) + M);
        canvas.drawRoundRect(rectF, bm.M(0.5f), bm.M(0.5f), paint);
    }
}
