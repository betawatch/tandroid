// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class jl8 implements vk9 {
    public final /* synthetic */ fm8 a;

    public jl8(fm8 fm8Var) {
        this.a = fm8Var;
    }

    @Override // vk9
    public final boolean E0() {
        return false;
    }

    @Override // vk9
    public final boolean S() {
        return this.a.A0();
    }

    @Override // vk9
    public final void o(View view, kl9 kl9Var, boolean z, boolean z2) {
        fm8 fm8Var = this.a;
        if (z) {
            dl.X(fm8Var.g2, fm8Var.f1, 1, new qy1(this, z, kl9Var, view));
        } else {
            fm8Var.X(new zo7(this, view, kl9Var, z, z2));
        }
    }

    @Override // vk9
    public final void r0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        fm8 fm8Var = this.a;
        Paint paint = fm8Var.R1;
        dr drVar = fm8Var.t1;
        float f4 = -f2;
        float f5 = -f3;
        drVar.j(f4, f5, fm8Var.getMeasuredWidth() + f4, fm8Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) drVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, (Paint) drVar.a);
            canvas.drawRect(rectF, paint);
        }
    }

    @Override // vk9
    public final boolean v() {
        return true;
    }

    @Override // vk9
    public final void w0() {
        ((xub) this.a.u1).b(false);
    }
}
