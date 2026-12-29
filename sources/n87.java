// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class n87 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ float c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ n87(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                w4a w4aVar = (w4a) callback;
                mme mmeVar = w4aVar.e;
                w4aVar.l0 = null;
                w4aVar.m0 = z ? 1.0f : 0.0f;
                for (int i = 0; i < mmeVar.getChildCount(); i++) {
                    mmeVar.getChildAt(i).invalidate();
                }
                mmeVar.invalidate();
                w4aVar.p();
                if (!z) {
                    float childCount = w4aVar.o0 * mmeVar.getChildCount();
                    float scrollX = w4aVar.getScrollX();
                    float f = this.c;
                    float childCount2 = (scrollX + f) / (w4aVar.n0 * mmeVar.getChildCount());
                    float measuredWidth = (childCount - w4aVar.getMeasuredWidth()) / childCount;
                    if (childCount2 > measuredWidth) {
                        f = 0.0f;
                        childCount2 = measuredWidth;
                    }
                    float f2 = childCount * childCount2;
                    if (f2 - f < 0.0f) {
                        f2 = f;
                    }
                    w4aVar.p0 = (w4aVar.getScrollX() + f) - f2;
                    int i2 = (int) (f2 - f);
                    w4aVar.q0 = i2;
                    if (i2 < 0) {
                        w4aVar.q0 = 0;
                    }
                    for (int i3 = 0; i3 < mmeVar.getChildCount(); i3++) {
                        View childAt = mmeVar.getChildAt(i3);
                        if (childAt instanceof pdb) {
                            ((pdb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = nm.M(33.0f);
                    }
                    w4aVar.k0 = false;
                    w4aVar.getLayoutParams().height = nm.M(36.0f);
                    mmeVar.requestLayout();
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
                o87 o87Var = ((p87) this.d).H;
                o87Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    o87Var.setScaleX(f);
                    o87Var.setScaleY(f);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
