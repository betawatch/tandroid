// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ct9 extends vs9 {
    public final Paint Z;

    public ct9(zt9 zt9Var, Rect rect, int i) {
        super(zt9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override // vs9
    public final int J() {
        Rect rect = this.b;
        return ms9.v(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override // vs9
    public final int L() {
        Rect rect = this.b;
        return bm.M(32.0f) + rect.left + rect.right;
    }

    @Override // vs9
    public final void X(Canvas canvas) {
        zt9 zt9Var = this.a;
        int u0 = vxb.u0(zt9Var.D() ? vxb.pl : vxb.ol, zt9Var.D);
        Paint paint = this.Z;
        paint.setColor(u0);
        float f = -zt9Var.S;
        int i = zt9Var.C + zt9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (zt9Var.s) {
            r2 = bm.U1(this.U ? 1.0f : 0.0f, this.T ? 1.0f : 0.0f, zt9Var.t);
        } else if (this.T) {
            r2 = 1.0f;
        }
        float U1 = bm.U1((-1.0f) - (this.O != null ? r8.b.bottom : 0), bm.M(6.0f), r2);
        canvas.drawRect(f, U1, f2, U1 + 1.0f, paint);
    }
}
