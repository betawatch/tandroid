// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class lq1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ mf0 c;
    public final /* synthetic */ fw1 d;
    public final /* synthetic */ sva e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ uv1 h;
    public final /* synthetic */ gw1 n;

    public lq1(gw1 gw1Var, boolean z, boolean z2, mf0 mf0Var, fw1 fw1Var, sva svaVar, boolean z3, uv1 uv1Var) {
        this.n = gw1Var;
        this.a = z;
        this.b = z2;
        this.c = mf0Var;
        this.d = fw1Var;
        this.e = svaVar;
        this.f = z3;
        this.h = uv1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        gw1 gw1Var = this.n;
        gw1Var.W2[1] = null;
        gw1Var.Q2[1].setTranslationY(0.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        AnimatorSet[] animatorSetArr = this.n.W2;
        if (animator.equals(animatorSetArr[1])) {
            mf0 mf0Var = this.c;
            boolean z = this.b;
            boolean z2 = this.a;
            if (!z2 && !z && mf0Var == null) {
                animatorSetArr[1] = null;
                return;
            }
            animatorSetArr[1] = new AnimatorSet();
            animatorSetArr[1].setInterpolator(f73.h);
            animatorSetArr[1].setDuration(360L);
            ArrayList arrayList = new ArrayList();
            if (z2) {
                arrayList.add(ObjectAnimator.ofFloat(this.d, (Property<fw1, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (z) {
                arrayList.add(ObjectAnimator.ofFloat(this.e, (Property<sva, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (this.f) {
                arrayList.add(ObjectAnimator.ofFloat(this.h, (Property<uv1, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (mf0Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(mf0Var, (Property<mf0, Float>) View.TRANSLATION_Y, 0.0f));
            }
            animatorSetArr[1].addListener(new o91((Object) this, (byte) 7));
            animatorSetArr[1].playTogether(arrayList);
            animatorSetArr[1].start();
        }
    }
}
