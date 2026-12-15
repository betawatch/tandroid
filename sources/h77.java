// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                v3a v3aVar = (v3a) callback;
                syb sybVar = v3aVar.e;
                v3aVar.i0 = null;
                v3aVar.j0 = z ? 1.0f : 0.0f;
                for (int i = 0; i < sybVar.getChildCount(); i++) {
                    sybVar.getChildAt(i).invalidate();
                }
                sybVar.invalidate();
                v3aVar.p();
                if (!z) {
                    float childCount = v3aVar.l0 * sybVar.getChildCount();
                    float scrollX = v3aVar.getScrollX();
                    float f = this.c;
                    float childCount2 = (scrollX + f) / (v3aVar.k0 * sybVar.getChildCount());
                    float measuredWidth = (childCount - v3aVar.getMeasuredWidth()) / childCount;
                    if (childCount2 > measuredWidth) {
                        f = 0.0f;
                        childCount2 = measuredWidth;
                    }
                    float f2 = childCount * childCount2;
                    if (f2 - f < 0.0f) {
                        f2 = f;
                    }
                    v3aVar.m0 = (v3aVar.getScrollX() + f) - f2;
                    int i2 = (int) (f2 - f);
                    v3aVar.n0 = i2;
                    if (i2 < 0) {
                        v3aVar.n0 = 0;
                    }
                    for (int i3 = 0; i3 < sybVar.getChildCount(); i3++) {
                        View childAt = sybVar.getChildAt(i3);
                        if (childAt instanceof tdb) {
                            ((tdb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = bm.M(33.0f);
                    }
                    v3aVar.h0 = false;
                    v3aVar.getLayoutParams().height = bm.M(36.0f);
                    sybVar.requestLayout();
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
                i77 i77Var = ((j77) this.d).E;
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
