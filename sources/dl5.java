// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class dl5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ el5 c;

    public /* synthetic */ dl5(el5 el5Var, boolean z, byte b) {
        this.a = b;
        this.c = el5Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        ow1 ow1Var;
        cv cvVar;
        byte b = this.a;
        boolean z = this.b;
        el5 el5Var = this.c;
        switch (b) {
            case 0:
                f = z ? 1.0f : 0.0f;
                el5Var.x = f;
                el5Var.e.setTranslationY(f * bm.M(48.0f));
                el5Var.e.setPadding(0, 0, 0, (int) (el5Var.x * bm.M(48.0f)));
                break;
            default:
                f = z ? 1.0f : 0.0f;
                el5Var.F = f;
                el5Var.n.setScaleX(bm.U1(0.95f, 1.0f, f));
                el5Var.n.setScaleY(bm.U1(0.95f, 1.0f, el5Var.F));
                ss1 ss1Var = el5Var.f;
                if (ss1Var != null && (ow1Var = ss1Var.a) != null && (cvVar = ow1Var.a4) != null) {
                    cvVar.setScaleX(bm.U1(1.0f, 0.95f, el5Var.F));
                    el5Var.f.a.a4.setScaleY(bm.U1(1.0f, 0.95f, el5Var.F));
                }
                el5Var.h.setAlpha(el5Var.F);
                if (!z) {
                    el5Var.h.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
