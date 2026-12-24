// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ql5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ rl5 c;

    public /* synthetic */ ql5(rl5 rl5Var, boolean z, byte b) {
        this.a = b;
        this.c = rl5Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        hw1 hw1Var;
        cv cvVar;
        byte b = this.a;
        boolean z = this.b;
        rl5 rl5Var = this.c;
        switch (b) {
            case 0:
                f = z ? 1.0f : 0.0f;
                rl5Var.x = f;
                rl5Var.e.setTranslationY(f * bm.M(48.0f));
                rl5Var.e.setPadding(0, 0, 0, (int) (rl5Var.x * bm.M(48.0f)));
                break;
            default:
                f = z ? 1.0f : 0.0f;
                rl5Var.F = f;
                rl5Var.n.setScaleX(bm.V1(0.95f, 1.0f, f));
                rl5Var.n.setScaleY(bm.V1(0.95f, 1.0f, rl5Var.F));
                ls1 ls1Var = rl5Var.f;
                if (ls1Var != null && (hw1Var = ls1Var.a) != null && (cvVar = hw1Var.b4) != null) {
                    cvVar.setScaleX(bm.V1(1.0f, 0.95f, rl5Var.F));
                    rl5Var.f.a.b4.setScaleY(bm.V1(1.0f, 0.95f, rl5Var.F));
                }
                rl5Var.h.setAlpha(rl5Var.F);
                if (!z) {
                    rl5Var.h.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
