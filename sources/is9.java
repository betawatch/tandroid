// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class is9 extends bs9 {
    public final Paint c0;

    public is9(ft9 ft9Var, Rect rect, int i) {
        super(ft9Var, rect, i);
        this.c0 = new Paint(1);
    }

    @Override // bs9
    public final int J() {
        Rect rect = this.b;
        return g59.v(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override // bs9
    public final int L() {
        Rect rect = this.b;
        return nm.M(32.0f) + rect.left + rect.right;
    }

    @Override // bs9
    public final void X(Canvas canvas) {
        ft9 ft9Var = this.a;
        int u0 = aje.u0(ft9Var.D() ? aje.pl : aje.ol, ft9Var.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        float f = -ft9Var.S;
        int i = ft9Var.C + ft9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (ft9Var.s) {
            r2 = nm.V1(this.X ? 1.0f : 0.0f, this.W ? 1.0f : 0.0f, ft9Var.t);
        } else if (this.W) {
            r2 = 1.0f;
        }
        float V1 = nm.V1((-1.0f) - (this.R != null ? r8.b.bottom : 0), nm.M(6.0f), r2);
        canvas.drawRect(f, V1, f2, V1 + 1.0f, paint);
    }
}
