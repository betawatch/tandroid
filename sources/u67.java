// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class u67 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ float c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ u67(KeyEvent.Callback callback, boolean z, float f, byte b) {
        this.a = b;
        this.d = callback;
        this.b = z;
        this.c = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        KeyEvent.Callback callback = this.d;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (!z) {
                    super/*android.app.Dialog*/.dismiss();
                    break;
                }
                break;
            default:
                u2a u2aVar = (u2a) callback;
                bxb bxbVar = u2aVar.e;
                u2aVar.i0 = null;
                u2aVar.j0 = z ? 1.0f : 0.0f;
                for (int i = 0; i < bxbVar.getChildCount(); i++) {
                    bxbVar.getChildAt(i).invalidate();
                }
                bxbVar.invalidate();
                u2aVar.p();
                if (!z) {
                    float childCount = u2aVar.l0 * bxbVar.getChildCount();
                    float scrollX = u2aVar.getScrollX();
                    float f = this.c;
                    float childCount2 = (scrollX + f) / (u2aVar.k0 * bxbVar.getChildCount());
                    float measuredWidth = (childCount - u2aVar.getMeasuredWidth()) / childCount;
                    if (childCount2 > measuredWidth) {
                        f = 0.0f;
                        childCount2 = measuredWidth;
                    }
                    float f2 = childCount * childCount2;
                    if (f2 - f < 0.0f) {
                        f2 = f;
                    }
                    u2aVar.m0 = (u2aVar.getScrollX() + f) - f2;
                    int i2 = (int) (f2 - f);
                    u2aVar.n0 = i2;
                    if (i2 < 0) {
                        u2aVar.n0 = 0;
                    }
                    for (int i3 = 0; i3 < bxbVar.getChildCount(); i3++) {
                        View childAt = bxbVar.getChildAt(i3);
                        if (childAt instanceof gcb) {
                            ((gcb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = bm.M(33.0f);
                    }
                    u2aVar.h0 = false;
                    u2aVar.getLayoutParams().height = bm.M(36.0f);
                    bxbVar.requestLayout();
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                super.onAnimationStart(animator);
                v67 v67Var = ((w67) this.d).E;
                v67Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    v67Var.setScaleX(f);
                    v67Var.setScaleY(f);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
