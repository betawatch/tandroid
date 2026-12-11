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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gt4 extends FrameLayout implements za4, bwb {
    public int E;
    public int F;
    public float G;
    public float H;
    public boolean I;
    public final on0 a;
    public final on0 b;
    public final ca9 c;
    public final RadialProgressView d;
    public final ewb e;
    public ArrayList f;
    public final boolean h;
    public final s45 n;
    public final rm0 r;
    public final tc1 s;
    public pg0 w;
    public int x;
    public boolean y;

    public gt4(ewb ewbVar, Context context, boolean z) {
        super(context);
        r63 r63Var = r63.h;
        this.a = new on0(0, this, r63Var, 380L, true);
        this.b = new on0(1, this, r63Var, 380L, false);
        this.e = ewbVar;
        this.h = z;
        ca9 ca9Var = new ca9(context);
        this.c = ca9Var;
        ca9Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(ca9Var, b1f.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(am.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, b1f.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        n7f.a(this);
        if (z) {
            tc1 tc1Var = new tc1(jwb.h5, null);
            this.s = tc1Var;
            s45 s45Var = new s45();
            this.n = s45Var;
            rm0 rm0Var = new rm0(s45Var, s45Var, s45Var);
            this.r = rm0Var;
            rm0Var.q(tc1Var);
            float O = am.O(0.4f);
            float O2 = am.O(0.4f);
            qm0 qm0Var = rm0Var.T;
            qm0Var.i = O;
            qm0Var.j = O2;
            rm0Var.R = null;
            zr8.r(rm0Var, am.M(18.0f), 5.66f);
        } else {
            setOutlineProvider(gqc.a);
            setTranslationZ(am.O(0.5f));
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        return b1f.d(48, 48.0f, (jh6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        return b1f.d(48, 48.0f, (jh6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static void d(View view, float f) {
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        view.setScaleX(am.U1(0.4f, 1.0f, f));
        view.setScaleY(am.U1(0.4f, 1.0f, f));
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
        rm0 rm0Var = this.r;
        if (rm0Var != null) {
            rm0Var.draw(canvas);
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
        return this.I ? super.getTranslationY() : this.H;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        rm0 rm0Var = this.r;
        if (rm0Var != null) {
            rm0Var.setBounds(0, 0, i, i2);
        }
    }

    @Override // za4
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        int i2 = 0;
        if (i == 0) {
            d(this, f);
            setClickable(f >= 0.99f);
            setAdditionalTranslationY((1.0f - f) * am.M(this.h ? 64.0f : 40.0f));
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

    @Override // bwb
    public final void updateColors() {
        RadialProgressView radialProgressView;
        ca9 ca9Var = this.c;
        if (ca9Var == null || (radialProgressView = this.d) == null) {
            return;
        }
        boolean z = this.w != null && getBackground() == this.w;
        boolean z2 = this.h;
        ewb ewbVar = this.e;
        if (!z2) {
            int i = jwb.O9;
            int w0 = jwb.w0(i, ewbVar);
            if (w0 != this.x || !this.y) {
                this.x = w0;
                this.y = true;
                ca9Var.setColorFilter(w0, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(jwb.w0(i, ewbVar));
            int w02 = jwb.w0(jwb.Di, ewbVar);
            int w03 = jwb.w0(jwb.Fi, ewbVar);
            if (!z) {
                this.E = w02;
                this.F = w03;
                pg0 h0 = jwb.h0(am.M(48.0f), w02, w03);
                this.w = h0;
                setBackground(h0);
                return;
            }
            if (w02 == this.E && w03 == this.F) {
                return;
            }
            this.E = w02;
            this.F = w03;
            jwb.H1(this.w, w02, false);
            jwb.H1(this.w, w03, true);
            this.w.invalidateSelf();
            return;
        }
        int i2 = jwb.v8;
        int w04 = jwb.w0(i2, ewbVar);
        if (w04 != this.x || !this.y) {
            this.x = w04;
            this.y = true;
            ca9Var.setColorFilter(w04, PorterDuff.Mode.SRC_IN);
        }
        radialProgressView.setProgressColor(jwb.w0(i2, ewbVar));
        s45 s45Var = this.n;
        if (s45Var != null) {
            s45Var.a(jwb.x0(null, jwb.d6, false));
        }
        tc1 tc1Var = this.s;
        if (tc1Var != null) {
            tc1Var.d();
        }
        rm0 rm0Var = this.r;
        if (rm0Var != null) {
            rm0Var.updateColors();
        }
        invalidate();
        int M = am.M(18.0f);
        int w05 = jwb.w0(jwb.i6, ewbVar);
        if (z) {
            if (w05 != this.F) {
                this.F = w05;
                jwb.H1(this.w, w05, true);
                return;
            }
            return;
        }
        this.F = w05;
        int M2 = am.M(6.0f);
        pg0 W = jwb.W(M, w05, M2, M2, M2, M2);
        this.w = W;
        setBackground(W);
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // za4
    public final void I(float f, int i) {
    }

    public gt4(Context context, ewb ewbVar) {
        this(ewbVar, context, false);
    }
}
