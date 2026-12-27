// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class e26 extends AnimatorListenerAdapter {
    public final /* synthetic */ rw8 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ o31 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ uq9 e;
    public final /* synthetic */ f26 f;

    public e26(f26 f26Var, rw8 rw8Var, float f, o31 o31Var, boolean z, uq9 uq9Var) {
        this.f = f26Var;
        this.a = rw8Var;
        this.b = f;
        this.c = o31Var;
        this.d = z;
        this.e = uq9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        zq9 zq9Var;
        f26 f26Var = this.f;
        f26Var.x = null;
        ah8 ah8Var = new ah8(new rw8[]{this.a});
        ar9 ar9Var = f26Var.a;
        int currentColor = ar9Var.getCurrentColor();
        float f = this.b * 1.0f;
        ah8Var.c = currentColor;
        ah8Var.d = f;
        o31 o31Var = this.c;
        ah8Var.e = o31Var;
        o31Var.getClass();
        int currentColor2 = o31Var instanceof k31 ? -1 : ar9Var.getCurrentColor();
        cd8 painting = ar9Var.getPainting();
        boolean z = this.d;
        painting.c(ah8Var, currentColor2, z, null);
        if (z && (zq9Var = ar9Var.a) != null) {
            zq9Var.C0();
        }
        uq9 uq9Var = this.e;
        if (uq9Var != null) {
            uq9Var.run();
        }
    }
}
