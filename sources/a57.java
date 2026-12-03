// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class a57 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ float c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ a57(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                h0a h0aVar = (h0a) callback;
                kub kubVar = h0aVar.e;
                h0aVar.i0 = null;
                h0aVar.j0 = z ? 1.0f : 0.0f;
                for (int i = 0; i < kubVar.getChildCount(); i++) {
                    kubVar.getChildAt(i).invalidate();
                }
                kubVar.invalidate();
                h0aVar.p();
                if (!z) {
                    float childCount = h0aVar.l0 * kubVar.getChildCount();
                    float scrollX = h0aVar.getScrollX();
                    float f = this.c;
                    float childCount2 = (scrollX + f) / (h0aVar.k0 * kubVar.getChildCount());
                    float measuredWidth = (childCount - h0aVar.getMeasuredWidth()) / childCount;
                    if (childCount2 > measuredWidth) {
                        f = 0.0f;
                        childCount2 = measuredWidth;
                    }
                    float f2 = childCount * childCount2;
                    if (f2 - f < 0.0f) {
                        f2 = f;
                    }
                    h0aVar.m0 = (h0aVar.getScrollX() + f) - f2;
                    int i2 = (int) (f2 - f);
                    h0aVar.n0 = i2;
                    if (i2 < 0) {
                        h0aVar.n0 = 0;
                    }
                    for (int i3 = 0; i3 < kubVar.getChildCount(); i3++) {
                        View childAt = kubVar.getChildAt(i3);
                        if (childAt instanceof p9b) {
                            ((p9b) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = pl.M(33.0f);
                    }
                    h0aVar.h0 = false;
                    h0aVar.getLayoutParams().height = pl.M(36.0f);
                    kubVar.requestLayout();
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
                b57 b57Var = ((c57) this.d).E;
                b57Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    b57Var.setScaleX(f);
                    b57Var.setScaleY(f);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
