// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ao9 extends sn9 {
    public final Paint Z;

    public ao9(wo9 wo9Var, Rect rect, int i) {
        super(wo9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override // sn9
    public final int J() {
        Rect rect = this.b;
        return hl.M(12.0f) + rect.top + rect.bottom;
    }

    @Override // sn9
    public final int L() {
        return hl.M(32.0f);
    }

    @Override // sn9
    public final void X(Canvas canvas) {
        wo9 wo9Var = this.a;
        int i = wo9Var.C;
        int i2 = wo9Var.S;
        int i3 = i + i2 + wo9Var.T;
        Rect rect = this.b;
        int i4 = rect.left;
        int i5 = ((i3 - i4) - rect.right) / 2;
        float f = (((r1 - i5) / 2.0f) - i2) + i4;
        float M = (hl.M(12.0f) - hl.M(1.0f)) / 2.0f;
        int v0 = xrb.v0(wo9Var.D() ? xrb.nl : xrb.ml, wo9Var.D);
        Paint paint = this.Z;
        paint.setColor(v0);
        RectF rectF = hl.P;
        rectF.set(f, M, i5 + f, hl.M(1.0f) + M);
        canvas.drawRoundRect(rectF, hl.M(0.5f), hl.M(0.5f), paint);
    }
}
