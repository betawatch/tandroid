// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dq1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ df0 c;
    public final /* synthetic */ yv1 d;
    public final /* synthetic */ yoa e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ nv1 h;
    public final /* synthetic */ zv1 n;

    public dq1(zv1 zv1Var, boolean z, boolean z2, df0 df0Var, yv1 yv1Var, yoa yoaVar, boolean z3, nv1 nv1Var) {
        this.n = zv1Var;
        this.a = z;
        this.b = z2;
        this.c = df0Var;
        this.d = yv1Var;
        this.e = yoaVar;
        this.f = z3;
        this.h = nv1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        zv1 zv1Var = this.n;
        zv1Var.W2[1] = null;
        zv1Var.Q2[1].setTranslationY(0.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        AnimatorSet[] animatorSetArr = this.n.W2;
        if (animator.equals(animatorSetArr[1])) {
            df0 df0Var = this.c;
            boolean z = this.b;
            boolean z2 = this.a;
            if (!z2 && !z && df0Var == null) {
                animatorSetArr[1] = null;
                return;
            }
            animatorSetArr[1] = new AnimatorSet();
            animatorSetArr[1].setInterpolator(r53.h);
            animatorSetArr[1].setDuration(360L);
            ArrayList arrayList = new ArrayList();
            if (z2) {
                arrayList.add(ObjectAnimator.ofFloat(this.d, (Property<yv1, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (z) {
                arrayList.add(ObjectAnimator.ofFloat(this.e, (Property<yoa, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (this.f) {
                arrayList.add(ObjectAnimator.ofFloat(this.h, (Property<nv1, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (df0Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(df0Var, (Property<df0, Float>) View.TRANSLATION_Y, 0.0f));
            }
            animatorSetArr[1].addListener(new c91((Object) this, (byte) 7));
            animatorSetArr[1].playTogether(arrayList);
            animatorSetArr[1].start();
        }
    }
}
