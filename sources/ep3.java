// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ep3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ gq3 c;

    public /* synthetic */ ep3(gq3 gq3Var, boolean z, byte b) {
        this.a = b;
        this.c = gq3Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                gq3 gq3Var = this.c;
                gq3Var.u3.e();
                if (gq3Var.B1 == animator) {
                    fq3[] fq3VarArr = gq3Var.i0;
                    if (this.b) {
                        fq3VarArr[0].a.i1();
                    } else {
                        cq3 cq3Var = fq3VarArr[0].a;
                        if (cq3Var.k1) {
                            cq3Var.k1 = false;
                            cq3Var.R0(false);
                        }
                    }
                    gq3Var.B1 = null;
                    break;
                }
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        t7 t7Var;
        byte b = this.a;
        int i2 = 0;
        boolean z = this.b;
        gq3 gq3Var = this.c;
        switch (b) {
            case 0:
                gq3Var.u3.e();
                if (gq3Var.B1 == animator) {
                    gq3Var.c5(false, true);
                    if (z) {
                        gq3Var.i0[0].a.i1();
                        vo3 vo3Var = gq3Var.I0;
                        if (vo3Var != null) {
                            vo3Var.setVisibility(8);
                        }
                        gq3Var.w3 = true;
                        Activity parentActivity = gq3Var.getParentActivity();
                        i = ((e) gq3Var).classGuid;
                        cn.Z2(parentActivity, i);
                        gq3Var.n0.setVisibility(8);
                        yo3 yo3Var = gq3Var.K3;
                        if (yo3Var != null) {
                            yo3Var.setVisibility(8);
                        }
                    } else {
                        gq3Var.x3 = false;
                        np3 np3Var = gq3Var.G0;
                        if (np3Var != null) {
                            np3Var.setVisibility(8);
                        }
                        tp3 tp3Var = gq3Var.b0;
                        if (tp3Var != null) {
                            tp3Var.d();
                        }
                        np3 np3Var2 = gq3Var.G0;
                        if (np3Var2 != null) {
                            np3Var2.G0.clear();
                            np3Var2.L();
                        }
                        cq3 cq3Var = gq3Var.i0[0].a;
                        if (cq3Var.k1) {
                            cq3Var.k1 = false;
                            cq3Var.R0(false);
                        }
                        gq3Var.w3 = false;
                        yo3 yo3Var2 = gq3Var.K3;
                        if (yo3Var2 != null) {
                            yo3Var2.setVisibility(0);
                        }
                    }
                    View view = gq3Var.fragmentView;
                    if (view != null) {
                        view.requestLayout();
                    }
                    gq3Var.f5(z ? 1.0f : 0.0f);
                    gq3Var.i0[0].a.setVerticalScrollBarEnabled(true);
                    np3 np3Var3 = gq3Var.G0;
                    if (np3Var3 != null) {
                        np3Var3.setBackground(null);
                    }
                    gq3Var.B1 = null;
                    break;
                }
                break;
            case 1:
                gq3Var.Y3 = null;
                if (!z && (t7Var = gq3Var.q0) != null) {
                    t7Var.setVisibility(8);
                    break;
                }
                break;
            default:
                gq3Var.M = null;
                gq3Var.O = z;
                if (!z && !gq3Var.P) {
                    gq3Var.I0.setVisibility(8);
                }
                if (z) {
                    gq3Var.D3 = -cn.M(81.0f);
                    gq3Var.e5(-gq3Var.y3());
                } else {
                    gq3Var.e5(0.0f);
                    gq3Var.D3 = cn.M(81.0f);
                }
                while (true) {
                    fq3[] fq3VarArr = gq3Var.i0;
                    if (i2 >= fq3VarArr.length) {
                        View view2 = gq3Var.fragmentView;
                        if (view2 != null) {
                            view2.requestLayout();
                            break;
                        }
                    } else {
                        fq3 fq3Var = fq3VarArr[i2];
                        if (fq3Var != null) {
                            fq3Var.a.requestLayout();
                        }
                        i2++;
                    }
                }
                break;
        }
    }
}
