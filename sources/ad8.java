// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import org.telegram.ui.m;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ad8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ m c;

    public /* synthetic */ ad8(m mVar, boolean z, byte b) {
        this.a = b;
        this.c = mVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        m mVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = mVar.w;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    mVar.w = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = mVar.w;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    mVar.w = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        m mVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = mVar.w;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        mVar.r.setVisibility(4);
                        break;
                    } else {
                        mVar.n.getContentView().setVisibility(4);
                        break;
                    }
                }
                break;
            default:
                AnimatorSet animatorSet2 = mVar.w;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        mVar.s.setVisibility(4);
                        break;
                    } else {
                        mVar.Y.setVisibility(4);
                        break;
                    }
                }
                break;
        }
    }
}
