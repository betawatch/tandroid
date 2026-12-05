// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class k57 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ float c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ k57(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                o1a o1aVar = (o1a) callback;
                zvb zvbVar = o1aVar.e;
                o1aVar.i0 = null;
                o1aVar.j0 = z ? 1.0f : 0.0f;
                for (int i = 0; i < zvbVar.getChildCount(); i++) {
                    zvbVar.getChildAt(i).invalidate();
                }
                zvbVar.invalidate();
                o1aVar.p();
                if (!z) {
                    float childCount = o1aVar.l0 * zvbVar.getChildCount();
                    float scrollX = o1aVar.getScrollX();
                    float f = this.c;
                    float childCount2 = (scrollX + f) / (o1aVar.k0 * zvbVar.getChildCount());
                    float measuredWidth = (childCount - o1aVar.getMeasuredWidth()) / childCount;
                    if (childCount2 > measuredWidth) {
                        f = 0.0f;
                        childCount2 = measuredWidth;
                    }
                    float f2 = childCount * childCount2;
                    if (f2 - f < 0.0f) {
                        f2 = f;
                    }
                    o1aVar.m0 = (o1aVar.getScrollX() + f) - f2;
                    int i2 = (int) (f2 - f);
                    o1aVar.n0 = i2;
                    if (i2 < 0) {
                        o1aVar.n0 = 0;
                    }
                    for (int i3 = 0; i3 < zvbVar.getChildCount(); i3++) {
                        View childAt = zvbVar.getChildAt(i3);
                        if (childAt instanceof cbb) {
                            ((cbb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = pl.M(33.0f);
                    }
                    o1aVar.h0 = false;
                    o1aVar.getLayoutParams().height = pl.M(36.0f);
                    zvbVar.requestLayout();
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
                l57 l57Var = ((m57) this.d).E;
                l57Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    l57Var.setScaleX(f);
                    l57Var.setScaleY(f);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
