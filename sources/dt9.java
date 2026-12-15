// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class dt9 extends vs9 {
    public final Paint Z;

    public dt9(zt9 zt9Var, Rect rect, int i) {
        super(zt9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override // vs9
    public final int J() {
        Rect rect = this.b;
        return bm.M(12.0f) + rect.top + rect.bottom;
    }

    @Override // vs9
    public final int L() {
        return bm.M(32.0f);
    }

    @Override // vs9
    public final void X(Canvas canvas) {
        zt9 zt9Var = this.a;
        int i = zt9Var.C;
        int i2 = zt9Var.S;
        int i3 = i + i2 + zt9Var.T;
        Rect rect = this.b;
        int i4 = rect.left;
        int i5 = ((i3 - i4) - rect.right) / 2;
        float f = (((r1 - i5) / 2.0f) - i2) + i4;
        float M = (bm.M(12.0f) - bm.M(1.0f)) / 2.0f;
        int u0 = vxb.u0(zt9Var.D() ? vxb.fl : vxb.el, zt9Var.D);
        Paint paint = this.Z;
        paint.setColor(u0);
        RectF rectF = bm.P;
        rectF.set(f, M, i5 + f, bm.M(1.0f) + M);
        canvas.drawRoundRect(rectF, bm.M(0.5f), bm.M(0.5f), paint);
    }
}
