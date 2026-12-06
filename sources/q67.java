// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class q67 extends FrameLayout implements ut7 {
    public final Rect E;
    private Path F;
    public Paint G;
    public Integer H;
    public boolean I;
    public boolean J;
    public boolean K;
    public final pa6 L;
    public jxa M;
    public boolean N;
    public float O;
    public boolean P;
    public int Q;
    public ArrayList R;
    public final m67 S;
    public lm0 T;
    private final Path U;
    public final RectF V;
    public final nvb a;
    public final p67 b;
    public final jh2 c;
    public final j67 d;
    public final g18 e;
    public final g67 f;
    public final e h;
    public float n;
    public float r;
    public float s;
    public float w;
    public l0 x;
    public n67 y;

    /* JADX WARN: Multi-variable type inference failed */
    public q67(Context context, long j, long j2, e eVar, nvb nvbVar) {
        super(context);
        this.E = new Rect();
        this.I = false;
        this.J = false;
        this.K = false;
        this.L = new pa6(this, (byte) 25);
        this.N = false;
        this.O = 0.0f;
        this.P = false;
        this.S = new m67(this);
        this.U = new Path();
        this.V = new RectF();
        this.h = eVar;
        this.a = nvbVar;
        setVisibility(8);
        setWillNotDraw(false);
        setClipToOutline(true);
        this.w = (int) Math.min(ul.M(126.0f), ul.q.y * 0.22f);
        p67 p67Var = new p67(this, context, nvbVar);
        this.b = p67Var;
        jh2 jh2Var = new jh2((byte) 3, this, false);
        this.c = jh2Var;
        jh2Var.i1(1);
        j67 j67Var = new j67(this);
        this.d = j67Var;
        j67Var.O = new k67(this);
        ee3 ee3Var = new ee3();
        ee3Var.c = (short) 150;
        ee3Var.e = (short) 150;
        ee3Var.f = (short) 150;
        ee3Var.g = (short) 150;
        ee3Var.d = (short) 150;
        ee3Var.o = n63.f;
        ee3Var.C = false;
        p67Var.setItemAnimator(ee3Var);
        p67Var.setClipToPadding(false);
        p67Var.setLayoutManager(jh2Var);
        g67 g67Var = new g67(context, j, j2, new l67(this, eVar), nvbVar, h());
        this.f = g67Var;
        g18 g18Var = new g18();
        g18Var.d = null;
        g18Var.f = false;
        f18 f18Var = new f18(g18Var, 0 == true ? 1 : 0);
        g18Var.c = g67Var;
        g67Var.B(f18Var);
        this.e = g18Var;
        p67Var.setAdapter(g18Var);
        p67Var.setTranslationY(ul.M(6.0f));
        addView(p67Var, n0f.c(-1.0f, -1));
        setReversed(false);
    }

    public boolean a() {
        return true;
    }

    public final void b() {
        j67 j67Var;
        g67 g67Var;
        p67 p67Var = this.b;
        if (p67Var == null || this.c == null) {
            return;
        }
        boolean g = g();
        this.s = 0.0f;
        g18 g18Var = this.e;
        if (g) {
            float min = Math.min(Math.max(0.0f, p67Var.getTranslationY() + (g18Var.f ? g18Var.e.getTop() : getHeight())) + this.s, (1.0f - this.O) * getHeight());
            this.n = 0.0f;
            this.r = min;
        } else {
            this.n = Math.max(Math.max(0.0f, p67Var.getTranslationY() + (g18Var.f ? g18Var.e.getBottom() : 0)) - this.s, this.O * getHeight());
            this.r = getMeasuredHeight();
        }
        lm0 lm0Var = this.T;
        if (lm0Var != null) {
            lm0Var.setBounds(0, ((int) this.n) - ul.M(5.0f), getMeasuredWidth(), ul.M(5.0f) + ((int) this.r));
            this.U.rewind();
            Rect rect = this.T.T.m;
            RectF rectF = this.V;
            rectF.set(rect);
            if (p67Var == null || (j67Var = this.d) == null || p67Var.getLayoutManager() != j67Var || (g67Var = this.f) == null || g67Var.S == null) {
                this.U.addRoundRect(rectF, ul.M(22.0f), ul.M(22.0f), Path.Direction.CW);
            } else {
                rectF.inset(ul.M(2.0f), ul.M(2.0f));
                this.U.addRoundRect(rectF, ul.M(20.0f), ul.M(20.0f), Path.Direction.CW);
            }
            this.U.close();
            invalidate();
        }
    }

    public final void c() {
        int i;
        j67 j67Var;
        g67 g67Var;
        p67 p67Var = this.b;
        if (p67Var == null || this.c == null) {
            return;
        }
        boolean z = (p67Var == null || (j67Var = this.d) == null || p67Var.getLayoutManager() != j67Var || (g67Var = this.f) == null || g67Var.S == null) ? false : true;
        if (this.T == null) {
            p67Var.setPadding(0, 0, 0, 0);
            return;
        }
        float f = 5.0f;
        int M = ul.M(z ? 7.0f : 5.0f);
        if (z) {
            i = ul.M(2.0f);
            f = 7.0f;
        } else {
            i = 0;
        }
        p67Var.setPadding(M, i, ul.M(f), z ? ul.M(2.0f) : 0);
    }

    public final float d() {
        if (getVisibility() != 0 || g()) {
            return 0.0f;
        }
        return getMeasuredHeight() - this.n;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.n4) {
            ul.e0(this.b, new en0((byte) 18));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float min;
        lm0 lm0Var = this.T;
        if (lm0Var != null) {
            lm0Var.draw(canvas);
            canvas.save();
            canvas.clipPath(this.U);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        boolean g = g();
        g67 g67Var = this.f;
        this.s = ul.M((((g67Var.N() || g67Var.S != null) && (g67Var.y0 || g67Var.B0 != null) && g67Var.I() == null && g67Var.V == null) ? 2 : 0) + 2);
        canvas.save();
        float M = ul.M(6.0f);
        float f = this.n;
        g18 g18Var = this.e;
        p67 p67Var = this.b;
        Rect rect = this.E;
        if (g) {
            float min2 = Math.min(Math.max(0.0f, p67Var.getTranslationY() + (g18Var.f ? g18Var.e.getTop() : getHeight())) + this.s, (1.0f - this.O) * getHeight());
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
            if (p67Var.getLayoutManager() == this.d) {
                this.s += ul.M(2.0f);
                M += ul.M(2.0f);
            }
            float max = Math.max(0.0f, p67Var.getTranslationY() + (g18Var.f ? g18Var.e.getBottom() : 0)) - this.s;
            this.n = max;
            float max2 = Math.max(max, this.O * getHeight());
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
        if (this.G == null) {
            Paint paint = new Paint(1);
            this.G = paint;
            paint.setShadowLayer(ul.M(4.0f), 0.0f, 0.0f, 503316480);
        }
        Paint paint2 = this.G;
        Integer num = this.H;
        paint2.setColor(num != null ? num.intValue() : svb.w0(svb.Je, this.a));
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
        RectF rectF = ul.P;
        rectF.set(rect);
        canvas.drawRoundRect(rectF, f, f, this.G);
    }

    public final boolean g() {
        pe9 layoutManager = this.b.getLayoutManager();
        jh2 jh2Var = this.c;
        return layoutManager == jh2Var && jh2Var.t;
    }

    public g67 getAdapter() {
        return this.f;
    }

    public l96 getCurrentLayoutManager() {
        pe9 layoutManager = this.b.getLayoutManager();
        jh2 jh2Var = this.c;
        return layoutManager == jh2Var ? jh2Var : this.d;
    }

    public p67 getListView() {
        return this.b;
    }

    public l96 getNeededLayoutManager() {
        g67 g67Var = this.f;
        return ((g67Var.N() || g67Var.S != null) && (g67Var.y0 || g67Var.B0 != null)) ? this.d : this.c;
    }

    public boolean h() {
        return this instanceof yb8;
    }

    public final void o(boolean z) {
        if (z) {
            boolean g = g();
            if (!this.K) {
                this.J = true;
                p67 p67Var = this.b;
                pe9 layoutManager = p67Var.getLayoutManager();
                jh2 jh2Var = this.c;
                if (layoutManager == jh2Var) {
                    jh2Var.g1(0, g ? -100000 : 100000);
                }
                if (getVisibility() == 8) {
                    this.O = 1.0f;
                    p67Var.setTranslationY(g ? -(this.w + ul.M(12.0f)) : p67Var.computeVerticalScrollOffset() + this.w);
                }
            }
            setVisibility(0);
        } else {
            this.J = false;
        }
        this.K = z;
        pa6 pa6Var = this.L;
        ul.r(pa6Var);
        jxa jxaVar = this.M;
        if (jxaVar != null) {
            jxaVar.d();
        }
        e eVar = this.h;
        ul.f3(pa6Var, (eVar == null || !eVar.getFragmentBeginToShow()) ? 100L : 0L);
        if (z) {
            m();
        } else {
            j();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.e().b(this, yt7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.e().n(this, yt7.n4);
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

    public final void p(n67 n67Var) {
        this.y = n67Var;
        p67 listView = getListView();
        l0 l0Var = new l0(this, n67Var, (byte) 16);
        this.x = l0Var;
        listView.setOnItemClickListener(l0Var);
        getListView().setOnTouchListener(new c7(this, (byte) 10));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.I) {
            return;
        }
        super.requestLayout();
    }

    public void setBackgroundDrawable(lm0 lm0Var) {
        this.T = lm0Var;
        lm0Var.s(ul.M(22.0f));
        this.T.r(ul.M(5.0f));
        c();
    }

    public void setDialogId(long j) {
        g67 g67Var = this.f;
        if (g67Var.n != j) {
            g67Var.n = j;
        }
    }

    public void setIgnoreLayout(boolean z) {
        this.I = z;
    }

    public void setOverrideColor(int i) {
        this.H = Integer.valueOf(i);
        invalidate();
    }

    public void setReversed(boolean z) {
        if (z != g()) {
            this.J = true;
            this.c.j1(z);
            g67 g67Var = this.f;
            if (g67Var.M0 != z) {
                g67Var.M0 = z;
                int i = g67Var.N0;
                if (i > 0) {
                    g67Var.g(0);
                }
                if (i > 1) {
                    g67Var.g(i - 1);
                }
            }
        }
    }

    public void i() {
    }

    public void j() {
    }

    public void k(TLRPC.BotInlineResult botInlineResult) {
    }

    public void l(boolean z) {
    }

    public void m() {
    }

    public void n(boolean z) {
    }
}
