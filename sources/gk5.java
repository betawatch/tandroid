// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class gk5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ hk5 c;

    public /* synthetic */ gk5(hk5 hk5Var, boolean z, byte b) {
        this.a = b;
        this.c = hk5Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        rw1 rw1Var;
        cv cvVar;
        byte b = this.a;
        boolean z = this.b;
        hk5 hk5Var = this.c;
        switch (b) {
            case 0:
                f = z ? 1.0f : 0.0f;
                hk5Var.x = f;
                hk5Var.e.setTranslationY(f * bm.M(48.0f));
                hk5Var.e.setPadding(0, 0, 0, (int) (hk5Var.x * bm.M(48.0f)));
                break;
            default:
                f = z ? 1.0f : 0.0f;
                hk5Var.F = f;
                hk5Var.n.setScaleX(bm.U1(0.95f, 1.0f, f));
                hk5Var.n.setScaleY(bm.U1(0.95f, 1.0f, hk5Var.F));
                us1 us1Var = hk5Var.f;
                if (us1Var != null && (rw1Var = us1Var.a) != null && (cvVar = rw1Var.a4) != null) {
                    cvVar.setScaleX(bm.U1(1.0f, 0.95f, hk5Var.F));
                    hk5Var.f.a.a4.setScaleY(bm.U1(1.0f, 0.95f, hk5Var.F));
                }
                hk5Var.h.setAlpha(hk5Var.F);
                if (!z) {
                    hk5Var.h.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
