// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bu9 extends tt9 {
    public final Paint c0;

    public bu9(xu9 xu9Var, Rect rect, int i) {
        super(xu9Var, rect, i);
        this.c0 = new Paint(1);
    }

    @Override // tt9
    public final int J() {
        Rect rect = this.b;
        return nm.M(12.0f) + rect.top + rect.bottom;
    }

    @Override // tt9
    public final int L() {
        return nm.M(32.0f);
    }

    @Override // tt9
    public final void X(Canvas canvas) {
        xu9 xu9Var = this.a;
        int i = xu9Var.C;
        int i2 = xu9Var.S;
        int i3 = i + i2 + xu9Var.T;
        Rect rect = this.b;
        int i4 = rect.left;
        int i5 = ((i3 - i4) - rect.right) / 2;
        float f = (((r1 - i5) / 2.0f) - i2) + i4;
        float M = (nm.M(12.0f) - nm.M(1.0f)) / 2.0f;
        int u0 = yle.u0(xu9Var.D() ? yle.fl : yle.el, xu9Var.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        RectF rectF = nm.P;
        rectF.set(f, M, i5 + f, nm.M(1.0f) + M);
        canvas.drawRoundRect(rectF, nm.M(0.5f), nm.M(0.5f), paint);
    }
}
