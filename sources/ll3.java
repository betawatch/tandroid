// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ll3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ om3 c;

    public /* synthetic */ ll3(om3 om3Var, boolean z, byte b) {
        this.a = b;
        this.c = om3Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                om3 om3Var = this.c;
                om3Var.r3.e();
                if (om3Var.y1 == animator) {
                    nm3[] nm3VarArr = om3Var.f0;
                    if (this.b) {
                        nm3VarArr[0].a.i1();
                    } else {
                        km3 km3Var = nm3VarArr[0].a;
                        if (km3Var.h1) {
                            km3Var.h1 = false;
                            km3Var.R0(false);
                        }
                    }
                    om3Var.y1 = null;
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
        om3 om3Var = this.c;
        switch (b) {
            case 0:
                om3Var.r3.e();
                if (om3Var.y1 == animator) {
                    om3Var.V4(false, true);
                    if (z) {
                        om3Var.f0[0].a.i1();
                        cl3 cl3Var = om3Var.F0;
                        if (cl3Var != null) {
                            cl3Var.setVisibility(8);
                        }
                        om3Var.t3 = true;
                        Activity parentActivity = om3Var.getParentActivity();
                        i = ((e) om3Var).classGuid;
                        bm.Z2(parentActivity, i);
                        om3Var.k0.setVisibility(8);
                        fl3 fl3Var = om3Var.H3;
                        if (fl3Var != null) {
                            fl3Var.setVisibility(8);
                        }
                    } else {
                        om3Var.u3 = false;
                        ul3 ul3Var = om3Var.D0;
                        if (ul3Var != null) {
                            ul3Var.setVisibility(8);
                        }
                        am3 am3Var = om3Var.Y;
                        if (am3Var != null) {
                            am3Var.d();
                        }
                        ul3 ul3Var2 = om3Var.D0;
                        if (ul3Var2 != null) {
                            ul3Var2.D0.clear();
                            ul3Var2.L();
                        }
                        km3 km3Var = om3Var.f0[0].a;
                        if (km3Var.h1) {
                            km3Var.h1 = false;
                            km3Var.R0(false);
                        }
                        om3Var.t3 = false;
                        fl3 fl3Var2 = om3Var.H3;
                        if (fl3Var2 != null) {
                            fl3Var2.setVisibility(0);
                        }
                    }
                    View view = om3Var.fragmentView;
                    if (view != null) {
                        view.requestLayout();
                    }
                    om3Var.Y4(z ? 1.0f : 0.0f);
                    om3Var.f0[0].a.setVerticalScrollBarEnabled(true);
                    ul3 ul3Var3 = om3Var.D0;
                    if (ul3Var3 != null) {
                        ul3Var3.setBackground(null);
                    }
                    om3Var.y1 = null;
                    break;
                }
                break;
            case 1:
                om3Var.V3 = null;
                if (!z && (t7Var = om3Var.n0) != null) {
                    t7Var.setVisibility(8);
                    break;
                }
                break;
            default:
                om3Var.J = null;
                om3Var.L = z;
                if (!z && !om3Var.M) {
                    om3Var.F0.setVisibility(8);
                }
                if (z) {
                    om3Var.A3 = -bm.M(81.0f);
                    om3Var.X4(-om3Var.r3());
                } else {
                    om3Var.X4(0.0f);
                    om3Var.A3 = bm.M(81.0f);
                }
                while (true) {
                    nm3[] nm3VarArr = om3Var.f0;
                    if (i2 >= nm3VarArr.length) {
                        View view2 = om3Var.fragmentView;
                        if (view2 != null) {
                            view2.requestLayout();
                            break;
                        }
                    } else {
                        nm3 nm3Var = nm3VarArr[i2];
                        if (nm3Var != null) {
                            nm3Var.a.requestLayout();
                        }
                        i2++;
                    }
                }
                break;
        }
    }
}
