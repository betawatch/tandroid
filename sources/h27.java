// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class h27 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ float c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ h27(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                qu9 qu9Var = (qu9) callback;
                rve rveVar = qu9Var.e;
                qu9Var.l0 = null;
                qu9Var.m0 = z ? 1.0f : 0.0f;
                for (int i = 0; i < rveVar.getChildCount(); i++) {
                    rveVar.getChildAt(i).invalidate();
                }
                rveVar.invalidate();
                qu9Var.p();
                if (!z) {
                    float childCount = qu9Var.o0 * rveVar.getChildCount();
                    float scrollX = qu9Var.getScrollX();
                    float f = this.c;
                    float childCount2 = (scrollX + f) / (qu9Var.n0 * rveVar.getChildCount());
                    float measuredWidth = (childCount - qu9Var.getMeasuredWidth()) / childCount;
                    if (childCount2 > measuredWidth) {
                        f = 0.0f;
                        childCount2 = measuredWidth;
                    }
                    float f2 = childCount * childCount2;
                    if (f2 - f < 0.0f) {
                        f2 = f;
                    }
                    qu9Var.p0 = (qu9Var.getScrollX() + f) - f2;
                    int i2 = (int) (f2 - f);
                    qu9Var.q0 = i2;
                    if (i2 < 0) {
                        qu9Var.q0 = 0;
                    }
                    for (int i3 = 0; i3 < rveVar.getChildCount(); i3++) {
                        View childAt = rveVar.getChildAt(i3);
                        if (childAt instanceof o1b) {
                            ((o1b) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = pm.M(33.0f);
                    }
                    qu9Var.k0 = false;
                    qu9Var.getLayoutParams().height = pm.M(36.0f);
                    rveVar.requestLayout();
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
                i27 i27Var = ((j27) this.d).H;
                i27Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    i27Var.setScaleX(f);
                    i27Var.setScaleY(f);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
