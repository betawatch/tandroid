// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class cp9 extends vo9 {
    public final Paint Z;

    public cp9(zp9 zp9Var, Rect rect, int i) {
        super(zp9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override // vo9
    public final int J() {
        Rect rect = this.b;
        return mm9.v(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override // vo9
    public final int L() {
        Rect rect = this.b;
        return gl.M(32.0f) + rect.left + rect.right;
    }

    @Override // vo9
    public final void X(Canvas canvas) {
        zp9 zp9Var = this.a;
        int v0 = ctb.v0(zp9Var.D() ? ctb.xl : ctb.wl, zp9Var.D);
        Paint paint = this.Z;
        paint.setColor(v0);
        float f = -zp9Var.S;
        int i = zp9Var.C + zp9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (zp9Var.s) {
            r2 = gl.S1(this.U ? 1.0f : 0.0f, this.T ? 1.0f : 0.0f, zp9Var.t);
        } else if (this.T) {
            r2 = 1.0f;
        }
        float S1 = gl.S1((-1.0f) - (this.O != null ? r8.b.bottom : 0), gl.M(6.0f), r2);
        canvas.drawRect(f, S1, f2, S1 + 1.0f, paint);
    }
}
