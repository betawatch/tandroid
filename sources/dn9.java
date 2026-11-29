// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class dn9 extends vm9 {
    public final Paint X;

    public dn9(zn9 zn9Var, Rect rect, int i) {
        super(zn9Var, rect, i);
        this.X = new Paint(1);
    }

    @Override // vm9
    public final int H() {
        Rect rect = this.b;
        return hm.L(12.0f) + rect.top + rect.bottom;
    }

    @Override // vm9
    public final int J() {
        return hm.L(32.0f);
    }

    @Override // vm9
    public final void V(Canvas canvas) {
        zn9 zn9Var = this.a;
        int i = zn9Var.C;
        int i2 = zn9Var.S;
        int i3 = i + i2 + zn9Var.T;
        Rect rect = this.b;
        int i4 = rect.left;
        int i5 = ((i3 - i4) - rect.right) / 2;
        float f = (((r1 - i5) / 2.0f) - i2) + i4;
        float L = (hm.L(12.0f) - hm.L(1.0f)) / 2.0f;
        int v0 = brb.v0(zn9Var.D() ? brb.nl : brb.ml, zn9Var.D);
        Paint paint = this.X;
        paint.setColor(v0);
        RectF rectF = hm.P;
        rectF.set(f, L, i5 + f, hm.L(1.0f) + L);
        canvas.drawRoundRect(rectF, hm.L(0.5f), hm.L(0.5f), paint);
    }
}
