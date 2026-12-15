// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class efb extends FrameLayout implements xxb {
    public wwb E;
    public float F;
    public float G;
    public ValueAnimator H;
    public ValueAnimator I;
    public wl4 J;
    public float K;
    public boolean L;
    public tf1 M;
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public boolean e;
    public qz8 f;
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
        int i2 = eyb.Ej;
        if (i != eyb.v0(null, i2, false)) {
            this.y = eyb.v0(null, i2, false);
            textView4.setCompoundDrawablesWithIntrinsicBounds(eyb.H(bm.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView4.setCompoundDrawablePadding(bm.M(6.0f));
            textView3.setCompoundDrawablesWithIntrinsicBounds(eyb.H(bm.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setCompoundDrawablePadding(bm.M(6.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds(eyb.H(bm.M(10.0f), hp2.o(this.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView2.setCompoundDrawablePadding(bm.M(6.0f));
            textView.setCompoundDrawablesWithIntrinsicBounds(eyb.H(bm.M(10.0f), hp2.o(this.y, sv7.K1)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView.setCompoundDrawablePadding(bm.M(6.0f));
        }
        gzb.X(this.E.getTextView(), eyb.A6, null);
        gzb.h(eyb.X6, null, this.x);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        wl4 wl4Var = this.J;
        if (wl4Var != null) {
            wl4Var.a = true;
            AnimatorSet animatorSet = (AnimatorSet) wl4Var.d;
            if (animatorSet.isRunning()) {
                return;
            }
            animatorSet.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        wl4 wl4Var = this.J;
        if (wl4Var != null) {
            wl4Var.a = false;
            ((AnimatorSet) wl4Var.d).cancel();
        }
    }

    @Override // xxb
    public final void updateColors() {
        try {
            if (this.f == null || this.h == null || this.y == eyb.v0(null, eyb.Ej, false)) {
                return;
            }
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
