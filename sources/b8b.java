// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class b8b extends FrameLayout implements tqb {
    public rpb E;
    public float F;
    public float G;
    public ValueAnimator H;
    public ValueAnimator I;
    public bj4 J;
    public float K;
    public boolean L;
    public ff1 M;
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public boolean e;
    public fi9 f;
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
        int i2 = brb.Mj;
        if (i != brb.w0(null, i2, false)) {
            this.y = brb.w0(null, i2, false);
            textView4.setCompoundDrawablesWithIntrinsicBounds(brb.K(hm.L(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView4.setCompoundDrawablePadding(hm.L(6.0f));
            textView3.setCompoundDrawablesWithIntrinsicBounds(brb.K(hm.L(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setCompoundDrawablePadding(hm.L(6.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds(brb.K(hm.L(10.0f), co2.p(this.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView2.setCompoundDrawablePadding(hm.L(6.0f));
            textView.setCompoundDrawablesWithIntrinsicBounds(brb.K(hm.L(10.0f), co2.p(this.y, op7.K1)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView.setCompoundDrawablePadding(hm.L(6.0f));
        }
        asb.X(this.E.getTextView(), brb.G6, null);
        asb.h(brb.d7, null, this.x);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bj4 bj4Var = this.J;
        if (bj4Var != null) {
            bj4Var.a = true;
            AnimatorSet animatorSet = (AnimatorSet) bj4Var.d;
            if (animatorSet.isRunning()) {
                return;
            }
            animatorSet.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bj4 bj4Var = this.J;
        if (bj4Var != null) {
            bj4Var.a = false;
            ((AnimatorSet) bj4Var.d).cancel();
        }
    }

    @Override // tqb
    public final void updateColors() {
        try {
            if (this.f == null || this.h == null || this.y == brb.w0(null, brb.Mj, false)) {
                return;
            }
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
