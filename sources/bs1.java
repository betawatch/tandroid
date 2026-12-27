// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bs1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ vg0 c;
    public final /* synthetic */ qx1 d;
    public final /* synthetic */ i5b e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ fx1 h;
    public final /* synthetic */ rx1 n;

    public bs1(rx1 rx1Var, boolean z, boolean z2, vg0 vg0Var, qx1 qx1Var, i5b i5bVar, boolean z3, fx1 fx1Var) {
        this.n = rx1Var;
        this.a = z;
        this.b = z2;
        this.c = vg0Var;
        this.d = qx1Var;
        this.e = i5bVar;
        this.f = z3;
        this.h = fx1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        rx1 rx1Var = this.n;
        rx1Var.a3[1] = null;
        rx1Var.U2[1].setTranslationY(0.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        AnimatorSet[] animatorSetArr = this.n.a3;
        if (animator.equals(animatorSetArr[1])) {
            vg0 vg0Var = this.c;
            boolean z = this.b;
            boolean z2 = this.a;
            if (!z2 && !z && vg0Var == null) {
                animatorSetArr[1] = null;
                return;
            }
            animatorSetArr[1] = new AnimatorSet();
            animatorSetArr[1].setInterpolator(d93.h);
            animatorSetArr[1].setDuration(360L);
            ArrayList arrayList = new ArrayList();
            if (z2) {
                arrayList.add(ObjectAnimator.ofFloat(this.d, (Property<qx1, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (z) {
                arrayList.add(ObjectAnimator.ofFloat(this.e, (Property<i5b, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (this.f) {
                arrayList.add(ObjectAnimator.ofFloat(this.h, (Property<fx1, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (vg0Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(vg0Var, (Property<vg0, Float>) View.TRANSLATION_Y, 0.0f));
            }
            animatorSetArr[1].addListener(new k01(this, (byte) 9));
            animatorSetArr[1].playTogether(arrayList);
            animatorSetArr[1].start();
        }
    }
}
