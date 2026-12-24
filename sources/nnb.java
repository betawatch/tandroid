// default package

import android.app.Activity;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class nnb extends cx8 {
    public final /* synthetic */ xnb D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nnb(xnb xnbVar, Activity activity, an0 an0Var, v10 v10Var) {
        super(activity, an0Var, v10Var);
        this.D0 = xnbVar;
    }

    @Override // cx8
    public final void a() {
        hkb hkbVar = this.d;
        if (hkbVar != null && !hkbVar.u) {
            if (this.n != null) {
                Matrix matrix = hkbVar.n0;
                Matrix matrix2 = this.a0;
                matrix2.set(matrix);
                float width = 1.0f / getWidth();
                int i = this.d.k0;
                if (i < 0) {
                    i = this.f;
                }
                float f = width * i;
                float height = 1.0f / getHeight();
                int i2 = this.d.l0;
                if (i2 < 0) {
                    i2 = this.h;
                }
                matrix2.preScale(f, height * i2);
                matrix2.postScale(getWidth() / this.d.i0, getHeight() / this.d.j0);
                Matrix matrix3 = this.k0;
                matrix3.reset();
                this.j0.invert(matrix3);
                this.n.setTransform(matrix2);
                this.n.invalidate();
            }
            invalidate();
        }
        this.D0.h();
    }

    @Override // cx8
    public final void h() {
        bnb bnbVar;
        xnb xnbVar = this.D0;
        hkb hkbVar = xnbVar.L1;
        if (hkbVar == null || !hkbVar.u || !hkbVar.K || (bnbVar = xnbVar.w1) == null || bnbVar.s0 == null) {
            return;
        }
        for (int i = 0; i < xnbVar.w1.s0.getChildCount(); i++) {
            View childAt = xnbVar.w1.s0.getChildAt(i);
            if (childAt instanceof pb7) {
                ((pb7) childAt).s();
            }
        }
    }
}
