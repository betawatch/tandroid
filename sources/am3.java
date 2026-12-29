// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class am3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ an3 c;

    public /* synthetic */ am3(an3 an3Var, boolean z, byte b) {
        this.a = b;
        this.c = an3Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                an3 an3Var = this.c;
                an3Var.u3.e();
                if (an3Var.B1 == animator) {
                    zm3[] zm3VarArr = an3Var.i0;
                    if (this.b) {
                        zm3VarArr[0].a.i1();
                    } else {
                        wm3 wm3Var = zm3VarArr[0].a;
                        if (wm3Var.k1) {
                            wm3Var.k1 = false;
                            wm3Var.R0(false);
                        }
                    }
                    an3Var.B1 = null;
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
        r7 r7Var;
        byte b = this.a;
        int i2 = 0;
        boolean z = this.b;
        an3 an3Var = this.c;
        switch (b) {
            case 0:
                an3Var.u3.e();
                if (an3Var.B1 == animator) {
                    an3Var.c5(false, true);
                    if (z) {
                        an3Var.i0[0].a.i1();
                        rl3 rl3Var = an3Var.I0;
                        if (rl3Var != null) {
                            rl3Var.setVisibility(8);
                        }
                        an3Var.w3 = true;
                        Activity parentActivity = an3Var.getParentActivity();
                        i = ((e) an3Var).classGuid;
                        nm.a3(parentActivity, i);
                        an3Var.n0.setVisibility(8);
                        ul3 ul3Var = an3Var.K3;
                        if (ul3Var != null) {
                            ul3Var.setVisibility(8);
                        }
                    } else {
                        an3Var.x3 = false;
                        im3 im3Var = an3Var.G0;
                        if (im3Var != null) {
                            im3Var.setVisibility(8);
                        }
                        nm3 nm3Var = an3Var.b0;
                        if (nm3Var != null) {
                            nm3Var.d();
                        }
                        im3 im3Var2 = an3Var.G0;
                        if (im3Var2 != null) {
                            im3Var2.G0.clear();
                            im3Var2.L();
                        }
                        wm3 wm3Var = an3Var.i0[0].a;
                        if (wm3Var.k1) {
                            wm3Var.k1 = false;
                            wm3Var.R0(false);
                        }
                        an3Var.w3 = false;
                        ul3 ul3Var2 = an3Var.K3;
                        if (ul3Var2 != null) {
                            ul3Var2.setVisibility(0);
                        }
                    }
                    View view = an3Var.fragmentView;
                    if (view != null) {
                        view.requestLayout();
                    }
                    an3Var.f5(z ? 1.0f : 0.0f);
                    an3Var.i0[0].a.setVerticalScrollBarEnabled(true);
                    im3 im3Var3 = an3Var.G0;
                    if (im3Var3 != null) {
                        im3Var3.setBackground(null);
                    }
                    an3Var.B1 = null;
                    break;
                }
                break;
            case 1:
                an3Var.Y3 = null;
                if (!z && (r7Var = an3Var.q0) != null) {
                    r7Var.setVisibility(8);
                    break;
                }
                break;
            default:
                an3Var.M = null;
                an3Var.O = z;
                if (!z && !an3Var.P) {
                    an3Var.I0.setVisibility(8);
                }
                if (z) {
                    an3Var.D3 = -nm.M(81.0f);
                    an3Var.e5(-an3Var.y3());
                } else {
                    an3Var.e5(0.0f);
                    an3Var.D3 = nm.M(81.0f);
                }
                while (true) {
                    zm3[] zm3VarArr = an3Var.i0;
                    if (i2 >= zm3VarArr.length) {
                        View view2 = an3Var.fragmentView;
                        if (view2 != null) {
                            view2.requestLayout();
                            break;
                        }
                    } else {
                        zm3 zm3Var = zm3VarArr[i2];
                        if (zm3Var != null) {
                            zm3Var.a.requestLayout();
                        }
                        i2++;
                    }
                }
                break;
        }
    }
}
