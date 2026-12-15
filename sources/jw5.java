// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jw5 extends AnimatorListenerAdapter {
    public final /* synthetic */ pp8 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ e21 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ij9 e;
    public final /* synthetic */ kw5 f;

    public jw5(kw5 kw5Var, pp8 pp8Var, float f, e21 e21Var, boolean z, ij9 ij9Var) {
        this.f = kw5Var;
        this.a = pp8Var;
        this.b = f;
        this.c = e21Var;
        this.d = z;
        this.e = ij9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        nj9 nj9Var;
        kw5 kw5Var = this.f;
        kw5Var.x = null;
        z98 z98Var = new z98(new pp8[]{this.a});
        oj9 oj9Var = kw5Var.a;
        int currentColor = oj9Var.getCurrentColor();
        float f = this.b * 1.0f;
        z98Var.c = currentColor;
        z98Var.d = f;
        e21 e21Var = this.c;
        z98Var.e = e21Var;
        e21Var.getClass();
        int currentColor2 = e21Var instanceof a21 ? -1 : oj9Var.getCurrentColor();
        b68 painting = oj9Var.getPainting();
        boolean z = this.d;
        painting.c(z98Var, currentColor2, z, null);
        if (z && (nj9Var = oj9Var.a) != null) {
            nj9Var.Y();
        }
        ij9 ij9Var = this.e;
        if (ij9Var != null) {
            ij9Var.run();
        }
    }
}
