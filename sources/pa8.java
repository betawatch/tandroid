// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class pa8 implements p99 {
    public final /* synthetic */ nb8 a;

    public pa8(nb8 nb8Var) {
        this.a = nb8Var;
    }

    @Override // p99
    public final void k(View view, ea9 ea9Var, boolean z, boolean z2) {
        nb8 nb8Var = this.a;
        if (z) {
            qj.X(nb8Var.w2, nb8Var.v1, 1, new yw1(this, z, ea9Var, view));
        } else {
            nb8Var.f0(new pf7(this, view, ea9Var, z, z2));
        }
    }

    @Override // p99
    public final boolean l() {
        return true;
    }

    @Override // p99
    public final boolean m() {
        return this.a.I0();
    }

    @Override // p99
    public final void p(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        nb8 nb8Var = this.a;
        Paint paint = nb8Var.h2;
        qp qpVar = nb8Var.J1;
        float f4 = -f2;
        float f5 = -f3;
        qpVar.j(f4, f5, nb8Var.getMeasuredWidth() + f4, nb8Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) qpVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, (Paint) qpVar.a);
            canvas.drawRect(rectF, paint);
        }
    }

    @Override // p99
    public final void r() {
        ((xhb) this.a.K1).b(false);
    }

    @Override // p99
    public final boolean u() {
        return false;
    }
}
