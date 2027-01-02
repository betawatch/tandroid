// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sp1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ vf0 c;
    public final /* synthetic */ ju1 d;
    public final /* synthetic */ nka e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ au1 h;
    public final /* synthetic */ ku1 n;

    public sp1(ku1 ku1Var, boolean z, boolean z2, vf0 vf0Var, ju1 ju1Var, nka nkaVar, boolean z3, au1 au1Var) {
        this.n = ku1Var;
        this.a = z;
        this.b = z2;
        this.c = vf0Var;
        this.d = ju1Var;
        this.e = nkaVar;
        this.f = z3;
        this.h = au1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        ku1 ku1Var = this.n;
        ku1Var.a3[1] = null;
        ku1Var.U2[1].setTranslationY(0.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        AnimatorSet[] animatorSetArr = this.n.a3;
        if (animator.equals(animatorSetArr[1])) {
            vf0 vf0Var = this.c;
            boolean z = this.b;
            boolean z2 = this.a;
            if (!z2 && !z && vf0Var == null) {
                animatorSetArr[1] = null;
                return;
            }
            animatorSetArr[1] = new AnimatorSet();
            animatorSetArr[1].setInterpolator(q33.h);
            animatorSetArr[1].setDuration(360L);
            ArrayList arrayList = new ArrayList();
            if (z2) {
                arrayList.add(ObjectAnimator.ofFloat(this.d, (Property<ju1, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (z) {
                arrayList.add(ObjectAnimator.ofFloat(this.e, (Property<nka, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (this.f) {
                arrayList.add(ObjectAnimator.ofFloat(this.h, (Property<au1, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (vf0Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(vf0Var, (Property<vf0, Float>) View.TRANSLATION_Y, 0.0f));
            }
            animatorSetArr[1].addListener(new cz0(this, (byte) 8));
            animatorSetArr[1].playTogether(arrayList);
            animatorSetArr[1].start();
        }
    }
}
