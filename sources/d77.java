// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class d77 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ float c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ d77(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                r3a r3aVar = (r3a) callback;
                jyb jybVar = r3aVar.e;
                r3aVar.i0 = null;
                r3aVar.j0 = z ? 1.0f : 0.0f;
                for (int i = 0; i < jybVar.getChildCount(); i++) {
                    jybVar.getChildAt(i).invalidate();
                }
                jybVar.invalidate();
                r3aVar.p();
                if (!z) {
                    float childCount = r3aVar.l0 * jybVar.getChildCount();
                    float scrollX = r3aVar.getScrollX();
                    float f = this.c;
                    float childCount2 = (scrollX + f) / (r3aVar.k0 * jybVar.getChildCount());
                    float measuredWidth = (childCount - r3aVar.getMeasuredWidth()) / childCount;
                    if (childCount2 > measuredWidth) {
                        f = 0.0f;
                        childCount2 = measuredWidth;
                    }
                    float f2 = childCount * childCount2;
                    if (f2 - f < 0.0f) {
                        f2 = f;
                    }
                    r3aVar.m0 = (r3aVar.getScrollX() + f) - f2;
                    int i2 = (int) (f2 - f);
                    r3aVar.n0 = i2;
                    if (i2 < 0) {
                        r3aVar.n0 = 0;
                    }
                    for (int i3 = 0; i3 < jybVar.getChildCount(); i3++) {
                        View childAt = jybVar.getChildAt(i3);
                        if (childAt instanceof pdb) {
                            ((pdb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = bm.M(33.0f);
                    }
                    r3aVar.h0 = false;
                    r3aVar.getLayoutParams().height = bm.M(36.0f);
                    jybVar.requestLayout();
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
                e77 e77Var = ((f77) this.d).E;
                e77Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    e77Var.setScaleX(f);
                    e77Var.setScaleY(f);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
