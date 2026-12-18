// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class co3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ bp3 c;

    public /* synthetic */ co3(bp3 bp3Var, float f, byte b) {
        this.a = b;
        this.c = bp3Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 0;
        bp3 bp3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                bp3Var.A3 = null;
                bp3Var.S = false;
                bp3Var.U = true;
                bp3Var.V = true;
                bp3Var.fragmentView.invalidate();
                bp3Var.D3 = -(cm.M((bp3Var.O ? 81 : 0) + 48) - f);
                bp3Var.i0[0].setTranslationY(0.0f);
                while (true) {
                    ap3[] ap3VarArr = bp3Var.i0;
                    if (i >= ap3VarArr.length) {
                        bp3Var.fragmentView.requestLayout();
                        oo3 oo3Var = bp3Var.b0;
                        if (oo3Var != null && bp3Var.b.f) {
                            oo3Var.r.requestFocus();
                            cm.H3(bp3Var.b0.r);
                            break;
                        }
                    } else {
                        ap3 ap3Var = ap3VarArr[i];
                        if (ap3Var != null) {
                            ap3Var.a.requestLayout();
                        }
                        i++;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                bp3Var.A3 = null;
                bp3Var.T = 0;
                bp3Var.S = true;
                bp3Var.D3 = cm.M((bp3Var.O ? 81 : 0) + 48) - f;
                bp3Var.i0[0].setTranslationY(0.0f);
                int i2 = 0;
                while (true) {
                    ap3[] ap3VarArr2 = bp3Var.i0;
                    if (i2 >= ap3VarArr2.length) {
                        bp3Var.I0.l(false, 1.0f);
                        bp3Var.fragmentView.requestLayout();
                        break;
                    } else {
                        ap3 ap3Var2 = ap3VarArr2[i2];
                        if (ap3Var2 != null) {
                            ap3Var2.a.requestLayout();
                        }
                        i2++;
                    }
                }
        }
    }
}
