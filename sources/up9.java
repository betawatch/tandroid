// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
        return dn9.w(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override // np9
    public final int L() {
        Rect rect = this.b;
        return ol.M(32.0f) + rect.left + rect.right;
    }

    @Override // np9
    public final void X(Canvas canvas) {
        rq9 rq9Var = this.a;
        int v0 = xtb.v0(rq9Var.D() ? xtb.xl : xtb.wl, rq9Var.D);
        Paint paint = this.Z;
        paint.setColor(v0);
        float f = -rq9Var.S;
        int i = rq9Var.C + rq9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (rq9Var.s) {
            r2 = ol.S1(this.U ? 1.0f : 0.0f, this.T ? 1.0f : 0.0f, rq9Var.t);
        } else if (this.T) {
            r2 = 1.0f;
        }
        float S1 = ol.S1((-1.0f) - (this.O != null ? r8.b.bottom : 0), ol.M(6.0f), r2);
        canvas.drawRect(f, S1, f2, S1 + 1.0f, paint);
    }
}
