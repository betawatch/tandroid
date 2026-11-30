// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ds5 extends AnimatorListenerAdapter {
    public final /* synthetic */ fk8 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ w01 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ yd9 e;
    public final /* synthetic */ es5 f;

    public ds5(es5 es5Var, fk8 fk8Var, float f, w01 w01Var, boolean z, yd9 yd9Var) {
        this.f = es5Var;
        this.a = fk8Var;
        this.b = f;
        this.c = w01Var;
        this.d = z;
        this.e = yd9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        de9 de9Var;
        es5 es5Var = this.f;
        es5Var.x = null;
        o48 o48Var = new o48(new fk8[]{this.a});
        ee9 ee9Var = es5Var.a;
        int currentColor = ee9Var.getCurrentColor();
        float f = this.b * 1.0f;
        o48Var.c = currentColor;
        o48Var.d = f;
        w01 w01Var = this.c;
        o48Var.e = w01Var;
        w01Var.getClass();
        int currentColor2 = w01Var instanceof s01 ? -1 : ee9Var.getCurrentColor();
        r08 painting = ee9Var.getPainting();
        boolean z = this.d;
        painting.c(o48Var, currentColor2, z, null);
        if (z && (de9Var = ee9Var.a) != null) {
            de9Var.x();
        }
        yd9 yd9Var = this.e;
        if (yd9Var != null) {
            yd9Var.run();
        }
    }
}
