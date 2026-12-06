// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ju5 extends AnimatorListenerAdapter {
    public final /* synthetic */ pn8 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ z11 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ jh9 e;
    public final /* synthetic */ ku5 f;

    public ju5(ku5 ku5Var, pn8 pn8Var, float f, z11 z11Var, boolean z, jh9 jh9Var) {
        this.f = ku5Var;
        this.a = pn8Var;
        this.b = f;
        this.c = z11Var;
        this.d = z;
        this.e = jh9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        oh9 oh9Var;
        ku5 ku5Var = this.f;
        ku5Var.x = null;
        z78 z78Var = new z78(new pn8[]{this.a});
        ph9 ph9Var = ku5Var.a;
        int currentColor = ph9Var.getCurrentColor();
        float f = this.b * 1.0f;
        z78Var.c = currentColor;
        z78Var.d = f;
        z11 z11Var = this.c;
        z78Var.e = z11Var;
        z11Var.getClass();
        int currentColor2 = z11Var instanceof v11 ? -1 : ph9Var.getCurrentColor();
        a48 painting = ph9Var.getPainting();
        boolean z = this.d;
        painting.c(z78Var, currentColor2, z, null);
        if (z && (oh9Var = ph9Var.a) != null) {
            oh9Var.J();
        }
        jh9 jh9Var = this.e;
        if (jh9Var != null) {
            jh9Var.run();
        }
    }
}
