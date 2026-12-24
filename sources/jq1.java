// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class jq1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ mf0 c;
    public final /* synthetic */ yv1 d;
    public final /* synthetic */ xxa e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ nv1 h;
    public final /* synthetic */ zv1 n;

    public jq1(zv1 zv1Var, boolean z, boolean z2, mf0 mf0Var, yv1 yv1Var, xxa xxaVar, boolean z3, nv1 nv1Var) {
        this.n = zv1Var;
        this.a = z;
        this.b = z2;
        this.c = mf0Var;
        this.d = yv1Var;
        this.e = xxaVar;
        this.f = z3;
        this.h = nv1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        zv1 zv1Var = this.n;
        zv1Var.X2[1] = null;
        zv1Var.R2[1].setTranslationY(0.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        AnimatorSet[] animatorSetArr = this.n.X2;
        if (animator.equals(animatorSetArr[1])) {
            mf0 mf0Var = this.c;
            boolean z = this.b;
            boolean z2 = this.a;
            if (!z2 && !z && mf0Var == null) {
                animatorSetArr[1] = null;
                return;
            }
            animatorSetArr[1] = new AnimatorSet();
            animatorSetArr[1].setInterpolator(a73.h);
            animatorSetArr[1].setDuration(360L);
            ArrayList arrayList = new ArrayList();
            if (z2) {
                arrayList.add(ObjectAnimator.ofFloat(this.d, (Property<yv1, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (z) {
                arrayList.add(ObjectAnimator.ofFloat(this.e, (Property<xxa, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (this.f) {
                arrayList.add(ObjectAnimator.ofFloat(this.h, (Property<nv1, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (mf0Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(mf0Var, (Property<mf0, Float>) View.TRANSLATION_Y, 0.0f));
            }
            animatorSetArr[1].addListener(new l91((Object) this, (byte) 7));
            animatorSetArr[1].playTogether(arrayList);
            animatorSetArr[1].start();
        }
    }
}
