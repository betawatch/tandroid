// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class h77 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ float c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ h77(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                b3a b3aVar = (b3a) callback;
                oje ojeVar = b3aVar.e;
                b3aVar.l0 = null;
                b3aVar.m0 = z ? 1.0f : 0.0f;
                for (int i = 0; i < ojeVar.getChildCount(); i++) {
                    ojeVar.getChildAt(i).invalidate();
                }
                ojeVar.invalidate();
                b3aVar.p();
                if (!z) {
                    float childCount = b3aVar.o0 * ojeVar.getChildCount();
                    float scrollX = b3aVar.getScrollX();
                    float f = this.c;
                    float childCount2 = (scrollX + f) / (b3aVar.n0 * ojeVar.getChildCount());
                    float measuredWidth = (childCount - b3aVar.getMeasuredWidth()) / childCount;
                    if (childCount2 > measuredWidth) {
                        f = 0.0f;
                        childCount2 = measuredWidth;
                    }
                    float f2 = childCount * childCount2;
                    if (f2 - f < 0.0f) {
                        f2 = f;
                    }
                    b3aVar.p0 = (b3aVar.getScrollX() + f) - f2;
                    int i2 = (int) (f2 - f);
                    b3aVar.q0 = i2;
                    if (i2 < 0) {
                        b3aVar.q0 = 0;
                    }
                    for (int i3 = 0; i3 < ojeVar.getChildCount(); i3++) {
                        View childAt = ojeVar.getChildAt(i3);
                        if (childAt instanceof wbb) {
                            ((wbb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = nm.M(33.0f);
                    }
                    b3aVar.k0 = false;
                    b3aVar.getLayoutParams().height = nm.M(36.0f);
                    ojeVar.requestLayout();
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
                i77 i77Var = ((j77) this.d).H;
                i77Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    i77Var.setScaleX(f);
                    i77Var.setScaleY(f);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
