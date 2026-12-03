// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class up9 extends np9 {
    public final Paint Z;

    public up9(rq9 rq9Var, Rect rect, int i) {
        super(rq9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override // np9
    public final int J() {
        Rect rect = this.b;
        return ep9.v(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override // np9
    public final int L() {
        Rect rect = this.b;
        return pl.M(32.0f) + rect.left + rect.right;
    }

    @Override // np9
    public final void X(Canvas canvas) {
        rq9 rq9Var = this.a;
        int v0 = wtb.v0(rq9Var.D() ? wtb.xl : wtb.wl, rq9Var.D);
        Paint paint = this.Z;
        paint.setColor(v0);
        float f = -rq9Var.S;
        int i = rq9Var.C + rq9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (rq9Var.s) {
            r2 = pl.T1(this.U ? 1.0f : 0.0f, this.T ? 1.0f : 0.0f, rq9Var.t);
        } else if (this.T) {
            r2 = 1.0f;
        }
        float T1 = pl.T1((-1.0f) - (this.O != null ? r8.b.bottom : 0), pl.M(6.0f), r2);
        canvas.drawRect(f, T1, f2, T1 + 1.0f, paint);
    }
}
