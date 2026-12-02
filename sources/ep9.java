// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ep9 extends xo9 {
    public final Paint Z;

    public ep9(bq9 bq9Var, Rect rect, int i) {
        super(bq9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override // xo9
    public final int J() {
        Rect rect = this.b;
        return nm9.v(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override // xo9
    public final int L() {
        Rect rect = this.b;
        return gl.M(32.0f) + rect.left + rect.right;
    }

    @Override // xo9
    public final void X(Canvas canvas) {
        bq9 bq9Var = this.a;
        int v0 = etb.v0(bq9Var.D() ? etb.xl : etb.wl, bq9Var.D);
        Paint paint = this.Z;
        paint.setColor(v0);
        float f = -bq9Var.S;
        int i = bq9Var.C + bq9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (bq9Var.s) {
            r2 = gl.S1(this.U ? 1.0f : 0.0f, this.T ? 1.0f : 0.0f, bq9Var.t);
        } else if (this.T) {
            r2 = 1.0f;
        }
        float S1 = gl.S1((-1.0f) - (this.O != null ? r8.b.bottom : 0), gl.M(6.0f), r2);
        canvas.drawRect(f, S1, f2, S1 + 1.0f, paint);
    }
}
