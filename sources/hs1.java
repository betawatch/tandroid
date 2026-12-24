// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hs1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ yg0 c;
    public final /* synthetic */ xx1 d;
    public final /* synthetic */ p5b e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ mx1 h;
    public final /* synthetic */ yx1 n;

    public hs1(yx1 yx1Var, boolean z, boolean z2, yg0 yg0Var, xx1 xx1Var, p5b p5bVar, boolean z3, mx1 mx1Var) {
        this.n = yx1Var;
        this.a = z;
        this.b = z2;
        this.c = yg0Var;
        this.d = xx1Var;
        this.e = p5bVar;
        this.f = z3;
        this.h = mx1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        yx1 yx1Var = this.n;
        yx1Var.a3[1] = null;
        yx1Var.U2[1].setTranslationY(0.0f);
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
            animatorSetArr[1].setInterpolator(m93.h);
            animatorSetArr[1].setDuration(360L);
            ArrayList arrayList = new ArrayList();
            if (z2) {
                arrayList.add(ObjectAnimator.ofFloat(this.d, (Property<xx1, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (z) {
                arrayList.add(ObjectAnimator.ofFloat(this.e, (Property<p5b, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (this.f) {
                arrayList.add(ObjectAnimator.ofFloat(this.h, (Property<mx1, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (yg0Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(yg0Var, (Property<yg0, Float>) View.TRANSLATION_Y, 0.0f));
            }
            animatorSetArr[1].addListener(new q01(this, (byte) 9));
            animatorSetArr[1].playTogether(arrayList);
            animatorSetArr[1].start();
        }
    }
}
