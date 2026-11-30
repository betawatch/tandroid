// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class h37 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ float c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ h37(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                oy9 oy9Var = (oy9) callback;
                lsb lsbVar = oy9Var.e;
                oy9Var.i0 = null;
                oy9Var.j0 = z ? 1.0f : 0.0f;
                for (int i = 0; i < lsbVar.getChildCount(); i++) {
                    lsbVar.getChildAt(i).invalidate();
                }
                lsbVar.invalidate();
                oy9Var.p();
                if (!z) {
                    float childCount = oy9Var.l0 * lsbVar.getChildCount();
                    float scrollX = oy9Var.getScrollX();
                    float f = this.c;
                    float childCount2 = (scrollX + f) / (oy9Var.k0 * lsbVar.getChildCount());
                    float measuredWidth = (childCount - oy9Var.getMeasuredWidth()) / childCount;
                    if (childCount2 > measuredWidth) {
                        f = 0.0f;
                        childCount2 = measuredWidth;
                    }
                    float f2 = childCount * childCount2;
                    if (f2 - f < 0.0f) {
                        f2 = f;
                    }
                    oy9Var.m0 = (oy9Var.getScrollX() + f) - f2;
                    int i2 = (int) (f2 - f);
                    oy9Var.n0 = i2;
                    if (i2 < 0) {
                        oy9Var.n0 = 0;
                    }
                    for (int i3 = 0; i3 < lsbVar.getChildCount(); i3++) {
                        View childAt = lsbVar.getChildAt(i3);
                        if (childAt instanceof q7b) {
                            ((q7b) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = hl.M(33.0f);
                    }
                    oy9Var.h0 = false;
                    oy9Var.getLayoutParams().height = hl.M(36.0f);
                    lsbVar.requestLayout();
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
                i37 i37Var = ((j37) this.d).E;
                i37Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    i37Var.setScaleX(f);
                    i37Var.setScaleY(f);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
