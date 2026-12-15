// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class dfb extends FrameLayout implements vxb {
    public uwb E;
    public float F;
    public float G;
    public ValueAnimator H;
    public ValueAnimator I;
    public vl4 J;
    public float K;
    public boolean L;
    public tf1 M;
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public boolean e;
    public pz8 f;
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
        int i2 = cyb.Ej;
        if (i != cyb.v0(null, i2, false)) {
            this.y = cyb.v0(null, i2, false);
            textView4.setCompoundDrawablesWithIntrinsicBounds(cyb.H(bm.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView4.setCompoundDrawablePadding(bm.M(6.0f));
            textView3.setCompoundDrawablesWithIntrinsicBounds(cyb.H(bm.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setCompoundDrawablePadding(bm.M(6.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds(cyb.H(bm.M(10.0f), hp2.o(this.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView2.setCompoundDrawablePadding(bm.M(6.0f));
            textView.setCompoundDrawablesWithIntrinsicBounds(cyb.H(bm.M(10.0f), hp2.o(this.y, rv7.K1)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView.setCompoundDrawablePadding(bm.M(6.0f));
        }
        ezb.X(this.E.getTextView(), cyb.A6, null);
        ezb.h(cyb.X6, null, this.x);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        vl4 vl4Var = this.J;
        if (vl4Var != null) {
            vl4Var.a = true;
            AnimatorSet animatorSet = (AnimatorSet) vl4Var.d;
            if (animatorSet.isRunning()) {
                return;
            }
            animatorSet.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        vl4 vl4Var = this.J;
        if (vl4Var != null) {
            vl4Var.a = false;
            ((AnimatorSet) vl4Var.d).cancel();
        }
    }

    @Override // vxb
    public final void updateColors() {
        try {
            if (this.f == null || this.h == null || this.y == cyb.v0(null, cyb.Ej, false)) {
                return;
            }
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
