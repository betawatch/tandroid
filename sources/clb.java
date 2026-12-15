// default package

import android.app.Activity;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class clb extends gv8 {
    public final /* synthetic */ nlb D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public clb(nlb nlbVar, Activity activity, cn0 cn0Var, v10 v10Var) {
        super(activity, cn0Var, v10Var);
        this.D0 = nlbVar;
    }

    @Override // gv8
    public final void a() {
        whb whbVar = this.d;
        if (whbVar != null && !whbVar.u) {
            if (this.n != null) {
                Matrix matrix = whbVar.n0;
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

    @Override // gv8
    public final void h() {
        rkb rkbVar;
        nlb nlbVar = this.D0;
        whb whbVar = nlbVar.L1;
        if (whbVar == null || !whbVar.u || !whbVar.K || (rkbVar = nlbVar.w1) == null || rkbVar.s0 == null) {
            return;
        }
        for (int i = 0; i < nlbVar.w1.s0.getChildCount(); i++) {
            View childAt = nlbVar.w1.s0.getChildAt(i);
            if (childAt instanceof ha7) {
                ((ha7) childAt).s();
            }
        }
    }
}
