// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class g77 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ float c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ g77(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                u3a u3aVar = (u3a) callback;
                qyb qybVar = u3aVar.e;
                u3aVar.i0 = null;
                u3aVar.j0 = z ? 1.0f : 0.0f;
                for (int i = 0; i < qybVar.getChildCount(); i++) {
                    qybVar.getChildAt(i).invalidate();
                }
                qybVar.invalidate();
                u3aVar.p();
                if (!z) {
                    float childCount = u3aVar.l0 * qybVar.getChildCount();
                    float scrollX = u3aVar.getScrollX();
                    float f = this.c;
                    float childCount2 = (scrollX + f) / (u3aVar.k0 * qybVar.getChildCount());
                    float measuredWidth = (childCount - u3aVar.getMeasuredWidth()) / childCount;
                    if (childCount2 > measuredWidth) {
                        f = 0.0f;
                        childCount2 = measuredWidth;
                    }
                    float f2 = childCount * childCount2;
                    if (f2 - f < 0.0f) {
                        f2 = f;
                    }
                    u3aVar.m0 = (u3aVar.getScrollX() + f) - f2;
                    int i2 = (int) (f2 - f);
                    u3aVar.n0 = i2;
                    if (i2 < 0) {
                        u3aVar.n0 = 0;
                    }
                    for (int i3 = 0; i3 < qybVar.getChildCount(); i3++) {
                        View childAt = qybVar.getChildAt(i3);
                        if (childAt instanceof sdb) {
                            ((sdb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = bm.M(33.0f);
                    }
                    u3aVar.h0 = false;
                    u3aVar.getLayoutParams().height = bm.M(36.0f);
                    qybVar.requestLayout();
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
                h77 h77Var = ((i77) this.d).E;
                h77Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    h77Var.setScaleX(f);
                    h77Var.setScaleY(f);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
