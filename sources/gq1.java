// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class gq1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;

    public /* synthetic */ gq1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        yr1 yr1Var;
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.ib = 0.0f;
                zv1Var.L7();
                break;
            case 1:
                r rVar = zv1Var.r3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(false);
                    zv1Var.r3.m();
                    zv1Var.r3.setVisibility(4);
                    break;
                }
                break;
            case 2:
                zv1Var.ea = bm.M(30.0f);
                zv1Var.L7();
                break;
            case 3:
                if (zv1Var.fragmentView != null && (yr1Var = zv1Var.B0) != null) {
                    yr1Var.invalidate();
                    zv1Var.fragmentView.invalidate();
                    break;
                }
                break;
            case 4:
                zv1Var.S.setVisibility(4);
                break;
            case 5:
                if (animator.equals(zv1Var.w3)) {
                    zv1Var.w3 = null;
                    break;
                }
                break;
            case 6:
                if (animator.equals(zv1Var.w3)) {
                    zv1Var.w3 = null;
                    break;
                }
                break;
            case 7:
                if (animator.equals(zv1Var.x3)) {
                    zv1Var.y3 = 1.0f;
                    zv1Var.Yc();
                    zv1Var.x3 = null;
                    break;
                }
                break;
            case 8:
                if (animator.equals(zv1Var.x3)) {
                    zv1Var.y3 = 0.0f;
                    zv1Var.Yc();
                    zv1Var.x3 = null;
                    break;
                }
                break;
            case 9:
                zv1Var.aa = false;
                if (animator.equals(zv1Var.w3)) {
                    zv1Var.w3 = null;
                    break;
                }
                break;
            case 10:
                zv1Var.i5 = null;
                break;
            default:
                zv1Var.ib = 1.0f;
                zv1Var.b0.setVisibility(4);
                zv1Var.e1.setVisibility(4);
                zv1Var.L7();
                break;
        }
    }
}
