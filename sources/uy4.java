// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class uy4 extends FrameLayout implements fg4, w6c {
    public int H;
    public int I;
    public float J;
    public float K;
    public boolean L;
    public final ep0 a;
    public final ep0 b;
    public final yi9 c;
    public final RadialProgressView d;
    public final z6c e;
    public ArrayList f;
    public final boolean h;
    public final fb5 n;
    public final ho0 r;
    public final ke1 s;
    public k3a w;
    public int x;
    public boolean y;

    public uy4(z6c z6cVar, Context context, boolean z) {
        super(context);
        k93 k93Var = k93.h;
        this.a = new ep0(0, this, k93Var, 380L, true);
        this.b = new ep0(1, this, k93Var, 380L, false);
        this.e = z6cVar;
        this.h = z;
        yi9 yi9Var = new yi9(context);
        this.c = yi9Var;
        yi9Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(yi9Var, eff.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(cn.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, eff.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        slf.a(this);
        if (z) {
            ke1 ke1Var = new ke1(d7c.b5, null);
            this.s = ke1Var;
            fb5 fb5Var = new fb5();
            this.n = fb5Var;
            ho0 ho0Var = new ho0(fb5Var, fb5Var, fb5Var);
            this.r = ho0Var;
            ho0Var.q(ke1Var);
            float O = cn.O(0.4f);
            float O2 = cn.O(0.4f);
            go0 go0Var = ho0Var.V;
            go0Var.i = O;
            go0Var.j = O2;
            ho0Var.T = null;
            k09.s(ho0Var, cn.M(18.0f), 5.66f);
        } else {
            setOutlineProvider(s3d.a);
            setTranslationZ(cn.O(0.5f));
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        return eff.d(48, 48.0f, (uo6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        return eff.d(48, 48.0f, (uo6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static void d(View view, float f) {
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        view.setScaleX(cn.V1(0.4f, 1.0f, f));
        view.setScaleY(cn.V1(0.4f, 1.0f, f));
        view.setVisibility(f > 0.0f ? 0 : 8);
    }

    private void setAdditionalTranslationY(float f) {
        if (this.J != f) {
            this.L = true;
            super.setTranslationY(this.K + f);
            this.L = false;
            this.J = f;
        }
    }

    public final void a(View view) {
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f = arrayList;
        }
        arrayList.add(view);
        d(view, 1.0f - this.b.e);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        ho0 ho0Var = this.r;
        if (ho0Var != null) {
            ho0Var.draw(canvas);
        }
        super.draw(canvas);
    }

    public final void e(boolean z, boolean z2) {
        this.a.a(z, z2);
    }

    public boolean getButtonVisible() {
        return this.a.f;
    }

    public boolean getProgressVisible() {
        return this.b.f;
    }

    @Override // android.view.View
    public float getTranslationY() {
        return this.L ? super.getTranslationY() : this.K;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ho0 ho0Var = this.r;
        if (ho0Var != null) {
            ho0Var.setBounds(0, 0, i, i2);
        }
    }

    public void setImageResource(int i) {
        this.c.setImageResource(i);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        if (this.K != f) {
            this.L = true;
            super.setTranslationY(this.J + f);
            this.L = false;
            this.K = f;
        }
    }

    @Override // w6c
    public final void updateColors() {
        RadialProgressView radialProgressView;
        yi9 yi9Var = this.c;
        if (yi9Var == null || (radialProgressView = this.d) == null) {
            return;
        }
        boolean z = this.w != null && getBackground() == this.w;
        boolean z2 = this.h;
        z6c z6cVar = this.e;
        if (!z2) {
            int i = d7c.I9;
            int u0 = d7c.u0(i, z6cVar);
            if (u0 != this.x || !this.y) {
                this.x = u0;
                this.y = true;
                yi9Var.setColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(d7c.u0(i, z6cVar));
            int u02 = d7c.u0(d7c.xi, z6cVar);
            int u03 = d7c.u0(d7c.zi, z6cVar);
            if (!z) {
                this.H = u02;
                this.I = u03;
                k3a g0 = d7c.g0(cn.M(48.0f), u02, u03);
                this.w = g0;
                setBackground(g0);
                return;
            }
            if (u02 == this.H && u03 == this.I) {
                return;
            }
            this.H = u02;
            this.I = u03;
            d7c.G1(this.w, u02, false);
            d7c.G1(this.w, u03, true);
            this.w.invalidateSelf();
            return;
        }
        int i2 = d7c.p8;
        int u04 = d7c.u0(i2, z6cVar);
        if (u04 != this.x || !this.y) {
            this.x = u04;
            this.y = true;
            yi9Var.setColorFilter(u04, PorterDuff.Mode.SRC_IN);
        }
        radialProgressView.setProgressColor(d7c.u0(i2, z6cVar));
        fb5 fb5Var = this.n;
        if (fb5Var != null) {
            fb5Var.a(d7c.v0(null, d7c.X5, false));
        }
        ke1 ke1Var = this.s;
        if (ke1Var != null) {
            ke1Var.d();
        }
        ho0 ho0Var = this.r;
        if (ho0Var != null) {
            ho0Var.updateColors();
        }
        invalidate();
        int M = cn.M(18.0f);
        int u05 = d7c.u0(d7c.c6, z6cVar);
        if (z) {
            if (u05 != this.I) {
                this.I = u05;
                d7c.G1(this.w, u05, true);
                return;
            }
            return;
        }
        this.I = u05;
        int M2 = cn.M(6.0f);
        k3a U = d7c.U(M, u05, M2, M2, M2, M2);
        this.w = U;
        setBackground(U);
    }

    @Override // fg4
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        int i2 = 0;
        if (i == 0) {
            d(this, f);
            setClickable(f >= 0.99f);
            setAdditionalTranslationY((1.0f - f) * cn.M(this.h ? 64.0f : 40.0f));
        } else if (i == 1) {
            d(this.d, f);
            float f3 = 1.0f - f;
            d(this.c, f3);
            ArrayList arrayList = this.f;
            if (arrayList != null) {
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    d((View) obj, f3);
                }
            }
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // fg4
    public final void u0(float f, int i) {
    }

    public uy4(Context context, z6c z6cVar) {
        this(z6cVar, context, false);
    }
}
