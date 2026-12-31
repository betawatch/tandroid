// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class kk3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ jl3 c;

    public /* synthetic */ kk3(jl3 jl3Var, boolean z, byte b) {
        this.a = b;
        this.c = jl3Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                jl3 jl3Var = this.c;
                jl3Var.u3.e();
                if (jl3Var.B1 == animator) {
                    il3[] il3VarArr = jl3Var.i0;
                    if (this.b) {
                        il3VarArr[0].a.i1();
                    } else {
                        fl3 fl3Var = il3VarArr[0].a;
                        if (fl3Var.k1) {
                            fl3Var.k1 = false;
                            fl3Var.R0(false);
                        }
                    }
                    jl3Var.B1 = null;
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
        jl3 jl3Var = this.c;
        switch (b) {
            case 0:
                jl3Var.u3.e();
                if (jl3Var.B1 == animator) {
                    jl3Var.c5(false, true);
                    if (z) {
                        jl3Var.i0[0].a.i1();
                        bk3 bk3Var = jl3Var.I0;
                        if (bk3Var != null) {
                            bk3Var.setVisibility(8);
                        }
                        jl3Var.w3 = true;
                        Activity parentActivity = jl3Var.getParentActivity();
                        i = ((e) jl3Var).classGuid;
                        pm.a3(parentActivity, i);
                        jl3Var.n0.setVisibility(8);
                        ek3 ek3Var = jl3Var.K3;
                        if (ek3Var != null) {
                            ek3Var.setVisibility(8);
                        }
                    } else {
                        jl3Var.x3 = false;
                        sk3 sk3Var = jl3Var.G0;
                        if (sk3Var != null) {
                            sk3Var.setVisibility(8);
                        }
                        xk3 xk3Var = jl3Var.b0;
                        if (xk3Var != null) {
                            xk3Var.d();
                        }
                        sk3 sk3Var2 = jl3Var.G0;
                        if (sk3Var2 != null) {
                            sk3Var2.G0.clear();
                            sk3Var2.K();
                        }
                        fl3 fl3Var = jl3Var.i0[0].a;
                        if (fl3Var.k1) {
                            fl3Var.k1 = false;
                            fl3Var.R0(false);
                        }
                        jl3Var.w3 = false;
                        ek3 ek3Var2 = jl3Var.K3;
                        if (ek3Var2 != null) {
                            ek3Var2.setVisibility(0);
                        }
                    }
                    View view = jl3Var.fragmentView;
                    if (view != null) {
                        view.requestLayout();
                    }
                    jl3Var.g5(z ? 1.0f : 0.0f);
                    jl3Var.i0[0].a.setVerticalScrollBarEnabled(true);
                    sk3 sk3Var3 = jl3Var.G0;
                    if (sk3Var3 != null) {
                        sk3Var3.setBackground(null);
                    }
                    jl3Var.B1 = null;
                    break;
                }
                break;
            case 1:
                jl3Var.Y3 = null;
                if (!z && (t7Var = jl3Var.q0) != null) {
                    t7Var.setVisibility(8);
                    break;
                }
                break;
            default:
                jl3Var.M = null;
                jl3Var.O = z;
                if (!z && !jl3Var.P) {
                    jl3Var.I0.setVisibility(8);
                }
                if (z) {
                    jl3Var.D3 = -pm.M(81.0f);
                    jl3Var.f5(-jl3Var.y3());
                } else {
                    jl3Var.f5(0.0f);
                    jl3Var.D3 = pm.M(81.0f);
                }
                while (true) {
                    il3[] il3VarArr = jl3Var.i0;
                    if (i2 >= il3VarArr.length) {
                        View view2 = jl3Var.fragmentView;
                        if (view2 != null) {
                            view2.requestLayout();
                            break;
                        }
                    } else {
                        il3 il3Var = il3VarArr[i2];
                        if (il3Var != null) {
                            il3Var.a.requestLayout();
                        }
                        i2++;
                    }
                }
                break;
        }
    }
}
