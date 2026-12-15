// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ft9 extends ys9 {
    public final Paint Z;

    public ft9(cu9 cu9Var, Rect rect, int i) {
        super(cu9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override // ys9
    public final int J() {
        Rect rect = this.b;
        return ps9.v(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override // ys9
    public final int L() {
        Rect rect = this.b;
        return bm.M(32.0f) + rect.left + rect.right;
    }

    @Override // ys9
    public final void X(Canvas canvas) {
        cu9 cu9Var = this.a;
        int u0 = cyb.u0(cu9Var.D() ? cyb.pl : cyb.ol, cu9Var.D);
        Paint paint = this.Z;
        paint.setColor(u0);
        float f = -cu9Var.S;
        int i = cu9Var.C + cu9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (cu9Var.s) {
            r2 = bm.U1(this.U ? 1.0f : 0.0f, this.T ? 1.0f : 0.0f, cu9Var.t);
        } else if (this.T) {
            r2 = 1.0f;
        }
        float U1 = bm.U1((-1.0f) - (this.O != null ? r8.b.bottom : 0), bm.M(6.0f), r2);
        canvas.drawRect(f, U1, f2, U1 + 1.0f, paint);
    }
}
