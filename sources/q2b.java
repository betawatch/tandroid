// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class q2b extends FrameLayout implements xue {
    public tte H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public mi4 M;
    public float N;
    public boolean O;
    public af1 P;
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public boolean e;
    public zf8 f;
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
        int i2 = eve.Ej;
        if (i != eve.v0(null, i2, false)) {
            this.y = eve.v0(null, i2, false);
            textView4.setCompoundDrawablesWithIntrinsicBounds(eve.I(pm.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView4.setCompoundDrawablePadding(pm.M(6.0f));
            textView3.setCompoundDrawablesWithIntrinsicBounds(eve.I(pm.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setCompoundDrawablePadding(pm.M(6.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds(eve.I(pm.M(10.0f), im2.p(this.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView2.setCompoundDrawablePadding(pm.M(6.0f));
            textView.setCompoundDrawablesWithIntrinsicBounds(eve.I(pm.M(10.0f), im2.p(this.y, jq7.K1)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView.setCompoundDrawablePadding(pm.M(6.0f));
        }
        fwe.X(this.H.getTextView(), eve.A6, null);
        fwe.h(eve.X6, null, this.x);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        mi4 mi4Var = this.M;
        if (mi4Var != null) {
            mi4Var.b = true;
            AnimatorSet animatorSet = (AnimatorSet) mi4Var.e;
            if (animatorSet.isRunning()) {
                return;
            }
            animatorSet.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        mi4 mi4Var = this.M;
        if (mi4Var != null) {
            mi4Var.b = false;
            ((AnimatorSet) mi4Var.e).cancel();
        }
    }

    @Override // xue
    public final void updateColors() {
        try {
            if (this.f == null || this.h == null || this.y == eve.v0(null, eve.Ej, false)) {
                return;
            }
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
