// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class qa8 implements q99 {
    public final /* synthetic */ ob8 a;

    public qa8(ob8 ob8Var) {
        this.a = ob8Var;
    }

    @Override // q99
    public final void k(View view, fa9 fa9Var, boolean z, boolean z2) {
        ob8 ob8Var = this.a;
        if (z) {
            qj.X(ob8Var.w2, ob8Var.v1, 1, new yw1(this, z, fa9Var, view));
        } else {
            ob8Var.f0(new qf7(this, view, fa9Var, z, z2));
        }
    }

    @Override // q99
    public final boolean l() {
        return true;
    }

    @Override // q99
    public final boolean m() {
        return this.a.I0();
    }

    @Override // q99
    public final void p(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        ob8 ob8Var = this.a;
        Paint paint = ob8Var.h2;
        qp qpVar = ob8Var.J1;
        float f4 = -f2;
        float f5 = -f3;
        qpVar.j(f4, f5, ob8Var.getMeasuredWidth() + f4, ob8Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) qpVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, (Paint) qpVar.a);
            canvas.drawRect(rectF, paint);
        }
    }

    @Override // q99
    public final void r() {
        ((yhb) this.a.K1).b(false);
    }

    @Override // q99
    public final boolean u() {
        return false;
    }
}
