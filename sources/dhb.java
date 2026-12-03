// default package

import android.app.Activity;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class dhb extends tr8 {
    public final /* synthetic */ ohb D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dhb(ohb ohbVar, Activity activity, rm0 rm0Var, m10 m10Var) {
        super(activity, rm0Var, m10Var);
        this.D0 = ohbVar;
    }

    @Override // tr8
    public final void a() {
        wdb wdbVar = this.d;
        if (wdbVar != null && !wdbVar.u) {
            if (this.n != null) {
                Matrix matrix = wdbVar.n0;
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

    @Override // tr8
    public final void h() {
        sgb sgbVar;
        ohb ohbVar = this.D0;
        wdb wdbVar = ohbVar.L1;
        if (wdbVar == null || !wdbVar.u || !wdbVar.K || (sgbVar = ohbVar.w1) == null || sgbVar.L0 == null) {
            return;
        }
        for (int i = 0; i < ohbVar.w1.L0.getChildCount(); i++) {
            View childAt = ohbVar.w1.L0.getChildAt(i);
            if (childAt instanceof e87) {
                ((e87) childAt).s();
            }
        }
    }
}
