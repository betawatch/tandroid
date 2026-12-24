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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class cw1 extends FrameLayout implements nb4, h0c {
    public final mn0 a;
    public final mn0 b;
    public ImageView c;
    public ImageView d;
    public nk2 e;
    public k0c f;
    public float h;
    public int n;
    public qm0 r;

    public cw1(Context context) {
        super(context);
        a73 a73Var = a73.h;
        this.a = new mn0(0, this, a73Var, 320L, false);
        this.b = new mn0(1, this, a73Var, 320L, true);
        this.h = 1.0f;
    }

    public static cw1 c(sm0 sm0Var, mr1 mr1Var, k0c k0cVar, Context context) {
        int i = p0c.Fl;
        int u0 = p0c.u0(i, k0cVar);
        cw1 cw1Var = new cw1(context);
        cw1Var.f = k0cVar;
        cw1Var.setBlurredBackgroundDrawable(sm0Var.c(cw1Var, mr1Var, false));
        cw1Var.setIconColor(u0);
        int M = bm.M(22.0f);
        int p1 = p0c.p1(0.15f, u0);
        int M2 = bm.M(6.0f);
        tx9 U = p0c.U(M, p1, M2, M2, M2, M2);
        n1c K = r1c.K(0.15f, i);
        cw1Var.setBackground(U);
        r1c.j(cw1Var, U, null, K, k0cVar);
        return cw1Var;
    }

    public static cw1 d(Context context, sm0 sm0Var, im0 im0Var, k0c k0cVar, int i, int i2) {
        int i3 = p0c.Fl;
        int u0 = p0c.u0(i3, k0cVar);
        cw1 cw1Var = new cw1(context);
        cw1Var.f = k0cVar;
        cw1Var.setBlurredBackgroundDrawable(sm0Var.c(cw1Var, im0Var, false));
        cw1Var.f(i, i2);
        cw1Var.setIconColor(u0);
        int M = bm.M(22.0f);
        int p1 = p0c.p1(0.15f, u0);
        int M2 = bm.M(6.0f);
        tx9 U = p0c.U(M, p1, M2, M2, M2, M2);
        n1c K = r1c.K(0.15f, i3);
        cw1Var.setBackground(U);
        r1c.j(cw1Var, U, null, K, k0cVar);
        return cw1Var;
    }

    public final void a() {
        float f = 1.0f - this.a.e;
        float V1 = bm.V1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setAlpha(V1);
            this.c.setScaleX(bm.V1(0.4f, 1.0f, f));
            this.c.setScaleY(bm.V1(0.4f, 1.0f, f) * this.h);
            this.c.setVisibility(f > 0.0f ? 0 : 8);
        }
    }

    public final void b() {
        float f = this.a.e;
        float V1 = bm.V1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setAlpha(V1);
            this.d.setScaleX(bm.V1(0.4f, 1.0f, f));
            this.d.setScaleY(bm.V1(0.4f, 1.0f, f));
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
            addView(this.c, n6f.e(i2, i2, 17));
            a();
        }
        this.c.setImageResource(i);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.r.setBounds(0, 0, i, i2);
    }

    public void setBlurredBackgroundDrawable(qm0 qm0Var) {
        this.r = qm0Var;
        qm0Var.r(bm.M(6.0f));
        this.r.s(bm.M(22.0f));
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
        bw1.j();
        blendMode = BlendMode.SRC_IN;
        imageView.setColorFilter(new BlendModeColorFilter(i, blendMode));
    }

    public void setIconPadding(int i) {
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setPadding(0, i, 0, 0);
        }
    }

    @Override // h0c
    public final void updateColors() {
        qm0 qm0Var = this.r;
        if (qm0Var != null) {
            qm0Var.updateColors();
            invalidate();
        }
        int u0 = p0c.u0(p0c.Fl, this.f);
        if (this.c != null && u0 != this.n) {
            setIconColor(u0);
        }
        int M = bm.M(22.0f);
        int p1 = p0c.p1(0.15f, u0);
        if (getBackground() instanceof RippleDrawable) {
            p0c.F1(getBackground(), p1, true);
        } else {
            int M2 = bm.M(6.0f);
            setBackground(p0c.U(M, p1, M2, M2, M2, M2));
        }
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        if (i == 0) {
            a();
            b();
        }
        if (i == 1) {
            a();
            b();
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // nb4
    public final void o0(float f, int i) {
    }
}
