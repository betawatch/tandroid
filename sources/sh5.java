// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class sh5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ th5 c;

    public /* synthetic */ sh5(th5 th5Var, boolean z, byte b) {
        this.a = b;
        this.c = th5Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        vv1 vv1Var;
        eu euVar;
        byte b = this.a;
        boolean z = this.b;
        th5 th5Var = this.c;
        switch (b) {
            case 0:
                f = z ? 1.0f : 0.0f;
                th5Var.x = f;
                th5Var.e.setTranslationY(f * gl.M(48.0f));
                th5Var.e.setPadding(0, 0, 0, (int) (th5Var.x * gl.M(48.0f)));
                break;
            default:
                f = z ? 1.0f : 0.0f;
                th5Var.F = f;
                th5Var.n.setScaleX(gl.S1(0.95f, 1.0f, f));
                th5Var.n.setScaleY(gl.S1(0.95f, 1.0f, th5Var.F));
                wr1 wr1Var = th5Var.f;
                if (wr1Var != null && (vv1Var = wr1Var.a) != null && (euVar = vv1Var.a4) != null) {
                    euVar.setScaleX(gl.S1(1.0f, 0.95f, th5Var.F));
                    th5Var.f.a.a4.setScaleY(gl.S1(1.0f, 0.95f, th5Var.F));
                }
                th5Var.h.setAlpha(th5Var.F);
                if (!z) {
                    th5Var.h.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
