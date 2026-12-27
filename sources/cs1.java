// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class cs1 extends AnimatorListenerAdapter {
    public final /* synthetic */ qx1 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ i5b c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ fx1 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ rx1 h;

    public cs1(rx1 rx1Var, qx1 qx1Var, boolean z, i5b i5bVar, boolean z2, fx1 fx1Var, boolean z3) {
        this.h = rx1Var;
        this.a = qx1Var;
        this.b = z;
        this.c = i5bVar;
        this.d = z2;
        this.e = fx1Var;
        this.f = z3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        rx1 rx1Var = this.h;
        qx1[] qx1VarArr = rx1Var.V2;
        i5b[] i5bVarArr = rx1Var.W2;
        vg0[] vg0VarArr = rx1Var.U2;
        Object tag = rx1Var.Y2.getTag();
        NumberTextView numberTextView = rx1Var.Y2;
        if (tag != null) {
            numberTextView.setVisibility(4);
            int l7 = rx1Var.l7();
            rx1Var.Y2.a(Math.min(l7 - 1, Math.max(1, l7 - rx1Var.f5[0])), false);
        } else {
            numberTextView.setAlpha(1.0f);
        }
        rx1Var.Y2.setTranslationY(0.0f);
        i5bVarArr[0].setTranslationX(0.0f);
        i5bVarArr[1].setTranslationX(0.0f);
        rx1Var.Y2.setTranslationX(rx1Var.Z2 + 0.0f);
        qx1 qx1Var = this.a;
        qx1Var.setTranslationY(0.0f);
        i5b i5bVar = this.c;
        if (!this.b) {
            qx1Var.setTranslationY(0.0f);
            i5bVar.setTranslationY(0.0f);
        }
        boolean z = this.d;
        fx1 fx1Var = this.e;
        if (!z) {
            fx1Var.setTranslationY(0.0f);
        }
        qx1VarArr[0].setTranslationX(0.0f);
        qx1VarArr[1].setTranslationX(0.0f);
        vg0VarArr[1].setAlpha(1.0f);
        vg0VarArr[1].setScaleX(1.0f);
        vg0VarArr[1].setScaleY(1.0f);
        vg0VarArr[0].setAlpha(1.0f);
        vg0VarArr[0].setScaleX(1.0f);
        vg0VarArr[0].setScaleY(1.0f);
        i5b i5bVar2 = i5bVarArr[0];
        i5bVarArr[1] = i5bVar2;
        i5bVarArr[0] = i5bVar;
        i5bVar2.setVisibility(4);
        fx1[] fx1VarArr = rx1Var.X2;
        fx1 fx1Var2 = fx1VarArr[0];
        fx1VarArr[1] = fx1Var2;
        fx1VarArr[0] = fx1Var;
        fx1Var2.setVisibility(4);
        qx1 qx1Var2 = qx1VarArr[0];
        if (qx1Var != qx1Var2) {
            qx1VarArr[1] = qx1Var2;
            qx1VarArr[0] = qx1Var;
            qx1Var2.setVisibility(4);
        }
        if (this.f) {
            vg0VarArr[1].setImageBitmap(null);
            vg0VarArr[1].setVisibility(4);
        }
        vg0 vg0Var = vg0VarArr[1];
        vg0 vg0Var2 = vg0VarArr[0];
        vg0VarArr[1] = vg0Var2;
        vg0VarArr[0] = vg0Var;
        vg0Var2.setAlpha(1.0f);
        vg0VarArr[1].setScaleX(1.0f);
        vg0VarArr[1].setScaleY(1.0f);
        vg0VarArr[1].setVisibility(4);
        rx1Var.a3[0] = null;
        rx1Var.T2 = false;
    }
}
