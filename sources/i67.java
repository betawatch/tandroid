// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class i67 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ float c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ i67(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                l2a l2aVar = (l2a) callback;
                xwb xwbVar = l2aVar.e;
                l2aVar.i0 = null;
                l2aVar.j0 = z ? 1.0f : 0.0f;
                for (int i = 0; i < xwbVar.getChildCount(); i++) {
                    xwbVar.getChildAt(i).invalidate();
                }
                xwbVar.invalidate();
                l2aVar.p();
                if (!z) {
                    float childCount = l2aVar.l0 * xwbVar.getChildCount();
                    float scrollX = l2aVar.getScrollX();
                    float f = this.c;
                    float childCount2 = (scrollX + f) / (l2aVar.k0 * xwbVar.getChildCount());
                    float measuredWidth = (childCount - l2aVar.getMeasuredWidth()) / childCount;
                    if (childCount2 > measuredWidth) {
                        f = 0.0f;
                        childCount2 = measuredWidth;
                    }
                    float f2 = childCount * childCount2;
                    if (f2 - f < 0.0f) {
                        f2 = f;
                    }
                    l2aVar.m0 = (l2aVar.getScrollX() + f) - f2;
                    int i2 = (int) (f2 - f);
                    l2aVar.n0 = i2;
                    if (i2 < 0) {
                        l2aVar.n0 = 0;
                    }
                    for (int i3 = 0; i3 < xwbVar.getChildCount(); i3++) {
                        View childAt = xwbVar.getChildAt(i3);
                        if (childAt instanceof ccb) {
                            ((ccb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = am.M(33.0f);
                    }
                    l2aVar.h0 = false;
                    l2aVar.getLayoutParams().height = am.M(36.0f);
                    xwbVar.requestLayout();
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
                j67 j67Var = ((k67) this.d).E;
                j67Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    j67Var.setScaleX(f);
                    j67Var.setScaleY(f);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
