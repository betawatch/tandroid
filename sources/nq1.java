// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class nq1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ lf0 c;
    public final /* synthetic */ gw1 d;
    public final /* synthetic */ kua e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ vv1 h;
    public final /* synthetic */ hw1 n;

    public nq1(hw1 hw1Var, boolean z, boolean z2, lf0 lf0Var, gw1 gw1Var, kua kuaVar, boolean z3, vv1 vv1Var) {
        this.n = hw1Var;
        this.a = z;
        this.b = z2;
        this.c = lf0Var;
        this.d = gw1Var;
        this.e = kuaVar;
        this.f = z3;
        this.h = vv1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        hw1 hw1Var = this.n;
        hw1Var.W2[1] = null;
        hw1Var.Q2[1].setTranslationY(0.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        AnimatorSet[] animatorSetArr = this.n.W2;
        if (animator.equals(animatorSetArr[1])) {
            lf0 lf0Var = this.c;
            boolean z = this.b;
            boolean z2 = this.a;
            if (!z2 && !z && lf0Var == null) {
                animatorSetArr[1] = null;
                return;
            }
            animatorSetArr[1] = new AnimatorSet();
            animatorSetArr[1].setInterpolator(r63.h);
            animatorSetArr[1].setDuration(360L);
            ArrayList arrayList = new ArrayList();
            if (z2) {
                arrayList.add(ObjectAnimator.ofFloat(this.d, (Property<gw1, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (z) {
                arrayList.add(ObjectAnimator.ofFloat(this.e, (Property<kua, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (this.f) {
                arrayList.add(ObjectAnimator.ofFloat(this.h, (Property<vv1, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (lf0Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(lf0Var, (Property<lf0, Float>) View.TRANSLATION_Y, 0.0f));
            }
            animatorSetArr[1].addListener(new l91((Object) this, (byte) 7));
            animatorSetArr[1].playTogether(arrayList);
            animatorSetArr[1].start();
        }
    }
}
