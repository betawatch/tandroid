// default package

import android.app.Activity;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class jub extends s29 {
    public final /* synthetic */ uub G0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jub(uub uubVar, Activity activity, so0 so0Var, g30 g30Var) {
        super(activity, so0Var, g30Var);
        this.G0 = uubVar;
    }

    @Override // s29
    public final void a() {
        crb crbVar = this.d;
        if (crbVar != null && !crbVar.u) {
            if (this.n != null) {
                Matrix matrix = crbVar.n0;
                Matrix matrix2 = this.d0;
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
                Matrix matrix3 = this.n0;
                matrix3.reset();
                this.m0.invert(matrix3);
                this.n.setTransform(matrix2);
                this.n.invalidate();
            }
            invalidate();
        }
        this.G0.h();
    }

    @Override // s29
    public final void h() {
        ytb ytbVar;
        uub uubVar = this.G0;
        crb crbVar = uubVar.O1;
        if (crbVar == null || !crbVar.u || !crbVar.K || (ytbVar = uubVar.z1) == null || ytbVar.v0 == null) {
            return;
        }
        for (int i = 0; i < uubVar.z1.v0.getChildCount(); i++) {
            View childAt = uubVar.z1.v0.getChildAt(i);
            if (childAt instanceof ah7) {
                ((ah7) childAt).s();
            }
        }
    }
}
