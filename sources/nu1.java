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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nu1 extends FrameLayout implements s84, xue {
    public final wn0 a;
    public final wn0 b;
    public ImageView c;
    public ImageView d;
    public qh2 e;
    public ave f;
    public float h;
    public int n;
    public zm0 r;

    public nu1(Context context) {
        super(context);
        q33 q33Var = q33.h;
        this.a = new wn0(0, this, q33Var, 320L, false);
        this.b = new wn0(1, this, q33Var, 320L, true);
        this.h = 1.0f;
    }

    public static nu1 c(bn0 bn0Var, tq1 tq1Var, ave aveVar, Context context) {
        int i = eve.Fl;
        int u0 = eve.u0(i, aveVar);
        nu1 nu1Var = new nu1(context);
        nu1Var.f = aveVar;
        nu1Var.setBlurredBackgroundDrawable(bn0Var.c(nu1Var, tq1Var, false));
        nu1Var.setIconColor(u0);
        int M = pm.M(22.0f);
        int q1 = eve.q1(0.15f, u0);
        int M2 = pm.M(6.0f);
        km9 U = eve.U(M, q1, M2, M2, M2, M2);
        bwe K = fwe.K(0.15f, i);
        nu1Var.setBackground(U);
        fwe.j(nu1Var, U, null, K, aveVar);
        return nu1Var;
    }

    public static nu1 d(Context context, bn0 bn0Var, rm0 rm0Var, ave aveVar, int i, int i2) {
        int i3 = eve.Fl;
        int u0 = eve.u0(i3, aveVar);
        nu1 nu1Var = new nu1(context);
        nu1Var.f = aveVar;
        nu1Var.setBlurredBackgroundDrawable(bn0Var.c(nu1Var, rm0Var, false));
        nu1Var.f(i, i2);
        nu1Var.setIconColor(u0);
        int M = pm.M(22.0f);
        int q1 = eve.q1(0.15f, u0);
        int M2 = pm.M(6.0f);
        km9 U = eve.U(M, q1, M2, M2, M2, M2);
        bwe K = fwe.K(0.15f, i3);
        nu1Var.setBackground(U);
        fwe.j(nu1Var, U, null, K, aveVar);
        return nu1Var;
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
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
        float V1 = pm.V1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setAlpha(V1);
            this.c.setScaleX(pm.V1(0.4f, 1.0f, f));
            this.c.setScaleY(pm.V1(0.4f, 1.0f, f) * this.h);
            this.c.setVisibility(f > 0.0f ? 0 : 8);
        }
    }

    public final void b() {
        float f = this.a.e;
        float V1 = pm.V1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setAlpha(V1);
            this.d.setScaleX(pm.V1(0.4f, 1.0f, f));
            this.d.setScaleY(pm.V1(0.4f, 1.0f, f));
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
            addView(this.c, f2i.e(i2, i2, 17));
            a();
        }
        this.c.setImageResource(i);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.r.setBounds(0, 0, i, i2);
    }

    public void setBlurredBackgroundDrawable(zm0 zm0Var) {
        this.r = zm0Var;
        zm0Var.r(pm.M(6.0f));
        this.r.s(pm.M(22.0f));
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
        mu1.j();
        blendMode = BlendMode.SRC_IN;
        imageView.setColorFilter(new BlendModeColorFilter(i, blendMode));
    }

    public void setIconPadding(int i) {
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setPadding(0, i, 0, 0);
        }
    }

    @Override // xue
    public final void updateColors() {
        zm0 zm0Var = this.r;
        if (zm0Var != null) {
            zm0Var.updateColors();
            invalidate();
        }
        int u0 = eve.u0(eve.Fl, this.f);
        if (this.c != null && u0 != this.n) {
            setIconColor(u0);
        }
        int M = pm.M(22.0f);
        int q1 = eve.q1(0.15f, u0);
        if (getBackground() instanceof RippleDrawable) {
            eve.G1(getBackground(), q1, true);
        } else {
            int M2 = pm.M(6.0f);
            setBackground(eve.U(M, q1, M2, M2, M2, M2));
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
