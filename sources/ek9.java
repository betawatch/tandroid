// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ek9 extends wj9 {
    public final Paint c0;

    public ek9(al9 al9Var, Rect rect, int i) {
        super(al9Var, rect, i);
        this.c0 = new Paint(1);
    }

    @Override // wj9
    public final int J() {
        Rect rect = this.b;
        return pm.M(12.0f) + rect.top + rect.bottom;
    }

    @Override // wj9
    public final int L() {
        return pm.M(32.0f);
    }

    @Override // wj9
    public final void X(Canvas canvas) {
        al9 al9Var = this.a;
        int i = al9Var.C;
        int i2 = al9Var.S;
        int i3 = i + i2 + al9Var.T;
        Rect rect = this.b;
        int i4 = rect.left;
        int i5 = ((i3 - i4) - rect.right) / 2;
        float f = (((r1 - i5) / 2.0f) - i2) + i4;
        float M = (pm.M(12.0f) - pm.M(1.0f)) / 2.0f;
        int u0 = eve.u0(al9Var.D() ? eve.fl : eve.el, al9Var.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        RectF rectF = pm.P;
        rectF.set(f, M, i5 + f, pm.M(1.0f) + M);
        canvas.drawRoundRect(rectF, pm.M(0.5f), pm.M(0.5f), paint);
    }
}
