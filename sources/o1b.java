// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class o1b extends FrameLayout {
    public static int K;
    public float H;
    public boolean I;
    public float J;
    public final byte a;
    public float b;
    public boolean c;
    public boolean d;
    public final vf0 e;
    public final ImageView f;
    public final k27 h;
    public final View n;
    public boolean r;
    public final int s;
    public aeb w;
    public boolean x;
    public ValueAnimator y;

    /* JADX WARN: Multi-variable type inference failed */
    public o1b(Context context, int i) {
        super(context);
        this.a = i;
        int i2 = K;
        K = i2 + 1;
        this.s = i2;
        if (i == 2) {
            vf0 vf0Var = new vf0(getContext());
            this.e = vf0Var;
            vf0Var.setLayerNum(1);
            vf0Var.setAspectFit(false);
            vf0Var.setRoundRadius(pm.M(6.0f));
            addView(vf0Var, f2i.e(26, 26, 17));
            this.n = vf0Var;
        } else if (i == 1) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            addView(imageView, f2i.e(24, 24, 17));
            this.n = imageView;
        } else {
            vf0 vf0Var2 = new vf0(getContext());
            this.e = vf0Var2;
            vf0Var2.setLayerNum(1);
            vf0Var2.setAspectFit(true);
            vf0Var2.setRoundRadius(pm.M(6.0f));
            addView(vf0Var2, f2i.e(26, 26, 17));
            this.n = vf0Var2;
        }
        k27 k27Var = new k27(context, (byte) 10);
        this.h = k27Var;
        k27Var.addOnLayoutChangeListener(new fl1(this, (byte) 12));
        k27Var.setLines(1);
        k27Var.setEllipsize(TextUtils.TruncateAt.END);
        k27Var.setTextSize(1, 11.0f);
        k27Var.setGravity(1);
        fwe.X(k27Var, eve.A6, null);
        addView(k27Var, f2i.d(-1, -2.0f, 81, 8.0f, 0.0f, 8.0f, 10.0f));
        k27Var.setVisibility(8);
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
        int i = qu9.x0;
        float f4 = 1.0f - f;
        view.setTranslationY((((pm.M(36.0f - f2) / 2.0f) - (pm.M(86.0f - f3) / 2.0f)) * f4) - (pm.M(8.0f) * f));
        view.setTranslationX(((pm.M(33.0f - f2) / 2.0f) - (pm.M(64.0f - f3) / 2.0f)) * f4);
        float max = Math.max(0.0f, (f - 0.5f) / 0.5f);
        k27 k27Var = this.h;
        k27Var.setAlpha(max);
        k27Var.setTranslationY((-pm.M(40.0f)) * f4);
        k27Var.setTranslationX((-pm.M(12.0f)) * f4);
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
            view.getLayoutParams().width = pm.M(z ? f2 : f);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (z) {
                f = f2;
            }
            layoutParams.height = pm.M(f);
            this.h.setVisibility(z ? 0 : 8);
            if (b == 1 || !this.x) {
                return;
            }
            this.e.setRoundRadius(pm.M(view.getLayoutParams().width / 2.0f));
        }
    }
}
