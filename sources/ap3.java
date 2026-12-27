// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ap3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ zp3 c;

    public /* synthetic */ ap3(zp3 zp3Var, float f, byte b) {
        this.a = b;
        this.c = zp3Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 0;
        zp3 zp3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                zp3Var.A3 = null;
                zp3Var.S = false;
                zp3Var.U = true;
                zp3Var.V = true;
                zp3Var.fragmentView.invalidate();
                zp3Var.D3 = -(an.M((zp3Var.O ? 81 : 0) + 48) - f);
                zp3Var.i0[0].setTranslationY(0.0f);
                while (true) {
                    yp3[] yp3VarArr = zp3Var.i0;
                    if (i >= yp3VarArr.length) {
                        zp3Var.fragmentView.requestLayout();
                        mp3 mp3Var = zp3Var.b0;
                        if (mp3Var != null && zp3Var.b.f) {
                            mp3Var.r.requestFocus();
                            an.J3(zp3Var.b0.r);
                            break;
                        }
                    } else {
                        yp3 yp3Var = yp3VarArr[i];
                        if (yp3Var != null) {
                            yp3Var.a.requestLayout();
                        }
                        i++;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                zp3Var.A3 = null;
                zp3Var.T = 0;
                zp3Var.S = true;
                zp3Var.D3 = an.M((zp3Var.O ? 81 : 0) + 48) - f;
                zp3Var.i0[0].setTranslationY(0.0f);
                int i2 = 0;
                while (true) {
                    yp3[] yp3VarArr2 = zp3Var.i0;
                    if (i2 >= yp3VarArr2.length) {
                        zp3Var.I0.l(false, 1.0f);
                        zp3Var.fragmentView.requestLayout();
                        break;
                    } else {
                        yp3 yp3Var2 = yp3VarArr2[i2];
                        if (yp3Var2 != null) {
                            yp3Var2.a.requestLayout();
                        }
                        i2++;
                    }
                }
        }
    }
}
