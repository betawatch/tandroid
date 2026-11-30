// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class tm9 extends lm9 {
    public final Paint X;

    public tm9(pn9 pn9Var, Rect rect, int i) {
        super(pn9Var, rect, i);
        this.X = new Paint(1);
    }

    @Override // lm9
    public final int H() {
        Rect rect = this.b;
        return gl.M(12.0f) + rect.top + rect.bottom;
    }

    @Override // lm9
    public final int J() {
        return gl.M(32.0f);
    }

    @Override // lm9
    public final void V(Canvas canvas) {
        pn9 pn9Var = this.a;
        int i = pn9Var.C;
        int i2 = pn9Var.S;
        int i3 = i + i2 + pn9Var.T;
        Rect rect = this.b;
        int i4 = rect.left;
        int i5 = ((i3 - i4) - rect.right) / 2;
        float f = (((r1 - i5) / 2.0f) - i2) + i4;
        float M = (gl.M(12.0f) - gl.M(1.0f)) / 2.0f;
        int v0 = pqb.v0(pn9Var.D() ? pqb.nl : pqb.ml, pn9Var.D);
        Paint paint = this.X;
        paint.setColor(v0);
        RectF rectF = gl.P;
        rectF.set(f, M, i5 + f, gl.M(1.0f) + M);
        canvas.drawRoundRect(rectF, gl.M(0.5f), gl.M(0.5f), paint);
    }
}
