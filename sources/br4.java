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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class br4 extends FrameLayout implements d94, qrb {
    public int E;
    public int F;
    public float G;
    public float H;
    public boolean I;
    public final fm0 a;
    public final fm0 b;
    public final s59 c;
    public final RadialProgressView d;
    public final trb e;
    public ArrayList f;
    public final boolean h;
    public final g15 n;
    public final jl0 r;
    public final kb1 s;
    public hf0 w;
    public int x;
    public boolean y;

    public br4(trb trbVar, Context context, boolean z) {
        super(context);
        v43 v43Var = v43.h;
        this.a = new fm0(0, this, v43Var, 380L, true);
        this.b = new fm0(1, this, v43Var, 380L, false);
        this.e = trbVar;
        this.h = z;
        s59 s59Var = new s59(context);
        this.c = s59Var;
        s59Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(s59Var, rwe.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(hl.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, rwe.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        c3f.a(this);
        if (z) {
            kb1 kb1Var = new kb1(xrb.h5, null);
            this.s = kb1Var;
            g15 g15Var = new g15();
            this.n = g15Var;
            jl0 jl0Var = new jl0(g15Var, g15Var, g15Var);
            this.r = jl0Var;
            jl0Var.q(kb1Var);
            float O = hl.O(0.4f);
            float O2 = hl.O(0.4f);
            il0 il0Var = jl0Var.S;
            il0Var.i = O;
            il0Var.j = O2;
            jl0Var.Q = null;
            tn8.r(jl0Var, hl.M(18.0f), 5.66f);
        } else {
            setOutlineProvider(xlc.a);
            setTranslationZ(hl.O(0.5f));
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        return rwe.d(48, 48.0f, (xd6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        return rwe.d(48, 48.0f, (xd6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static void d(View view, float f) {
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        view.setScaleX(hl.S1(0.4f, 1.0f, f));
        view.setScaleY(hl.S1(0.4f, 1.0f, f));
        view.setVisibility(f > 0.0f ? 0 : 8);
    }

    private void setAdditionalTranslationY(float f) {
        if (this.G != f) {
            this.I = true;
            super.setTranslationY(this.H + f);
            this.I = false;
            this.G = f;
        }
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        int i2 = 0;
        if (i == 0) {
            d(this, f);
            setClickable(f >= 0.99f);
            setAdditionalTranslationY((1.0f - f) * hl.M(this.h ? 64.0f : 40.0f));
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
        jl0 jl0Var = this.r;
        if (jl0Var != null) {
            jl0Var.draw(canvas);
        }
        super.draw(canvas);
    }

    public final void e(boolean z, boolean z2) {
        this.a.a(z, z2);
    }

    public final void f(boolean z, boolean z2) {
        this.b.a(z, z2);
    }

    public boolean getButtonVisible() {
        return this.a.f;
    }

    public boolean getProgressVisible() {
        return this.b.f;
    }

    @Override // android.view.View
    public float getTranslationY() {
        return this.I ? super.getTranslationY() : this.H;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        jl0 jl0Var = this.r;
        if (jl0Var != null) {
            jl0Var.setBounds(0, 0, i, i2);
        }
    }

    public void setImageResource(int i) {
        this.c.setImageResource(i);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        if (this.H != f) {
            this.I = true;
            super.setTranslationY(this.G + f);
            this.I = false;
            this.H = f;
        }
    }

    @Override // qrb
    public final void updateColors() {
        RadialProgressView radialProgressView;
        s59 s59Var = this.c;
        if (s59Var == null || (radialProgressView = this.d) == null) {
            return;
        }
        boolean z = this.w != null && getBackground() == this.w;
        boolean z2 = this.h;
        trb trbVar = this.e;
        if (!z2) {
            int i = xrb.O9;
            int v0 = xrb.v0(i, trbVar);
            if (v0 != this.x || !this.y) {
                this.x = v0;
                this.y = true;
                s59Var.setColorFilter(v0, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(xrb.v0(i, trbVar));
            int v02 = xrb.v0(xrb.Fi, trbVar);
            int v03 = xrb.v0(xrb.Hi, trbVar);
            if (!z) {
                this.E = v02;
                this.F = v03;
                hf0 h0 = xrb.h0(hl.M(48.0f), v02, v03);
                this.w = h0;
                setBackground(h0);
                return;
            }
            if (v02 == this.E && v03 == this.F) {
                return;
            }
            this.E = v02;
            this.F = v03;
            xrb.F1(this.w, v02, false);
            xrb.F1(this.w, v03, true);
            this.w.invalidateSelf();
            return;
        }
        int i2 = xrb.v8;
        int v04 = xrb.v0(i2, trbVar);
        if (v04 != this.x || !this.y) {
            this.x = v04;
            this.y = true;
            s59Var.setColorFilter(v04, PorterDuff.Mode.SRC_IN);
        }
        radialProgressView.setProgressColor(xrb.v0(i2, trbVar));
        g15 g15Var = this.n;
        if (g15Var != null) {
            g15Var.a(xrb.w0(null, xrb.d6, false));
        }
        kb1 kb1Var = this.s;
        if (kb1Var != null) {
            kb1Var.d();
        }
        jl0 jl0Var = this.r;
        if (jl0Var != null) {
            jl0Var.updateColors();
        }
        invalidate();
        int M = hl.M(18.0f);
        int v05 = xrb.v0(xrb.i6, trbVar);
        if (z) {
            if (v05 != this.F) {
                this.F = v05;
                xrb.F1(this.w, v05, true);
                return;
            }
            return;
        }
        this.F = v05;
        int M2 = hl.M(6.0f);
        hf0 W = xrb.W(M, v05, M2, M2, M2, M2);
        this.w = W;
        setBackground(W);
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // d94
    public final void X(float f, int i) {
    }

    public br4(Context context, trb trbVar) {
        this(trbVar, context, false);
    }
}
