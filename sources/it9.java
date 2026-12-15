// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class it9 extends bt9 {
    public final Paint Z;

    public it9(gu9 gu9Var, Rect rect, int i) {
        super(gu9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override // bt9
    public final int J() {
        Rect rect = this.b;
        return ss9.v(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override // bt9
    public final int L() {
        Rect rect = this.b;
        return bm.M(32.0f) + rect.left + rect.right;
    }

    @Override // bt9
    public final void X(Canvas canvas) {
        gu9 gu9Var = this.a;
        int u0 = gyb.u0(gu9Var.D() ? gyb.pl : gyb.ol, gu9Var.D);
        Paint paint = this.Z;
        paint.setColor(u0);
        float f = -gu9Var.S;
        int i = gu9Var.C + gu9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (gu9Var.s) {
            r2 = bm.U1(this.U ? 1.0f : 0.0f, this.T ? 1.0f : 0.0f, gu9Var.t);
        } else if (this.T) {
            r2 = 1.0f;
        }
        float U1 = bm.U1((-1.0f) - (this.O != null ? r8.b.bottom : 0), bm.M(6.0f), r2);
        canvas.drawRect(f, U1, f2, U1 + 1.0f, paint);
    }
}
