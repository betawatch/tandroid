// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bl8 implements gk9 {
    public final /* synthetic */ xl8 a;

    public bl8(xl8 xl8Var) {
        this.a = xl8Var;
    }

    @Override // gk9
    public final boolean A() {
        return true;
    }

    @Override // gk9
    public final boolean E() {
        return this.a.A0();
    }

    @Override // gk9
    public final void K(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        xl8 xl8Var = this.a;
        Paint paint = xl8Var.R1;
        fq fqVar = xl8Var.t1;
        float f4 = -f2;
        float f5 = -f3;
        fqVar.j(f4, f5, xl8Var.getMeasuredWidth() + f4, xl8Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) fqVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, (Paint) fqVar.a);
            canvas.drawRect(rectF, paint);
        }
    }

    @Override // gk9
    public final void O() {
        ((bub) this.a.u1).b(false);
    }

    @Override // gk9
    public final boolean S() {
        return false;
    }

    @Override // gk9
    public final void z(View view, vk9 vk9Var, boolean z, boolean z2) {
        xl8 xl8Var = this.a;
        if (z) {
            ek.X(xl8Var.g2, xl8Var.f1, 1, new ay1(this, z, vk9Var, view));
        } else {
            xl8Var.X(new ho7(this, view, vk9Var, z, z2));
        }
    }
}
