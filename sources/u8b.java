// default package

import android.app.Activity;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class u8b extends ro8 {
    public final /* synthetic */ e9b G0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u8b(e9b e9bVar, Activity activity, kn0 kn0Var, j20 j20Var) {
        super(activity, kn0Var, j20Var);
        this.G0 = e9bVar;
    }

    @Override // ro8
    public final void a() {
        s5b s5bVar = this.d;
        if (s5bVar != null && !s5bVar.u) {
            if (this.n != null) {
                Matrix matrix = s5bVar.n0;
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

    @Override // ro8
    public final void h() {
        j8b j8bVar;
        e9b e9bVar = this.G0;
        s5b s5bVar = e9bVar.O1;
        if (s5bVar == null || !s5bVar.u || !s5bVar.K || (j8bVar = e9bVar.z1) == null || j8bVar.v0 == null) {
            return;
        }
        for (int i = 0; i < e9bVar.z1.v0.getChildCount(); i++) {
            View childAt = e9bVar.z1.v0.getChildAt(i);
            if (childAt instanceof z47) {
                ((z47) childAt).s();
            }
        }
    }
}
