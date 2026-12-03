// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class up9 extends mp9 {
    public final Paint Z;

    public up9(qq9 qq9Var, Rect rect, int i) {
        super(qq9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override // mp9
    public final int J() {
        Rect rect = this.b;
        return ol.M(12.0f) + rect.top + rect.bottom;
    }

    @Override // mp9
    public final int L() {
        return ol.M(32.0f);
    }

    @Override // mp9
    public final void X(Canvas canvas) {
        qq9 qq9Var = this.a;
        int i = qq9Var.C;
        int i2 = qq9Var.S;
        int i3 = i + i2 + qq9Var.T;
        Rect rect = this.b;
        int i4 = rect.left;
        int i5 = ((i3 - i4) - rect.right) / 2;
        float f = (((r1 - i5) / 2.0f) - i2) + i4;
        float M = (ol.M(12.0f) - ol.M(1.0f)) / 2.0f;
        int v0 = wtb.v0(qq9Var.D() ? wtb.nl : wtb.ml, qq9Var.D);
        Paint paint = this.Z;
        paint.setColor(v0);
        RectF rectF = ol.P;
        rectF.set(f, M, i5 + f, ol.M(1.0f) + M);
        canvas.drawRoundRect(rectF, ol.M(0.5f), ol.M(0.5f), paint);
    }
}
