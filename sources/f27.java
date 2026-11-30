// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class f27 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ float c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ f27(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                hx9 hx9Var = (hx9) callback;
                drb drbVar = hx9Var.e;
                hx9Var.i0 = null;
                hx9Var.j0 = z ? 1.0f : 0.0f;
                for (int i = 0; i < drbVar.getChildCount(); i++) {
                    drbVar.getChildAt(i).invalidate();
                }
                drbVar.invalidate();
                hx9Var.p();
                if (!z) {
                    float childCount = hx9Var.l0 * drbVar.getChildCount();
                    float scrollX = hx9Var.getScrollX();
                    float f = this.c;
                    float childCount2 = (scrollX + f) / (hx9Var.k0 * drbVar.getChildCount());
                    float measuredWidth = (childCount - hx9Var.getMeasuredWidth()) / childCount;
                    if (childCount2 > measuredWidth) {
                        f = 0.0f;
                        childCount2 = measuredWidth;
                    }
                    float f2 = childCount * childCount2;
                    if (f2 - f < 0.0f) {
                        f2 = f;
                    }
                    hx9Var.m0 = (hx9Var.getScrollX() + f) - f2;
                    int i2 = (int) (f2 - f);
                    hx9Var.n0 = i2;
                    if (i2 < 0) {
                        hx9Var.n0 = 0;
                    }
                    for (int i3 = 0; i3 < drbVar.getChildCount(); i3++) {
                        View childAt = drbVar.getChildAt(i3);
                        if (childAt instanceof k6b) {
                            ((k6b) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = gl.M(33.0f);
                    }
                    hx9Var.h0 = false;
                    hx9Var.getLayoutParams().height = gl.M(36.0f);
                    drbVar.requestLayout();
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
                g27 g27Var = ((h27) this.d).E;
                g27Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    g27Var.setScaleX(f);
                    g27Var.setScaleY(f);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
