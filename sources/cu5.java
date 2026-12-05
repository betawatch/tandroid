// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class cu5 extends AnimatorListenerAdapter {
    public final /* synthetic */ in8 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ u11 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ yg9 e;
    public final /* synthetic */ du5 f;

    public cu5(du5 du5Var, in8 in8Var, float f, u11 u11Var, boolean z, yg9 yg9Var) {
        this.f = du5Var;
        this.a = in8Var;
        this.b = f;
        this.c = u11Var;
        this.d = z;
        this.e = yg9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        dh9 dh9Var;
        du5 du5Var = this.f;
        du5Var.x = null;
        s78 s78Var = new s78(new in8[]{this.a});
        eh9 eh9Var = du5Var.a;
        int currentColor = eh9Var.getCurrentColor();
        float f = this.b * 1.0f;
        s78Var.c = currentColor;
        s78Var.d = f;
        u11 u11Var = this.c;
        s78Var.e = u11Var;
        u11Var.getClass();
        int currentColor2 = u11Var instanceof q11 ? -1 : eh9Var.getCurrentColor();
        u38 painting = eh9Var.getPainting();
        boolean z = this.d;
        painting.c(s78Var, currentColor2, z, null);
        if (z && (dh9Var = eh9Var.a) != null) {
            dh9Var.K();
        }
        yg9 yg9Var = this.e;
        if (yg9Var != null) {
            yg9Var.run();
        }
    }
}
