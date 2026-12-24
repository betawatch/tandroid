// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class er5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ fr5 c;

    public /* synthetic */ er5(fr5 fr5Var, boolean z, byte b) {
        this.a = b;
        this.c = fr5Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        gy1 gy1Var;
        ew ewVar;
        byte b = this.a;
        boolean z = this.b;
        fr5 fr5Var = this.c;
        switch (b) {
            case 0:
                f = z ? 1.0f : 0.0f;
                fr5Var.x = f;
                fr5Var.e.setTranslationY(f * cn.M(48.0f));
                fr5Var.e.setPadding(0, 0, 0, (int) (fr5Var.x * cn.M(48.0f)));
                break;
            default:
                f = z ? 1.0f : 0.0f;
                fr5Var.I = f;
                fr5Var.n.setScaleX(cn.V1(0.95f, 1.0f, f));
                fr5Var.n.setScaleY(cn.V1(0.95f, 1.0f, fr5Var.I));
                hu1 hu1Var = fr5Var.f;
                if (hu1Var != null && (gy1Var = hu1Var.a) != null && (ewVar = gy1Var.e4) != null) {
                    ewVar.setScaleX(cn.V1(1.0f, 0.95f, fr5Var.I));
                    fr5Var.f.a.e4.setScaleY(cn.V1(1.0f, 0.95f, fr5Var.I));
                }
                fr5Var.h.setAlpha(fr5Var.I);
                if (!z) {
                    fr5Var.h.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
