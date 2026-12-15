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
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lya extends FrameLayout {
    public float E;
    public final boolean F;
    public String G;
    public boolean H;
    public final jp3 I;
    public final yi2 J;
    public final TextPaint K;
    public final Paint L;
    public final Paint M;
    public final TextPaint N;
    public final TextPaint O;
    public final sn4 P;
    public final String Q;
    public final String R;
    public final String S;
    public String T;
    public final RectF U;
    public final RectF V;
    private final Path W;
    public final String a;
    public final gn a0;
    public String b;
    public final gn b0;
    public Drawable c;
    public final gn c0;
    public String d;
    public final gn d0;
    public ny3 e;
    private final Path e0;
    public final gn f;
    public final PathMeasure f0;
    private final Path g0;
    public ny3 h;
    public final Paint h0;
    public long i0;
    public final e61 j0;
    public float k0;
    public long l0;
    public boolean m0;
    public ny3 n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public final TextPaint r;
    public boolean r0;
    public int s;
    public boolean s0;
    public float t0;
    public final String[] u0;
    public final View v0;
    public int w;
    public bra w0;
    public float x;
    public iya x0;
    public float y;

    public lya(Context context, String str, String str2, boolean z, boolean z2) {
        super(context);
        Paint paint = new Paint(1);
        f73 f73Var = f73.h;
        this.f = new gn(this, 0L, 400L, f73Var);
        this.r = new TextPaint(1);
        this.s = -1;
        TextPaint textPaint = new TextPaint(1);
        this.K = textPaint;
        Paint paint2 = new Paint(1);
        this.L = paint2;
        this.M = new Paint(1);
        TextPaint textPaint2 = new TextPaint(1);
        this.N = textPaint2;
        this.O = new TextPaint(1);
        sn4 sn4Var = new sn4(this, (byte) 2);
        this.P = sn4Var;
        gn gnVar = new gn(this, 0L, 320L, f73Var);
        String M0 = ii6.M0(2131744889, null);
        this.Q = M0;
        this.R = ii6.M0(2131744845, null);
        this.S = ii6.M0(2131744832, null);
        this.T = M0;
        this.U = new RectF();
        this.V = new RectF();
        this.W = new Path();
        gn gnVar2 = new gn(this, 0L, 300L, f73Var);
        this.a0 = gnVar2;
        gn gnVar3 = new gn(this, 0L, 420L, f73Var);
        this.b0 = gnVar3;
        gn gnVar4 = new gn(this, 0L, 420L, f73Var);
        this.c0 = gnVar4;
        this.d0 = new gn(this, 0L, 380L, f73Var);
        this.e0 = new Path();
        this.f0 = new PathMeasure();
        this.g0 = new Path();
        this.h0 = new Paint(1);
        this.j0 = new e61(this);
        setWillNotDraw(false);
        this.a = str;
        this.b = str2;
        this.F = z;
        this.H = z2;
        jp3 Z = str != null ? DictationAsr.Z(str) : null;
        this.I = Z;
        String[] d = Z != null ? Z.d(str) : new String[0];
        this.u0 = d;
        if (d.length > 1) {
            View view = new View(context);
            this.v0 = view;
            addView(view, new FrameLayout.LayoutParams(0, 0));
            this.b = zp3.R(DictationAsr.A0(Z, str));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(bm.O(1.66f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        }
        textPaint.setTextSize(bm.M(16.0f));
        g();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(bm.O(2.0f));
        textPaint2.setTextSize(bm.M(14.0f));
        sn4Var.w(bm.M(14.0f));
        sn4Var.m(0.3f, 400L, 6.0f, f73Var);
        sn4Var.B = 0.2f;
        sn4Var.K = true;
        sn4Var.b = ii6.a0 ? 5 : 3;
        textPaint2.setTypeface(bm.o());
        yi2 yi2Var = new yi2(26, null, context);
        this.J = yi2Var;
        yi2Var.setDrawUnchecked(false);
        yi2Var.b(-1, -1, eyb.xi);
        yi2Var.setDrawBackgroundAsArc(-1);
        addView(yi2Var, j3f.d(26, 26.0f, (ii6.a0 ? 3 : 5) | 16, 20.0f, 0.0f, 20.0f, 0.0f));
        yi2Var.setImportantForAccessibility(2);
        View view2 = this.v0;
        if (view2 != null) {
            view2.setImportantForAccessibility(2);
        }
        setFocusable(true);
        f();
        gnVar2.e(true, this.t0);
        float f = 1.0f;
        gnVar.e(true, this.m0 ? 0.0f : 1.0f);
        gnVar3.e(true, d() ? 0.0f : 1.0f);
        if (!this.o0 && !e() && (d() || !this.s0)) {
            f = 0.0f;
        }
        gnVar4.e(true, f);
    }

    public final float a() {
        float M = bm.M(16.0f);
        TextPaint textPaint = this.K;
        textPaint.setTextSize(M);
        this.O.setTextSize(bm.M(14.0f));
        float measureText = textPaint.measureText(this.b);
        if (getWidth() > 0) {
            String str = this.Q;
            TextPaint textPaint2 = this.N;
            float width = (((((getWidth() - bm.M(21.0f)) - (this.h != null ? bm.M(26.0f) : 0)) - (this.v0 != null ? bm.M(18.0f) : 0)) - bm.M(21.0f)) - (Math.max(Math.max(textPaint2.measureText(str), textPaint2.measureText(this.S)), textPaint2.measureText(this.R)) + bm.M(28.0f))) - bm.M(17.0f);
            if (measureText > width && width > 0.0f) {
                textPaint.setTextSize(Math.max(0.6f, width / measureText) * bm.M(16.0f));
                return textPaint.measureText(this.b);
            }
        }
        return measureText;
    }

    public final void b() {
        jp3 jp3Var = this.I;
        float M = bm.M(jp3Var == null ? 50.0f : 64.0f);
        float M2 = bm.M(16.0f);
        TextPaint textPaint = this.r;
        textPaint.setTextSize(M2);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        if (jp3Var == null) {
            float f = fontMetrics.descent;
            float f2 = fontMetrics.ascent;
            this.y = ((M - (f - f2)) / 2.0f) - f2;
            this.x = M / 2.0f;
            return;
        }
        sn4 sn4Var = this.P;
        sn4Var.a.getFontMetricsInt();
        int C = dt8.C(5.5f, bm.M(21.5f), bm.M(43.0f) - bm.M(12.0f));
        if (this.s < 0) {
            this.s = new StaticLayout("0", sn4Var.a, bm.M(100.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineBaseline(0);
            Rect rect = new Rect();
            textPaint.getTextBounds("H", 0, 1, rect);
            this.w = -rect.top;
        }
        float f3 = ((M - ((r0 + C) + this.s)) / 2.0f) + this.w;
        this.y = f3;
        this.x = jo4.f(fontMetrics.ascent, fontMetrics.descent, 2.0f, f3);
        this.E = f3 + C;
    }

    public final void c() {
        if (this.o0) {
            return;
        }
        if (this.m0) {
            if (this.p0) {
                this.q0 = true;
                jp3 x0 = DictationAsr.x0(this.a);
                if (x0 != null && DictationAsr.D(x0)) {
                    DictationAsr.w(x0, true);
                    Context context = a.b;
                    if (context == null) {
                        ExecutorService executorService = DictationLid.a;
                    } else {
                        DictationLid.a(context, true, true);
                    }
                }
            }
        } else if (this.n0) {
            String str = this.a;
            DictationAsr.V(str);
            if (DictationAsr.C()) {
                DictationAsr.r0(str);
            } else {
                DictationAsr.t0(str, true);
            }
        } else {
            DictationAsr.v(this.I, this.a);
        }
        iya iyaVar = this.x0;
        if (iyaVar != null) {
            iyaVar.run();
        } else {
            f();
        }
    }

    public final boolean d() {
        return !this.m0 || this.p0 || this.o0 || e();
    }

    public final boolean e() {
        return this.i0 != 0 && SystemClock.uptimeMillis() - this.i0 < 1800;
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
        jp3 jp3Var;
        String str;
        boolean z5;
        jp3 jp3Var2;
        if (this.v0 != null) {
            String R = zp3.R(DictationAsr.A0(this.I, this.a));
            if (!R.equals(this.b)) {
                this.b = R;
                g();
                requestLayout();
                invalidate();
            }
        }
        boolean z6 = this.o0;
        boolean z7 = this.m0;
        if (this.I == null) {
            this.m0 = true;
            this.n0 = true;
            this.r0 = DictationAsr.C();
        } else {
            String str2 = this.a;
            jp3[] a0 = DictationAsr.a0();
            int length = a0.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                }
                jp3 jp3Var3 = a0[i];
                if (jp3Var3.c(str2) && DictationAsr.D(jp3Var3)) {
                    z = true;
                    break;
                }
                i++;
            }
            this.n0 = z;
            String str3 = this.a;
            if (str3 != null) {
                jp3[] a02 = DictationAsr.a0();
                int length2 = a02.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        break;
                    }
                    jp3 jp3Var4 = a02[i2];
                    if (!jp3Var4.c(str3) || !DictationAsr.D(jp3Var4)) {
                        i2++;
                    } else if (mj7.e1().getBoolean("tinyasr_user_lang_".concat(str3), false)) {
                        z2 = true;
                    }
                }
            }
            z2 = false;
            this.m0 = z2;
            this.r0 = z2 && !DictationAsr.C() && DictationAsr.G(this.a);
        }
        if (this.I != null) {
            boolean z8 = this.q0;
            String str4 = this.a;
            if (z8) {
                for (jp3 jp3Var5 : DictationAsr.a0()) {
                    if (jp3Var5.c(str4) && DictationAsr.E(jp3Var5)) {
                        if (this.m0 || this.q0) {
                            z3 = true;
                            this.o0 = z3;
                            this.p0 = (this.m0 || z3 || DictationAsr.x0(this.a) == null) ? false : true;
                            if (d() && !this.o0) {
                                this.T = !this.m0 ? this.S : this.n0 ? this.R : this.Q;
                            }
                            this.G = (this.F || (jp3Var2 = this.I) == null || jp3Var2.e <= 0) ? null : bm.j0(this.I.e, false, false);
                            if (this.I == null) {
                                boolean z9 = this.q0;
                                String str5 = this.a;
                                if (z9) {
                                    f = 0.0f;
                                    for (jp3 jp3Var6 : DictationAsr.a0()) {
                                        if (jp3Var6.c(str5) && DictationAsr.E(jp3Var6)) {
                                            f = Math.max(f, jp3Var6.n);
                                        }
                                    }
                                } else {
                                    f = DictationAsr.y0(str5);
                                }
                            } else {
                                f = 0.0f;
                            }
                            this.t0 = f;
                            if (z6 && !this.o0 && this.m0 && isAttachedToWindow()) {
                                this.i0 = SystemClock.uptimeMillis();
                                postDelayed(new afa(this, (byte) 17), 1820L);
                            }
                            z4 = this.o0;
                            if (z4) {
                                this.i0 = 0L;
                            }
                            if (z7 && !this.m0 && !z4) {
                                this.i0 = 0L;
                                this.s0 = false;
                                this.d0.e(true, 0.0f);
                                this.c0.e(true, 0.0f);
                            }
                            if (!this.o0 || e()) {
                                this.s0 = true;
                            } else if (d()) {
                                this.s0 = false;
                            }
                            this.J.a(this.r0, (isAttachedToWindow() || e()) ? false : true);
                            jp3Var = this.I;
                            if (jp3Var != null) {
                                if (this.o0) {
                                    str = ii6.a0(null, null, 2131744878, Integer.valueOf(Math.round(this.t0 * 100.0f)));
                                } else if (this.m0 || this.n0) {
                                    str = ii6.M0(2131744879, null);
                                } else if (jp3Var.e > 0) {
                                    str = bm.j0(this.I.e, false, false);
                                }
                                sn4 sn4Var = this.P;
                                if (str == null) {
                                    str = "";
                                }
                                sn4Var.t(str, (isAttachedToWindow() || ii6.a0) ? false : true, true);
                                if (z6 && !this.o0 && this.m0 && isAttachedToWindow() && bm.D1()) {
                                    announceForAccessibility(ii6.a0(null, null, 2131744903, this.b));
                                }
                                z5 = this.m0;
                                if (z5 != (getBackground() != null)) {
                                    setBackground(z5 ? eyb.K0(false) : null);
                                }
                                invalidate();
                            }
                            str = null;
                            sn4 sn4Var2 = this.P;
                            if (str == null) {
                            }
                            sn4Var2.t(str, (isAttachedToWindow() || ii6.a0) ? false : true, true);
                            if (z6) {
                                announceForAccessibility(ii6.a0(null, null, 2131744903, this.b));
                            }
                            z5 = this.m0;
                            if (z5 != (getBackground() != null)) {
                            }
                            invalidate();
                        }
                        z3 = false;
                        this.o0 = z3;
                        this.p0 = (this.m0 || z3 || DictationAsr.x0(this.a) == null) ? false : true;
                        if (d()) {
                            this.T = !this.m0 ? this.S : this.n0 ? this.R : this.Q;
                        }
                        this.G = (this.F || (jp3Var2 = this.I) == null || jp3Var2.e <= 0) ? null : bm.j0(this.I.e, false, false);
                        if (this.I == null) {
                        }
                        this.t0 = f;
                        if (z6) {
                            this.i0 = SystemClock.uptimeMillis();
                            postDelayed(new afa(this, (byte) 17), 1820L);
                        }
                        z4 = this.o0;
                        if (z4) {
                        }
                        if (z7) {
                            this.i0 = 0L;
                            this.s0 = false;
                            this.d0.e(true, 0.0f);
                            this.c0.e(true, 0.0f);
                        }
                        if (this.o0) {
                        }
                        this.s0 = true;
                        this.J.a(this.r0, (isAttachedToWindow() || e()) ? false : true);
                        jp3Var = this.I;
                        if (jp3Var != null) {
                        }
                        str = null;
                        sn4 sn4Var22 = this.P;
                        if (str == null) {
                        }
                        sn4Var22.t(str, (isAttachedToWindow() || ii6.a0) ? false : true, true);
                        if (z6) {
                        }
                        z5 = this.m0;
                        if (z5 != (getBackground() != null)) {
                        }
                        invalidate();
                    }
                }
            } else if (str4 != null) {
                for (jp3 jp3Var7 : DictationAsr.a0()) {
                    if (jp3Var7.c(str4) && DictationAsr.E(jp3Var7)) {
                        synchronized (jp3Var7.p) {
                            if (jp3Var7.p.contains(str4)) {
                            }
                        }
                        if (this.m0) {
                        }
                        z3 = true;
                        this.o0 = z3;
                        this.p0 = (this.m0 || z3 || DictationAsr.x0(this.a) == null) ? false : true;
                        if (d()) {
                        }
                        this.G = (this.F || (jp3Var2 = this.I) == null || jp3Var2.e <= 0) ? null : bm.j0(this.I.e, false, false);
                        if (this.I == null) {
                        }
                        this.t0 = f;
                        if (z6) {
                        }
                        z4 = this.o0;
                        if (z4) {
                        }
                        if (z7) {
                        }
                        if (this.o0) {
                        }
                        this.s0 = true;
                        this.J.a(this.r0, (isAttachedToWindow() || e()) ? false : true);
                        jp3Var = this.I;
                        if (jp3Var != null) {
                        }
                        str = null;
                        sn4 sn4Var222 = this.P;
                        if (str == null) {
                        }
                        sn4Var222.t(str, (isAttachedToWindow() || ii6.a0) ? false : true, true);
                        if (z6) {
                        }
                        z5 = this.m0;
                        if (z5 != (getBackground() != null)) {
                        }
                        invalidate();
                    }
                }
            }
        }
        this.q0 = false;
        z3 = false;
        this.o0 = z3;
        this.p0 = (this.m0 || z3 || DictationAsr.x0(this.a) == null) ? false : true;
        if (d()) {
        }
        this.G = (this.F || (jp3Var2 = this.I) == null || jp3Var2.e <= 0) ? null : bm.j0(this.I.e, false, false);
        if (this.I == null) {
        }
        this.t0 = f;
        if (z6) {
        }
        z4 = this.o0;
        if (z4) {
        }
        if (z7) {
        }
        if (this.o0) {
        }
        this.s0 = true;
        this.J.a(this.r0, (isAttachedToWindow() || e()) ? false : true);
        jp3Var = this.I;
        if (jp3Var != null) {
        }
        str = null;
        sn4 sn4Var2222 = this.P;
        if (str == null) {
        }
        sn4Var2222.t(str, (isAttachedToWindow() || ii6.a0) ? false : true, true);
        if (z6) {
        }
        z5 = this.m0;
        if (z5 != (getBackground() != null)) {
        }
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        String str;
        ny3 ny3Var;
        jp3 jp3Var = this.I;
        if (jp3Var != null) {
            View view = this.v0;
            String str2 = this.a;
            if (view != null) {
                str2 = DictationAsr.A0(jp3Var, str2);
            }
            f73 f73Var = zp3.J0;
            if (str2 != null) {
                String[] split = str2.replace('_', '-').split("-");
                String str3 = null;
                for (int i = 1; i < split.length && str3 == null; i++) {
                    String str4 = split[i];
                    if (str4.length() == 2 && Character.isLetter(str4.charAt(0)) && Character.isLetter(str4.charAt(1))) {
                        str3 = str4.toUpperCase(Locale.ROOT);
                    } else if ("gulf".equalsIgnoreCase(str4)) {
                        str3 = "AE";
                    } else if ("levantine".equalsIgnoreCase(str4)) {
                        str3 = "LB";
                    }
                }
                if (str3 == null) {
                    str3 = (String) zp3.K0.get(split[0].toLowerCase(Locale.ROOT));
                }
                if (str3 != null) {
                    str = ii6.E0(str3);
                    if (str == null && str.equals(this.d)) {
                        return;
                    }
                    this.d = str;
                    if (str == null) {
                        ny3Var = ry3.g(str);
                        ry3.k(str);
                    } else {
                        ny3Var = null;
                    }
                    if (this.h == null && ny3Var != null && !ny3Var.a()) {
                        this.n = ny3Var;
                        ry3.k(str);
                        invalidate();
                        return;
                    }
                    if (this.h != null && ny3Var != null && isAttachedToWindow()) {
                        this.e = this.h;
                        this.f.e(true, 0.0f);
                    }
                    this.h = ny3Var;
                    this.n = null;
                }
            }
        }
        str = null;
        if (str == null) {
        }
        this.d = str;
        if (str == null) {
        }
        if (this.h == null) {
        }
        if (this.h != null) {
            this.e = this.h;
            this.f.e(true, 0.0f);
        }
        this.h = ny3Var;
        this.n = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x048b  */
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
    /* JADX WARN: Removed duplicated region for block: B:92:0x0494  */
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
        float d;
        float f4;
        float f5;
        float M2;
        float f6;
        float f7;
        int i;
        boolean z2 = ii6.a0;
        int v0 = eyb.v0(null, eyb.xi, false);
        float M3 = bm.M(this.I == null ? 25.0f : 32.0f);
        b();
        int i2 = eyb.A6;
        int v02 = eyb.v0(null, i2, false);
        TextPaint textPaint2 = this.K;
        textPaint2.setColor(v02);
        int v03 = eyb.v0(null, eyb.t6, false);
        TextPaint textPaint3 = this.O;
        textPaint3.setColor(v03);
        float a = a();
        float f8 = this.x;
        float textSize = ((textPaint2.getTextSize() * (this.y - f8)) / bm.M(16.0f)) + f8;
        int M4 = this.h != null ? bm.M(26.0f) : 0;
        ny3 ny3Var = this.n;
        gn gnVar = this.f;
        if (ny3Var != null) {
            if (!ny3Var.a()) {
                textPaint = textPaint2;
                postInvalidateDelayed(50L);
                if (this.h == null) {
                    int M5 = bm.M(20.0f);
                    int x = z2 ? e37.x(21.0f, getWidth(), M5) : bm.M(21.0f);
                    float f9 = M5 / 2.0f;
                    int round = Math.round(this.x - f9);
                    f = M3;
                    f2 = a;
                    if (this.e != null) {
                        f6 = 1.0f;
                        f7 = gnVar.e(false, 1.0f);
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
                        canvas.scale(f11, f11, x + f9, round + f9);
                        i = M5;
                        this.e.setBounds(x, round, x + M5, round + i);
                        this.e.setAlpha((int) (f11 * 255.0f));
                        this.e.draw(canvas);
                        this.e.setAlpha(sv7.d4);
                        canvas.restore();
                    }
                    canvas.save();
                    canvas.scale(f7, f7, x + f9, round + f9);
                    this.h.setBounds(x, round, x + i, round + i);
                    this.h.setAlpha((int) (f7 * 255.0f));
                    this.h.draw(canvas);
                    this.h.setAlpha(sv7.d4);
                    canvas.restore();
                    if (!this.h.a()) {
                        postInvalidateDelayed(100L);
                    }
                } else {
                    f = M3;
                    f2 = a;
                    z = z2;
                }
                canvas.drawText(this.b, !z ? e37.x(21.0f, getWidth(), M4) - f2 : bm.M(21.0f) + M4, textSize, textPaint);
                if (this.v0 != null) {
                    Drawable drawable = this.c;
                    if (drawable == null) {
                        drawable = getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
                        this.c = drawable;
                    }
                    drawable.setColorFilter(new PorterDuffColorFilter(eyb.v0(null, i2, false), PorterDuff.Mode.MULTIPLY));
                    float x2 = z ? (e37.x(21.0f, getWidth(), M4) - f2) - bm.M(11.0f) : bm.M(21.0f) + M4 + f2 + bm.M(11.0f);
                    int M6 = bm.M(16.0f);
                    float f12 = M6 / 2.0f;
                    float f13 = x2 - f12;
                    this.c.setBounds(Math.round(f13), Math.round(this.x - f12), Math.round(f13) + M6, Math.round(this.x - f12) + M6);
                    this.c.draw(canvas);
                }
                float M7 = bm.M(!d() ? 130.0f : 64.0f);
                int color = textPaint3.getColor();
                sn4 sn4Var = this.P;
                sn4Var.u(color);
                int floor = (int) Math.floor(this.E);
                if (z) {
                    f3 = 21.0f;
                    M = bm.M(21.0f);
                } else {
                    M = M7;
                    f3 = 21.0f;
                }
                float f14 = floor;
                sn4Var.o(M, f14, !z ? getWidth() - bm.M(f3) : getWidth() - M7, bm.M(24.0f) + floor);
                canvas.save();
                canvas.translate(0.0f, this.E - f14);
                sn4Var.draw(canvas);
                canvas.restore();
                d = this.b0.d(!d());
                float d2 = this.c0.d(!this.o0 || e() || (!d() && this.s0));
                float e = this.a0.e(false, this.t0);
                float d3 = this.d0.d(this.i0 == 0);
                this.J.setAlpha(d);
                if (d >= 1.0f) {
                    String str = this.T;
                    TextPaint textPaint4 = this.N;
                    float measureText = textPaint4.measureText(str);
                    float M8 = bm.M(30.0f);
                    float U1 = bm.U1(bm.M(28.0f) + measureText, M8, d2);
                    float M9 = z ? bm.M(17.0f) + U1 : getWidth() - bm.M(17.0f);
                    float f15 = M8 / 2.0f;
                    RectF rectF = this.V;
                    rectF.set(M9 - U1, f - f15, M9, f + f15);
                    float f16 = 1.0f - (d * d);
                    float a2 = this.j0.a(0.08f) * (1.0f - d);
                    canvas.save();
                    canvas.scale(a2, a2, rectF.centerX(), rectF.centerY());
                    int p1 = eyb.p1(f16, v0);
                    Paint paint = this.M;
                    paint.setColor(p1);
                    canvas.drawRoundRect(rectF, f15, f15, paint);
                    int v04 = eyb.v0(null, eyb.Bi, false);
                    canvas.save();
                    this.W.rewind();
                    this.W.addRoundRect(rectF, f15, f15, Path.Direction.CW);
                    canvas.clipPath(this.W);
                    float M10 = bm.M(16.0f);
                    if (d2 < 1.0f) {
                        textPaint4.setColor(eyb.p1((1.0f - d2) * f16, v04));
                        canvas.save();
                        canvas.translate(0.0f, (-d2) * M10);
                        canvas.scale(1.0f, 1.0f - (0.4f * d2), rectF.centerX(), rectF.centerY());
                        canvas.drawText(this.T, rectF.centerX() - (measureText / 2.0f), rectF.centerY() + bm.M(5.0f), textPaint4);
                        canvas.restore();
                    }
                    if (d2 > 0.0f) {
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (this.l0 != 0) {
                            this.k0 = (((uptimeMillis - r13) * 0.36f) + this.k0) % 360.0f;
                        }
                        this.l0 = uptimeMillis;
                        float M11 = bm.M(8.0f);
                        float z3 = jo4.z(1.0f, d2, M10, rectF.centerY());
                        float centerX = rectF.centerX() - M11;
                        float f17 = z3 - M11;
                        float centerX2 = rectF.centerX() + M11;
                        float f18 = z3 + M11;
                        RectF rectF2 = this.U;
                        rectF2.set(centerX, f17, centerX2, f18);
                        if (d3 < 1.0f) {
                            canvas.save();
                            float f19 = 1.0f - (d3 * 0.5f);
                            canvas.scale(f19, f19, rectF2.centerX(), rectF2.centerY());
                            int p12 = eyb.p1((1.0f - d3) * d2 * f16, v04);
                            Paint paint2 = this.L;
                            paint2.setColor(p12);
                            canvas.drawArc(rectF2, this.k0 - 90.0f, Math.max(0.1f, Math.min(0.9f, e)) * 360.0f, false, paint2);
                            canvas.restore();
                        }
                        if (d3 > 0.0f) {
                            float centerX3 = rectF.centerX();
                            float centerY = rectF.centerY();
                            this.e0.rewind();
                            this.e0.moveTo(centerX3 - bm.M(5.5f), bm.M(0.5f) + centerY);
                            this.e0.lineTo(centerX3 - bm.M(1.75f), bm.M(4.25f) + centerY);
                            this.e0.lineTo(centerX3 + bm.M(5.75f), centerY - bm.M(3.75f));
                            Path path = this.e0;
                            PathMeasure pathMeasure = this.f0;
                            pathMeasure.setPath(path, false);
                            this.g0.rewind();
                            pathMeasure.getSegment(0.0f, pathMeasure.getLength() * d3, this.g0, true);
                            Paint.Style style = Paint.Style.STROKE;
                            Paint paint3 = this.h0;
                            paint3.setStyle(style);
                            paint3.setStrokeWidth(bm.O(2.33f));
                            paint3.setStrokeCap(Paint.Cap.ROUND);
                            paint3.setStrokeJoin(Paint.Join.ROUND);
                            paint3.setColor(eyb.p1(f16, v04));
                            canvas.drawPath(this.g0, paint3);
                        }
                    }
                    canvas.restore();
                    canvas.restore();
                    f4 = 0.0f;
                    if (d2 > 0.0f || d > 0.0f || d3 > 0.0f) {
                        invalidate();
                    }
                } else {
                    f4 = 0.0f;
                    this.l0 = 0L;
                }
                if (this.H) {
                    return;
                }
                if (z) {
                    M2 = f4;
                    f5 = 21.0f;
                } else {
                    f5 = 21.0f;
                    M2 = bm.M(21.0f);
                }
                float height = getHeight() - 1;
                int width = getWidth();
                if (z) {
                    width -= bm.M(f5);
                }
                canvas.drawLine(M2, height, width, getHeight() - 1, eyb.h0);
                return;
            }
            this.e = this.h;
            gnVar.e(true, 0.0f);
            this.h = this.n;
            this.n = null;
        }
        textPaint = textPaint2;
        if (this.h == null) {
        }
        canvas.drawText(this.b, !z ? e37.x(21.0f, getWidth(), M4) - f2 : bm.M(21.0f) + M4, textSize, textPaint);
        if (this.v0 != null) {
        }
        float M72 = bm.M(!d() ? 130.0f : 64.0f);
        int color2 = textPaint3.getColor();
        sn4 sn4Var2 = this.P;
        sn4Var2.u(color2);
        int floor2 = (int) Math.floor(this.E);
        if (z) {
        }
        float f142 = floor2;
        sn4Var2.o(M, f142, !z ? getWidth() - bm.M(f3) : getWidth() - M72, bm.M(24.0f) + floor2);
        canvas.save();
        canvas.translate(0.0f, this.E - f142);
        sn4Var2.draw(canvas);
        canvas.restore();
        d = this.b0.d(!d());
        float d22 = this.c0.d(!this.o0 || e() || (!d() && this.s0));
        float e2 = this.a0.e(false, this.t0);
        float d32 = this.d0.d(this.i0 == 0);
        this.J.setAlpha(d);
        if (d >= 1.0f) {
        }
        if (this.H) {
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder(this.b);
        if (this.G != null && !this.n0) {
            sb.append(", ");
            sb.append(this.G);
        }
        boolean z = false;
        if (this.o0) {
            sb.append(", ");
            sb.append(ii6.a0(null, null, 2131744902, Integer.valueOf(Math.round(this.t0 * 100.0f))));
        } else if (!this.m0) {
            sb.append(", ");
            sb.append(ii6.M0(this.n0 ? 2131744879 : 2131744901, null));
        } else if (this.p0) {
            sb.append(", ");
            sb.append(ii6.M0(2131744900, null));
        }
        accessibilityNodeInfo.setText(sb);
        accessibilityNodeInfo.setClassName(this.m0 ? "android.widget.CheckBox" : "android.widget.Button");
        accessibilityNodeInfo.setCheckable(this.m0);
        if (this.m0 && this.r0) {
            z = true;
        }
        accessibilityNodeInfo.setChecked(z);
        if (!this.m0 && !this.o0) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, this.n0 ? this.R : this.Q));
        }
        if (this.p0) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_speech_update, this.S));
        }
        if (this.v0 == null || this.w0 == null) {
            return;
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_speech_variants, ii6.M0(2131744899, null)));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        super.onLayout(z, i, i2, i3, i4);
        View view = this.v0;
        if (view != null) {
            b();
            int a = (int) (a() + bm.M(18.0f));
            int M2 = bm.M(34.0f);
            int round = Math.round(this.x - (M2 / 2.0f));
            if (ii6.a0) {
                M = ((getWidth() - bm.M(21.0f)) - (this.h != null ? bm.M(26.0f) : 0)) - a;
            } else {
                M = bm.M(21.0f) + (this.h != null ? bm.M(26.0f) : 0);
            }
            view.layout(M - bm.M(6.0f), round, bm.M(6.0f) + M + a, M2 + round);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(this.I == null ? 50.0f : 64.0f) + (this.H ? 1 : 0), TLObject.FLAG_30));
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
        e61 e61Var = this.j0;
        if (action == 1) {
            float x = motionEvent.getX();
            if (this.v0 != null && this.w0 != null && x >= r5.getLeft() - bm.M(8.0f)) {
                if (x <= bm.M(8.0f) + r5.getRight() && !e61Var.i) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.setAction(3);
                    super.onTouchEvent(obtain);
                    obtain.recycle();
                    this.w0.run();
                    return true;
                }
            }
        }
        RectF rectF = this.V;
        if (action == 0) {
            boolean z = d() && !this.o0 && rectF.contains(motionEvent.getX(), motionEvent.getY());
            e61Var.c(z);
        } else {
            if (action != 2) {
                if (action == 1 || action == 3) {
                    boolean z2 = e61Var.i;
                    e61Var.c(false);
                    if (z2) {
                        if (action == 1) {
                            performHapticFeedback(3);
                            c();
                            return true;
                        }
                    }
                }
                return e61Var.i || super.onTouchEvent(motionEvent);
            }
            if (e61Var.i && !rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                e61Var.c(false);
            }
        }
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        bra braVar;
        if (i == R.id.acc_action_speech_update && this.p0) {
            c();
            return true;
        }
        if (i != R.id.acc_action_speech_variants || this.v0 == null || (braVar = this.w0) == null) {
            return super.performAccessibilityAction(i, bundle);
        }
        braVar.run();
        return true;
    }
}
