// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class m87 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ float c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ m87(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                r5a r5aVar = (r5a) callback;
                d1c d1cVar = r5aVar.e;
                r5aVar.i0 = null;
                r5aVar.j0 = z ? 1.0f : 0.0f;
                for (int i = 0; i < d1cVar.getChildCount(); i++) {
                    d1cVar.getChildAt(i).invalidate();
                }
                d1cVar.invalidate();
                r5aVar.p();
                if (!z) {
                    float childCount = r5aVar.l0 * d1cVar.getChildCount();
                    float scrollX = r5aVar.getScrollX();
                    float f = this.c;
                    float childCount2 = (scrollX + f) / (r5aVar.k0 * d1cVar.getChildCount());
                    float measuredWidth = (childCount - r5aVar.getMeasuredWidth()) / childCount;
                    if (childCount2 > measuredWidth) {
                        f = 0.0f;
                        childCount2 = measuredWidth;
                    }
                    float f2 = childCount * childCount2;
                    if (f2 - f < 0.0f) {
                        f2 = f;
                    }
                    r5aVar.m0 = (r5aVar.getScrollX() + f) - f2;
                    int i2 = (int) (f2 - f);
                    r5aVar.n0 = i2;
                    if (i2 < 0) {
                        r5aVar.n0 = 0;
                    }
                    for (int i3 = 0; i3 < d1cVar.getChildCount(); i3++) {
                        View childAt = d1cVar.getChildAt(i3);
                        if (childAt instanceof qfb) {
                            ((qfb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = bm.M(33.0f);
                    }
                    r5aVar.h0 = false;
                    r5aVar.getLayoutParams().height = bm.M(36.0f);
                    d1cVar.requestLayout();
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
                n87 n87Var = ((o87) this.d).E;
                n87Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    n87Var.setScaleX(f);
                    n87Var.setScaleY(f);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
