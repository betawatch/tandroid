// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class kr9 extends cr9 {
    public final Paint Z;

    public kr9(gs9 gs9Var, Rect rect, int i) {
        super(gs9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override // cr9
    public final int J() {
        Rect rect = this.b;
        return ul.M(12.0f) + rect.top + rect.bottom;
    }

    @Override // cr9
    public final int L() {
        return ul.M(32.0f);
    }

    @Override // cr9
    public final void X(Canvas canvas) {
        gs9 gs9Var = this.a;
        int i = gs9Var.C;
        int i2 = gs9Var.S;
        int i3 = i + i2 + gs9Var.T;
        Rect rect = this.b;
        int i4 = rect.left;
        int i5 = ((i3 - i4) - rect.right) / 2;
        float f = (((r1 - i5) / 2.0f) - i2) + i4;
        float M = (ul.M(12.0f) - ul.M(1.0f)) / 2.0f;
        int w0 = svb.w0(gs9Var.D() ? svb.ll : svb.kl, gs9Var.D);
        Paint paint = this.Z;
        paint.setColor(w0);
        RectF rectF = ul.P;
        rectF.set(f, M, i5 + f, ul.M(1.0f) + M);
        canvas.drawRoundRect(rectF, ul.M(0.5f), ul.M(0.5f), paint);
    }
}
