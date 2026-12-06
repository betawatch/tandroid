// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jr9 extends cr9 {
    public final Paint Z;

    public jr9(gs9 gs9Var, Rect rect, int i) {
        super(gs9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override // cr9
    public final int J() {
        Rect rect = this.b;
        return to9.w(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override // cr9
    public final int L() {
        Rect rect = this.b;
        return ul.M(32.0f) + rect.left + rect.right;
    }

    @Override // cr9
    public final void X(Canvas canvas) {
        gs9 gs9Var = this.a;
        int w0 = svb.w0(gs9Var.D() ? svb.vl : svb.ul, gs9Var.D);
        Paint paint = this.Z;
        paint.setColor(w0);
        float f = -gs9Var.S;
        int i = gs9Var.C + gs9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (gs9Var.s) {
            r2 = ul.T1(this.U ? 1.0f : 0.0f, this.T ? 1.0f : 0.0f, gs9Var.t);
        } else if (this.T) {
            r2 = 1.0f;
        }
        float T1 = ul.T1((-1.0f) - (this.O != null ? r8.b.bottom : 0), ul.M(6.0f), r2);
        canvas.drawRect(f, T1, f2, T1 + 1.0f, paint);
    }
}
