// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hl5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ il5 c;

    public /* synthetic */ hl5(il5 il5Var, boolean z, byte b) {
        this.a = b;
        this.c = il5Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        vh1 vh1Var;
        ov ovVar;
        byte b = this.a;
        boolean z = this.b;
        il5 il5Var = this.c;
        switch (b) {
            case 0:
                f = z ? 1.0f : 0.0f;
                il5Var.x = f;
                il5Var.e.setTranslationY(f * nm.M(48.0f));
                il5Var.e.setPadding(0, 0, 0, (int) (il5Var.x * nm.M(48.0f)));
                break;
            default:
                f = z ? 1.0f : 0.0f;
                il5Var.I = f;
                il5Var.n.setScaleX(nm.V1(0.95f, 1.0f, f));
                il5Var.n.setScaleY(nm.V1(0.95f, 1.0f, il5Var.I));
                ns1 ns1Var = il5Var.f;
                if (ns1Var != null && (vh1Var = ns1Var.a) != null && (ovVar = vh1Var.e4) != null) {
                    ovVar.setScaleX(nm.V1(1.0f, 0.95f, il5Var.I));
                    il5Var.f.a.e4.setScaleY(nm.V1(1.0f, 0.95f, il5Var.I));
                }
                il5Var.h.setAlpha(il5Var.I);
                if (!z) {
                    il5Var.h.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
