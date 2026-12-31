// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class io9 extends bo9 {
    public final Paint c0;

    public io9(fp9 fp9Var, Rect rect, int i) {
        super(fp9Var, rect, i);
        this.c0 = new Paint(1);
    }

    @Override // bo9
    public final int J() {
        Rect rect = this.b;
        return dd8.v(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override // bo9
    public final int L() {
        Rect rect = this.b;
        return pm.M(32.0f) + rect.left + rect.right;
    }

    @Override // bo9
    public final void X(Canvas canvas) {
        fp9 fp9Var = this.a;
        int u0 = ave.u0(fp9Var.D() ? ave.pl : ave.ol, fp9Var.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        float f = -fp9Var.S;
        int i = fp9Var.C + fp9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (fp9Var.s) {
            r2 = pm.V1(this.X ? 1.0f : 0.0f, this.W ? 1.0f : 0.0f, fp9Var.t);
        } else if (this.W) {
            r2 = 1.0f;
        }
        float V1 = pm.V1((-1.0f) - (this.R != null ? r8.b.bottom : 0), pm.M(6.0f), r2);
        canvas.drawRect(f, V1, f2, V1 + 1.0f, paint);
    }
}
