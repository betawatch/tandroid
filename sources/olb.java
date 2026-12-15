// default package

import android.app.Activity;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class olb extends mv8 {
    public final /* synthetic */ zlb D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public olb(zlb zlbVar, Activity activity, cn0 cn0Var, v10 v10Var) {
        super(activity, cn0Var, v10Var);
        this.D0 = zlbVar;
    }

    @Override // mv8
    public final void a() {
        iib iibVar = this.d;
        if (iibVar != null && !iibVar.u) {
            if (this.n != null) {
                Matrix matrix = iibVar.n0;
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

    @Override // mv8
    public final void h() {
        dlb dlbVar;
        zlb zlbVar = this.D0;
        iib iibVar = zlbVar.L1;
        if (iibVar == null || !iibVar.u || !iibVar.K || (dlbVar = zlbVar.w1) == null || dlbVar.s0 == null) {
            return;
        }
        for (int i = 0; i < zlbVar.w1.s0.getChildCount(); i++) {
            View childAt = zlbVar.w1.s0.getChildAt(i);
            if (childAt instanceof na7) {
                ((na7) childAt).s();
            }
        }
    }
}
