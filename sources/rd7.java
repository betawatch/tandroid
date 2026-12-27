// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rd7 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ float c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ rd7(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                uba ubaVar = (uba) callback;
                tqd tqdVar = ubaVar.e;
                ubaVar.l0 = null;
                ubaVar.m0 = z ? 1.0f : 0.0f;
                for (int i = 0; i < tqdVar.getChildCount(); i++) {
                    tqdVar.getChildAt(i).invalidate();
                }
                tqdVar.invalidate();
                ubaVar.p();
                if (!z) {
                    float childCount = ubaVar.o0 * tqdVar.getChildCount();
                    float scrollX = ubaVar.getScrollX();
                    float f = this.c;
                    float childCount2 = (scrollX + f) / (ubaVar.n0 * tqdVar.getChildCount());
                    float measuredWidth = (childCount - ubaVar.getMeasuredWidth()) / childCount;
                    if (childCount2 > measuredWidth) {
                        f = 0.0f;
                        childCount2 = measuredWidth;
                    }
                    float f2 = childCount * childCount2;
                    if (f2 - f < 0.0f) {
                        f2 = f;
                    }
                    ubaVar.p0 = (ubaVar.getScrollX() + f) - f2;
                    int i2 = (int) (f2 - f);
                    ubaVar.q0 = i2;
                    if (i2 < 0) {
                        ubaVar.q0 = 0;
                    }
                    for (int i3 = 0; i3 < tqdVar.getChildCount(); i3++) {
                        View childAt = tqdVar.getChildAt(i3);
                        if (childAt instanceof fmb) {
                            ((fmb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = an.M(33.0f);
                    }
                    ubaVar.k0 = false;
                    ubaVar.getLayoutParams().height = an.M(36.0f);
                    tqdVar.requestLayout();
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
                sd7 sd7Var = ((td7) this.d).H;
                sd7Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    sd7Var.setScaleX(f);
                    sd7Var.setScaleY(f);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
