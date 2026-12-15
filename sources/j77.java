// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class j77 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ float c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ j77(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                x3a x3aVar = (x3a) callback;
                uyb uybVar = x3aVar.e;
                x3aVar.i0 = null;
                x3aVar.j0 = z ? 1.0f : 0.0f;
                for (int i = 0; i < uybVar.getChildCount(); i++) {
                    uybVar.getChildAt(i).invalidate();
                }
                uybVar.invalidate();
                x3aVar.p();
                if (!z) {
                    float childCount = x3aVar.l0 * uybVar.getChildCount();
                    float scrollX = x3aVar.getScrollX();
                    float f = this.c;
                    float childCount2 = (scrollX + f) / (x3aVar.k0 * uybVar.getChildCount());
                    float measuredWidth = (childCount - x3aVar.getMeasuredWidth()) / childCount;
                    if (childCount2 > measuredWidth) {
                        f = 0.0f;
                        childCount2 = measuredWidth;
                    }
                    float f2 = childCount * childCount2;
                    if (f2 - f < 0.0f) {
                        f2 = f;
                    }
                    x3aVar.m0 = (x3aVar.getScrollX() + f) - f2;
                    int i2 = (int) (f2 - f);
                    x3aVar.n0 = i2;
                    if (i2 < 0) {
                        x3aVar.n0 = 0;
                    }
                    for (int i3 = 0; i3 < uybVar.getChildCount(); i3++) {
                        View childAt = uybVar.getChildAt(i3);
                        if (childAt instanceof vdb) {
                            ((vdb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = bm.M(33.0f);
                    }
                    x3aVar.h0 = false;
                    x3aVar.getLayoutParams().height = bm.M(36.0f);
                    uybVar.requestLayout();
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
                k77 k77Var = ((l77) this.d).E;
                k77Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    k77Var.setScaleX(f);
                    k77Var.setScaleY(f);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
