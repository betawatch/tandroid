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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jq4 extends FrameLayout implements s84, xue {
    public int H;
    public int I;
    public float J;
    public float K;
    public boolean L;
    public final wn0 a;
    public final wn0 b;
    public final p39 c;
    public final RadialProgressView d;
    public final ave e;
    public ArrayList f;
    public final boolean h;
    public final k25 n;
    public final zm0 r;
    public final ec1 s;
    public km9 w;
    public int x;
    public boolean y;

    public jq4(ave aveVar, Context context, boolean z) {
        super(context);
        q33 q33Var = q33.h;
        this.a = new wn0(0, this, q33Var, 380L, true);
        this.b = new wn0(1, this, q33Var, 380L, false);
        this.e = aveVar;
        this.h = z;
        p39 p39Var = new p39(context);
        this.c = p39Var;
        p39Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(p39Var, f2i.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(pm.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, f2i.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        bai.a(this);
        if (z) {
            ec1 ec1Var = new ec1(eve.b5, null);
            this.s = ec1Var;
            k25 k25Var = new k25();
            this.n = k25Var;
            zm0 zm0Var = new zm0(k25Var, k25Var, k25Var);
            this.r = zm0Var;
            zm0Var.q(ec1Var);
            float O = pm.O(0.4f);
            float O2 = pm.O(0.4f);
            ym0 ym0Var = zm0Var.V;
            ym0Var.i = O;
            ym0Var.j = O2;
            zm0Var.T = null;
            qm8.s(zm0Var, pm.M(18.0f), 5.66f);
        } else {
            setOutlineProvider(xqf.a);
            setTranslationZ(pm.O(0.5f));
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        return f2i.d(48, 48.0f, (md6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        return f2i.d(48, 48.0f, (md6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static void d(View view, float f) {
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        view.setScaleX(pm.V1(0.4f, 1.0f, f));
        view.setScaleY(pm.V1(0.4f, 1.0f, f));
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

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        int i2 = 0;
        if (i == 0) {
            d(this, f);
            setClickable(f >= 0.99f);
            setAdditionalTranslationY((1.0f - f) * pm.M(this.h ? 64.0f : 40.0f));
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
        zm0 zm0Var = this.r;
        if (zm0Var != null) {
            zm0Var.draw(canvas);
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
        zm0 zm0Var = this.r;
        if (zm0Var != null) {
            zm0Var.setBounds(0, 0, i, i2);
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

    @Override // xue
    public final void updateColors() {
        RadialProgressView radialProgressView;
        p39 p39Var = this.c;
        if (p39Var == null || (radialProgressView = this.d) == null) {
            return;
        }
        boolean z = this.w != null && getBackground() == this.w;
        boolean z2 = this.h;
        ave aveVar = this.e;
        if (!z2) {
            int i = eve.I9;
            int u0 = eve.u0(i, aveVar);
            if (u0 != this.x || !this.y) {
                this.x = u0;
                this.y = true;
                p39Var.setColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(eve.u0(i, aveVar));
            int u02 = eve.u0(eve.xi, aveVar);
            int u03 = eve.u0(eve.zi, aveVar);
            if (!z) {
                this.H = u02;
                this.I = u03;
                km9 g0 = eve.g0(pm.M(48.0f), u02, u03);
                this.w = g0;
                setBackground(g0);
                return;
            }
            if (u02 == this.H && u03 == this.I) {
                return;
            }
            this.H = u02;
            this.I = u03;
            eve.G1(this.w, u02, false);
            eve.G1(this.w, u03, true);
            this.w.invalidateSelf();
            return;
        }
        int i2 = eve.p8;
        int u04 = eve.u0(i2, aveVar);
        if (u04 != this.x || !this.y) {
            this.x = u04;
            this.y = true;
            p39Var.setColorFilter(u04, PorterDuff.Mode.SRC_IN);
        }
        radialProgressView.setProgressColor(eve.u0(i2, aveVar));
        k25 k25Var = this.n;
        if (k25Var != null) {
            k25Var.a(eve.v0(null, eve.X5, false));
        }
        ec1 ec1Var = this.s;
        if (ec1Var != null) {
            ec1Var.d();
        }
        zm0 zm0Var = this.r;
        if (zm0Var != null) {
            zm0Var.updateColors();
        }
        invalidate();
        int M = pm.M(18.0f);
        int u05 = eve.u0(eve.c6, aveVar);
        if (z) {
            if (u05 != this.I) {
                this.I = u05;
                eve.G1(this.w, u05, true);
                return;
            }
            return;
        }
        this.I = u05;
        int M2 = pm.M(6.0f);
        km9 U = eve.U(M, u05, M2, M2, M2, M2);
        this.w = U;
        setBackground(U);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // s84
    public final void f0(float f, int i) {
    }

    public jq4(Context context, ave aveVar) {
        this(aveVar, context, false);
    }
}
