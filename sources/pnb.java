// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pnb extends FrameLayout implements ypd {
    public wod H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public lq4 M;
    public float N;
    public boolean O;
    public ch1 P;
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public boolean e;
    public v69 f;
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
        int i2 = fqd.Ej;
        if (i != fqd.v0(null, i2, false)) {
            this.y = fqd.v0(null, i2, false);
            textView4.setCompoundDrawablesWithIntrinsicBounds(fqd.I(an.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView4.setCompoundDrawablePadding(an.M(6.0f));
            textView3.setCompoundDrawablesWithIntrinsicBounds(fqd.I(an.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setCompoundDrawablePadding(an.M(6.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds(fqd.I(an.M(10.0f), fr2.p(this.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView2.setCompoundDrawablePadding(an.M(6.0f));
            textView.setCompoundDrawablesWithIntrinsicBounds(fqd.I(an.M(10.0f), fr2.p(this.y, q28.K1)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView.setCompoundDrawablePadding(an.M(6.0f));
        }
        hrd.X(this.H.getTextView(), fqd.A6, null);
        hrd.h(fqd.X6, null, this.x);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq4 lq4Var = this.M;
        if (lq4Var != null) {
            lq4Var.a = true;
            AnimatorSet animatorSet = (AnimatorSet) lq4Var.d;
            if (animatorSet.isRunning()) {
                return;
            }
            animatorSet.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq4 lq4Var = this.M;
        if (lq4Var != null) {
            lq4Var.a = false;
            ((AnimatorSet) lq4Var.d).cancel();
        }
    }

    @Override // ypd
    public final void updateColors() {
        try {
            if (this.f == null || this.h == null || this.y == fqd.v0(null, fqd.Ej, false)) {
                return;
            }
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
