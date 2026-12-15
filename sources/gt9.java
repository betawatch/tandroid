// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class gt9 extends zs9 {
    public final Paint Z;

    public gt9(du9 du9Var, Rect rect, int i) {
        super(du9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override // zs9
    public final int J() {
        Rect rect = this.b;
        return qs9.v(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override // zs9
    public final int L() {
        Rect rect = this.b;
        return bm.M(32.0f) + rect.left + rect.right;
    }

    @Override // zs9
    public final void X(Canvas canvas) {
        du9 du9Var = this.a;
        int u0 = eyb.u0(du9Var.D() ? eyb.pl : eyb.ol, du9Var.D);
        Paint paint = this.Z;
        paint.setColor(u0);
        float f = -du9Var.S;
        int i = du9Var.C + du9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (du9Var.s) {
            r2 = bm.U1(this.U ? 1.0f : 0.0f, this.T ? 1.0f : 0.0f, du9Var.t);
        } else if (this.T) {
            r2 = 1.0f;
        }
        float U1 = bm.U1((-1.0f) - (this.O != null ? r8.b.bottom : 0), bm.M(6.0f), r2);
        canvas.drawRect(f, U1, f2, U1 + 1.0f, paint);
    }
}
