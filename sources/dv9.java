// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class dv9 extends wu9 {
    public final Paint Z;

    public dv9(aw9 aw9Var, Rect rect, int i) {
        super(aw9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override // wu9
    public final int J() {
        Rect rect = this.b;
        return nu9.w(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override // wu9
    public final int L() {
        Rect rect = this.b;
        return bm.M(32.0f) + rect.left + rect.right;
    }

    @Override // wu9
    public final void X(Canvas canvas) {
        aw9 aw9Var = this.a;
        int u0 = p0c.u0(aw9Var.D() ? p0c.pl : p0c.ol, aw9Var.D);
        Paint paint = this.Z;
        paint.setColor(u0);
        float f = -aw9Var.S;
        int i = aw9Var.C + aw9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (aw9Var.s) {
            r2 = bm.V1(this.U ? 1.0f : 0.0f, this.T ? 1.0f : 0.0f, aw9Var.t);
        } else if (this.T) {
            r2 = 1.0f;
        }
        float V1 = bm.V1((-1.0f) - (this.O != null ? r8.b.bottom : 0), bm.M(6.0f), r2);
        canvas.drawRect(f, V1, f2, V1 + 1.0f, paint);
    }
}
