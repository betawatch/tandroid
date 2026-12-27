// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fmb extends FrameLayout {
    public static int K;
    public float H;
    public boolean I;
    public float J;
    public final byte a;
    public float b;
    public boolean c;
    public boolean d;
    public final vg0 e;
    public final ImageView f;
    public final rh9 h;
    public final View n;
    public boolean r;
    public final int s;
    public czb w;
    public boolean x;
    public ValueAnimator y;

    /* JADX WARN: Multi-variable type inference failed */
    public fmb(Context context, int i) {
        super(context);
        this.a = i;
        int i2 = K;
        K = i2 + 1;
        this.s = i2;
        if (i == 2) {
            vg0 vg0Var = new vg0(getContext());
            this.e = vg0Var;
            vg0Var.setLayerNum(1);
            vg0Var.setAspectFit(false);
            vg0Var.setRoundRadius(an.M(6.0f));
            addView(vg0Var, hyg.e(26, 26, 17));
            this.n = vg0Var;
        } else if (i == 1) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            addView(imageView, hyg.e(24, 24, 17));
            this.n = imageView;
        } else {
            vg0 vg0Var2 = new vg0(getContext());
            this.e = vg0Var2;
            vg0Var2.setLayerNum(1);
            vg0Var2.setAspectFit(true);
            vg0Var2.setRoundRadius(an.M(6.0f));
            addView(vg0Var2, hyg.e(26, 26, 17));
            this.n = vg0Var2;
        }
        rh9 rh9Var = new rh9(context, (byte) 5);
        this.h = rh9Var;
        rh9Var.addOnLayoutChangeListener(new on1(this, (byte) 12));
        rh9Var.setLines(1);
        rh9Var.setEllipsize(TextUtils.TruncateAt.END);
        rh9Var.setTextSize(1, 11.0f);
        rh9Var.setGravity(1);
        hrd.X(rh9Var, fqd.A6, null);
        addView(rh9Var, hyg.d(-1, -2.0f, 81, 8.0f, 0.0f, 8.0f, 10.0f));
        rh9Var.setVisibility(8);
    }

    public final void a(float f) {
        float f2;
        float f3;
        byte b = this.a;
        if (b == 2) {
            return;
        }
        boolean z = this.r;
        View view = this.n;
        if (!z) {
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            return;
        }
        if (b == 1) {
            f2 = 24.0f;
            f3 = 38.0f;
        } else {
            f2 = 26.0f;
            f3 = 44.0f;
        }
        int i = uba.x0;
        float f4 = 1.0f - f;
        view.setTranslationY((((an.M(36.0f - f2) / 2.0f) - (an.M(86.0f - f3) / 2.0f)) * f4) - (an.M(8.0f) * f));
        view.setTranslationX(((an.M(33.0f - f2) / 2.0f) - (an.M(64.0f - f3) / 2.0f)) * f4);
        float max = Math.max(0.0f, (f - 0.5f) / 0.5f);
        rh9 rh9Var = this.h;
        rh9Var.setAlpha(max);
        rh9Var.setTranslationY((-an.M(40.0f)) * f4);
        rh9Var.setTranslationX((-an.M(12.0f)) * f4);
        view.setPivotX(0.0f);
        view.setPivotY(0.0f);
        float f5 = ((f2 / f3) * f4) + f;
        view.setScaleX(f5);
        view.setScaleY(f5);
    }

    public float getTextWidth() {
        return this.J;
    }

    public void setExpanded(boolean z) {
        float f;
        float f2;
        byte b = this.a;
        if (b != 2) {
            this.r = z;
            if (b == 1) {
                f = 24.0f;
                f2 = 38.0f;
            } else {
                f = 26.0f;
                f2 = 44.0f;
            }
            View view = this.n;
            view.getLayoutParams().width = an.M(z ? f2 : f);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (z) {
                f = f2;
            }
            layoutParams.height = an.M(f);
            this.h.setVisibility(z ? 0 : 8);
            if (b == 1 || !this.x) {
                return;
            }
            this.e.setRoundRadius(an.M(view.getLayoutParams().width / 2.0f));
        }
    }
}
