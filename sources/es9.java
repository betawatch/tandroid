// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class es9 extends xr9 {
    public final Paint Z;

    public es9(bt9 bt9Var, Rect rect, int i) {
        super(bt9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override // xr9
    public final int J() {
        Rect rect = this.b;
        return op9.w(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override // xr9
    public final int L() {
        Rect rect = this.b;
        return bm.M(32.0f) + rect.left + rect.right;
    }

    @Override // xr9
    public final void X(Canvas canvas) {
        bt9 bt9Var = this.a;
        int w0 = nwb.w0(bt9Var.D() ? nwb.vl : nwb.ul, bt9Var.D);
        Paint paint = this.Z;
        paint.setColor(w0);
        float f = -bt9Var.S;
        int i = bt9Var.C + bt9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (bt9Var.s) {
            r2 = bm.U1(this.U ? 1.0f : 0.0f, this.T ? 1.0f : 0.0f, bt9Var.t);
        } else if (this.T) {
            r2 = 1.0f;
        }
        float U1 = bm.U1((-1.0f) - (this.O != null ? r8.b.bottom : 0), bm.M(6.0f), r2);
        canvas.drawRect(f, U1, f2, U1 + 1.0f, paint);
    }
}
