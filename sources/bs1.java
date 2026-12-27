// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bs1 extends AnimatorListenerAdapter {
    public final /* synthetic */ px1 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ j4b c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ex1 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ qx1 h;

    public bs1(qx1 qx1Var, px1 px1Var, boolean z, j4b j4bVar, boolean z2, ex1 ex1Var, boolean z3) {
        this.h = qx1Var;
        this.a = px1Var;
        this.b = z;
        this.c = j4bVar;
        this.d = z2;
        this.e = ex1Var;
        this.f = z3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        qx1 qx1Var = this.h;
        px1[] px1VarArr = qx1Var.V2;
        j4b[] j4bVarArr = qx1Var.W2;
        vg0[] vg0VarArr = qx1Var.U2;
        Object tag = qx1Var.Y2.getTag();
        NumberTextView numberTextView = qx1Var.Y2;
        if (tag != null) {
            numberTextView.setVisibility(4);
            int l7 = qx1Var.l7();
            qx1Var.Y2.a(Math.min(l7 - 1, Math.max(1, l7 - qx1Var.f5[0])), false);
        } else {
            numberTextView.setAlpha(1.0f);
        }
        qx1Var.Y2.setTranslationY(0.0f);
        j4bVarArr[0].setTranslationX(0.0f);
        j4bVarArr[1].setTranslationX(0.0f);
        qx1Var.Y2.setTranslationX(qx1Var.Z2 + 0.0f);
        px1 px1Var = this.a;
        px1Var.setTranslationY(0.0f);
        j4b j4bVar = this.c;
        if (!this.b) {
            px1Var.setTranslationY(0.0f);
            j4bVar.setTranslationY(0.0f);
        }
        boolean z = this.d;
        ex1 ex1Var = this.e;
        if (!z) {
            ex1Var.setTranslationY(0.0f);
        }
        px1VarArr[0].setTranslationX(0.0f);
        px1VarArr[1].setTranslationX(0.0f);
        vg0VarArr[1].setAlpha(1.0f);
        vg0VarArr[1].setScaleX(1.0f);
        vg0VarArr[1].setScaleY(1.0f);
        vg0VarArr[0].setAlpha(1.0f);
        vg0VarArr[0].setScaleX(1.0f);
        vg0VarArr[0].setScaleY(1.0f);
        j4b j4bVar2 = j4bVarArr[0];
        j4bVarArr[1] = j4bVar2;
        j4bVarArr[0] = j4bVar;
        j4bVar2.setVisibility(4);
        ex1[] ex1VarArr = qx1Var.X2;
        ex1 ex1Var2 = ex1VarArr[0];
        ex1VarArr[1] = ex1Var2;
        ex1VarArr[0] = ex1Var;
        ex1Var2.setVisibility(4);
        px1 px1Var2 = px1VarArr[0];
        if (px1Var != px1Var2) {
            px1VarArr[1] = px1Var2;
            px1VarArr[0] = px1Var;
            px1Var2.setVisibility(4);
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
        qx1Var.a3[0] = null;
        qx1Var.T2 = false;
    }
}
