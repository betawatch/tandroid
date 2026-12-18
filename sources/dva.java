// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dva extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ tva c;

    public /* synthetic */ dva(tva tvaVar, boolean z, byte b) {
        this.a = b;
        this.c = tvaVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        tva tvaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = tvaVar.N1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[0] = null;
                    break;
                }
                break;
            default:
                if (animator.equals(tvaVar.x1)) {
                    tvaVar.x1 = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        tva tvaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = tvaVar.N1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        tvaVar.M1[0].setVisibility(4);
                    }
                    animatorSetArr[0] = null;
                    break;
                }
                break;
            default:
                FrameLayout frameLayout = tvaVar.p1;
                if (animator.equals(tvaVar.x1)) {
                    if (!z) {
                        tvaVar.l1.setVisibility(4);
                        FrameLayout frameLayout2 = tvaVar.W1;
                        if (frameLayout2 != null && frameLayout == null) {
                            frameLayout2.setVisibility(4);
                        }
                        tvaVar.o1.setVisibility(4);
                    } else if (frameLayout != null) {
                        frameLayout.setVisibility(4);
                    }
                    tvaVar.x1 = null;
                    break;
                }
                break;
        }
    }
}
