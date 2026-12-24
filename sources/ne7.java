// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ne7 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ float c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ ne7(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                bda bdaVar = (bda) callback;
                z8c z8cVar = bdaVar.e;
                bdaVar.l0 = null;
                bdaVar.m0 = z ? 1.0f : 0.0f;
                for (int i = 0; i < z8cVar.getChildCount(); i++) {
                    z8cVar.getChildAt(i).invalidate();
                }
                z8cVar.invalidate();
                bdaVar.p();
                if (!z) {
                    float childCount = bdaVar.o0 * z8cVar.getChildCount();
                    float scrollX = bdaVar.getScrollX();
                    float f = this.c;
                    float childCount2 = (scrollX + f) / (bdaVar.n0 * z8cVar.getChildCount());
                    float measuredWidth = (childCount - bdaVar.getMeasuredWidth()) / childCount;
                    if (childCount2 > measuredWidth) {
                        f = 0.0f;
                        childCount2 = measuredWidth;
                    }
                    float f2 = childCount * childCount2;
                    if (f2 - f < 0.0f) {
                        f2 = f;
                    }
                    bdaVar.p0 = (bdaVar.getScrollX() + f) - f2;
                    int i2 = (int) (f2 - f);
                    bdaVar.q0 = i2;
                    if (i2 < 0) {
                        bdaVar.q0 = 0;
                    }
                    for (int i3 = 0; i3 < z8cVar.getChildCount(); i3++) {
                        View childAt = z8cVar.getChildAt(i3);
                        if (childAt instanceof lnb) {
                            ((lnb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = cn.M(33.0f);
                    }
                    bdaVar.k0 = false;
                    bdaVar.getLayoutParams().height = cn.M(36.0f);
                    z8cVar.requestLayout();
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
                oe7 oe7Var = ((pe7) this.d).H;
                oe7Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    oe7Var.setScaleX(f);
                    oe7Var.setScaleY(f);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
