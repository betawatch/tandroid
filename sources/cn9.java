// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class cn9 extends vm9 {
    public final Paint X;

    public cn9(zn9 zn9Var, Rect rect, int i) {
        super(zn9Var, rect, i);
        this.X = new Paint(1);
    }

    @Override // vm9
    public final int H() {
        Rect rect = this.b;
        return mk9.w(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override // vm9
    public final int J() {
        Rect rect = this.b;
        return hm.L(32.0f) + rect.left + rect.right;
    }

    @Override // vm9
    public final void V(Canvas canvas) {
        zn9 zn9Var = this.a;
        int v0 = brb.v0(zn9Var.D() ? brb.xl : brb.wl, zn9Var.D);
        Paint paint = this.X;
        paint.setColor(v0);
        float f = -zn9Var.S;
        int i = zn9Var.C + zn9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (zn9Var.s) {
            r2 = hm.R1(this.S ? 1.0f : 0.0f, this.R ? 1.0f : 0.0f, zn9Var.t);
        } else if (this.R) {
            r2 = 1.0f;
        }
        float R1 = hm.R1((-1.0f) - (this.M != null ? r8.b.bottom : 0), hm.L(6.0f), r2);
        canvas.drawRect(f, R1, f2, R1 + 1.0f, paint);
    }
}
