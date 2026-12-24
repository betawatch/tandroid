// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class dpa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ tpa c;

    public /* synthetic */ dpa(tpa tpaVar, boolean z, byte b) {
        this.a = b;
        this.c = tpaVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        tpa tpaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = tpaVar.K1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[0] = null;
                    break;
                }
                break;
            default:
                if (animator.equals(tpaVar.u1)) {
                    tpaVar.u1 = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        tpa tpaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = tpaVar.K1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        tpaVar.J1[0].setVisibility(4);
                    }
                    animatorSetArr[0] = null;
                    break;
                }
                break;
            default:
                FrameLayout frameLayout = tpaVar.m1;
                if (animator.equals(tpaVar.u1)) {
                    if (!z) {
                        tpaVar.i1.setVisibility(4);
                        FrameLayout frameLayout2 = tpaVar.T1;
                        if (frameLayout2 != null && frameLayout == null) {
                            frameLayout2.setVisibility(4);
                        }
                        tpaVar.l1.setVisibility(4);
                    } else if (frameLayout != null) {
                        frameLayout.setVisibility(4);
                    }
                    tpaVar.u1 = null;
                    break;
                }
                break;
        }
    }
}
