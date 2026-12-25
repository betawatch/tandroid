// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ar5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ br5 c;

    public /* synthetic */ ar5(br5 br5Var, boolean z, byte b) {
        this.a = b;
        this.c = br5Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        ey1 ey1Var;
        ew ewVar;
        byte b = this.a;
        boolean z = this.b;
        br5 br5Var = this.c;
        switch (b) {
            case 0:
                f = z ? 1.0f : 0.0f;
                br5Var.x = f;
                br5Var.e.setTranslationY(f * cn.M(48.0f));
                br5Var.e.setPadding(0, 0, 0, (int) (br5Var.x * cn.M(48.0f)));
                break;
            default:
                f = z ? 1.0f : 0.0f;
                br5Var.I = f;
                br5Var.n.setScaleX(cn.V1(0.95f, 1.0f, f));
                br5Var.n.setScaleY(cn.V1(0.95f, 1.0f, br5Var.I));
                fu1 fu1Var = br5Var.f;
                if (fu1Var != null && (ey1Var = fu1Var.a) != null && (ewVar = ey1Var.e4) != null) {
                    ewVar.setScaleX(cn.V1(1.0f, 0.95f, br5Var.I));
                    br5Var.f.a.e4.setScaleY(cn.V1(1.0f, 0.95f, br5Var.I));
                }
                br5Var.h.setAlpha(br5Var.I);
                if (!z) {
                    br5Var.h.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
