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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ew1 extends FrameLayout implements ta4, ptb {
    public final dn0 a;
    public final dn0 b;
    public ImageView c;
    public ImageView d;
    public tj2 e;
    public stb f;
    public float h;
    public int n;
    public hm0 r;

    public ew1(Context context) {
        super(context);
        k63 k63Var = k63.h;
        this.a = new dn0(0, this, k63Var, 320L, false);
        this.b = new dn0(1, this, k63Var, 320L, true);
        this.h = 1.0f;
    }

    public static ew1 c(jm0 jm0Var, mr1 mr1Var, stb stbVar, Context context) {
        int i = wtb.Nl;
        int v0 = wtb.v0(i, stbVar);
        ew1 ew1Var = new ew1(context);
        ew1Var.f = stbVar;
        ew1Var.setBlurredBackgroundDrawable(jm0Var.c(ew1Var, mr1Var, false));
        ew1Var.setIconColor(v0);
        int M = pl.M(22.0f);
        int p1 = wtb.p1(0.15f, v0);
        int M2 = pl.M(6.0f);
        fg0 W = wtb.W(M, p1, M2, M2, M2, M2);
        qub K = uub.K(0.15f, i);
        ew1Var.setBackground(W);
        uub.j(ew1Var, W, null, K, stbVar);
        return ew1Var;
    }

    public static ew1 d(Context context, jm0 jm0Var, zl0 zl0Var, stb stbVar, int i, int i2) {
        int i3 = wtb.Nl;
        int v0 = wtb.v0(i3, stbVar);
        ew1 ew1Var = new ew1(context);
        ew1Var.f = stbVar;
        ew1Var.setBlurredBackgroundDrawable(jm0Var.c(ew1Var, zl0Var, false));
        ew1Var.f(i, i2);
        ew1Var.setIconColor(v0);
        int M = pl.M(22.0f);
        int p1 = wtb.p1(0.15f, v0);
        int M2 = pl.M(6.0f);
        fg0 W = wtb.W(M, p1, M2, M2, M2, M2);
        qub K = uub.K(0.15f, i3);
        ew1Var.setBackground(W);
        uub.j(ew1Var, W, null, K, stbVar);
        return ew1Var;
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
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
        float T1 = pl.T1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setAlpha(T1);
            this.c.setScaleX(pl.T1(0.4f, 1.0f, f));
            this.c.setScaleY(pl.T1(0.4f, 1.0f, f) * this.h);
            this.c.setVisibility(f > 0.0f ? 0 : 8);
        }
    }

    public final void b() {
        float f = this.a.e;
        float T1 = pl.T1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setAlpha(T1);
            this.d.setScaleX(pl.T1(0.4f, 1.0f, f));
            this.d.setScaleY(pl.T1(0.4f, 1.0f, f));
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
            addView(this.c, sye.e(i2, i2, 17));
            a();
        }
        this.c.setImageResource(i);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.r.setBounds(0, 0, i, i2);
    }

    public void setBlurredBackgroundDrawable(hm0 hm0Var) {
        this.r = hm0Var;
        hm0Var.r(pl.M(6.0f));
        this.r.s(pl.M(22.0f));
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
        xl1.l();
        blendMode = BlendMode.SRC_IN;
        imageView.setColorFilter(new BlendModeColorFilter(i, blendMode));
    }

    public void setIconPadding(int i) {
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setPadding(0, i, 0, 0);
        }
    }

    @Override // ptb
    public final void updateColors() {
        hm0 hm0Var = this.r;
        if (hm0Var != null) {
            hm0Var.updateColors();
            invalidate();
        }
        int v0 = wtb.v0(wtb.Nl, this.f);
        if (this.c != null && v0 != this.n) {
            setIconColor(v0);
        }
        int M = pl.M(22.0f);
        int p1 = wtb.p1(0.15f, v0);
        if (getBackground() instanceof RippleDrawable) {
            wtb.F1(getBackground(), p1, true);
        } else {
            int M2 = pl.M(6.0f);
            setBackground(wtb.W(M, p1, M2, M2, M2, M2));
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // ta4
    public final void G(float f, int i) {
    }
}
