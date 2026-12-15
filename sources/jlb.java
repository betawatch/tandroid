// default package

import android.app.Activity;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class jlb extends jv8 {
    public final /* synthetic */ ulb D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jlb(ulb ulbVar, Activity activity, cn0 cn0Var, v10 v10Var) {
        super(activity, cn0Var, v10Var);
        this.D0 = ulbVar;
    }

    @Override // jv8
    public final void a() {
        dib dibVar = this.d;
        if (dibVar != null && !dibVar.u) {
            if (this.n != null) {
                Matrix matrix = dibVar.n0;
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

    @Override // jv8
    public final void h() {
        ykb ykbVar;
        ulb ulbVar = this.D0;
        dib dibVar = ulbVar.L1;
        if (dibVar == null || !dibVar.u || !dibVar.K || (ykbVar = ulbVar.w1) == null || ykbVar.s0 == null) {
            return;
        }
        for (int i = 0; i < ulbVar.w1.s0.getChildCount(); i++) {
            View childAt = ulbVar.w1.s0.getChildAt(i);
            if (childAt instanceof ka7) {
                ((ka7) childAt).s();
            }
        }
    }
}
