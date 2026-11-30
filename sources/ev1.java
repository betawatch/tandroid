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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ev1 extends FrameLayout implements b94, hqb {
    public final fm0 a;
    public final fm0 b;
    public ImageView c;
    public ImageView d;
    public li2 e;
    public kqb f;
    public float h;
    public int n;
    public jl0 r;

    public ev1(Context context) {
        super(context);
        t43 t43Var = t43.h;
        this.a = new fm0(0, this, t43Var, 320L, false);
        this.b = new fm0(1, this, t43Var, 320L, true);
        this.h = 1.0f;
    }

    public static ev1 c(ll0 ll0Var, mq1 mq1Var, kqb kqbVar, Context context) {
        int i = pqb.Nl;
        int v0 = pqb.v0(i, kqbVar);
        ev1 ev1Var = new ev1(context);
        ev1Var.f = kqbVar;
        ev1Var.setBlurredBackgroundDrawable(ll0Var.c(ev1Var, mq1Var, false));
        ev1Var.setIconColor(v0);
        int M = gl.M(22.0f);
        int p1 = pqb.p1(0.15f, v0);
        int M2 = gl.M(6.0f);
        hf0 W = pqb.W(M, p1, M2, M2, M2, M2);
        jrb K = nrb.K(0.15f, i);
        ev1Var.setBackground(W);
        nrb.j(ev1Var, W, null, K, kqbVar);
        return ev1Var;
    }

    public static ev1 d(Context context, ll0 ll0Var, bl0 bl0Var, kqb kqbVar, int i, int i2) {
        int i3 = pqb.Nl;
        int v0 = pqb.v0(i3, kqbVar);
        ev1 ev1Var = new ev1(context);
        ev1Var.f = kqbVar;
        ev1Var.setBlurredBackgroundDrawable(ll0Var.c(ev1Var, bl0Var, false));
        ev1Var.f(i, i2);
        ev1Var.setIconColor(v0);
        int M = gl.M(22.0f);
        int p1 = pqb.p1(0.15f, v0);
        int M2 = gl.M(6.0f);
        hf0 W = pqb.W(M, p1, M2, M2, M2, M2);
        jrb K = nrb.K(0.15f, i3);
        ev1Var.setBackground(W);
        nrb.j(ev1Var, W, null, K, kqbVar);
        return ev1Var;
    }

    public final void a() {
        float f = 1.0f - this.a.e;
        float S1 = gl.S1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setAlpha(S1);
            this.c.setScaleX(gl.S1(0.4f, 1.0f, f));
            this.c.setScaleY(gl.S1(0.4f, 1.0f, f) * this.h);
            this.c.setVisibility(f > 0.0f ? 0 : 8);
        }
    }

    public final void b() {
        float f = this.a.e;
        float S1 = gl.S1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setAlpha(S1);
            this.d.setScaleX(gl.S1(0.4f, 1.0f, f));
            this.d.setScaleY(gl.S1(0.4f, 1.0f, f));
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
            addView(this.c, que.e(i2, i2, 17));
            a();
        }
        this.c.setImageResource(i);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.r.setBounds(0, 0, i, i2);
    }

    public void setBlurredBackgroundDrawable(jl0 jl0Var) {
        this.r = jl0Var;
        jl0Var.r(gl.M(6.0f));
        this.r.s(gl.M(22.0f));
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
        xk1.l();
        blendMode = BlendMode.SRC_IN;
        imageView.setColorFilter(new BlendModeColorFilter(i, blendMode));
    }

    public void setIconPadding(int i) {
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setPadding(0, i, 0, 0);
        }
    }

    @Override // b94
    public final void t(int i, float f, float f2, c94 c94Var) {
        if (i == 0) {
            a();
            b();
        }
        if (i == 1) {
            a();
            b();
        }
    }

    @Override // hqb
    public final void updateColors() {
        jl0 jl0Var = this.r;
        if (jl0Var != null) {
            jl0Var.updateColors();
            invalidate();
        }
        int v0 = pqb.v0(pqb.Nl, this.f);
        if (this.c != null && v0 != this.n) {
            setIconColor(v0);
        }
        int M = gl.M(22.0f);
        int p1 = pqb.p1(0.15f, v0);
        if (getBackground() instanceof RippleDrawable) {
            pqb.F1(getBackground(), p1, true);
        } else {
            int M2 = gl.M(6.0f);
            setBackground(pqb.W(M, p1, M2, M2, M2, M2));
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // b94
    public final void v0(float f, int i) {
    }
}
