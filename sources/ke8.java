// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ke8 implements ld9 {
    public final /* synthetic */ hf8 a;

    public ke8(hf8 hf8Var) {
        this.a = hf8Var;
    }

    @Override // ld9
    public final void m(View view, ae9 ae9Var, boolean z, boolean z2) {
        hf8 hf8Var = this.a;
        if (z) {
            dk.X(hf8Var.d2, hf8Var.c1, 1, new ex1(this, z, ae9Var, view));
        } else {
            hf8Var.X(new qi7(this, view, ae9Var, z, z2));
        }
    }

    @Override // ld9
    public final boolean n() {
        return true;
    }

    @Override // ld9
    public final boolean o() {
        return this.a.A0();
    }

    @Override // ld9
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        hf8 hf8Var = this.a;
        Paint paint = hf8Var.O1;
        eq eqVar = hf8Var.q1;
        float f4 = -f2;
        float f5 = -f3;
        eqVar.j(f4, f5, hf8Var.getMeasuredWidth() + f4, hf8Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) eqVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, (Paint) eqVar.a);
            canvas.drawRect(rectF, paint);
        }
    }

    @Override // ld9
    public final void u() {
        ((jmb) this.a.r1).b(false);
    }

    @Override // ld9
    public final boolean y() {
        return false;
    }
}
