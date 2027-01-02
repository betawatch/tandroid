// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kr5 extends AnimatorListenerAdapter {
    public final /* synthetic */ lj8 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ x11 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ db9 e;
    public final /* synthetic */ lr5 f;

    public kr5(lr5 lr5Var, lj8 lj8Var, float f, x11 x11Var, boolean z, db9 db9Var) {
        this.f = lr5Var;
        this.a = lj8Var;
        this.b = f;
        this.c = x11Var;
        this.d = z;
        this.e = db9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ib9 ib9Var;
        lr5 lr5Var = this.f;
        lr5Var.x = null;
        p48 p48Var = new p48(new lj8[]{this.a});
        jb9 jb9Var = lr5Var.a;
        int currentColor = jb9Var.getCurrentColor();
        float f = this.b * 1.0f;
        p48Var.c = currentColor;
        p48Var.d = f;
        x11 x11Var = this.c;
        p48Var.e = x11Var;
        x11Var.getClass();
        int currentColor2 = x11Var instanceof t11 ? -1 : jb9Var.getCurrentColor();
        a18 painting = jb9Var.getPainting();
        boolean z = this.d;
        painting.c(p48Var, currentColor2, z, null);
        if (z && (ib9Var = jb9Var.a) != null) {
            ib9Var.a1();
        }
        db9 db9Var = this.e;
        if (db9Var != null) {
            db9Var.run();
        }
    }
}
