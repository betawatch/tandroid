// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mq1 extends AnimatorListenerAdapter {
    public final /* synthetic */ fw1 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ vva c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ uv1 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ gw1 h;

    public mq1(gw1 gw1Var, fw1 fw1Var, boolean z, vva vvaVar, boolean z2, uv1 uv1Var, boolean z3) {
        this.h = gw1Var;
        this.a = fw1Var;
        this.b = z;
        this.c = vvaVar;
        this.d = z2;
        this.e = uv1Var;
        this.f = z3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        gw1 gw1Var = this.h;
        fw1[] fw1VarArr = gw1Var.R2;
        vva[] vvaVarArr = gw1Var.S2;
        mf0[] mf0VarArr = gw1Var.Q2;
        Object tag = gw1Var.U2.getTag();
        NumberTextView numberTextView = gw1Var.U2;
        if (tag != null) {
            numberTextView.setVisibility(4);
            int a7 = gw1Var.a7();
            gw1Var.U2.a(Math.min(a7 - 1, Math.max(1, a7 - gw1Var.a5[0])), false);
        } else {
            numberTextView.setAlpha(1.0f);
        }
        gw1Var.U2.setTranslationY(0.0f);
        vvaVarArr[0].setTranslationX(0.0f);
        vvaVarArr[1].setTranslationX(0.0f);
        gw1Var.U2.setTranslationX(gw1Var.V2 + 0.0f);
        fw1 fw1Var = this.a;
        fw1Var.setTranslationY(0.0f);
        vva vvaVar = this.c;
        if (!this.b) {
            fw1Var.setTranslationY(0.0f);
            vvaVar.setTranslationY(0.0f);
        }
        boolean z = this.d;
        uv1 uv1Var = this.e;
        if (!z) {
            uv1Var.setTranslationY(0.0f);
        }
        fw1VarArr[0].setTranslationX(0.0f);
        fw1VarArr[1].setTranslationX(0.0f);
        mf0VarArr[1].setAlpha(1.0f);
        mf0VarArr[1].setScaleX(1.0f);
        mf0VarArr[1].setScaleY(1.0f);
        mf0VarArr[0].setAlpha(1.0f);
        mf0VarArr[0].setScaleX(1.0f);
        mf0VarArr[0].setScaleY(1.0f);
        vva vvaVar2 = vvaVarArr[0];
        vvaVarArr[1] = vvaVar2;
        vvaVarArr[0] = vvaVar;
        vvaVar2.setVisibility(4);
        uv1[] uv1VarArr = gw1Var.T2;
        uv1 uv1Var2 = uv1VarArr[0];
        uv1VarArr[1] = uv1Var2;
        uv1VarArr[0] = uv1Var;
        uv1Var2.setVisibility(4);
        fw1 fw1Var2 = fw1VarArr[0];
        if (fw1Var != fw1Var2) {
            fw1VarArr[1] = fw1Var2;
            fw1VarArr[0] = fw1Var;
            fw1Var2.setVisibility(4);
        }
        if (this.f) {
            mf0VarArr[1].setImageBitmap(null);
            mf0VarArr[1].setVisibility(4);
        }
        mf0 mf0Var = mf0VarArr[1];
        mf0 mf0Var2 = mf0VarArr[0];
        mf0VarArr[1] = mf0Var2;
        mf0VarArr[0] = mf0Var;
        mf0Var2.setAlpha(1.0f);
        mf0VarArr[1].setScaleX(1.0f);
        mf0VarArr[1].setScaleY(1.0f);
        mf0VarArr[1].setVisibility(4);
        gw1Var.W2[0] = null;
        gw1Var.P2 = false;
    }
}
