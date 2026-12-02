// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class fp9 extends xo9 {
    public final Paint Z;

    public fp9(bq9 bq9Var, Rect rect, int i) {
        super(bq9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override // xo9
    public final int J() {
        Rect rect = this.b;
        return gl.M(12.0f) + rect.top + rect.bottom;
    }

    @Override // xo9
    public final int L() {
        return gl.M(32.0f);
    }

    @Override // xo9
    public final void X(Canvas canvas) {
        bq9 bq9Var = this.a;
        int i = bq9Var.C;
        int i2 = bq9Var.S;
        int i3 = i + i2 + bq9Var.T;
        Rect rect = this.b;
        int i4 = rect.left;
        int i5 = ((i3 - i4) - rect.right) / 2;
        float f = (((r1 - i5) / 2.0f) - i2) + i4;
        float M = (gl.M(12.0f) - gl.M(1.0f)) / 2.0f;
        int v0 = etb.v0(bq9Var.D() ? etb.nl : etb.ml, bq9Var.D);
        Paint paint = this.Z;
        paint.setColor(v0);
        RectF rectF = gl.P;
        rectF.set(f, M, i5 + f, gl.M(1.0f) + M);
        canvas.drawRoundRect(rectF, gl.M(0.5f), gl.M(0.5f), paint);
    }
}
