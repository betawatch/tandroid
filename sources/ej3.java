// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ej3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ dk3 c;

    public /* synthetic */ ej3(dk3 dk3Var, boolean z, byte b) {
        this.a = b;
        this.c = dk3Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                dk3 dk3Var = this.c;
                dk3Var.u3.e();
                if (dk3Var.B1 == animator) {
                    ck3[] ck3VarArr = dk3Var.i0;
                    if (this.b) {
                        ck3VarArr[0].a.i1();
                    } else {
                        zj3 zj3Var = ck3VarArr[0].a;
                        if (zj3Var.k1) {
                            zj3Var.k1 = false;
                            zj3Var.R0(false);
                        }
                    }
                    dk3Var.B1 = null;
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
        dk3 dk3Var = this.c;
        switch (b) {
            case 0:
                dk3Var.u3.e();
                if (dk3Var.B1 == animator) {
                    dk3Var.c5(false, true);
                    if (z) {
                        dk3Var.i0[0].a.i1();
                        xi3 xi3Var = dk3Var.I0;
                        if (xi3Var != null) {
                            xi3Var.setVisibility(8);
                        }
                        dk3Var.w3 = true;
                        Activity parentActivity = dk3Var.getParentActivity();
                        i = ((e) dk3Var).classGuid;
                        pm.a3(parentActivity, i);
                        dk3Var.n0.setVisibility(8);
                        aj3 aj3Var = dk3Var.K3;
                        if (aj3Var != null) {
                            aj3Var.setVisibility(8);
                        }
                    } else {
                        dk3Var.x3 = false;
                        mj3 mj3Var = dk3Var.G0;
                        if (mj3Var != null) {
                            mj3Var.setVisibility(8);
                        }
                        rj3 rj3Var = dk3Var.b0;
                        if (rj3Var != null) {
                            rj3Var.d();
                        }
                        mj3 mj3Var2 = dk3Var.G0;
                        if (mj3Var2 != null) {
                            mj3Var2.G0.clear();
                            mj3Var2.L();
                        }
                        zj3 zj3Var = dk3Var.i0[0].a;
                        if (zj3Var.k1) {
                            zj3Var.k1 = false;
                            zj3Var.R0(false);
                        }
                        dk3Var.w3 = false;
                        aj3 aj3Var2 = dk3Var.K3;
                        if (aj3Var2 != null) {
                            aj3Var2.setVisibility(0);
                        }
                    }
                    View view = dk3Var.fragmentView;
                    if (view != null) {
                        view.requestLayout();
                    }
                    dk3Var.g5(z ? 1.0f : 0.0f);
                    dk3Var.i0[0].a.setVerticalScrollBarEnabled(true);
                    mj3 mj3Var3 = dk3Var.G0;
                    if (mj3Var3 != null) {
                        mj3Var3.setBackground(null);
                    }
                    dk3Var.B1 = null;
                    break;
                }
                break;
            case 1:
                dk3Var.Y3 = null;
                if (!z && (t7Var = dk3Var.q0) != null) {
                    t7Var.setVisibility(8);
                    break;
                }
                break;
            default:
                dk3Var.M = null;
                dk3Var.O = z;
                if (!z && !dk3Var.P) {
                    dk3Var.I0.setVisibility(8);
                }
                if (z) {
                    dk3Var.D3 = -pm.M(81.0f);
                    dk3Var.f5(-dk3Var.y3());
                } else {
                    dk3Var.f5(0.0f);
                    dk3Var.D3 = pm.M(81.0f);
                }
                while (true) {
                    ck3[] ck3VarArr = dk3Var.i0;
                    if (i2 >= ck3VarArr.length) {
                        View view2 = dk3Var.fragmentView;
                        if (view2 != null) {
                            view2.requestLayout();
                            break;
                        }
                    } else {
                        ck3 ck3Var = ck3VarArr[i2];
                        if (ck3Var != null) {
                            ck3Var.a.requestLayout();
                        }
                        i2++;
                    }
                }
                break;
        }
    }
}
