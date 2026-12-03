// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class tp9 extends mp9 {
    public final Paint Z;

    public tp9(qq9 qq9Var, Rect rect, int i) {
        super(qq9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override // mp9
    public final int J() {
        Rect rect = this.b;
        return cn9.w(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override // mp9
    public final int L() {
        Rect rect = this.b;
        return ol.M(32.0f) + rect.left + rect.right;
    }

    @Override // mp9
    public final void X(Canvas canvas) {
        qq9 qq9Var = this.a;
        int v0 = wtb.v0(qq9Var.D() ? wtb.xl : wtb.wl, qq9Var.D);
        Paint paint = this.Z;
        paint.setColor(v0);
        float f = -qq9Var.S;
        int i = qq9Var.C + qq9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (qq9Var.s) {
            r2 = ol.S1(this.U ? 1.0f : 0.0f, this.T ? 1.0f : 0.0f, qq9Var.t);
        } else if (this.T) {
            r2 = 1.0f;
        }
        float S1 = ol.S1((-1.0f) - (this.O != null ? r8.b.bottom : 0), ol.M(6.0f), r2);
        canvas.drawRect(f, S1, f2, S1 + 1.0f, paint);
    }
}
