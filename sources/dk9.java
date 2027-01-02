// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dk9 extends wj9 {
    public final Paint c0;

    public dk9(al9 al9Var, Rect rect, int i) {
        super(al9Var, rect, i);
        this.c0 = new Paint(1);
    }

    @Override // wj9
    public final int J() {
        Rect rect = this.b;
        return s98.u(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override // wj9
    public final int L() {
        Rect rect = this.b;
        return pm.M(32.0f) + rect.left + rect.right;
    }

    @Override // wj9
    public final void X(Canvas canvas) {
        al9 al9Var = this.a;
        int u0 = eve.u0(al9Var.D() ? eve.pl : eve.ol, al9Var.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        float f = -al9Var.S;
        int i = al9Var.C + al9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (al9Var.s) {
            r2 = pm.V1(this.X ? 1.0f : 0.0f, this.W ? 1.0f : 0.0f, al9Var.t);
        } else if (this.W) {
            r2 = 1.0f;
        }
        float V1 = pm.V1((-1.0f) - (this.R != null ? r8.b.bottom : 0), pm.M(6.0f), r2);
        canvas.drawRect(f, V1, f2, V1 + 1.0f, paint);
    }
}
