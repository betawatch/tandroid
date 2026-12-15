// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import org.telegram.ui.p;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jb8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ p c;

    public /* synthetic */ jb8(p pVar, boolean z, byte b) {
        this.a = b;
        this.c = pVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        p pVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = pVar.w;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    pVar.w = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = pVar.w;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    pVar.w = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        p pVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = pVar.w;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        pVar.r.setVisibility(4);
                        break;
                    } else {
                        pVar.n.getContentView().setVisibility(4);
                        break;
                    }
                }
                break;
            default:
                AnimatorSet animatorSet2 = pVar.w;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        pVar.s.setVisibility(4);
                        break;
                    } else {
                        pVar.V.setVisibility(4);
                        break;
                    }
                }
                break;
        }
    }
}
