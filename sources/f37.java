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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class f37 extends FrameLayout implements ap7 {
    public final Rect E;
    private Path F;
    public Paint G;
    public Integer H;
    public boolean I;
    public boolean J;
    public boolean K;
    public final gb6 L;
    public hsa M;
    public boolean N;
    public float O;
    public boolean P;
    public int Q;
    public ArrayList R;
    public final b37 S;
    public jl0 T;
    private final Path U;
    public final RectF V;
    public final kqb a;
    public final e37 b;
    public final xf2 c;
    public final y27 d;
    public final qw7 e;
    public final v27 f;
    public final e h;
    public float n;
    public float r;
    public float s;
    public float w;
    public l0 x;
    public c37 y;

    /* JADX WARN: Multi-variable type inference failed */
    public f37(Context context, long j, long j2, e eVar, kqb kqbVar) {
        super(context);
        this.E = new Rect();
        this.I = false;
        this.J = false;
        this.K = false;
        this.L = new gb6(this, (byte) 21);
        this.N = false;
        this.O = 0.0f;
        this.P = false;
        this.S = new b37(this);
        this.U = new Path();
        this.V = new RectF();
        this.h = eVar;
        this.a = kqbVar;
        setVisibility(8);
        setWillNotDraw(false);
        setClipToOutline(true);
        this.w = (int) Math.min(gl.M(126.0f), gl.q.y * 0.22f);
        e37 e37Var = new e37(this, context, kqbVar);
        this.b = e37Var;
        xf2 xf2Var = new xf2((byte) 3, this, false);
        this.c = xf2Var;
        xf2Var.i1(1);
        y27 y27Var = new y27(this);
        this.d = y27Var;
        y27Var.O = new z27(this);
        ic3 ic3Var = new ic3();
        ic3Var.c = (short) 150;
        ic3Var.e = (short) 150;
        ic3Var.f = (short) 150;
        ic3Var.g = (short) 150;
        ic3Var.d = (short) 150;
        ic3Var.o = t43.f;
        ic3Var.C = false;
        e37Var.setItemAnimator(ic3Var);
        e37Var.setClipToPadding(false);
        e37Var.setLayoutManager(xf2Var);
        v27 v27Var = new v27(context, j, j2, new a37(this, eVar), kqbVar, h());
        this.f = v27Var;
        qw7 qw7Var = new qw7();
        qw7Var.d = null;
        qw7Var.f = false;
        pw7 pw7Var = new pw7(qw7Var, 0 == true ? 1 : 0);
        qw7Var.c = v27Var;
        v27Var.B(pw7Var);
        this.e = qw7Var;
        e37Var.setAdapter(qw7Var);
        e37Var.setTranslationY(gl.M(6.0f));
        addView(e37Var, que.c(-1.0f, -1));
        setReversed(false);
    }

    public boolean a() {
        return true;
    }

    public final void b() {
        y27 y27Var;
        v27 v27Var;
        e37 e37Var = this.b;
        if (e37Var == null || this.c == null) {
            return;
        }
        boolean g = g();
        this.s = 0.0f;
        qw7 qw7Var = this.e;
        if (g) {
            float min = Math.min(Math.max(0.0f, e37Var.getTranslationY() + (qw7Var.f ? qw7Var.e.getTop() : getHeight())) + this.s, (1.0f - this.O) * getHeight());
            this.n = 0.0f;
            this.r = min;
        } else {
            this.n = Math.max(Math.max(0.0f, e37Var.getTranslationY() + (qw7Var.f ? qw7Var.e.getBottom() : 0)) - this.s, this.O * getHeight());
            this.r = getMeasuredHeight();
        }
        jl0 jl0Var = this.T;
        if (jl0Var != null) {
            jl0Var.setBounds(0, ((int) this.n) - gl.M(5.0f), getMeasuredWidth(), gl.M(5.0f) + ((int) this.r));
            this.U.rewind();
            Rect rect = this.T.S.m;
            RectF rectF = this.V;
            rectF.set(rect);
            if (e37Var == null || (y27Var = this.d) == null || e37Var.getLayoutManager() != y27Var || (v27Var = this.f) == null || v27Var.S == null) {
                this.U.addRoundRect(rectF, gl.M(22.0f), gl.M(22.0f), Path.Direction.CW);
            } else {
                rectF.inset(gl.M(2.0f), gl.M(2.0f));
                this.U.addRoundRect(rectF, gl.M(20.0f), gl.M(20.0f), Path.Direction.CW);
            }
            this.U.close();
            invalidate();
        }
    }

    public final void c() {
        int i;
        y27 y27Var;
        v27 v27Var;
        e37 e37Var = this.b;
        if (e37Var == null || this.c == null) {
            return;
        }
        boolean z = (e37Var == null || (y27Var = this.d) == null || e37Var.getLayoutManager() != y27Var || (v27Var = this.f) == null || v27Var.S == null) ? false : true;
        if (this.T == null) {
            e37Var.setPadding(0, 0, 0, 0);
            return;
        }
        float f = 5.0f;
        int M = gl.M(z ? 7.0f : 5.0f);
        if (z) {
            i = gl.M(2.0f);
            f = 7.0f;
        } else {
            i = 0;
        }
        e37Var.setPadding(M, i, gl.M(f), z ? gl.M(2.0f) : 0);
    }

    public final float d() {
        if (getVisibility() != 0 || g()) {
            return 0.0f;
        }
        return getMeasuredHeight() - this.n;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.l4) {
            gl.e0(this.b, new bm0((byte) 18));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float min;
        jl0 jl0Var = this.T;
        if (jl0Var != null) {
            jl0Var.draw(canvas);
            canvas.save();
            canvas.clipPath(this.U);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        boolean g = g();
        v27 v27Var = this.f;
        this.s = gl.M((((v27Var.N() || v27Var.S != null) && (v27Var.y0 || v27Var.B0 != null) && v27Var.I() == null && v27Var.V == null) ? 2 : 0) + 2);
        canvas.save();
        float M = gl.M(6.0f);
        float f = this.n;
        qw7 qw7Var = this.e;
        e37 e37Var = this.b;
        Rect rect = this.E;
        if (g) {
            float min2 = Math.min(Math.max(0.0f, e37Var.getTranslationY() + (qw7Var.f ? qw7Var.e.getTop() : getHeight())) + this.s, (1.0f - this.O) * getHeight());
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
            if (e37Var.getLayoutManager() == this.d) {
                this.s += gl.M(2.0f);
                M += gl.M(2.0f);
            }
            float max = Math.max(0.0f, e37Var.getTranslationY() + (qw7Var.f ? qw7Var.e.getBottom() : 0)) - this.s;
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
            paint.setShadowLayer(gl.M(4.0f), 0.0f, 0.0f, 503316480);
        }
        Paint paint2 = this.G;
        Integer num = this.H;
        paint2.setColor(num != null ? num.intValue() : pqb.v0(pqb.Je, this.a));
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
        RectF rectF = gl.P;
        rectF.set(rect);
        canvas.drawRoundRect(rectF, f, f, this.G);
    }

    public final boolean g() {
        y99 layoutManager = this.b.getLayoutManager();
        xf2 xf2Var = this.c;
        return layoutManager == xf2Var && xf2Var.t;
    }

    public v27 getAdapter() {
        return this.f;
    }

    public a66 getCurrentLayoutManager() {
        y99 layoutManager = this.b.getLayoutManager();
        xf2 xf2Var = this.c;
        return layoutManager == xf2Var ? xf2Var : this.d;
    }

    public e37 getListView() {
        return this.b;
    }

    public a66 getNeededLayoutManager() {
        v27 v27Var = this.f;
        return ((v27Var.N() || v27Var.S != null) && (v27Var.y0 || v27Var.B0 != null)) ? this.d : this.c;
    }

    public boolean h() {
        return this instanceof h78;
    }

    public final void o(boolean z) {
        if (z) {
            boolean g = g();
            if (!this.K) {
                this.J = true;
                e37 e37Var = this.b;
                y99 layoutManager = e37Var.getLayoutManager();
                xf2 xf2Var = this.c;
                if (layoutManager == xf2Var) {
                    xf2Var.g1(0, g ? -100000 : 100000);
                }
                if (getVisibility() == 8) {
                    this.O = 1.0f;
                    e37Var.setTranslationY(g ? -(this.w + gl.M(12.0f)) : e37Var.computeVerticalScrollOffset() + this.w);
                }
            }
            setVisibility(0);
        } else {
            this.J = false;
        }
        this.K = z;
        gb6 gb6Var = this.L;
        gl.r(gb6Var);
        hsa hsaVar = this.M;
        if (hsaVar != null) {
            hsaVar.d();
        }
        e eVar = this.h;
        gl.e3(gb6Var, (eVar == null || !eVar.getFragmentBeginToShow()) ? 100L : 0L);
        if (z) {
            m();
        } else {
            j();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ep7.e().b(this, ep7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.e().n(this, ep7.l4);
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

    public final void p(c37 c37Var) {
        this.y = c37Var;
        e37 listView = getListView();
        l0 l0Var = new l0(this, c37Var, (byte) 16);
        this.x = l0Var;
        listView.setOnItemClickListener(l0Var);
        getListView().setOnTouchListener(new a7(this, (byte) 10));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.I) {
            return;
        }
        super.requestLayout();
    }

    public void setBackgroundDrawable(jl0 jl0Var) {
        this.T = jl0Var;
        jl0Var.s(gl.M(22.0f));
        this.T.r(gl.M(5.0f));
        c();
    }

    public void setDialogId(long j) {
        v27 v27Var = this.f;
        if (v27Var.n != j) {
            v27Var.n = j;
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
            v27 v27Var = this.f;
            if (v27Var.M0 != z) {
                v27Var.M0 = z;
                int i = v27Var.N0;
                if (i > 0) {
                    v27Var.g(0);
                }
                if (i > 1) {
                    v27Var.g(i - 1);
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

    public void k(TLRPC.BotInlineResult botInlineResult) {
    }

    public void l(boolean z) {
    }

    public void n(boolean z) {
    }
}
