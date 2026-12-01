// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class g47 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ float c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ g47(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                qz9 qz9Var = (qz9) callback;
                qtb qtbVar = qz9Var.e;
                qz9Var.i0 = null;
                qz9Var.j0 = z ? 1.0f : 0.0f;
                for (int i = 0; i < qtbVar.getChildCount(); i++) {
                    qtbVar.getChildAt(i).invalidate();
                }
                qtbVar.invalidate();
                qz9Var.p();
                if (!z) {
                    float childCount = qz9Var.l0 * qtbVar.getChildCount();
                    float scrollX = qz9Var.getScrollX();
                    float f = this.c;
                    float childCount2 = (scrollX + f) / (qz9Var.k0 * qtbVar.getChildCount());
                    float measuredWidth = (childCount - qz9Var.getMeasuredWidth()) / childCount;
                    if (childCount2 > measuredWidth) {
                        f = 0.0f;
                        childCount2 = measuredWidth;
                    }
                    float f2 = childCount * childCount2;
                    if (f2 - f < 0.0f) {
                        f2 = f;
                    }
                    qz9Var.m0 = (qz9Var.getScrollX() + f) - f2;
                    int i2 = (int) (f2 - f);
                    qz9Var.n0 = i2;
                    if (i2 < 0) {
                        qz9Var.n0 = 0;
                    }
                    for (int i3 = 0; i3 < qtbVar.getChildCount(); i3++) {
                        View childAt = qtbVar.getChildAt(i3);
                        if (childAt instanceof v8b) {
                            ((v8b) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = gl.M(33.0f);
                    }
                    qz9Var.h0 = false;
                    qz9Var.getLayoutParams().height = gl.M(36.0f);
                    qtbVar.requestLayout();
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
                h47 h47Var = ((i47) this.d).E;
                h47Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    h47Var.setScaleX(f);
                    h47Var.setScaleY(f);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
