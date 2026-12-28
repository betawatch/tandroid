// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class js9 extends bs9 {
    public final Paint c0;

    public js9(ft9 ft9Var, Rect rect, int i) {
        super(ft9Var, rect, i);
        this.c0 = new Paint(1);
    }

    @Override // bs9
    public final int J() {
        Rect rect = this.b;
        return nm.M(12.0f) + rect.top + rect.bottom;
    }

    @Override // bs9
    public final int L() {
        return nm.M(32.0f);
    }

    @Override // bs9
    public final void X(Canvas canvas) {
        ft9 ft9Var = this.a;
        int i = ft9Var.C;
        int i2 = ft9Var.S;
        int i3 = i + i2 + ft9Var.T;
        Rect rect = this.b;
        int i4 = rect.left;
        int i5 = ((i3 - i4) - rect.right) / 2;
        float f = (((r1 - i5) / 2.0f) - i2) + i4;
        float M = (nm.M(12.0f) - nm.M(1.0f)) / 2.0f;
        int u0 = aje.u0(ft9Var.D() ? aje.fl : aje.el, ft9Var.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        RectF rectF = nm.P;
        rectF.set(f, M, i5 + f, nm.M(1.0f) + M);
        canvas.drawRoundRect(rectF, nm.M(0.5f), nm.M(0.5f), paint);
    }
}
