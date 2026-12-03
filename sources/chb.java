// default package

import android.app.Activity;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class chb extends sr8 {
    public final /* synthetic */ nhb D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public chb(nhb nhbVar, Activity activity, qm0 qm0Var, l10 l10Var) {
        super(activity, qm0Var, l10Var);
        this.D0 = nhbVar;
    }

    @Override // sr8
    public final void a() {
        vdb vdbVar = this.d;
        if (vdbVar != null && !vdbVar.u) {
            if (this.n != null) {
                Matrix matrix = vdbVar.n0;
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

    @Override // sr8
    public final void h() {
        rgb rgbVar;
        nhb nhbVar = this.D0;
        vdb vdbVar = nhbVar.L1;
        if (vdbVar == null || !vdbVar.u || !vdbVar.K || (rgbVar = nhbVar.w1) == null || rgbVar.L0 == null) {
            return;
        }
        for (int i = 0; i < nhbVar.w1.L0.getChildCount(); i++) {
            View childAt = nhbVar.w1.L0.getChildAt(i);
            if (childAt instanceof c87) {
                ((c87) childAt).s();
            }
        }
    }
}
