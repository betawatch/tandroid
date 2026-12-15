// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class jt9 extends bt9 {
    public final Paint Z;

    public jt9(gu9 gu9Var, Rect rect, int i) {
        super(gu9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override // bt9
    public final int J() {
        Rect rect = this.b;
        return bm.M(12.0f) + rect.top + rect.bottom;
    }

    @Override // bt9
    public final int L() {
        return bm.M(32.0f);
    }

    @Override // bt9
    public final void X(Canvas canvas) {
        gu9 gu9Var = this.a;
        int i = gu9Var.C;
        int i2 = gu9Var.S;
        int i3 = i + i2 + gu9Var.T;
        Rect rect = this.b;
        int i4 = rect.left;
        int i5 = ((i3 - i4) - rect.right) / 2;
        float f = (((r1 - i5) / 2.0f) - i2) + i4;
        float M = (bm.M(12.0f) - bm.M(1.0f)) / 2.0f;
        int u0 = gyb.u0(gu9Var.D() ? gyb.fl : gyb.el, gu9Var.D);
        Paint paint = this.Z;
        paint.setColor(u0);
        RectF rectF = bm.P;
        rectF.set(f, M, i5 + f, bm.M(1.0f) + M);
        canvas.drawRoundRect(rectF, bm.M(0.5f), bm.M(0.5f), paint);
    }
}
