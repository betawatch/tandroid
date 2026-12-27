// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class as1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ vg0 c;
    public final /* synthetic */ px1 d;
    public final /* synthetic */ j4b e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ ex1 h;
    public final /* synthetic */ qx1 n;

    public as1(qx1 qx1Var, boolean z, boolean z2, vg0 vg0Var, px1 px1Var, j4b j4bVar, boolean z3, ex1 ex1Var) {
        this.n = qx1Var;
        this.a = z;
        this.b = z2;
        this.c = vg0Var;
        this.d = px1Var;
        this.e = j4bVar;
        this.f = z3;
        this.h = ex1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        qx1 qx1Var = this.n;
        qx1Var.a3[1] = null;
        qx1Var.U2[1].setTranslationY(0.0f);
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
            animatorSetArr[1].setInterpolator(c93.h);
            animatorSetArr[1].setDuration(360L);
            ArrayList arrayList = new ArrayList();
            if (z2) {
                arrayList.add(ObjectAnimator.ofFloat(this.d, (Property<px1, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (z) {
                arrayList.add(ObjectAnimator.ofFloat(this.e, (Property<j4b, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (this.f) {
                arrayList.add(ObjectAnimator.ofFloat(this.h, (Property<ex1, Float>) View.TRANSLATION_Y, 0.0f));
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
