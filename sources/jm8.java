// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class jm8 implements ul9 {
    public final /* synthetic */ fn8 a;

    public jm8(fn8 fn8Var) {
        this.a = fn8Var;
    }

    @Override // ul9
    public final boolean F0() {
        return false;
    }

    @Override // ul9
    public final boolean S() {
        return this.a.A0();
    }

    @Override // ul9
    public final void o(View view, jm9 jm9Var, boolean z, boolean z2) {
        fn8 fn8Var = this.a;
        if (z) {
            dl.X(fn8Var.g2, fn8Var.f1, 1, new ry1(this, z, jm9Var, view));
        } else {
            fn8Var.X(new np7(this, view, jm9Var, z, z2));
        }
    }

    @Override // ul9
    public final void s0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        fn8 fn8Var = this.a;
        Paint paint = fn8Var.R1;
        dr drVar = fn8Var.t1;
        float f4 = -f2;
        float f5 = -f3;
        drVar.j(f4, f5, fn8Var.getMeasuredWidth() + f4, fn8Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) drVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, (Paint) drVar.a);
            canvas.drawRect(rectF, paint);
        }
    }

    @Override // ul9
    public final boolean v() {
        return true;
    }

    @Override // ul9
    public final void x0() {
        ((vvb) this.a.u1).b(false);
    }
}
