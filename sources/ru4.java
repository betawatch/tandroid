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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ru4 extends FrameLayout implements lc4, rle {
    public int H;
    public int I;
    public float J;
    public float K;
    public boolean L;
    public final fo0 a;
    public final fo0 b;
    public final lc9 c;
    public final RadialProgressView d;
    public final ule e;
    public ArrayList f;
    public final boolean h;
    public final a75 n;
    public final in0 r;
    public final zc1 s;
    public qw9 w;
    public int x;
    public boolean y;

    public ru4(ule uleVar, Context context, boolean z) {
        super(context);
        i63 i63Var = i63.h;
        this.a = new fo0(0, this, i63Var, 380L, true);
        this.b = new fo0(1, this, i63Var, 380L, false);
        this.e = uleVar;
        this.h = z;
        lc9 lc9Var = new lc9(context);
        this.c = lc9Var;
        lc9Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(lc9Var, euh.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(nm.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, euh.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        u0i.a(this);
        if (z) {
            zc1 zc1Var = new zc1(yle.b5, null);
            this.s = zc1Var;
            a75 a75Var = new a75();
            this.n = a75Var;
            in0 in0Var = new in0(a75Var, a75Var, a75Var);
            this.r = in0Var;
            in0Var.q(zc1Var);
            float O = nm.O(0.4f);
            float O2 = nm.O(0.4f);
            hn0 hn0Var = in0Var.V;
            hn0Var.i = O;
            hn0Var.j = O2;
            in0Var.T = null;
            nu8.s(in0Var, nm.M(18.0f), 5.66f);
        } else {
            setOutlineProvider(uif.a);
            setTranslationZ(nm.O(0.5f));
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        return euh.d(48, 48.0f, (fj6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        return euh.d(48, 48.0f, (fj6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static void d(View view, float f) {
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        view.setScaleX(nm.V1(0.4f, 1.0f, f));
        view.setScaleY(nm.V1(0.4f, 1.0f, f));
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

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        int i2 = 0;
        if (i == 0) {
            d(this, f);
            setClickable(f >= 0.99f);
            setAdditionalTranslationY((1.0f - f) * nm.M(this.h ? 64.0f : 40.0f));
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
        in0 in0Var = this.r;
        if (in0Var != null) {
            in0Var.draw(canvas);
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
        in0 in0Var = this.r;
        if (in0Var != null) {
            in0Var.setBounds(0, 0, i, i2);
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

    @Override // rle
    public final void updateColors() {
        RadialProgressView radialProgressView;
        lc9 lc9Var = this.c;
        if (lc9Var == null || (radialProgressView = this.d) == null) {
            return;
        }
        boolean z = this.w != null && getBackground() == this.w;
        boolean z2 = this.h;
        ule uleVar = this.e;
        if (!z2) {
            int i = yle.I9;
            int u0 = yle.u0(i, uleVar);
            if (u0 != this.x || !this.y) {
                this.x = u0;
                this.y = true;
                lc9Var.setColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(yle.u0(i, uleVar));
            int u02 = yle.u0(yle.xi, uleVar);
            int u03 = yle.u0(yle.zi, uleVar);
            if (!z) {
                this.H = u02;
                this.I = u03;
                qw9 g0 = yle.g0(nm.M(48.0f), u02, u03);
                this.w = g0;
                setBackground(g0);
                return;
            }
            if (u02 == this.H && u03 == this.I) {
                return;
            }
            this.H = u02;
            this.I = u03;
            yle.G1(this.w, u02, false);
            yle.G1(this.w, u03, true);
            this.w.invalidateSelf();
            return;
        }
        int i2 = yle.p8;
        int u04 = yle.u0(i2, uleVar);
        if (u04 != this.x || !this.y) {
            this.x = u04;
            this.y = true;
            lc9Var.setColorFilter(u04, PorterDuff.Mode.SRC_IN);
        }
        radialProgressView.setProgressColor(yle.u0(i2, uleVar));
        a75 a75Var = this.n;
        if (a75Var != null) {
            a75Var.a(yle.v0(null, yle.X5, false));
        }
        zc1 zc1Var = this.s;
        if (zc1Var != null) {
            zc1Var.d();
        }
        in0 in0Var = this.r;
        if (in0Var != null) {
            in0Var.updateColors();
        }
        invalidate();
        int M = nm.M(18.0f);
        int u05 = yle.u0(yle.c6, uleVar);
        if (z) {
            if (u05 != this.I) {
                this.I = u05;
                yle.G1(this.w, u05, true);
                return;
            }
            return;
        }
        this.I = u05;
        int M2 = nm.M(6.0f);
        qw9 U = yle.U(M, u05, M2, M2, M2, M2);
        this.w = U;
        setBackground(U);
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // lc4
    public final void V(float f, int i) {
    }

    public ru4(Context context, ule uleVar) {
        this(uleVar, context, false);
    }
}
