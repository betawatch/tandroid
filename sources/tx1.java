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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tx1 extends FrameLayout implements zf4, ypd {
    public final bp0 a;
    public final bp0 b;
    public ImageView c;
    public ImageView d;
    public km2 e;
    public bqd f;
    public float h;
    public int n;
    public eo0 r;

    public tx1(Context context) {
        super(context);
        c93 c93Var = c93.h;
        this.a = new bp0(0, this, c93Var, 320L, false);
        this.b = new bp0(1, this, c93Var, 320L, true);
        this.h = 1.0f;
    }

    public static tx1 c(go0 go0Var, dt1 dt1Var, bqd bqdVar, Context context) {
        int i = fqd.Fl;
        int u0 = fqd.u0(i, bqdVar);
        tx1 tx1Var = new tx1(context);
        tx1Var.f = bqdVar;
        tx1Var.setBlurredBackgroundDrawable(go0Var.c(tx1Var, dt1Var, false));
        tx1Var.setIconColor(u0);
        int M = an.M(22.0f);
        int q1 = fqd.q1(0.15f, u0);
        int M2 = an.M(6.0f);
        f3a U = fqd.U(M, q1, M2, M2, M2, M2);
        drd K = hrd.K(0.15f, i);
        tx1Var.setBackground(U);
        hrd.j(tx1Var, U, null, K, bqdVar);
        return tx1Var;
    }

    public static tx1 d(Context context, go0 go0Var, wn0 wn0Var, bqd bqdVar, int i, int i2) {
        int i3 = fqd.Fl;
        int u0 = fqd.u0(i3, bqdVar);
        tx1 tx1Var = new tx1(context);
        tx1Var.f = bqdVar;
        tx1Var.setBlurredBackgroundDrawable(go0Var.c(tx1Var, wn0Var, false));
        tx1Var.f(i, i2);
        tx1Var.setIconColor(u0);
        int M = an.M(22.0f);
        int q1 = fqd.q1(0.15f, u0);
        int M2 = an.M(6.0f);
        f3a U = fqd.U(M, q1, M2, M2, M2, M2);
        drd K = hrd.K(0.15f, i3);
        tx1Var.setBackground(U);
        hrd.j(tx1Var, U, null, K, bqdVar);
        return tx1Var;
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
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
        float V1 = an.V1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setAlpha(V1);
            this.c.setScaleX(an.V1(0.4f, 1.0f, f));
            this.c.setScaleY(an.V1(0.4f, 1.0f, f) * this.h);
            this.c.setVisibility(f > 0.0f ? 0 : 8);
        }
    }

    public final void b() {
        float f = this.a.e;
        float V1 = an.V1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setAlpha(V1);
            this.d.setScaleX(an.V1(0.4f, 1.0f, f));
            this.d.setScaleY(an.V1(0.4f, 1.0f, f));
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
            addView(this.c, hyg.e(i2, i2, 17));
            a();
        }
        this.c.setImageResource(i);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.r.setBounds(0, 0, i, i2);
    }

    public void setBlurredBackgroundDrawable(eo0 eo0Var) {
        this.r = eo0Var;
        eo0Var.r(an.M(6.0f));
        this.r.s(an.M(22.0f));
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
        sx1.j();
        blendMode = BlendMode.SRC_IN;
        imageView.setColorFilter(new BlendModeColorFilter(i, blendMode));
    }

    public void setIconPadding(int i) {
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setPadding(0, i, 0, 0);
        }
    }

    @Override // ypd
    public final void updateColors() {
        eo0 eo0Var = this.r;
        if (eo0Var != null) {
            eo0Var.updateColors();
            invalidate();
        }
        int u0 = fqd.u0(fqd.Fl, this.f);
        if (this.c != null && u0 != this.n) {
            setIconColor(u0);
        }
        int M = an.M(22.0f);
        int q1 = fqd.q1(0.15f, u0);
        if (getBackground() instanceof RippleDrawable) {
            fqd.G1(getBackground(), q1, true);
        } else {
            int M2 = an.M(6.0f);
            setBackground(fqd.U(M, q1, M2, M2, M2, M2));
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
