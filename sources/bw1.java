// default package

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class bw1 extends FrameLayout implements kc4, tie {
    public final fo0 a;
    public final fo0 b;
    public ImageView c;
    public ImageView d;
    public xj2 e;
    public wie f;
    public float h;
    public int n;
    public in0 r;

    public bw1(Context context) {
        super(context);
        h63 h63Var = h63.h;
        this.a = new fo0(0, this, h63Var, 320L, false);
        this.b = new fo0(1, this, h63Var, 320L, true);
        this.h = 1.0f;
    }

    public static bw1 c(kn0 kn0Var, sr1 sr1Var, wie wieVar, Context context) {
        int i = aje.Fl;
        int u0 = aje.u0(i, wieVar);
        bw1 bw1Var = new bw1(context);
        bw1Var.f = wieVar;
        bw1Var.setBlurredBackgroundDrawable(kn0Var.c(bw1Var, sr1Var, false));
        bw1Var.setIconColor(u0);
        int M = nm.M(22.0f);
        int q1 = aje.q1(0.15f, u0);
        int M2 = nm.M(6.0f);
        wu9 U = aje.U(M, q1, M2, M2, M2, M2);
        yje K = cke.K(0.15f, i);
        bw1Var.setBackground(U);
        cke.j(bw1Var, U, null, K, wieVar);
        return bw1Var;
    }

    public static bw1 d(Context context, kn0 kn0Var, an0 an0Var, wie wieVar, int i, int i2) {
        int i3 = aje.Fl;
        int u0 = aje.u0(i3, wieVar);
        bw1 bw1Var = new bw1(context);
        bw1Var.f = wieVar;
        bw1Var.setBlurredBackgroundDrawable(kn0Var.c(bw1Var, an0Var, false));
        bw1Var.f(i, i2);
        bw1Var.setIconColor(u0);
        int M = nm.M(22.0f);
        int q1 = aje.q1(0.15f, u0);
        int M2 = nm.M(6.0f);
        wu9 U = aje.U(M, q1, M2, M2, M2, M2);
        yje K = cke.K(0.15f, i3);
        bw1Var.setBackground(U);
        cke.j(bw1Var, U, null, K, wieVar);
        return bw1Var;
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        if (i == 0) {
            a();
            b();
        }
        if (i == 1) {
            a();
            b();
        }
    }

    public final void a() {
        float f = 1.0f - this.a.e;
        float V1 = nm.V1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setAlpha(V1);
            this.c.setScaleX(nm.V1(0.4f, 1.0f, f));
            this.c.setScaleY(nm.V1(0.4f, 1.0f, f) * this.h);
            this.c.setVisibility(f > 0.0f ? 0 : 8);
        }
    }

    public final void b() {
        float f = this.a.e;
        float V1 = nm.V1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setAlpha(V1);
            this.d.setScaleX(nm.V1(0.4f, 1.0f, f));
            this.d.setScaleY(nm.V1(0.4f, 1.0f, f));
            int i = f > 0.0f ? 0 : 8;
            if (this.d.getVisibility() != i) {
                this.d.setVisibility(i);
                this.e.c = -1L;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        this.r.draw(canvas);
        super.draw(canvas);
    }

    public final void e(boolean z, boolean z2) {
        super.setEnabled(z);
        this.b.a(z, z2);
    }

    public final void f(int i, int i2) {
        if (this.c == null) {
            if (i == 0) {
                return;
            }
            ImageView imageView = new ImageView(getContext());
            this.c = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            addView(this.c, nqh.e(i2, i2, 17));
            a();
        }
        this.c.setImageResource(i);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.r.setBounds(0, 0, i, i2);
    }

    public void setBlurredBackgroundDrawable(in0 in0Var) {
        this.r = in0Var;
        in0Var.r(nm.M(6.0f));
        this.r.s(nm.M(22.0f));
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        e(z, false);
    }

    public void setIcon(int i) {
        f(i, 48);
    }

    public void setIconColor(int i) {
        BlendMode blendMode;
        ImageView imageView = this.c;
        if (imageView == null) {
            return;
        }
        this.n = i;
        if (Build.VERSION.SDK_INT < 29) {
            imageView.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            return;
        }
        aw1.j();
        blendMode = BlendMode.SRC_IN;
        imageView.setColorFilter(new BlendModeColorFilter(i, blendMode));
    }

    public void setIconPadding(int i) {
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setPadding(0, i, 0, 0);
        }
    }

    @Override // tie
    public final void updateColors() {
        in0 in0Var = this.r;
        if (in0Var != null) {
            in0Var.updateColors();
            invalidate();
        }
        int u0 = aje.u0(aje.Fl, this.f);
        if (this.c != null && u0 != this.n) {
            setIconColor(u0);
        }
        int M = nm.M(22.0f);
        int q1 = aje.q1(0.15f, u0);
        if (getBackground() instanceof RippleDrawable) {
            aje.G1(getBackground(), q1, true);
        } else {
            int M2 = nm.M(6.0f);
            setBackground(aje.U(M, q1, M2, M2, M2, M2));
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // kc4
    public final void a0(float f, int i) {
    }
}
