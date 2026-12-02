// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class f47 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ float c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ f47(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                rz9 rz9Var = (rz9) callback;
                stb stbVar = rz9Var.e;
                rz9Var.i0 = null;
                rz9Var.j0 = z ? 1.0f : 0.0f;
                for (int i = 0; i < stbVar.getChildCount(); i++) {
                    stbVar.getChildAt(i).invalidate();
                }
                stbVar.invalidate();
                rz9Var.p();
                if (!z) {
                    float childCount = rz9Var.l0 * stbVar.getChildCount();
                    float scrollX = rz9Var.getScrollX();
                    float f = this.c;
                    float childCount2 = (scrollX + f) / (rz9Var.k0 * stbVar.getChildCount());
                    float measuredWidth = (childCount - rz9Var.getMeasuredWidth()) / childCount;
                    if (childCount2 > measuredWidth) {
                        f = 0.0f;
                        childCount2 = measuredWidth;
                    }
                    float f2 = childCount * childCount2;
                    if (f2 - f < 0.0f) {
                        f2 = f;
                    }
                    rz9Var.m0 = (rz9Var.getScrollX() + f) - f2;
                    int i2 = (int) (f2 - f);
                    rz9Var.n0 = i2;
                    if (i2 < 0) {
                        rz9Var.n0 = 0;
                    }
                    for (int i3 = 0; i3 < stbVar.getChildCount(); i3++) {
                        View childAt = stbVar.getChildAt(i3);
                        if (childAt instanceof w8b) {
                            ((w8b) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = gl.M(33.0f);
                    }
                    rz9Var.h0 = false;
                    rz9Var.getLayoutParams().height = gl.M(36.0f);
                    stbVar.requestLayout();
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
                g47 g47Var = ((h47) this.d).E;
                g47Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    g47Var.setScaleX(f);
                    g47Var.setScaleY(f);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
