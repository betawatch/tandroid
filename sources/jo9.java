// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class jo9 extends bo9 {
    public final Paint c0;

    public jo9(fp9 fp9Var, Rect rect, int i) {
        super(fp9Var, rect, i);
        this.c0 = new Paint(1);
    }

    @Override // bo9
    public final int J() {
        Rect rect = this.b;
        return pm.M(12.0f) + rect.top + rect.bottom;
    }

    @Override // bo9
    public final int L() {
        return pm.M(32.0f);
    }

    @Override // bo9
    public final void X(Canvas canvas) {
        fp9 fp9Var = this.a;
        int i = fp9Var.C;
        int i2 = fp9Var.S;
        int i3 = i + i2 + fp9Var.T;
        Rect rect = this.b;
        int i4 = rect.left;
        int i5 = ((i3 - i4) - rect.right) / 2;
        float f = (((r1 - i5) / 2.0f) - i2) + i4;
        float M = (pm.M(12.0f) - pm.M(1.0f)) / 2.0f;
        int u0 = ave.u0(fp9Var.D() ? ave.fl : ave.el, fp9Var.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        RectF rectF = pm.P;
        rectF.set(f, M, i5 + f, pm.M(1.0f) + M);
        canvas.drawRoundRect(rectF, pm.M(0.5f), pm.M(0.5f), paint);
    }
}
