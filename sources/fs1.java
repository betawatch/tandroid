// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fs1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ yg0 c;
    public final /* synthetic */ vx1 d;
    public final /* synthetic */ q4b e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ kx1 h;
    public final /* synthetic */ wx1 n;

    public fs1(wx1 wx1Var, boolean z, boolean z2, yg0 yg0Var, vx1 vx1Var, q4b q4bVar, boolean z3, kx1 kx1Var) {
        this.n = wx1Var;
        this.a = z;
        this.b = z2;
        this.c = yg0Var;
        this.d = vx1Var;
        this.e = q4bVar;
        this.f = z3;
        this.h = kx1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        wx1 wx1Var = this.n;
        wx1Var.a3[1] = null;
        wx1Var.U2[1].setTranslationY(0.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        AnimatorSet[] animatorSetArr = this.n.a3;
        if (animator.equals(animatorSetArr[1])) {
            yg0 yg0Var = this.c;
            boolean z = this.b;
            boolean z2 = this.a;
            if (!z2 && !z && yg0Var == null) {
                animatorSetArr[1] = null;
                return;
            }
            animatorSetArr[1] = new AnimatorSet();
            animatorSetArr[1].setInterpolator(k93.h);
            animatorSetArr[1].setDuration(360L);
            ArrayList arrayList = new ArrayList();
            if (z2) {
                arrayList.add(ObjectAnimator.ofFloat(this.d, (Property<vx1, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (z) {
                arrayList.add(ObjectAnimator.ofFloat(this.e, (Property<q4b, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (this.f) {
                arrayList.add(ObjectAnimator.ofFloat(this.h, (Property<kx1, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (yg0Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(yg0Var, (Property<yg0, Float>) View.TRANSLATION_Y, 0.0f));
            }
            animatorSetArr[1].addListener(new p01(this, (byte) 9));
            animatorSetArr[1].playTogether(arrayList);
            animatorSetArr[1].start();
        }
    }
}
