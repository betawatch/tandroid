// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class sm9 extends lm9 {
    public final Paint X;

    public sm9(pn9 pn9Var, Rect rect, int i) {
        super(pn9Var, rect, i);
        this.X = new Paint(1);
    }

    @Override // lm9
    public final int H() {
        Rect rect = this.b;
        return ck9.w(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override // lm9
    public final int J() {
        Rect rect = this.b;
        return gl.M(32.0f) + rect.left + rect.right;
    }

    @Override // lm9
    public final void V(Canvas canvas) {
        pn9 pn9Var = this.a;
        int v0 = pqb.v0(pn9Var.D() ? pqb.xl : pqb.wl, pn9Var.D);
        Paint paint = this.X;
        paint.setColor(v0);
        float f = -pn9Var.S;
        int i = pn9Var.C + pn9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (pn9Var.s) {
            r2 = gl.S1(this.S ? 1.0f : 0.0f, this.R ? 1.0f : 0.0f, pn9Var.t);
        } else if (this.R) {
            r2 = 1.0f;
        }
        float S1 = gl.S1((-1.0f) - (this.M != null ? r8.b.bottom : 0), gl.M(6.0f), r2);
        canvas.drawRect(f, S1, f2, S1 + 1.0f, paint);
    }
}
