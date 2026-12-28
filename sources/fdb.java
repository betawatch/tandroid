// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fdb extends FrameLayout implements tie {
    public rhe H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public sm4 M;
    public float N;
    public boolean O;
    public uf1 P;
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public boolean e;
    public cu8 f;
    public TextView h;
    public TextView n;
    public TextView r;
    public TextView s;
    public TextView w;
    public View x;
    public int y;

    @Override // android.view.View
    public final void invalidate() {
        TextView textView = this.s;
        TextView textView2 = this.r;
        TextView textView3 = this.n;
        TextView textView4 = this.h;
        super.invalidate();
        this.f.invalidate();
        int i = this.y;
        int i2 = aje.Ej;
        if (i != aje.v0(null, i2, false)) {
            this.y = aje.v0(null, i2, false);
            textView4.setCompoundDrawablesWithIntrinsicBounds(aje.I(nm.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView4.setCompoundDrawablePadding(nm.M(6.0f));
            textView3.setCompoundDrawablesWithIntrinsicBounds(aje.I(nm.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setCompoundDrawablePadding(nm.M(6.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds(aje.I(nm.M(10.0f), ro2.p(this.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView2.setCompoundDrawablePadding(nm.M(6.0f));
            textView.setCompoundDrawablesWithIntrinsicBounds(aje.I(nm.M(10.0f), ro2.p(this.y, yv7.K1)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView.setCompoundDrawablePadding(nm.M(6.0f));
        }
        cke.X(this.H.getTextView(), aje.A6, null);
        cke.h(aje.X6, null, this.x);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        sm4 sm4Var = this.M;
        if (sm4Var != null) {
            sm4Var.b = true;
            AnimatorSet animatorSet = (AnimatorSet) sm4Var.e;
            if (animatorSet.isRunning()) {
                return;
            }
            animatorSet.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sm4 sm4Var = this.M;
        if (sm4Var != null) {
            sm4Var.b = false;
            ((AnimatorSet) sm4Var.e).cancel();
        }
    }

    @Override // tie
    public final void updateColors() {
        try {
            if (this.f == null || this.h == null || this.y == aje.v0(null, aje.Ej, false)) {
                return;
            }
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
