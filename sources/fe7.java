// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fe7 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ float c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ fe7(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                tca tcaVar = (tca) callback;
                csd csdVar = tcaVar.e;
                tcaVar.l0 = null;
                tcaVar.m0 = z ? 1.0f : 0.0f;
                for (int i = 0; i < csdVar.getChildCount(); i++) {
                    csdVar.getChildAt(i).invalidate();
                }
                csdVar.invalidate();
                tcaVar.p();
                if (!z) {
                    float childCount = tcaVar.o0 * csdVar.getChildCount();
                    float scrollX = tcaVar.getScrollX();
                    float f = this.c;
                    float childCount2 = (scrollX + f) / (tcaVar.n0 * csdVar.getChildCount());
                    float measuredWidth = (childCount - tcaVar.getMeasuredWidth()) / childCount;
                    if (childCount2 > measuredWidth) {
                        f = 0.0f;
                        childCount2 = measuredWidth;
                    }
                    float f2 = childCount * childCount2;
                    if (f2 - f < 0.0f) {
                        f2 = f;
                    }
                    tcaVar.p0 = (tcaVar.getScrollX() + f) - f2;
                    int i2 = (int) (f2 - f);
                    tcaVar.q0 = i2;
                    if (i2 < 0) {
                        tcaVar.q0 = 0;
                    }
                    for (int i3 = 0; i3 < csdVar.getChildCount(); i3++) {
                        View childAt = csdVar.getChildAt(i3);
                        if (childAt instanceof enb) {
                            ((enb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = an.M(33.0f);
                    }
                    tcaVar.k0 = false;
                    tcaVar.getLayoutParams().height = an.M(36.0f);
                    csdVar.requestLayout();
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
                ge7 ge7Var = ((he7) this.d).H;
                ge7Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    ge7Var.setScaleX(f);
                    ge7Var.setScaleY(f);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
