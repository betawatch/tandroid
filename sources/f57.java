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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public abstract class f57 extends FrameLayout implements kr7 {
    public final Rect E;
    private Path F;
    public Paint G;
    public Integer H;
    public boolean I;
    public boolean J;
    public boolean K;
    public final f96 L;
    public uua M;
    public boolean N;
    public float O;
    public boolean P;
    public int Q;
    public ArrayList R;
    public final b57 S;
    public ul0 T;
    private final Path U;
    public final RectF V;
    public final atb a;
    public final e57 b;
    public final rg2 c;
    public final y47 d;
    public final cz7 e;
    public final v47 f;
    public final e h;
    public float n;
    public float r;
    public float s;
    public float w;
    public l0 x;
    public c57 y;

    /* JADX WARN: Multi-variable type inference failed */
    public f57(Context context, long j, long j2, e eVar, atb atbVar) {
        super(context);
        this.E = new Rect();
        this.I = false;
        this.J = false;
        this.K = false;
        this.L = new f96(this, (byte) 25);
        this.N = false;
        this.O = 0.0f;
        this.P = false;
        this.S = new b57(this);
        this.U = new Path();
        this.V = new RectF();
        this.h = eVar;
        this.a = atbVar;
        setVisibility(8);
        setWillNotDraw(false);
        setClipToOutline(true);
        this.w = (int) Math.min(gl.M(126.0f), gl.q.y * 0.22f);
        e57 e57Var = new e57(this, context, atbVar);
        this.b = e57Var;
        rg2 rg2Var = new rg2((byte) 3, this, false);
        this.c = rg2Var;
        rg2Var.i1(1);
        y47 y47Var = new y47(this);
        this.d = y47Var;
        y47Var.O = new z47(this);
        fd3 fd3Var = new fd3();
        fd3Var.c = (short) 150;
        fd3Var.e = (short) 150;
        fd3Var.f = (short) 150;
        fd3Var.g = (short) 150;
        fd3Var.d = (short) 150;
        fd3Var.o = q53.f;
        fd3Var.C = false;
        e57Var.setItemAnimator(fd3Var);
        e57Var.setClipToPadding(false);
        e57Var.setLayoutManager(rg2Var);
        v47 v47Var = new v47(context, j, j2, new a57(this, eVar), atbVar, h());
        this.f = v47Var;
        cz7 cz7Var = new cz7();
        cz7Var.d = null;
        cz7Var.f = false;
        bz7 bz7Var = new bz7(cz7Var, 0 == true ? 1 : 0);
        cz7Var.c = v47Var;
        v47Var.B(bz7Var);
        this.e = cz7Var;
        e57Var.setAdapter(cz7Var);
        e57Var.setTranslationY(gl.M(6.0f));
        addView(e57Var, vxe.c(-1.0f, -1));
        setReversed(false);
    }

    public boolean a() {
        return true;
    }

    public final void b() {
        y47 y47Var;
        v47 v47Var;
        e57 e57Var = this.b;
        if (e57Var == null || this.c == null) {
            return;
        }
        boolean g = g();
        this.s = 0.0f;
        cz7 cz7Var = this.e;
        if (g) {
            float min = Math.min(Math.max(0.0f, e57Var.getTranslationY() + (cz7Var.f ? cz7Var.e.getTop() : getHeight())) + this.s, (1.0f - this.O) * getHeight());
            this.n = 0.0f;
            this.r = min;
        } else {
            this.n = Math.max(Math.max(0.0f, e57Var.getTranslationY() + (cz7Var.f ? cz7Var.e.getBottom() : 0)) - this.s, this.O * getHeight());
            this.r = getMeasuredHeight();
        }
        ul0 ul0Var = this.T;
        if (ul0Var != null) {
            ul0Var.setBounds(0, ((int) this.n) - gl.M(5.0f), getMeasuredWidth(), gl.M(5.0f) + ((int) this.r));
            this.U.rewind();
            Rect rect = this.T.S.m;
            RectF rectF = this.V;
            rectF.set(rect);
            if (e57Var == null || (y47Var = this.d) == null || e57Var.getLayoutManager() != y47Var || (v47Var = this.f) == null || v47Var.S == null) {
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
        y47 y47Var;
        v47 v47Var;
        e57 e57Var = this.b;
        if (e57Var == null || this.c == null) {
            return;
        }
        boolean z = (e57Var == null || (y47Var = this.d) == null || e57Var.getLayoutManager() != y47Var || (v47Var = this.f) == null || v47Var.S == null) ? false : true;
        if (this.T == null) {
            e57Var.setPadding(0, 0, 0, 0);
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
        e57Var.setPadding(M, i, gl.M(f), z ? gl.M(2.0f) : 0);
    }

    public final float d() {
        if (getVisibility() != 0 || g()) {
            return 0.0f;
        }
        return getMeasuredHeight() - this.n;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.l4) {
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
        v47 v47Var = this.f;
        this.s = gl.M((((v47Var.N() || v47Var.S != null) && (v47Var.y0 || v47Var.B0 != null) && v47Var.I() == null && v47Var.V == null) ? 2 : 0) + 2);
        canvas.save();
        float M = gl.M(6.0f);
        float f = this.n;
        cz7 cz7Var = this.e;
        e57 e57Var = this.b;
        Rect rect = this.E;
        if (g) {
            float min2 = Math.min(Math.max(0.0f, e57Var.getTranslationY() + (cz7Var.f ? cz7Var.e.getTop() : getHeight())) + this.s, (1.0f - this.O) * getHeight());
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
            if (e57Var.getLayoutManager() == this.d) {
                this.s += gl.M(2.0f);
                M += gl.M(2.0f);
            }
            float max = Math.max(0.0f, e57Var.getTranslationY() + (cz7Var.f ? cz7Var.e.getBottom() : 0)) - this.s;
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
        paint2.setColor(num != null ? num.intValue() : etb.v0(etb.Je, this.a));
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
        kc9 layoutManager = this.b.getLayoutManager();
        rg2 rg2Var = this.c;
        return layoutManager == rg2Var && rg2Var.t;
    }

    public v47 getAdapter() {
        return this.f;
    }

    public a86 getCurrentLayoutManager() {
        kc9 layoutManager = this.b.getLayoutManager();
        rg2 rg2Var = this.c;
        return layoutManager == rg2Var ? rg2Var : this.d;
    }

    public e57 getListView() {
        return this.b;
    }

    public a86 getNeededLayoutManager() {
        v47 v47Var = this.f;
        return ((v47Var.N() || v47Var.S != null) && (v47Var.y0 || v47Var.B0 != null)) ? this.d : this.c;
    }

    public boolean h() {
        return this instanceof s98;
    }

    public final void o(boolean z) {
        if (z) {
            boolean g = g();
            if (!this.K) {
                this.J = true;
                e57 e57Var = this.b;
                kc9 layoutManager = e57Var.getLayoutManager();
                rg2 rg2Var = this.c;
                if (layoutManager == rg2Var) {
                    rg2Var.g1(0, g ? -100000 : 100000);
                }
                if (getVisibility() == 8) {
                    this.O = 1.0f;
                    e57Var.setTranslationY(g ? -(this.w + gl.M(12.0f)) : e57Var.computeVerticalScrollOffset() + this.w);
                }
            }
            setVisibility(0);
        } else {
            this.J = false;
        }
        this.K = z;
        f96 f96Var = this.L;
        gl.r(f96Var);
        uua uuaVar = this.M;
        if (uuaVar != null) {
            uuaVar.d();
        }
        e eVar = this.h;
        gl.e3(f96Var, (eVar == null || !eVar.getFragmentBeginToShow()) ? 100L : 0L);
        if (z) {
            m();
        } else {
            j();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        or7.e().b(this, or7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        or7.e().n(this, or7.l4);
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

    public final void p(c57 c57Var) {
        this.y = c57Var;
        e57 listView = getListView();
        l0 l0Var = new l0(this, c57Var, (byte) 16);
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
        v47 v47Var = this.f;
        if (v47Var.n != j) {
            v47Var.n = j;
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
            v47 v47Var = this.f;
            if (v47Var.M0 != z) {
                v47Var.M0 = z;
                int i = v47Var.N0;
                if (i > 0) {
                    v47Var.g(0);
                }
                if (i > 1) {
                    v47Var.g(i - 1);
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
