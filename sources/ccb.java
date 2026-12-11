// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ccb extends FrameLayout {
    public static int H;
    public float E;
    public boolean F;
    public float G;
    public final byte a;
    public float b;
    public boolean c;
    public boolean d;
    public final lf0 e;
    public final ImageView f;
    public final a99 h;
    public final View n;
    public boolean r;
    public final int s;
    public pob w;
    public boolean x;
    public ValueAnimator y;

    /* JADX WARN: Multi-variable type inference failed */
    public ccb(Context context, int i) {
        super(context);
        this.a = i;
        int i2 = H;
        H = i2 + 1;
        this.s = i2;
        if (i == 2) {
            lf0 lf0Var = new lf0(getContext());
            this.e = lf0Var;
            lf0Var.setLayerNum(1);
            lf0Var.setAspectFit(false);
            lf0Var.setRoundRadius(am.M(6.0f));
            addView(lf0Var, b1f.e(26, 26, 17));
            this.n = lf0Var;
        } else if (i == 1) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            addView(imageView, b1f.e(24, 24, 17));
            this.n = imageView;
        } else {
            lf0 lf0Var2 = new lf0(getContext());
            this.e = lf0Var2;
            lf0Var2.setLayerNum(1);
            lf0Var2.setAspectFit(true);
            lf0Var2.setRoundRadius(am.M(6.0f));
            addView(lf0Var2, b1f.e(26, 26, 17));
            this.n = lf0Var2;
        }
        a99 a99Var = new a99(context, (byte) 5);
        this.h = a99Var;
        a99Var.addOnLayoutChangeListener(new yl1(this, (byte) 13));
        a99Var.setLines(1);
        a99Var.setEllipsize(TextUtils.TruncateAt.END);
        a99Var.setTextSize(1, 11.0f);
        a99Var.setGravity(1);
        hxb.X(a99Var, jwb.G6, null);
        addView(a99Var, b1f.d(-1, -2.0f, 81, 8.0f, 0.0f, 8.0f, 10.0f));
        a99Var.setVisibility(8);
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
        int i = l2a.u0;
        float f4 = 1.0f - f;
        view.setTranslationY((((am.M(36.0f - f2) / 2.0f) - (am.M(86.0f - f3) / 2.0f)) * f4) - (am.M(8.0f) * f));
        view.setTranslationX(((am.M(33.0f - f2) / 2.0f) - (am.M(64.0f - f3) / 2.0f)) * f4);
        float max = Math.max(0.0f, (f - 0.5f) / 0.5f);
        a99 a99Var = this.h;
        a99Var.setAlpha(max);
        a99Var.setTranslationY((-am.M(40.0f)) * f4);
        a99Var.setTranslationX((-am.M(12.0f)) * f4);
        view.setPivotX(0.0f);
        view.setPivotY(0.0f);
        float f5 = ((f2 / f3) * f4) + f;
        view.setScaleX(f5);
        view.setScaleY(f5);
    }

    public float getTextWidth() {
        return this.G;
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
            view.getLayoutParams().width = am.M(z ? f2 : f);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (z) {
                f = f2;
            }
            layoutParams.height = am.M(f);
            this.h.setVisibility(z ? 0 : 8);
            if (b == 1 || !this.x) {
                return;
            }
            this.e.setRoundRadius(am.M(view.getLayoutParams().width / 2.0f));
        }
    }
}
