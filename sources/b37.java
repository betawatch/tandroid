// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class b37 extends FrameLayout implements fq7 {
    public final Rect H;
    private Path I;
    public Paint J;
    public Integer K;
    public boolean L;
    public boolean M;
    public boolean N;
    public final ht6 O;
    public eoa P;
    public boolean Q;
    public float R;
    public boolean S;
    public int T;
    public ArrayList U;
    public final y27 V;
    public zm0 W;
    public final ave a;
    private final Path a0;
    public final a37 b;
    public final RectF b0;
    public final bf2 c;
    public final x27 d;
    public final hy7 e;
    public final u27 f;
    public final e h;
    public float n;
    public float r;
    public float s;
    public float w;
    public k0 x;
    public z27 y;

    public b37(Context context, long j, long j2, e eVar, ave aveVar) {
        super(context);
        this.H = new Rect();
        this.L = false;
        this.M = false;
        this.N = false;
        this.O = new ht6(this, (byte) 4);
        this.Q = false;
        this.R = 0.0f;
        this.S = false;
        this.V = new y27(this);
        this.a0 = new Path();
        this.b0 = new RectF();
        this.h = eVar;
        this.a = aveVar;
        setVisibility(8);
        setWillNotDraw(false);
        setClipToOutline(true);
        this.w = (int) Math.min(pm.M(126.0f), pm.q.y * 0.22f);
        a37 a37Var = new a37(this, context, aveVar);
        this.b = a37Var;
        bf2 bf2Var = new bf2(this, (byte) 3, false);
        this.c = bf2Var;
        bf2Var.i1(1);
        x27 x27Var = new x27(this);
        this.d = x27Var;
        x27Var.O = new rv(this, (byte) 11);
        wb3 wb3Var = new wb3();
        wb3Var.c = (short) 150;
        wb3Var.e = (short) 150;
        wb3Var.f = (short) 150;
        wb3Var.g = (short) 150;
        wb3Var.d = (short) 150;
        wb3Var.o = q33.f;
        wb3Var.C = false;
        a37Var.setItemAnimator(wb3Var);
        a37Var.setClipToPadding(false);
        a37Var.setLayoutManager(bf2Var);
        u27 u27Var = new u27(context, j, j2, new cu3(this, eVar, (byte) 20), aveVar, h());
        this.f = u27Var;
        hy7 hy7Var = new hy7();
        hy7Var.d = null;
        hy7Var.f = false;
        d95 d95Var = new d95(hy7Var, (byte) 1);
        hy7Var.c = u27Var;
        u27Var.B(d95Var);
        this.e = hy7Var;
        a37Var.setAdapter(hy7Var);
        a37Var.setTranslationY(pm.M(6.0f));
        addView(a37Var, f2i.c(-1.0f, -1));
        setReversed(false);
    }

    public boolean a() {
        return true;
    }

    public final void b() {
        x27 x27Var;
        u27 u27Var;
        a37 a37Var = this.b;
        if (a37Var == null || this.c == null) {
            return;
        }
        boolean g = g();
        this.s = 0.0f;
        hy7 hy7Var = this.e;
        if (g) {
            float min = Math.min(Math.max(0.0f, a37Var.getTranslationY() + (hy7Var.f ? hy7Var.e.getTop() : getHeight())) + this.s, (1.0f - this.R) * getHeight());
            this.n = 0.0f;
            this.r = min;
        } else {
            this.n = Math.max(Math.max(0.0f, a37Var.getTranslationY() + (hy7Var.f ? hy7Var.e.getBottom() : 0)) - this.s, this.R * getHeight());
            this.r = getMeasuredHeight();
        }
        zm0 zm0Var = this.W;
        if (zm0Var != null) {
            zm0Var.setBounds(0, ((int) this.n) - pm.M(5.0f), getMeasuredWidth(), pm.M(5.0f) + ((int) this.r));
            this.a0.rewind();
            Rect rect = this.W.V.m;
            RectF rectF = this.b0;
            rectF.set(rect);
            if (a37Var == null || (x27Var = this.d) == null || a37Var.getLayoutManager() != x27Var || (u27Var = this.f) == null || u27Var.V == null) {
                this.a0.addRoundRect(rectF, pm.M(22.0f), pm.M(22.0f), Path.Direction.CW);
            } else {
                rectF.inset(pm.M(2.0f), pm.M(2.0f));
                this.a0.addRoundRect(rectF, pm.M(20.0f), pm.M(20.0f), Path.Direction.CW);
            }
            this.a0.close();
            invalidate();
        }
    }

    public final void c() {
        int i;
        x27 x27Var;
        u27 u27Var;
        a37 a37Var = this.b;
        if (a37Var == null || this.c == null) {
            return;
        }
        boolean z = (a37Var == null || (x27Var = this.d) == null || a37Var.getLayoutManager() != x27Var || (u27Var = this.f) == null || u27Var.V == null) ? false : true;
        if (this.W == null) {
            a37Var.setPadding(0, 0, 0, 0);
            return;
        }
        float f = 5.0f;
        int M = pm.M(z ? 7.0f : 5.0f);
        if (z) {
            i = pm.M(2.0f);
            f = 7.0f;
        } else {
            i = 0;
        }
        a37Var.setPadding(M, i, pm.M(f), z ? pm.M(2.0f) : 0);
    }

    public final float d() {
        if (getVisibility() != 0 || g()) {
            return 0.0f;
        }
        return getMeasuredHeight() - this.n;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.r4) {
            pm.e0(this.b, new rn0((byte) 18));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float min;
        zm0 zm0Var = this.W;
        if (zm0Var != null) {
            zm0Var.draw(canvas);
            canvas.save();
            canvas.clipPath(this.a0);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        boolean g = g();
        u27 u27Var = this.f;
        this.s = pm.M((((u27Var.N() || u27Var.V != null) && (u27Var.B0 || u27Var.E0 != null) && u27Var.I() == null && u27Var.Y == null) ? 2 : 0) + 2);
        canvas.save();
        float M = pm.M(6.0f);
        float f = this.n;
        hy7 hy7Var = this.e;
        a37 a37Var = this.b;
        Rect rect = this.H;
        if (g) {
            float min2 = Math.min(Math.max(0.0f, a37Var.getTranslationY() + (hy7Var.f ? hy7Var.e.getTop() : getHeight())) + this.s, (1.0f - this.R) * getHeight());
            this.n = 0.0f;
            int measuredWidth = getMeasuredWidth();
            this.r = min2;
            rect.set(0, 0, measuredWidth, (int) min2);
            min = Math.min(M, Math.abs(getMeasuredHeight() - this.r));
            if (min > 0.0f) {
                canvas.clipRect(0, 0, getWidth(), getHeight());
                rect.top -= (int) min;
            }
        } else {
            if (a37Var.getLayoutManager() == this.d) {
                this.s += pm.M(2.0f);
                M += pm.M(2.0f);
            }
            float max = Math.max(0.0f, a37Var.getTranslationY() + (hy7Var.f ? hy7Var.e.getBottom() : 0)) - this.s;
            this.n = max;
            float max2 = Math.max(max, this.R * getHeight());
            this.n = max2;
            int measuredWidth2 = getMeasuredWidth();
            float measuredHeight = getMeasuredHeight();
            this.r = measuredHeight;
            rect.set(0, (int) max2, measuredWidth2, (int) measuredHeight);
            min = Math.min(M, Math.abs(this.n));
            if (min > 0.0f) {
                canvas.clipRect(0, 0, getWidth(), getHeight());
                rect.bottom += (int) min;
            }
        }
        if (Math.abs(f - this.n) > 0.1f) {
            i();
        }
        if (this.J == null) {
            Paint paint = new Paint(1);
            this.J = paint;
            paint.setShadowLayer(pm.M(4.0f), 0.0f, 0.0f, 503316480);
        }
        Paint paint2 = this.J;
        Integer num = this.K;
        paint2.setColor(num != null ? num.intValue() : eve.u0(eve.De, this.a));
        f(canvas, rect, min);
        canvas.clipRect(rect);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final float e() {
        if (getVisibility() == 0 && g()) {
            return this.r;
        }
        return 0.0f;
    }

    public void f(Canvas canvas, Rect rect, float f) {
        RectF rectF = pm.P;
        rectF.set(rect);
        canvas.drawRoundRect(rectF, f, f, this.J);
    }

    public final boolean g() {
        k89 layoutManager = this.b.getLayoutManager();
        bf2 bf2Var = this.c;
        return layoutManager == bf2Var && bf2Var.t;
    }

    public u27 getAdapter() {
        return this.f;
    }

    public h66 getCurrentLayoutManager() {
        k89 layoutManager = this.b.getLayoutManager();
        bf2 bf2Var = this.c;
        return layoutManager == bf2Var ? bf2Var : this.d;
    }

    public a37 getListView() {
        return this.b;
    }

    public h66 getNeededLayoutManager() {
        u27 u27Var = this.f;
        return ((u27Var.N() || u27Var.V != null) && (u27Var.B0 || u27Var.E0 != null)) ? this.d : this.c;
    }

    public boolean h() {
        return this instanceof g88;
    }

    public final void o(boolean z) {
        if (z) {
            boolean g = g();
            if (!this.N) {
                this.M = true;
                a37 a37Var = this.b;
                k89 layoutManager = a37Var.getLayoutManager();
                bf2 bf2Var = this.c;
                if (layoutManager == bf2Var) {
                    bf2Var.g1(0, g ? -100000 : 100000);
                }
                if (getVisibility() == 8) {
                    this.R = 1.0f;
                    a37Var.setTranslationY(g ? -(this.w + pm.M(12.0f)) : a37Var.computeVerticalScrollOffset() + this.w);
                }
            }
            setVisibility(0);
        } else {
            this.M = false;
        }
        this.N = z;
        ht6 ht6Var = this.O;
        pm.r(ht6Var);
        eoa eoaVar = this.P;
        if (eoaVar != null) {
            eoaVar.d();
        }
        e eVar = this.h;
        pm.i3(ht6Var, (eVar == null || !eVar.getFragmentBeginToShow()) ? 100L : 0L);
        if (z) {
            m();
        } else {
            j();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jq7.e().b(this, jq7.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.e().n(this, jq7.r4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        c();
        super.onMeasure(i, i2);
    }

    public final void p(z27 z27Var) {
        this.y = z27Var;
        a37 listView = getListView();
        k0 k0Var = new k0(this, z27Var, (byte) 16);
        this.x = k0Var;
        listView.setOnItemClickListener(k0Var);
        getListView().setOnTouchListener(new d7(this, (byte) 9));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.L) {
            return;
        }
        super.requestLayout();
    }

    public void setBackgroundDrawable(zm0 zm0Var) {
        this.W = zm0Var;
        zm0Var.s(pm.M(22.0f));
        this.W.r(pm.M(5.0f));
        c();
    }

    public void setDialogId(long j) {
        u27 u27Var = this.f;
        if (u27Var.n != j) {
            u27Var.n = j;
        }
    }

    public void setIgnoreLayout(boolean z) {
        this.L = z;
    }

    public void setOverrideColor(int i) {
        this.K = Integer.valueOf(i);
        invalidate();
    }

    public void setReversed(boolean z) {
        if (z != g()) {
            this.M = true;
            this.c.j1(z);
            u27 u27Var = this.f;
            if (u27Var.P0 != z) {
                u27Var.P0 = z;
                int i = u27Var.Q0;
                if (i > 0) {
                    u27Var.g(0);
                }
                if (i > 1) {
                    u27Var.g(i - 1);
                }
            }
        }
    }

    public void i() {
    }

    public void j() {
    }

    public void m() {
    }

    public void k(ghb ghbVar) {
    }

    public void l(boolean z) {
    }

    public void n(boolean z) {
    }
}
