// default package

import android.app.Activity;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class cub extends n29 {
    public final /* synthetic */ nub G0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cub(nub nubVar, Activity activity, po0 po0Var, e30 e30Var) {
        super(activity, po0Var, e30Var);
        this.G0 = nubVar;
    }

    @Override // n29
    public final void a() {
        vqb vqbVar = this.d;
        if (vqbVar != null && !vqbVar.u) {
            if (this.n != null) {
                Matrix matrix = vqbVar.n0;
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

    @Override // n29
    public final void h() {
        rtb rtbVar;
        nub nubVar = this.G0;
        vqb vqbVar = nubVar.O1;
        if (vqbVar == null || !vqbVar.u || !vqbVar.K || (rtbVar = nubVar.z1) == null || rtbVar.v0 == null) {
            return;
        }
        for (int i = 0; i < nubVar.z1.v0.getChildCount(); i++) {
            View childAt = nubVar.z1.v0.getChildAt(i);
            if (childAt instanceof rg7) {
                ((rg7) childAt).s();
            }
        }
    }
}
