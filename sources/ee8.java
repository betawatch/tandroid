// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ee8 implements fd9 {
    public final /* synthetic */ bf8 a;

    public ee8(bf8 bf8Var) {
        this.a = bf8Var;
    }

    @Override // fd9
    public final void m(View view, ud9 ud9Var, boolean z, boolean z2) {
        bf8 bf8Var = this.a;
        if (z) {
            dk.X(bf8Var.d2, bf8Var.c1, 1, new ex1(this, z, ud9Var, view));
        } else {
            bf8Var.X(new ki7(this, view, ud9Var, z, z2));
        }
    }

    @Override // fd9
    public final boolean n() {
        return true;
    }

    @Override // fd9
    public final boolean o() {
        return this.a.A0();
    }

    @Override // fd9
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        bf8 bf8Var = this.a;
        Paint paint = bf8Var.O1;
        eq eqVar = bf8Var.q1;
        float f4 = -f2;
        float f5 = -f3;
        eqVar.j(f4, f5, bf8Var.getMeasuredWidth() + f4, bf8Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) eqVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, (Paint) eqVar.a);
            canvas.drawRect(rectF, paint);
        }
    }

    @Override // fd9
    public final void v() {
        ((xlb) this.a.r1).b(false);
    }

    @Override // fd9
    public final boolean x() {
        return false;
    }
}
