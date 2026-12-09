// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ld8 implements mc9 {
    public final /* synthetic */ ie8 a;

    public ld8(ie8 ie8Var) {
        this.a = ie8Var;
    }

    @Override // mc9
    public final void m(View view, bd9 bd9Var, boolean z, boolean z2) {
        ie8 ie8Var = this.a;
        if (z) {
            dk.X(ie8Var.c2, ie8Var.b1, 1, new hx1(this, z, bd9Var, view));
        } else {
            ie8Var.X(new nh7(this, view, bd9Var, z, z2));
        }
    }

    @Override // mc9
    public final boolean n() {
        return true;
    }

    @Override // mc9
    public final boolean o() {
        return this.a.A0();
    }

    @Override // mc9
    public final void r(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        ie8 ie8Var = this.a;
        Paint paint = ie8Var.N1;
        dq dqVar = ie8Var.p1;
        float f4 = -f2;
        float f5 = -f3;
        dqVar.j(f4, f5, ie8Var.getMeasuredWidth() + f4, ie8Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) dqVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, (Paint) dqVar.a);
            canvas.drawRect(rectF, paint);
        }
    }

    @Override // mc9
    public final void s() {
        ((qkb) this.a.q1).b(false);
    }

    @Override // mc9
    public final boolean t() {
        return false;
    }
}
