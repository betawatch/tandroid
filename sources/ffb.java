// default package

import android.app.Activity;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class ffb extends zp8 {
    public final /* synthetic */ qfb D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ffb(qfb qfbVar, Activity activity, tl0 tl0Var, n00 n00Var) {
        super(activity, tl0Var, n00Var);
        this.D0 = qfbVar;
    }

    @Override // zp8
    public final void a() {
        zbb zbbVar = this.d;
        if (zbbVar != null && !zbbVar.u) {
            if (this.n != null) {
                Matrix matrix = zbbVar.n0;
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

    @Override // zp8
    public final void h() {
        ueb uebVar;
        qfb qfbVar = this.D0;
        zbb zbbVar = qfbVar.L1;
        if (zbbVar == null || !zbbVar.u || !zbbVar.K || (uebVar = qfbVar.w1) == null || uebVar.H0 == null) {
            return;
        }
        for (int i = 0; i < qfbVar.w1.H0.getChildCount(); i++) {
            View childAt = qfbVar.w1.H0.getChildAt(i);
            if (childAt instanceof k67) {
                ((k67) childAt).s();
            }
        }
    }
}
