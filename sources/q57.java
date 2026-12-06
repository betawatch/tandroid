// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class q57 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ float c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ q57(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                z1a z1aVar = (z1a) callback;
                gwb gwbVar = z1aVar.e;
                z1aVar.i0 = null;
                z1aVar.j0 = z ? 1.0f : 0.0f;
                for (int i = 0; i < gwbVar.getChildCount(); i++) {
                    gwbVar.getChildAt(i).invalidate();
                }
                gwbVar.invalidate();
                z1aVar.p();
                if (!z) {
                    float childCount = z1aVar.l0 * gwbVar.getChildCount();
                    float scrollX = z1aVar.getScrollX();
                    float f = this.c;
                    float childCount2 = (scrollX + f) / (z1aVar.k0 * gwbVar.getChildCount());
                    float measuredWidth = (childCount - z1aVar.getMeasuredWidth()) / childCount;
                    if (childCount2 > measuredWidth) {
                        f = 0.0f;
                        childCount2 = measuredWidth;
                    }
                    float f2 = childCount * childCount2;
                    if (f2 - f < 0.0f) {
                        f2 = f;
                    }
                    z1aVar.m0 = (z1aVar.getScrollX() + f) - f2;
                    int i2 = (int) (f2 - f);
                    z1aVar.n0 = i2;
                    if (i2 < 0) {
                        z1aVar.n0 = 0;
                    }
                    for (int i3 = 0; i3 < gwbVar.getChildCount(); i3++) {
                        View childAt = gwbVar.getChildAt(i3);
                        if (childAt instanceof lbb) {
                            ((lbb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = ul.M(33.0f);
                    }
                    z1aVar.h0 = false;
                    z1aVar.getLayoutParams().height = ul.M(36.0f);
                    gwbVar.requestLayout();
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
                r57 r57Var = ((s57) this.d).E;
                r57Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    r57Var.setScaleX(f);
                    r57Var.setScaleY(f);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
