// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class eq1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ af0 c;
    public final /* synthetic */ aw1 d;
    public final /* synthetic */ ura e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ pv1 h;
    public final /* synthetic */ bw1 n;

    public eq1(bw1 bw1Var, boolean z, boolean z2, af0 af0Var, aw1 aw1Var, ura uraVar, boolean z3, pv1 pv1Var) {
        this.n = bw1Var;
        this.a = z;
        this.b = z2;
        this.c = af0Var;
        this.d = aw1Var;
        this.e = uraVar;
        this.f = z3;
        this.h = pv1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        bw1 bw1Var = this.n;
        bw1Var.W2[1] = null;
        bw1Var.Q2[1].setTranslationY(0.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        AnimatorSet[] animatorSetArr = this.n.W2;
        if (animator.equals(animatorSetArr[1])) {
            af0 af0Var = this.c;
            boolean z = this.b;
            boolean z2 = this.a;
            if (!z2 && !z && af0Var == null) {
                animatorSetArr[1] = null;
                return;
            }
            animatorSetArr[1] = new AnimatorSet();
            animatorSetArr[1].setInterpolator(j63.h);
            animatorSetArr[1].setDuration(360L);
            ArrayList arrayList = new ArrayList();
            if (z2) {
                arrayList.add(ObjectAnimator.ofFloat(this.d, (Property<aw1, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (z) {
                arrayList.add(ObjectAnimator.ofFloat(this.e, (Property<ura, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (this.f) {
                arrayList.add(ObjectAnimator.ofFloat(this.h, (Property<pv1, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (af0Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(af0Var, (Property<af0, Float>) View.TRANSLATION_Y, 0.0f));
            }
            animatorSetArr[1].addListener(new z81((Object) this, (byte) 7));
            animatorSetArr[1].playTogether(arrayList);
            animatorSetArr[1].start();
        }
    }
}
