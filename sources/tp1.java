// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tp1 extends AnimatorListenerAdapter {
    public final /* synthetic */ ju1 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ nka c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ au1 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ ku1 h;

    public tp1(ku1 ku1Var, ju1 ju1Var, boolean z, nka nkaVar, boolean z2, au1 au1Var, boolean z3) {
        this.h = ku1Var;
        this.a = ju1Var;
        this.b = z;
        this.c = nkaVar;
        this.d = z2;
        this.e = au1Var;
        this.f = z3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ku1 ku1Var = this.h;
        ju1[] ju1VarArr = ku1Var.V2;
        nka[] nkaVarArr = ku1Var.W2;
        vf0[] vf0VarArr = ku1Var.U2;
        Object tag = ku1Var.Y2.getTag();
        NumberTextView numberTextView = ku1Var.Y2;
        if (tag != null) {
            numberTextView.setVisibility(4);
            int l7 = ku1Var.l7();
            ku1Var.Y2.a(Math.min(l7 - 1, Math.max(1, l7 - ku1Var.f5[0])), false);
        } else {
            numberTextView.setAlpha(1.0f);
        }
        ku1Var.Y2.setTranslationY(0.0f);
        nkaVarArr[0].setTranslationX(0.0f);
        nkaVarArr[1].setTranslationX(0.0f);
        ku1Var.Y2.setTranslationX(ku1Var.Z2 + 0.0f);
        ju1 ju1Var = this.a;
        ju1Var.setTranslationY(0.0f);
        nka nkaVar = this.c;
        if (!this.b) {
            ju1Var.setTranslationY(0.0f);
            nkaVar.setTranslationY(0.0f);
        }
        boolean z = this.d;
        au1 au1Var = this.e;
        if (!z) {
            au1Var.setTranslationY(0.0f);
        }
        ju1VarArr[0].setTranslationX(0.0f);
        ju1VarArr[1].setTranslationX(0.0f);
        vf0VarArr[1].setAlpha(1.0f);
        vf0VarArr[1].setScaleX(1.0f);
        vf0VarArr[1].setScaleY(1.0f);
        vf0VarArr[0].setAlpha(1.0f);
        vf0VarArr[0].setScaleX(1.0f);
        vf0VarArr[0].setScaleY(1.0f);
        nka nkaVar2 = nkaVarArr[0];
        nkaVarArr[1] = nkaVar2;
        nkaVarArr[0] = nkaVar;
        nkaVar2.setVisibility(4);
        au1[] au1VarArr = ku1Var.X2;
        au1 au1Var2 = au1VarArr[0];
        au1VarArr[1] = au1Var2;
        au1VarArr[0] = au1Var;
        au1Var2.setVisibility(4);
        ju1 ju1Var2 = ju1VarArr[0];
        if (ju1Var != ju1Var2) {
            ju1VarArr[1] = ju1Var2;
            ju1VarArr[0] = ju1Var;
            ju1Var2.setVisibility(4);
        }
        if (this.f) {
            vf0VarArr[1].setImageBitmap(null);
            vf0VarArr[1].setVisibility(4);
        }
        vf0 vf0Var = vf0VarArr[1];
        vf0 vf0Var2 = vf0VarArr[0];
        vf0VarArr[1] = vf0Var2;
        vf0VarArr[0] = vf0Var;
        vf0Var2.setAlpha(1.0f);
        vf0VarArr[1].setScaleX(1.0f);
        vf0VarArr[1].setScaleY(1.0f);
        vf0VarArr[1].setVisibility(4);
        ku1Var.a3[0] = null;
        ku1Var.T2 = false;
    }
}
