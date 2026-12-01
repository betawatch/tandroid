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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class g57 extends FrameLayout implements jr7 {
    public final Rect E;
    private Path F;
    public Paint G;
    public Integer H;
    public boolean I;
    public boolean J;
    public boolean K;
    public final ac6 L;
    public tua M;
    public boolean N;
    public float O;
    public boolean P;
    public int Q;
    public ArrayList R;
    public final c57 S;
    public ul0 T;
    private final Path U;
    public final RectF V;
    public final ysb a;
    public final f57 b;
    public final rg2 c;
    public final z47 d;
    public final bz7 e;
    public final w47 f;
    public final e h;
    public float n;
    public float r;
    public float s;
    public float w;
    public l0 x;
    public d57 y;

    /* JADX WARN: Multi-variable type inference failed */
    public g57(Context context, long j, long j2, e eVar, ysb ysbVar) {
        super(context);
        this.E = new Rect();
        this.I = false;
        this.J = false;
        this.K = false;
        this.L = new ac6(this, (byte) 23);
        this.N = false;
        this.O = 0.0f;
        this.P = false;
        this.S = new c57(this);
        this.U = new Path();
        this.V = new RectF();
        this.h = eVar;
        this.a = ysbVar;
        setVisibility(8);
        setWillNotDraw(false);
        setClipToOutline(true);
        this.w = (int) Math.min(gl.M(126.0f), gl.q.y * 0.22f);
        f57 f57Var = new f57(this, context, ysbVar);
        this.b = f57Var;
        rg2 rg2Var = new rg2((byte) 3, this, false);
        this.c = rg2Var;
        rg2Var.i1(1);
        z47 z47Var = new z47(this);
        this.d = z47Var;
        z47Var.O = new a57(this);
        fd3 fd3Var = new fd3();
        fd3Var.c = (short) 150;
        fd3Var.e = (short) 150;
        fd3Var.f = (short) 150;
        fd3Var.g = (short) 150;
        fd3Var.d = (short) 150;
        fd3Var.o = q53.f;
        fd3Var.C = false;
        f57Var.setItemAnimator(fd3Var);
        f57Var.setClipToPadding(false);
        f57Var.setLayoutManager(rg2Var);
        w47 w47Var = new w47(context, j, j2, new b57(this, eVar), ysbVar, h());
        this.f = w47Var;
        bz7 bz7Var = new bz7();
        bz7Var.d = null;
        bz7Var.f = false;
        az7 az7Var = new az7(bz7Var, 0 == true ? 1 : 0);
        bz7Var.c = w47Var;
        w47Var.B(az7Var);
        this.e = bz7Var;
        f57Var.setAdapter(bz7Var);
        f57Var.setTranslationY(gl.M(6.0f));
        addView(f57Var, uxe.c(-1.0f, -1));
        setReversed(false);
    }

    public boolean a() {
        return true;
    }

    public final void b() {
        z47 z47Var;
        w47 w47Var;
        f57 f57Var = this.b;
        if (f57Var == null || this.c == null) {
            return;
        }
        boolean g = g();
        this.s = 0.0f;
        bz7 bz7Var = this.e;
        if (g) {
            float min = Math.min(Math.max(0.0f, f57Var.getTranslationY() + (bz7Var.f ? bz7Var.e.getTop() : getHeight())) + this.s, (1.0f - this.O) * getHeight());
            this.n = 0.0f;
            this.r = min;
        } else {
            this.n = Math.max(Math.max(0.0f, f57Var.getTranslationY() + (bz7Var.f ? bz7Var.e.getBottom() : 0)) - this.s, this.O * getHeight());
            this.r = getMeasuredHeight();
        }
        ul0 ul0Var = this.T;
        if (ul0Var != null) {
            ul0Var.setBounds(0, ((int) this.n) - gl.M(5.0f), getMeasuredWidth(), gl.M(5.0f) + ((int) this.r));
            this.U.rewind();
            Rect rect = this.T.S.m;
            RectF rectF = this.V;
            rectF.set(rect);
            if (f57Var == null || (z47Var = this.d) == null || f57Var.getLayoutManager() != z47Var || (w47Var = this.f) == null || w47Var.S == null) {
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
        z47 z47Var;
        w47 w47Var;
        f57 f57Var = this.b;
        if (f57Var == null || this.c == null) {
            return;
        }
        boolean z = (f57Var == null || (z47Var = this.d) == null || f57Var.getLayoutManager() != z47Var || (w47Var = this.f) == null || w47Var.S == null) ? false : true;
        if (this.T == null) {
            f57Var.setPadding(0, 0, 0, 0);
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
        f57Var.setPadding(M, i, gl.M(f), z ? gl.M(2.0f) : 0);
    }

    public final float d() {
        if (getVisibility() != 0 || g()) {
            return 0.0f;
        }
        return getMeasuredHeight() - this.n;
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.l4) {
            gl.e0(this.b, new mm0((byte) 18));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float min;
        ul0 ul0Var = this.T;
        if (ul0Var != null) {
            ul0Var.draw(canvas);
            canvas.save();
            canvas.clipPath(this.U);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        boolean g = g();
        w47 w47Var = this.f;
        this.s = gl.M((((w47Var.N() || w47Var.S != null) && (w47Var.y0 || w47Var.B0 != null) && w47Var.I() == null && w47Var.V == null) ? 2 : 0) + 2);
        canvas.save();
        float M = gl.M(6.0f);
        float f = this.n;
        bz7 bz7Var = this.e;
        f57 f57Var = this.b;
        Rect rect = this.E;
        if (g) {
            float min2 = Math.min(Math.max(0.0f, f57Var.getTranslationY() + (bz7Var.f ? bz7Var.e.getTop() : getHeight())) + this.s, (1.0f - this.O) * getHeight());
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
            if (f57Var.getLayoutManager() == this.d) {
                this.s += gl.M(2.0f);
                M += gl.M(2.0f);
            }
            float max = Math.max(0.0f, f57Var.getTranslationY() + (bz7Var.f ? bz7Var.e.getBottom() : 0)) - this.s;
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
        paint2.setColor(num != null ? num.intValue() : ctb.v0(ctb.Je, this.a));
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
        jc9 layoutManager = this.b.getLayoutManager();
        rg2 rg2Var = this.c;
        return layoutManager == rg2Var && rg2Var.t;
    }

    public w47 getAdapter() {
        return this.f;
    }

    public b86 getCurrentLayoutManager() {
        jc9 layoutManager = this.b.getLayoutManager();
        rg2 rg2Var = this.c;
        return layoutManager == rg2Var ? rg2Var : this.d;
    }

    public f57 getListView() {
        return this.b;
    }

    public b86 getNeededLayoutManager() {
        w47 w47Var = this.f;
        return ((w47Var.N() || w47Var.S != null) && (w47Var.y0 || w47Var.B0 != null)) ? this.d : this.c;
    }

    public boolean h() {
        return this instanceof r98;
    }

    public final void o(boolean z) {
        if (z) {
            boolean g = g();
            if (!this.K) {
                this.J = true;
                f57 f57Var = this.b;
                jc9 layoutManager = f57Var.getLayoutManager();
                rg2 rg2Var = this.c;
                if (layoutManager == rg2Var) {
                    rg2Var.g1(0, g ? -100000 : 100000);
                }
                if (getVisibility() == 8) {
                    this.O = 1.0f;
                    f57Var.setTranslationY(g ? -(this.w + gl.M(12.0f)) : f57Var.computeVerticalScrollOffset() + this.w);
                }
            }
            setVisibility(0);
        } else {
            this.J = false;
        }
        this.K = z;
        ac6 ac6Var = this.L;
        gl.r(ac6Var);
        tua tuaVar = this.M;
        if (tuaVar != null) {
            tuaVar.d();
        }
        e eVar = this.h;
        gl.e3(ac6Var, (eVar == null || !eVar.getFragmentBeginToShow()) ? 100L : 0L);
        if (z) {
            m();
        } else {
            j();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nr7.e().b(this, nr7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.e().n(this, nr7.l4);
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

    public final void p(d57 d57Var) {
        this.y = d57Var;
        f57 listView = getListView();
        l0 l0Var = new l0(this, d57Var, (byte) 16);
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

    public void setBackgroundDrawable(ul0 ul0Var) {
        this.T = ul0Var;
        ul0Var.s(gl.M(22.0f));
        this.T.r(gl.M(5.0f));
        c();
    }

    public void setDialogId(long j) {
        w47 w47Var = this.f;
        if (w47Var.n != j) {
            w47Var.n = j;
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
            w47 w47Var = this.f;
            if (w47Var.M0 != z) {
                w47Var.M0 = z;
                int i = w47Var.N0;
                if (i > 0) {
                    w47Var.g(0);
                }
                if (i > 1) {
                    w47Var.g(i - 1);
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
