// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class k26 extends AnimatorListenerAdapter {
    public final /* synthetic */ ww8 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ t31 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ zq9 e;
    public final /* synthetic */ l26 f;

    public k26(l26 l26Var, ww8 ww8Var, float f, t31 t31Var, boolean z, zq9 zq9Var) {
        this.f = l26Var;
        this.a = ww8Var;
        this.b = f;
        this.c = t31Var;
        this.d = z;
        this.e = zq9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        er9 er9Var;
        l26 l26Var = this.f;
        l26Var.x = null;
        fh8 fh8Var = new fh8(new ww8[]{this.a});
        fr9 fr9Var = l26Var.a;
        int currentColor = fr9Var.getCurrentColor();
        float f = this.b * 1.0f;
        fh8Var.c = currentColor;
        fh8Var.d = f;
        t31 t31Var = this.c;
        fh8Var.e = t31Var;
        t31Var.getClass();
        int currentColor2 = t31Var instanceof p31 ? -1 : fr9Var.getCurrentColor();
        hd8 painting = fr9Var.getPainting();
        boolean z = this.d;
        painting.c(fh8Var, currentColor2, z, null);
        if (z && (er9Var = fr9Var.a) != null) {
            er9Var.j0();
        }
        zq9 zq9Var = this.e;
        if (zq9Var != null) {
            zq9Var.run();
        }
    }
}
