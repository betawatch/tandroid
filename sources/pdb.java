// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class pdb extends FrameLayout {
    public static int H;
    public float E;
    public boolean F;
    public float G;
    public final byte a;
    public float b;
    public boolean c;
    public boolean d;
    public final mf0 e;
    public final ImageView f;
    public final ba9 h;
    public final View n;
    public boolean r;
    public final int s;
    public aqb w;
    public boolean x;
    public ValueAnimator y;

    /* JADX WARN: Multi-variable type inference failed */
    public pdb(Context context, int i) {
        super(context);
        this.a = i;
        int i2 = H;
        H = i2 + 1;
        this.s = i2;
        if (i == 2) {
            mf0 mf0Var = new mf0(getContext());
            this.e = mf0Var;
            mf0Var.setLayerNum(1);
            mf0Var.setAspectFit(false);
            mf0Var.setRoundRadius(bm.M(6.0f));
            addView(mf0Var, x2f.e(26, 26, 17));
            this.n = mf0Var;
        } else if (i == 1) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            addView(imageView, x2f.e(24, 24, 17));
            this.n = imageView;
        } else {
            mf0 mf0Var2 = new mf0(getContext());
            this.e = mf0Var2;
            mf0Var2.setLayerNum(1);
            mf0Var2.setAspectFit(true);
            mf0Var2.setRoundRadius(bm.M(6.0f));
            addView(mf0Var2, x2f.e(26, 26, 17));
            this.n = mf0Var2;
        }
        ba9 ba9Var = new ba9(context, (byte) 5);
        this.h = ba9Var;
        ba9Var.addOnLayoutChangeListener(new bm1(this, (byte) 12));
        ba9Var.setLines(1);
        ba9Var.setEllipsize(TextUtils.TruncateAt.END);
        ba9Var.setTextSize(1, 11.0f);
        ba9Var.setGravity(1);
        xyb.X(ba9Var, vxb.A6, null);
        addView(ba9Var, x2f.d(-1, -2.0f, 81, 8.0f, 0.0f, 8.0f, 10.0f));
        ba9Var.setVisibility(8);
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
        int i = r3a.u0;
        float f4 = 1.0f - f;
        view.setTranslationY((((bm.M(36.0f - f2) / 2.0f) - (bm.M(86.0f - f3) / 2.0f)) * f4) - (bm.M(8.0f) * f));
        view.setTranslationX(((bm.M(33.0f - f2) / 2.0f) - (bm.M(64.0f - f3) / 2.0f)) * f4);
        float max = Math.max(0.0f, (f - 0.5f) / 0.5f);
        ba9 ba9Var = this.h;
        ba9Var.setAlpha(max);
        ba9Var.setTranslationY((-bm.M(40.0f)) * f4);
        ba9Var.setTranslationX((-bm.M(12.0f)) * f4);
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
            view.getLayoutParams().width = bm.M(z ? f2 : f);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (z) {
                f = f2;
            }
            layoutParams.height = bm.M(f);
            this.h.setVisibility(z ? 0 : 8);
            if (b == 1 || !this.x) {
                return;
            }
            this.e.setRoundRadius(bm.M(view.getLayoutParams().width / 2.0f));
        }
    }
}
