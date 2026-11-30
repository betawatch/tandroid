// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class fp1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ de0 c;
    public final /* synthetic */ bv1 d;
    public final /* synthetic */ xpa e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ qu1 h;
    public final /* synthetic */ cv1 n;

    public fp1(cv1 cv1Var, boolean z, boolean z2, de0 de0Var, bv1 bv1Var, xpa xpaVar, boolean z3, qu1 qu1Var) {
        this.n = cv1Var;
        this.a = z;
        this.b = z2;
        this.c = de0Var;
        this.d = bv1Var;
        this.e = xpaVar;
        this.f = z3;
        this.h = qu1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        cv1 cv1Var = this.n;
        cv1Var.W2[1] = null;
        cv1Var.Q2[1].setTranslationY(0.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        AnimatorSet[] animatorSetArr = this.n.W2;
        if (animator.equals(animatorSetArr[1])) {
            de0 de0Var = this.c;
            boolean z = this.b;
            boolean z2 = this.a;
            if (!z2 && !z && de0Var == null) {
                animatorSetArr[1] = null;
                return;
            }
            animatorSetArr[1] = new AnimatorSet();
            animatorSetArr[1].setInterpolator(v43.h);
            animatorSetArr[1].setDuration(360L);
            ArrayList arrayList = new ArrayList();
            if (z2) {
                arrayList.add(ObjectAnimator.ofFloat(this.d, (Property<bv1, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (z) {
                arrayList.add(ObjectAnimator.ofFloat(this.e, (Property<xpa, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (this.f) {
                arrayList.add(ObjectAnimator.ofFloat(this.h, (Property<qu1, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (de0Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(de0Var, (Property<de0, Float>) View.TRANSLATION_Y, 0.0f));
            }
            animatorSetArr[1].addListener(new lb1((Object) this, (byte) 5));
            animatorSetArr[1].playTogether(arrayList);
            animatorSetArr[1].start();
        }
    }
}
