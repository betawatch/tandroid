// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dna extends FrameLayout {
    public ana A0;
    public float H;
    public final boolean I;
    public String J;
    public boolean K;
    public final ym3 L;
    public final cg2 M;
    public final TextPaint N;
    public final Paint O;
    public final Paint P;
    public final TextPaint Q;
    public final TextPaint R;
    public final hk4 S;
    public final String T;
    public final String U;
    public final String V;
    public String W;
    public final String a;
    public final RectF a0;
    public String b;
    public final RectF b0;
    public Drawable c;
    private final Path c0;
    public String d;
    public final un d0;
    public hw3 e;
    public final un e0;
    public final un f;
    public final un f0;
    public final un g0;
    public hw3 h;
    private final Path h0;
    public final PathMeasure i0;
    private final Path j0;
    public final Paint k0;
    public long l0;
    public final u51 m0;
    public hw3 n;
    public float n0;
    public long o0;
    public boolean p0;
    public boolean q0;
    public final TextPaint r;
    public boolean r0;
    public int s;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public int w;
    public float w0;
    public float x;
    public final String[] x0;
    public float y;
    public final View y0;
    public iy9 z0;

    public dna(Context context, String str, String str2, boolean z, boolean z2) {
        super(context);
        Paint paint = new Paint(1);
        q33 q33Var = q33.h;
        this.f = new un(this, 0L, 400L, q33Var);
        this.r = new TextPaint(1);
        this.s = -1;
        TextPaint textPaint = new TextPaint(1);
        this.N = textPaint;
        Paint paint2 = new Paint(1);
        this.O = paint2;
        this.P = new Paint(1);
        TextPaint textPaint2 = new TextPaint(1);
        this.Q = textPaint2;
        this.R = new TextPaint(1);
        hk4 hk4Var = new hk4(this, (byte) 2);
        this.S = hk4Var;
        un unVar = new un(this, 0L, 320L, q33Var);
        String M0 = md6.M0(2131744746, null);
        this.T = M0;
        this.U = md6.M0(2131744702, null);
        this.V = md6.M0(2131744689, null);
        this.W = M0;
        this.a0 = new RectF();
        this.b0 = new RectF();
        this.c0 = new Path();
        un unVar2 = new un(this, 0L, 300L, q33Var);
        this.d0 = unVar2;
        un unVar3 = new un(this, 0L, 420L, q33Var);
        this.e0 = unVar3;
        un unVar4 = new un(this, 0L, 420L, q33Var);
        this.f0 = unVar4;
        this.g0 = new un(this, 0L, 380L, q33Var);
        this.h0 = new Path();
        this.i0 = new PathMeasure();
        this.j0 = new Path();
        this.k0 = new Paint(1);
        this.m0 = new u51(this);
        setWillNotDraw(false);
        this.a = str;
        this.b = str2;
        this.I = z;
        this.K = z2;
        ym3 j0 = str != null ? DictationAsr.j0(str) : null;
        this.L = j0;
        String[] c = j0 != null ? j0.c(str) : new String[0];
        this.x0 = c;
        if (c.length > 1) {
            View view = new View(context);
            this.y0 = view;
            addView(view, new FrameLayout.LayoutParams(0, 0));
            this.b = on3.S(DictationAsr.K0(j0, str));
            op1.r(paint, Paint.Style.STROKE, 1.66f);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        }
        textPaint.setTextSize(pm.M(16.0f));
        g();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(pm.O(2.0f));
        textPaint2.setTextSize(pm.M(14.0f));
        hk4Var.w(pm.M(14.0f));
        hk4Var.m(0.3f, 400L, 6.0f, q33Var);
        hk4Var.B = 0.2f;
        hk4Var.K = true;
        hk4Var.b = md6.a0 ? 5 : 3;
        textPaint2.setTypeface(pm.o());
        cg2 cg2Var = new cg2(26, null, context);
        this.M = cg2Var;
        cg2Var.setDrawUnchecked(false);
        cg2Var.b(-1, -1, eve.xi);
        cg2Var.setDrawBackgroundAsArc(-1);
        addView(cg2Var, f2i.d(26, 26.0f, (md6.a0 ? 3 : 5) | 16, 20.0f, 0.0f, 20.0f, 0.0f));
        cg2Var.setImportantForAccessibility(2);
        View view2 = this.y0;
        if (view2 != null) {
            view2.setImportantForAccessibility(2);
        }
        setFocusable(true);
        f();
        unVar2.f(true, this.w0);
        float f = 1.0f;
        unVar.f(true, this.p0 ? 0.0f : 1.0f);
        unVar3.f(true, d() ? 0.0f : 1.0f);
        if (!this.r0 && !e() && (d() || !this.v0)) {
            f = 0.0f;
        }
        unVar4.f(true, f);
    }

    public final float a() {
        float M = pm.M(16.0f);
        TextPaint textPaint = this.N;
        textPaint.setTextSize(M);
        this.R.setTextSize(pm.M(14.0f));
        float measureText = textPaint.measureText(this.b);
        if (getWidth() > 0) {
            String str = this.T;
            TextPaint textPaint2 = this.Q;
            float width = (((((getWidth() - pm.M(21.0f)) - (this.h != null ? pm.M(26.0f) : 0)) - (this.y0 != null ? pm.M(18.0f) : 0)) - pm.M(21.0f)) - (Math.max(Math.max(textPaint2.measureText(str), textPaint2.measureText(this.V)), textPaint2.measureText(this.U)) + pm.M(28.0f))) - pm.M(17.0f);
            if (measureText > width && width > 0.0f) {
                textPaint.setTextSize(Math.max(0.6f, width / measureText) * pm.M(16.0f));
                return textPaint.measureText(this.b);
            }
        }
        return measureText;
    }

    public final void b() {
        ym3 ym3Var = this.L;
        float M = pm.M(ym3Var == null ? 50.0f : 64.0f);
        float M2 = pm.M(16.0f);
        TextPaint textPaint = this.r;
        textPaint.setTextSize(M2);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        if (ym3Var == null) {
            float f = fontMetrics.descent;
            float f2 = fontMetrics.ascent;
            this.y = ((M - (f - f2)) / 2.0f) - f2;
            this.x = M / 2.0f;
            return;
        }
        hk4 hk4Var = this.S;
        hk4Var.a.getFontMetricsInt();
        int C = qm8.C(5.5f, pm.M(21.5f), pm.M(43.0f) - pm.M(12.0f));
        if (this.s < 0) {
            this.s = new StaticLayout("0", hk4Var.a, pm.M(100.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineBaseline(0);
            Rect rect = new Rect();
            textPaint.getTextBounds("H", 0, 1, rect);
            this.w = -rect.top;
        }
        float f3 = ((M - ((r0 + C) + this.s)) / 2.0f) + this.w;
        this.y = f3;
        this.x = vd4.y(fontMetrics.ascent, fontMetrics.descent, 2.0f, f3);
        this.H = f3 + C;
    }

    public final void c() {
        if (this.r0) {
            return;
        }
        if (this.p0) {
            if (this.s0) {
                this.t0 = true;
                ym3 H0 = DictationAsr.H0(this.a);
                if (H0 != null && DictationAsr.M(H0)) {
                    DictationAsr.F(H0, true);
                    Context context = a.b;
                    if (context == null) {
                        ExecutorService executorService = DictationLid.a;
                    } else {
                        DictationLid.a(context, true, true);
                    }
                }
            }
        } else if (this.q0) {
            String str = this.a;
            DictationAsr.e0(str);
            if (DictationAsr.L()) {
                DictationAsr.B0(str);
            } else {
                DictationAsr.C0(str, true);
            }
        } else {
            DictationAsr.E(this.L, this.a);
        }
        ana anaVar = this.A0;
        if (anaVar != null) {
            anaVar.run();
        } else {
            f();
        }
    }

    public final boolean d() {
        return !this.p0 || this.s0 || this.r0 || e();
    }

    public final boolean e() {
        return this.l0 != 0 && SystemClock.uptimeMillis() - this.l0 < 1800;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0103 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f() {
        boolean z;
        boolean z2;
        boolean z3;
        float f;
        boolean z4;
        ym3 ym3Var;
        String str;
        boolean z5;
        ym3 ym3Var2;
        if (this.y0 != null) {
            String S = on3.S(DictationAsr.K0(this.L, this.a));
            if (!S.equals(this.b)) {
                this.b = S;
                g();
                requestLayout();
                invalidate();
            }
        }
        boolean z6 = this.r0;
        boolean z7 = this.p0;
        if (this.L == null) {
            this.p0 = true;
            this.q0 = true;
            this.u0 = DictationAsr.L();
        } else {
            String str2 = this.a;
            ym3[] k0 = DictationAsr.k0();
            int length = k0.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                }
                ym3 ym3Var3 = k0[i];
                if (ym3Var3.b(str2) && DictationAsr.M(ym3Var3)) {
                    z = true;
                    break;
                }
                i++;
            }
            this.q0 = z;
            String str3 = this.a;
            if (str3 != null) {
                ym3[] k02 = DictationAsr.k0();
                int length2 = k02.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        break;
                    }
                    ym3 ym3Var4 = k02[i2];
                    if (!ym3Var4.b(str3) || !DictationAsr.M(ym3Var4)) {
                        i2++;
                    } else if (rd7.g1().getBoolean("tinyasr_user_lang_".concat(str3), false)) {
                        z2 = true;
                    }
                }
            }
            z2 = false;
            this.p0 = z2;
            this.u0 = z2 && !DictationAsr.L() && DictationAsr.P(this.a);
        }
        if (this.L != null) {
            boolean z8 = this.t0;
            String str4 = this.a;
            if (z8) {
                for (ym3 ym3Var5 : DictationAsr.k0()) {
                    if (ym3Var5.b(str4) && DictationAsr.N(ym3Var5)) {
                        if (this.p0 || this.t0) {
                            z3 = true;
                            this.r0 = z3;
                            this.s0 = (this.p0 || z3 || DictationAsr.H0(this.a) == null) ? false : true;
                            if (d() && !this.r0) {
                                this.W = !this.p0 ? this.V : this.q0 ? this.U : this.T;
                            }
                            this.J = (this.I || (ym3Var2 = this.L) == null || ym3Var2.e <= 0) ? null : pm.j0(this.L.e, false, false);
                            if (this.L == null) {
                                boolean z9 = this.t0;
                                String str5 = this.a;
                                if (z9) {
                                    f = 0.0f;
                                    for (ym3 ym3Var6 : DictationAsr.k0()) {
                                        if (ym3Var6.b(str5) && DictationAsr.N(ym3Var6)) {
                                            f = Math.max(f, ym3Var6.n);
                                        }
                                    }
                                } else {
                                    f = DictationAsr.I0(str5);
                                }
                            } else {
                                f = 0.0f;
                            }
                            this.w0 = f;
                            if (z6 && !this.r0 && this.p0 && isAttachedToWindow()) {
                                this.l0 = SystemClock.uptimeMillis();
                                postDelayed(new j1a(this, (byte) 27), 1820L);
                            }
                            z4 = this.r0;
                            if (z4) {
                                this.l0 = 0L;
                            }
                            if (z7 && !this.p0 && !z4) {
                                this.l0 = 0L;
                                this.v0 = false;
                                this.g0.f(true, 0.0f);
                                this.f0.f(true, 0.0f);
                            }
                            if (!this.r0 || e()) {
                                this.v0 = true;
                            } else if (d()) {
                                this.v0 = false;
                            }
                            this.M.a(this.u0, (isAttachedToWindow() || e()) ? false : true);
                            ym3Var = this.L;
                            if (ym3Var != null) {
                                if (this.r0) {
                                    str = md6.a0(null, null, 2131744735, Integer.valueOf(Math.round(this.w0 * 100.0f)));
                                } else if (this.p0 || this.q0) {
                                    str = md6.M0(2131744736, null);
                                } else if (ym3Var.e > 0) {
                                    str = pm.j0(this.L.e, false, false);
                                }
                                hk4 hk4Var = this.S;
                                if (str == null) {
                                    str = "";
                                }
                                hk4Var.t(str, (isAttachedToWindow() || md6.a0) ? false : true, true);
                                if (z6 && !this.r0 && this.p0 && isAttachedToWindow() && pm.E1()) {
                                    announceForAccessibility(md6.a0(null, null, 2131744760, this.b));
                                }
                                z5 = this.p0;
                                if (z5 != (getBackground() != null)) {
                                    setBackground(z5 ? eve.L0(false) : null);
                                }
                                invalidate();
                            }
                            str = null;
                            hk4 hk4Var2 = this.S;
                            if (str == null) {
                            }
                            hk4Var2.t(str, (isAttachedToWindow() || md6.a0) ? false : true, true);
                            if (z6) {
                                announceForAccessibility(md6.a0(null, null, 2131744760, this.b));
                            }
                            z5 = this.p0;
                            if (z5 != (getBackground() != null)) {
                            }
                            invalidate();
                        }
                        z3 = false;
                        this.r0 = z3;
                        this.s0 = (this.p0 || z3 || DictationAsr.H0(this.a) == null) ? false : true;
                        if (d()) {
                            this.W = !this.p0 ? this.V : this.q0 ? this.U : this.T;
                        }
                        this.J = (this.I || (ym3Var2 = this.L) == null || ym3Var2.e <= 0) ? null : pm.j0(this.L.e, false, false);
                        if (this.L == null) {
                        }
                        this.w0 = f;
                        if (z6) {
                            this.l0 = SystemClock.uptimeMillis();
                            postDelayed(new j1a(this, (byte) 27), 1820L);
                        }
                        z4 = this.r0;
                        if (z4) {
                        }
                        if (z7) {
                            this.l0 = 0L;
                            this.v0 = false;
                            this.g0.f(true, 0.0f);
                            this.f0.f(true, 0.0f);
                        }
                        if (this.r0) {
                        }
                        this.v0 = true;
                        this.M.a(this.u0, (isAttachedToWindow() || e()) ? false : true);
                        ym3Var = this.L;
                        if (ym3Var != null) {
                        }
                        str = null;
                        hk4 hk4Var22 = this.S;
                        if (str == null) {
                        }
                        hk4Var22.t(str, (isAttachedToWindow() || md6.a0) ? false : true, true);
                        if (z6) {
                        }
                        z5 = this.p0;
                        if (z5 != (getBackground() != null)) {
                        }
                        invalidate();
                    }
                }
            } else if (str4 != null) {
                for (ym3 ym3Var7 : DictationAsr.k0()) {
                    if (ym3Var7.b(str4) && DictationAsr.N(ym3Var7)) {
                        synchronized (ym3Var7.p) {
                            if (ym3Var7.p.contains(str4)) {
                            }
                        }
                        if (this.p0) {
                        }
                        z3 = true;
                        this.r0 = z3;
                        this.s0 = (this.p0 || z3 || DictationAsr.H0(this.a) == null) ? false : true;
                        if (d()) {
                        }
                        this.J = (this.I || (ym3Var2 = this.L) == null || ym3Var2.e <= 0) ? null : pm.j0(this.L.e, false, false);
                        if (this.L == null) {
                        }
                        this.w0 = f;
                        if (z6) {
                        }
                        z4 = this.r0;
                        if (z4) {
                        }
                        if (z7) {
                        }
                        if (this.r0) {
                        }
                        this.v0 = true;
                        this.M.a(this.u0, (isAttachedToWindow() || e()) ? false : true);
                        ym3Var = this.L;
                        if (ym3Var != null) {
                        }
                        str = null;
                        hk4 hk4Var222 = this.S;
                        if (str == null) {
                        }
                        hk4Var222.t(str, (isAttachedToWindow() || md6.a0) ? false : true, true);
                        if (z6) {
                        }
                        z5 = this.p0;
                        if (z5 != (getBackground() != null)) {
                        }
                        invalidate();
                    }
                }
            }
        }
        this.t0 = false;
        z3 = false;
        this.r0 = z3;
        this.s0 = (this.p0 || z3 || DictationAsr.H0(this.a) == null) ? false : true;
        if (d()) {
        }
        this.J = (this.I || (ym3Var2 = this.L) == null || ym3Var2.e <= 0) ? null : pm.j0(this.L.e, false, false);
        if (this.L == null) {
        }
        this.w0 = f;
        if (z6) {
        }
        z4 = this.r0;
        if (z4) {
        }
        if (z7) {
        }
        if (this.r0) {
        }
        this.v0 = true;
        this.M.a(this.u0, (isAttachedToWindow() || e()) ? false : true);
        ym3Var = this.L;
        if (ym3Var != null) {
        }
        str = null;
        hk4 hk4Var2222 = this.S;
        if (str == null) {
        }
        hk4Var2222.t(str, (isAttachedToWindow() || md6.a0) ? false : true, true);
        if (z6) {
        }
        z5 = this.p0;
        if (z5 != (getBackground() != null)) {
        }
        invalidate();
    }

    public final void g() {
        String t;
        hw3 hw3Var;
        ym3 ym3Var = this.L;
        if (ym3Var == null) {
            t = null;
        } else {
            View view = this.y0;
            String str = this.a;
            if (view != null) {
                str = DictationAsr.K0(ym3Var, str);
            }
            t = on3.t(str);
        }
        if (t == null || !t.equals(this.d)) {
            this.d = t;
            if (t != null) {
                hw3Var = lw3.g(t);
                lw3.k(t);
            } else {
                hw3Var = null;
            }
            if (this.h != null && hw3Var != null && !hw3Var.a()) {
                this.n = hw3Var;
                lw3.k(t);
                invalidate();
                return;
            }
            if (this.h != null && hw3Var != null && isAttachedToWindow()) {
                this.e = this.h;
                this.f.f(true, 0.0f);
            }
            this.h = hw3Var;
            this.n = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x048d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        TextPaint textPaint;
        float f;
        float f2;
        boolean z;
        float f3;
        float M;
        float e;
        float f4;
        float f5;
        float M2;
        float f6;
        float f7;
        int i;
        boolean z2 = md6.a0;
        int v0 = eve.v0(null, eve.xi, false);
        float M3 = pm.M(this.L == null ? 25.0f : 32.0f);
        b();
        int i2 = eve.A6;
        int v02 = eve.v0(null, i2, false);
        TextPaint textPaint2 = this.N;
        textPaint2.setColor(v02);
        int v03 = eve.v0(null, eve.t6, false);
        TextPaint textPaint3 = this.R;
        textPaint3.setColor(v03);
        float a = a();
        float f8 = this.x;
        float textSize = ((textPaint2.getTextSize() * (this.y - f8)) / pm.M(16.0f)) + f8;
        int M4 = this.h != null ? pm.M(26.0f) : 0;
        hw3 hw3Var = this.n;
        un unVar = this.f;
        if (hw3Var != null) {
            if (!hw3Var.a()) {
                textPaint = textPaint2;
                postInvalidateDelayed(50L);
                if (this.h == null) {
                    int M5 = pm.M(20.0f);
                    int B = z2 ? tm6.B(21.0f, getWidth(), M5) : pm.M(21.0f);
                    float f9 = M5 / 2.0f;
                    int round = Math.round(this.x - f9);
                    f = M3;
                    f2 = a;
                    if (this.e != null) {
                        f6 = 1.0f;
                        f7 = unVar.f(false, 1.0f);
                    } else {
                        f6 = 1.0f;
                        f7 = 1.0f;
                    }
                    float f10 = f6;
                    if (this.e == null || f7 >= f10) {
                        z = z2;
                        i = M5;
                        this.e = null;
                    } else {
                        canvas.save();
                        float f11 = f10 - f7;
                        z = z2;
                        canvas.scale(f11, f11, B + f9, round + f9);
                        i = M5;
                        this.e.setBounds(B, round, B + M5, round + i);
                        this.e.setAlpha((int) (f11 * 255.0f));
                        this.e.draw(canvas);
                        this.e.setAlpha(jq7.d4);
                        canvas.restore();
                    }
                    canvas.save();
                    canvas.scale(f7, f7, B + f9, round + f9);
                    this.h.setBounds(B, round, B + i, round + i);
                    this.h.setAlpha((int) (f7 * 255.0f));
                    this.h.draw(canvas);
                    this.h.setAlpha(jq7.d4);
                    canvas.restore();
                    if (!this.h.a()) {
                        postInvalidateDelayed(100L);
                    }
                } else {
                    f = M3;
                    f2 = a;
                    z = z2;
                }
                canvas.drawText(this.b, !z ? tm6.B(21.0f, getWidth(), M4) - f2 : pm.M(21.0f) + M4, textSize, textPaint);
                if (this.y0 != null) {
                    Drawable drawable = this.c;
                    if (drawable == null) {
                        drawable = getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
                        this.c = drawable;
                    }
                    drawable.setColorFilter(new PorterDuffColorFilter(eve.v0(null, i2, false), PorterDuff.Mode.MULTIPLY));
                    float B2 = z ? (tm6.B(21.0f, getWidth(), M4) - f2) - pm.M(11.0f) : pm.M(21.0f) + M4 + f2 + pm.M(11.0f);
                    int M6 = pm.M(16.0f);
                    float f12 = M6 / 2.0f;
                    float f13 = B2 - f12;
                    this.c.setBounds(Math.round(f13), Math.round(this.x - f12), Math.round(f13) + M6, Math.round(this.x - f12) + M6);
                    this.c.draw(canvas);
                }
                float M7 = pm.M(!d() ? 130.0f : 64.0f);
                int color = textPaint3.getColor();
                hk4 hk4Var = this.S;
                hk4Var.u(color);
                int floor = (int) Math.floor(this.H);
                if (z) {
                    f3 = 21.0f;
                    M = pm.M(21.0f);
                } else {
                    M = M7;
                    f3 = 21.0f;
                }
                float f14 = floor;
                hk4Var.o(M, f14, !z ? getWidth() - pm.M(f3) : getWidth() - M7, pm.M(24.0f) + floor);
                canvas.save();
                canvas.translate(0.0f, this.H - f14);
                hk4Var.draw(canvas);
                canvas.restore();
                e = this.e0.e(!d());
                float e2 = this.f0.e(!this.r0 || e() || (!d() && this.v0));
                float f15 = this.d0.f(false, this.w0);
                float e3 = this.g0.e(this.l0 == 0);
                this.M.setAlpha(e);
                if (e >= 1.0f) {
                    String str = this.W;
                    TextPaint textPaint4 = this.Q;
                    float measureText = textPaint4.measureText(str);
                    float M8 = pm.M(30.0f);
                    float V1 = pm.V1(pm.M(28.0f) + measureText, M8, e2);
                    float M9 = z ? pm.M(17.0f) + V1 : getWidth() - pm.M(17.0f);
                    float f16 = M8 / 2.0f;
                    RectF rectF = this.b0;
                    rectF.set(M9 - V1, f - f16, M9, f + f16);
                    float f17 = 1.0f - (e * e);
                    float a2 = this.m0.a(0.08f) * (1.0f - e);
                    canvas.save();
                    canvas.scale(a2, a2, rectF.centerX(), rectF.centerY());
                    int q1 = eve.q1(f17, v0);
                    Paint paint = this.P;
                    paint.setColor(q1);
                    canvas.drawRoundRect(rectF, f16, f16, paint);
                    int v04 = eve.v0(null, eve.Bi, false);
                    canvas.save();
                    this.c0.rewind();
                    this.c0.addRoundRect(rectF, f16, f16, Path.Direction.CW);
                    canvas.clipPath(this.c0);
                    float M10 = pm.M(16.0f);
                    if (e2 < 1.0f) {
                        textPaint4.setColor(eve.q1((1.0f - e2) * f17, v04));
                        canvas.save();
                        canvas.translate(0.0f, (-e2) * M10);
                        canvas.scale(1.0f, 1.0f - (0.4f * e2), rectF.centerX(), rectF.centerY());
                        canvas.drawText(this.W, rectF.centerX() - (measureText / 2.0f), rectF.centerY() + pm.M(5.0f), textPaint4);
                        canvas.restore();
                    }
                    if (e2 > 0.0f) {
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (this.o0 != 0) {
                            this.n0 = (((uptimeMillis - r13) * 0.36f) + this.n0) % 360.0f;
                        }
                        this.o0 = uptimeMillis;
                        float M11 = pm.M(8.0f);
                        float A = vd4.A(1.0f, e2, M10, rectF.centerY());
                        float centerX = rectF.centerX() - M11;
                        float f18 = A - M11;
                        float centerX2 = rectF.centerX() + M11;
                        float f19 = A + M11;
                        RectF rectF2 = this.a0;
                        rectF2.set(centerX, f18, centerX2, f19);
                        if (e3 < 1.0f) {
                            canvas.save();
                            float f20 = 1.0f - (e3 * 0.5f);
                            canvas.scale(f20, f20, rectF2.centerX(), rectF2.centerY());
                            int q12 = eve.q1((1.0f - e3) * e2 * f17, v04);
                            Paint paint2 = this.O;
                            paint2.setColor(q12);
                            canvas.drawArc(rectF2, this.n0 - 90.0f, Math.max(0.1f, Math.min(0.9f, f15)) * 360.0f, false, paint2);
                            canvas.restore();
                        }
                        if (e3 > 0.0f) {
                            float centerX3 = rectF.centerX();
                            float centerY = rectF.centerY();
                            this.h0.rewind();
                            this.h0.moveTo(centerX3 - pm.M(5.5f), pm.M(0.5f) + centerY);
                            this.h0.lineTo(centerX3 - pm.M(1.75f), pm.M(4.25f) + centerY);
                            this.h0.lineTo(centerX3 + pm.M(5.75f), centerY - pm.M(3.75f));
                            Path path = this.h0;
                            PathMeasure pathMeasure = this.i0;
                            pathMeasure.setPath(path, false);
                            this.j0.rewind();
                            pathMeasure.getSegment(0.0f, pathMeasure.getLength() * e3, this.j0, true);
                            Paint.Style style = Paint.Style.STROKE;
                            Paint paint3 = this.k0;
                            op1.r(paint3, style, 2.33f);
                            paint3.setStrokeCap(Paint.Cap.ROUND);
                            paint3.setStrokeJoin(Paint.Join.ROUND);
                            paint3.setColor(eve.q1(f17, v04));
                            canvas.drawPath(this.j0, paint3);
                        }
                    }
                    canvas.restore();
                    canvas.restore();
                    f4 = 0.0f;
                    if (e2 > 0.0f || e > 0.0f || e3 > 0.0f) {
                        invalidate();
                    }
                } else {
                    f4 = 0.0f;
                    this.o0 = 0L;
                }
                if (this.K) {
                    return;
                }
                if (z) {
                    M2 = f4;
                    f5 = 21.0f;
                } else {
                    f5 = 21.0f;
                    M2 = pm.M(21.0f);
                }
                float height = getHeight() - 1;
                int width = getWidth();
                if (z) {
                    width -= pm.M(f5);
                }
                canvas.drawLine(M2, height, width, getHeight() - 1, eve.h0);
                return;
            }
            this.e = this.h;
            unVar.f(true, 0.0f);
            this.h = this.n;
            this.n = null;
        }
        textPaint = textPaint2;
        if (this.h == null) {
        }
        canvas.drawText(this.b, !z ? tm6.B(21.0f, getWidth(), M4) - f2 : pm.M(21.0f) + M4, textSize, textPaint);
        if (this.y0 != null) {
        }
        float M72 = pm.M(!d() ? 130.0f : 64.0f);
        int color2 = textPaint3.getColor();
        hk4 hk4Var2 = this.S;
        hk4Var2.u(color2);
        int floor2 = (int) Math.floor(this.H);
        if (z) {
        }
        float f142 = floor2;
        hk4Var2.o(M, f142, !z ? getWidth() - pm.M(f3) : getWidth() - M72, pm.M(24.0f) + floor2);
        canvas.save();
        canvas.translate(0.0f, this.H - f142);
        hk4Var2.draw(canvas);
        canvas.restore();
        e = this.e0.e(!d());
        float e22 = this.f0.e(!this.r0 || e() || (!d() && this.v0));
        float f152 = this.d0.f(false, this.w0);
        float e32 = this.g0.e(this.l0 == 0);
        this.M.setAlpha(e);
        if (e >= 1.0f) {
        }
        if (this.K) {
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder(this.b);
        if (this.J != null && !this.q0) {
            sb.append(", ");
            sb.append(this.J);
        }
        boolean z = false;
        if (this.r0) {
            sb.append(", ");
            sb.append(md6.a0(null, null, 2131744759, Integer.valueOf(Math.round(this.w0 * 100.0f))));
        } else if (!this.p0) {
            sb.append(", ");
            sb.append(md6.M0(this.q0 ? 2131744736 : 2131744758, null));
        } else if (this.s0) {
            sb.append(", ");
            sb.append(md6.M0(2131744757, null));
        }
        accessibilityNodeInfo.setText(sb);
        accessibilityNodeInfo.setClassName(this.p0 ? "android.widget.CheckBox" : "android.widget.Button");
        accessibilityNodeInfo.setCheckable(this.p0);
        if (this.p0 && this.u0) {
            z = true;
        }
        accessibilityNodeInfo.setChecked(z);
        if (!this.p0 && !this.r0) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, this.q0 ? this.U : this.T));
        }
        if (this.s0) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_speech_update, this.V));
        }
        if (this.y0 == null || this.z0 == null) {
            return;
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_speech_variants, md6.M0(2131744756, null)));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        super.onLayout(z, i, i2, i3, i4);
        View view = this.y0;
        if (view != null) {
            b();
            int a = (int) (a() + pm.M(18.0f));
            int M2 = pm.M(34.0f);
            int round = Math.round(this.x - (M2 / 2.0f));
            if (md6.a0) {
                M = ((getWidth() - pm.M(21.0f)) - (this.h != null ? pm.M(26.0f) : 0)) - a;
            } else {
                M = pm.M(21.0f) + (this.h != null ? pm.M(26.0f) : 0);
            }
            view.layout(M - pm.M(6.0f), round, pm.M(6.0f) + M + a, M2 + round);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(this.L == null ? 50.0f : 64.0f) + (this.K ? 1 : 0), TLObject.FLAG_30));
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006e, code lost:
    
        if (r0 != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008b, code lost:
    
        if (r2.i != false) goto L51;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        u51 u51Var = this.m0;
        if (action == 1) {
            float x = motionEvent.getX();
            if (this.y0 != null && this.z0 != null && x >= r5.getLeft() - pm.M(8.0f)) {
                if (x <= pm.M(8.0f) + r5.getRight() && !u51Var.i) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.setAction(3);
                    super.onTouchEvent(obtain);
                    obtain.recycle();
                    this.z0.run();
                    return true;
                }
            }
        }
        RectF rectF = this.b0;
        if (action == 0) {
            boolean z = d() && !this.r0 && rectF.contains(motionEvent.getX(), motionEvent.getY());
            u51Var.c(z);
        } else {
            if (action != 2) {
                if (action == 1 || action == 3) {
                    boolean z2 = u51Var.i;
                    u51Var.c(false);
                    if (z2) {
                        if (action == 1) {
                            performHapticFeedback(3);
                            c();
                            return true;
                        }
                    }
                }
                return u51Var.i || super.onTouchEvent(motionEvent);
            }
            if (u51Var.i && !rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                u51Var.c(false);
            }
        }
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        iy9 iy9Var;
        if (i == R.id.acc_action_speech_update && this.s0) {
            c();
            return true;
        }
        if (i != R.id.acc_action_speech_variants || this.y0 == null || (iy9Var = this.z0) == null) {
            return super.performAccessibilityAction(i, bundle);
        }
        iy9Var.run();
        return true;
    }
}
