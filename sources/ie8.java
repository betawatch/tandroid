// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ie8 implements jd9 {
    public final /* synthetic */ ff8 a;

    public ie8(ff8 ff8Var) {
        this.a = ff8Var;
    }

    @Override // jd9
    public final void m(View view, yd9 yd9Var, boolean z, boolean z2) {
        ff8 ff8Var = this.a;
        if (z) {
            dk.X(ff8Var.d2, ff8Var.c1, 1, new ex1(this, z, yd9Var, view));
        } else {
            ff8Var.X(new oi7(this, view, yd9Var, z, z2));
        }
    }

    @Override // jd9
    public final boolean n() {
        return true;
    }

    @Override // jd9
    public final boolean o() {
        return this.a.A0();
    }

    @Override // jd9
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        ff8 ff8Var = this.a;
        Paint paint = ff8Var.O1;
        eq eqVar = ff8Var.q1;
        float f4 = -f2;
        float f5 = -f3;
        eqVar.j(f4, f5, ff8Var.getMeasuredWidth() + f4, ff8Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) eqVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, (Paint) eqVar.a);
            canvas.drawRect(rectF, paint);
        }
    }

    @Override // jd9
    public final void u() {
        ((hmb) this.a.r1).b(false);
    }

    @Override // jd9
    public final boolean y() {
        return false;
    }
}
