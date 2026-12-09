// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class fs9 extends xr9 {
    public final Paint Z;

    public fs9(bt9 bt9Var, Rect rect, int i) {
        super(bt9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override // xr9
    public final int J() {
        Rect rect = this.b;
        return bm.M(12.0f) + rect.top + rect.bottom;
    }

    @Override // xr9
    public final int L() {
        return bm.M(32.0f);
    }

    @Override // xr9
    public final void X(Canvas canvas) {
        bt9 bt9Var = this.a;
        int i = bt9Var.C;
        int i2 = bt9Var.S;
        int i3 = i + i2 + bt9Var.T;
        Rect rect = this.b;
        int i4 = rect.left;
        int i5 = ((i3 - i4) - rect.right) / 2;
        float f = (((r1 - i5) / 2.0f) - i2) + i4;
        float M = (bm.M(12.0f) - bm.M(1.0f)) / 2.0f;
        int w0 = nwb.w0(bt9Var.D() ? nwb.ll : nwb.kl, bt9Var.D);
        Paint paint = this.Z;
        paint.setColor(w0);
        RectF rectF = bm.P;
        rectF.set(f, M, i5 + f, bm.M(1.0f) + M);
        canvas.drawRoundRect(rectF, bm.M(0.5f), bm.M(0.5f), paint);
    }
}
