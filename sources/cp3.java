// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class cp3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ eq3 c;

    public /* synthetic */ cp3(eq3 eq3Var, boolean z, byte b) {
        this.a = b;
        this.c = eq3Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                eq3 eq3Var = this.c;
                eq3Var.u3.e();
                if (eq3Var.B1 == animator) {
                    dq3[] dq3VarArr = eq3Var.i0;
                    if (this.b) {
                        dq3VarArr[0].a.i1();
                    } else {
                        aq3 aq3Var = dq3VarArr[0].a;
                        if (aq3Var.k1) {
                            aq3Var.k1 = false;
                            aq3Var.R0(false);
                        }
                    }
                    eq3Var.B1 = null;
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
        eq3 eq3Var = this.c;
        switch (b) {
            case 0:
                eq3Var.u3.e();
                if (eq3Var.B1 == animator) {
                    eq3Var.c5(false, true);
                    if (z) {
                        eq3Var.i0[0].a.i1();
                        to3 to3Var = eq3Var.I0;
                        if (to3Var != null) {
                            to3Var.setVisibility(8);
                        }
                        eq3Var.w3 = true;
                        Activity parentActivity = eq3Var.getParentActivity();
                        i = ((e) eq3Var).classGuid;
                        cn.Z2(parentActivity, i);
                        eq3Var.n0.setVisibility(8);
                        wo3 wo3Var = eq3Var.K3;
                        if (wo3Var != null) {
                            wo3Var.setVisibility(8);
                        }
                    } else {
                        eq3Var.x3 = false;
                        lp3 lp3Var = eq3Var.G0;
                        if (lp3Var != null) {
                            lp3Var.setVisibility(8);
                        }
                        rp3 rp3Var = eq3Var.b0;
                        if (rp3Var != null) {
                            rp3Var.d();
                        }
                        lp3 lp3Var2 = eq3Var.G0;
                        if (lp3Var2 != null) {
                            lp3Var2.G0.clear();
                            lp3Var2.L();
                        }
                        aq3 aq3Var = eq3Var.i0[0].a;
                        if (aq3Var.k1) {
                            aq3Var.k1 = false;
                            aq3Var.R0(false);
                        }
                        eq3Var.w3 = false;
                        wo3 wo3Var2 = eq3Var.K3;
                        if (wo3Var2 != null) {
                            wo3Var2.setVisibility(0);
                        }
                    }
                    View view = eq3Var.fragmentView;
                    if (view != null) {
                        view.requestLayout();
                    }
                    eq3Var.f5(z ? 1.0f : 0.0f);
                    eq3Var.i0[0].a.setVerticalScrollBarEnabled(true);
                    lp3 lp3Var3 = eq3Var.G0;
                    if (lp3Var3 != null) {
                        lp3Var3.setBackground(null);
                    }
                    eq3Var.B1 = null;
                    break;
                }
                break;
            case 1:
                eq3Var.Y3 = null;
                if (!z && (t7Var = eq3Var.q0) != null) {
                    t7Var.setVisibility(8);
                    break;
                }
                break;
            default:
                eq3Var.M = null;
                eq3Var.O = z;
                if (!z && !eq3Var.P) {
                    eq3Var.I0.setVisibility(8);
                }
                if (z) {
                    eq3Var.D3 = -cn.M(81.0f);
                    eq3Var.e5(-eq3Var.y3());
                } else {
                    eq3Var.e5(0.0f);
                    eq3Var.D3 = cn.M(81.0f);
                }
                while (true) {
                    dq3[] dq3VarArr = eq3Var.i0;
                    if (i2 >= dq3VarArr.length) {
                        View view2 = eq3Var.fragmentView;
                        if (view2 != null) {
                            view2.requestLayout();
                            break;
                        }
                    } else {
                        dq3 dq3Var = dq3VarArr[i2];
                        if (dq3Var != null) {
                            dq3Var.a.requestLayout();
                        }
                        i2++;
                    }
                }
                break;
        }
    }
}
