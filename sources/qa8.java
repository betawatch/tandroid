// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class qa8 implements r99 {
    public final /* synthetic */ ob8 a;

    public qa8(ob8 ob8Var) {
        this.a = ob8Var;
    }

    @Override // r99
    public final void k(View view, ga9 ga9Var, boolean z, boolean z2) {
        ob8 ob8Var = this.a;
        if (z) {
            rj.X(ob8Var.w2, ob8Var.v1, 1, new zw1(this, z, ga9Var, view));
        } else {
            ob8Var.f0(new rf7(this, view, ga9Var, z, z2));
        }
    }

    @Override // r99
    public final boolean l() {
        return true;
    }

    @Override // r99
    public final boolean m() {
        return this.a.I0();
    }

    @Override // r99
    public final void p(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        ob8 ob8Var = this.a;
        Paint paint = ob8Var.h2;
        rp rpVar = ob8Var.J1;
        float f4 = -f2;
        float f5 = -f3;
        rpVar.j(f4, f5, ob8Var.getMeasuredWidth() + f4, ob8Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) rpVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, (Paint) rpVar.a);
            canvas.drawRect(rectF, paint);
        }
    }

    @Override // r99
    public final void r() {
        ((yhb) this.a.K1).b(false);
    }

    @Override // r99
    public final boolean u() {
        return false;
    }
}
