// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gc8 implements hb9 {
    public final /* synthetic */ dd8 a;

    public gc8(dd8 dd8Var) {
        this.a = dd8Var;
    }

    @Override // hb9
    public final boolean E() {
        return false;
    }

    @Override // hb9
    public final void p(View view, wb9 wb9Var, boolean z, boolean z2) {
        dd8 dd8Var = this.a;
        if (z) {
            xj.X(dd8Var.c2, dd8Var.b1, 1, new dx1(this, z, wb9Var, view));
        } else {
            dd8Var.X(new hg7(this, view, wb9Var, z, z2));
        }
    }

    @Override // hb9
    public final boolean r() {
        return true;
    }

    @Override // hb9
    public final boolean s() {
        return this.a.A0();
    }

    @Override // hb9
    public final void v(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        dd8 dd8Var = this.a;
        Paint paint = dd8Var.N1;
        wp wpVar = dd8Var.p1;
        float f4 = -f2;
        float f5 = -f3;
        wpVar.j(f4, f5, dd8Var.getMeasuredWidth() + f4, dd8Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) wpVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, (Paint) wpVar.a);
            canvas.drawRect(rectF, paint);
        }
    }

    @Override // hb9
    public final void z() {
        ((ujb) this.a.q1).b(false);
    }
}
