// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class au9 extends tt9 {
    public final Paint c0;

    public au9(xu9 xu9Var, Rect rect, int i) {
        super(xu9Var, rect, i);
        this.c0 = new Paint(1);
    }

    @Override // tt9
    public final int J() {
        Rect rect = this.b;
        return y69.v(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override // tt9
    public final int L() {
        Rect rect = this.b;
        return nm.M(32.0f) + rect.left + rect.right;
    }

    @Override // tt9
    public final void X(Canvas canvas) {
        xu9 xu9Var = this.a;
        int u0 = yle.u0(xu9Var.D() ? yle.pl : yle.ol, xu9Var.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        float f = -xu9Var.S;
        int i = xu9Var.C + xu9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (xu9Var.s) {
            r2 = nm.V1(this.X ? 1.0f : 0.0f, this.W ? 1.0f : 0.0f, xu9Var.t);
        } else if (this.W) {
            r2 = 1.0f;
        }
        float V1 = nm.V1((-1.0f) - (this.R != null ? r8.b.bottom : 0), nm.M(6.0f), r2);
        canvas.drawRect(f, V1, f2, V1 + 1.0f, paint);
    }
}
