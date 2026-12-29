// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sq1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ cg0 c;
    public final /* synthetic */ xv1 d;
    public final /* synthetic */ bwa e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ ov1 h;
    public final /* synthetic */ yv1 n;

    public sq1(yv1 yv1Var, boolean z, boolean z2, cg0 cg0Var, xv1 xv1Var, bwa bwaVar, boolean z3, ov1 ov1Var) {
        this.n = yv1Var;
        this.a = z;
        this.b = z2;
        this.c = cg0Var;
        this.d = xv1Var;
        this.e = bwaVar;
        this.f = z3;
        this.h = ov1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        yv1 yv1Var = this.n;
        yv1Var.a3[1] = null;
        yv1Var.U2[1].setTranslationY(0.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        AnimatorSet[] animatorSetArr = this.n.a3;
        if (animator.equals(animatorSetArr[1])) {
            cg0 cg0Var = this.c;
            boolean z = this.b;
            boolean z2 = this.a;
            if (!z2 && !z && cg0Var == null) {
                animatorSetArr[1] = null;
                return;
            }
            animatorSetArr[1] = new AnimatorSet();
            animatorSetArr[1].setInterpolator(i63.h);
            animatorSetArr[1].setDuration(360L);
            ArrayList arrayList = new ArrayList();
            if (z2) {
                arrayList.add(ObjectAnimator.ofFloat(this.d, (Property<xv1, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (z) {
                arrayList.add(ObjectAnimator.ofFloat(this.e, (Property<bwa, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (this.f) {
                arrayList.add(ObjectAnimator.ofFloat(this.h, (Property<ov1, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (cg0Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(cg0Var, (Property<cg0, Float>) View.TRANSLATION_Y, 0.0f));
            }
            animatorSetArr[1].addListener(new sz0(this, (byte) 8));
            animatorSetArr[1].playTogether(arrayList);
            animatorSetArr[1].start();
        }
    }
}
