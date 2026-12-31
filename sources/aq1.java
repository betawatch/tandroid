// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class aq1 extends AnimatorListenerAdapter {
    public final /* synthetic */ vu1 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ kpa c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ mu1 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ wu1 h;

    public aq1(wu1 wu1Var, vu1 vu1Var, boolean z, kpa kpaVar, boolean z2, mu1 mu1Var, boolean z3) {
        this.h = wu1Var;
        this.a = vu1Var;
        this.b = z;
        this.c = kpaVar;
        this.d = z2;
        this.e = mu1Var;
        this.f = z3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        wu1 wu1Var = this.h;
        vu1[] vu1VarArr = wu1Var.V2;
        kpa[] kpaVarArr = wu1Var.W2;
        wf0[] wf0VarArr = wu1Var.U2;
        Object tag = wu1Var.Y2.getTag();
        NumberTextView numberTextView = wu1Var.Y2;
        if (tag != null) {
            numberTextView.setVisibility(4);
            int l7 = wu1Var.l7();
            wu1Var.Y2.a(Math.min(l7 - 1, Math.max(1, l7 - wu1Var.f5[0])), false);
        } else {
            numberTextView.setAlpha(1.0f);
        }
        wu1Var.Y2.setTranslationY(0.0f);
        kpaVarArr[0].setTranslationX(0.0f);
        kpaVarArr[1].setTranslationX(0.0f);
        wu1Var.Y2.setTranslationX(wu1Var.Z2 + 0.0f);
        vu1 vu1Var = this.a;
        vu1Var.setTranslationY(0.0f);
        kpa kpaVar = this.c;
        if (!this.b) {
            vu1Var.setTranslationY(0.0f);
            kpaVar.setTranslationY(0.0f);
        }
        boolean z = this.d;
        mu1 mu1Var = this.e;
        if (!z) {
            mu1Var.setTranslationY(0.0f);
        }
        vu1VarArr[0].setTranslationX(0.0f);
        vu1VarArr[1].setTranslationX(0.0f);
        wf0VarArr[1].setAlpha(1.0f);
        wf0VarArr[1].setScaleX(1.0f);
        wf0VarArr[1].setScaleY(1.0f);
        wf0VarArr[0].setAlpha(1.0f);
        wf0VarArr[0].setScaleX(1.0f);
        wf0VarArr[0].setScaleY(1.0f);
        kpa kpaVar2 = kpaVarArr[0];
        kpaVarArr[1] = kpaVar2;
        kpaVarArr[0] = kpaVar;
        kpaVar2.setVisibility(4);
        mu1[] mu1VarArr = wu1Var.X2;
        mu1 mu1Var2 = mu1VarArr[0];
        mu1VarArr[1] = mu1Var2;
        mu1VarArr[0] = mu1Var;
        mu1Var2.setVisibility(4);
        vu1 vu1Var2 = vu1VarArr[0];
        if (vu1Var != vu1Var2) {
            vu1VarArr[1] = vu1Var2;
            vu1VarArr[0] = vu1Var;
            vu1Var2.setVisibility(4);
        }
        if (this.f) {
            wf0VarArr[1].setImageBitmap(null);
            wf0VarArr[1].setVisibility(4);
        }
        wf0 wf0Var = wf0VarArr[1];
        wf0 wf0Var2 = wf0VarArr[0];
        wf0VarArr[1] = wf0Var2;
        wf0VarArr[0] = wf0Var;
        wf0Var2.setAlpha(1.0f);
        wf0VarArr[1].setScaleX(1.0f);
        wf0VarArr[1].setScaleY(1.0f);
        wf0VarArr[1].setVisibility(4);
        wu1Var.a3[0] = null;
        wu1Var.T2 = false;
    }
}
