// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class p78 implements p69 {
    public final /* synthetic */ m88 a;

    public p78(m88 m88Var) {
        this.a = m88Var;
    }

    @Override // p69
    public final void a(View view, e79 e79Var, boolean z, boolean z2) {
        m88 m88Var = this.a;
        if (z) {
            ij.X(m88Var.m2, m88Var.l1, 1, new zv1(this, z, e79Var, view));
        } else {
            m88Var.d0(new tc7(this, view, e79Var, z, z2));
        }
    }

    @Override // p69
    public final boolean b() {
        return true;
    }

    @Override // p69
    public final boolean c() {
        return this.a.G0();
    }

    @Override // p69
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        m88 m88Var = this.a;
        Paint paint = m88Var.X1;
        ep epVar = m88Var.z1;
        float f4 = -f2;
        float f5 = -f3;
        epVar.i(f4, f5, m88Var.getMeasuredWidth() + f4, m88Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) epVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, (Paint) epVar.a);
            canvas.drawRect(rectF, paint);
        }
    }

    @Override // p69
    public final void k() {
        ((teb) this.a.A1).b(false);
    }

    @Override // p69
    public final boolean n() {
        return false;
    }
}
