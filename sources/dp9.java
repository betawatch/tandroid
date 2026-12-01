// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class dp9 extends vo9 {
    public final Paint Z;

    public dp9(zp9 zp9Var, Rect rect, int i) {
        super(zp9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override // vo9
    public final int J() {
        Rect rect = this.b;
        return gl.M(12.0f) + rect.top + rect.bottom;
    }

    @Override // vo9
    public final int L() {
        return gl.M(32.0f);
    }

    @Override // vo9
    public final void X(Canvas canvas) {
        zp9 zp9Var = this.a;
        int i = zp9Var.C;
        int i2 = zp9Var.S;
        int i3 = i + i2 + zp9Var.T;
        Rect rect = this.b;
        int i4 = rect.left;
        int i5 = ((i3 - i4) - rect.right) / 2;
        float f = (((r1 - i5) / 2.0f) - i2) + i4;
        float M = (gl.M(12.0f) - gl.M(1.0f)) / 2.0f;
        int v0 = ctb.v0(zp9Var.D() ? ctb.nl : ctb.ml, zp9Var.D);
        Paint paint = this.Z;
        paint.setColor(v0);
        RectF rectF = gl.P;
        rectF.set(f, M, i5 + f, gl.M(1.0f) + M);
        canvas.drawRoundRect(rectF, gl.M(0.5f), gl.M(0.5f), paint);
    }
}
