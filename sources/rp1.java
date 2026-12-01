// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class rp1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ne0 c;
    public final /* synthetic */ nv1 d;
    public final /* synthetic */ era e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ cv1 h;
    public final /* synthetic */ ov1 n;

    public rp1(ov1 ov1Var, boolean z, boolean z2, ne0 ne0Var, nv1 nv1Var, era eraVar, boolean z3, cv1 cv1Var) {
        this.n = ov1Var;
        this.a = z;
        this.b = z2;
        this.c = ne0Var;
        this.d = nv1Var;
        this.e = eraVar;
        this.f = z3;
        this.h = cv1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        ov1 ov1Var = this.n;
        ov1Var.W2[1] = null;
        ov1Var.Q2[1].setTranslationY(0.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        AnimatorSet[] animatorSetArr = this.n.W2;
        if (animator.equals(animatorSetArr[1])) {
            ne0 ne0Var = this.c;
            boolean z = this.b;
            boolean z2 = this.a;
            if (!z2 && !z && ne0Var == null) {
                animatorSetArr[1] = null;
                return;
            }
            animatorSetArr[1] = new AnimatorSet();
            animatorSetArr[1].setInterpolator(q53.h);
            animatorSetArr[1].setDuration(360L);
            ArrayList arrayList = new ArrayList();
            if (z2) {
                arrayList.add(ObjectAnimator.ofFloat(this.d, (Property<nv1, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (z) {
                arrayList.add(ObjectAnimator.ofFloat(this.e, (Property<era, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (this.f) {
                arrayList.add(ObjectAnimator.ofFloat(this.h, (Property<cv1, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (ne0Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(ne0Var, (Property<ne0, Float>) View.TRANSLATION_Y, 0.0f));
            }
            animatorSetArr[1].addListener(new n81((Object) this, (byte) 7));
            animatorSetArr[1].playTogether(arrayList);
            animatorSetArr[1].start();
        }
    }
}
