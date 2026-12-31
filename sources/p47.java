// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class p47 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ float c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ p47(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                yy9 yy9Var = (yy9) callback;
                nve nveVar = yy9Var.e;
                yy9Var.l0 = null;
                yy9Var.m0 = z ? 1.0f : 0.0f;
                for (int i = 0; i < nveVar.getChildCount(); i++) {
                    nveVar.getChildAt(i).invalidate();
                }
                nveVar.invalidate();
                yy9Var.p();
                if (!z) {
                    float childCount = yy9Var.o0 * nveVar.getChildCount();
                    float scrollX = yy9Var.getScrollX();
                    float f = this.c;
                    float childCount2 = (scrollX + f) / (yy9Var.n0 * nveVar.getChildCount());
                    float measuredWidth = (childCount - yy9Var.getMeasuredWidth()) / childCount;
                    if (childCount2 > measuredWidth) {
                        f = 0.0f;
                        childCount2 = measuredWidth;
                    }
                    float f2 = childCount * childCount2;
                    if (f2 - f < 0.0f) {
                        f2 = f;
                    }
                    yy9Var.p0 = (yy9Var.getScrollX() + f) - f2;
                    int i2 = (int) (f2 - f);
                    yy9Var.q0 = i2;
                    if (i2 < 0) {
                        yy9Var.q0 = 0;
                    }
                    for (int i3 = 0; i3 < nveVar.getChildCount(); i3++) {
                        View childAt = nveVar.getChildAt(i3);
                        if (childAt instanceof o6b) {
                            ((o6b) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = pm.M(33.0f);
                    }
                    yy9Var.k0 = false;
                    yy9Var.getLayoutParams().height = pm.M(36.0f);
                    nveVar.requestLayout();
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
                q47 q47Var = ((r47) this.d).H;
                q47Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    q47Var.setScaleX(f);
                    q47Var.setScaleY(f);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
