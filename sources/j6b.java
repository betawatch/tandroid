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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class j6b extends FrameLayout {
    public g6b A0;
    public float H;
    public final boolean I;
    public String J;
    public boolean K;
    public final yr3 L;
    public final ck2 M;
    public final TextPaint N;
    public final Paint O;
    public final Paint P;
    public final TextPaint Q;
    public final TextPaint R;
    public final kr4 S;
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
    public final hn d0;
    public i14 e;
    public final hn e0;
    public final hn f;
    public final hn f0;
    public final hn g0;
    public i14 h;
    private final Path h0;
    public final PathMeasure i0;
    private final Path j0;
    public final Paint k0;
    public long l0;
    public final v61 m0;
    public i14 n;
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
    public gka z0;

    public j6b(Context context, String str, String str2, boolean z, boolean z2) {
        super(context);
        Paint paint = new Paint(1);
        i83 i83Var = i83.h;
        this.f = new hn(this, 0L, 400L, i83Var);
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
        kr4 kr4Var = new kr4(this, (byte) 2);
        this.S = kr4Var;
        hn hnVar = new hn(this, 0L, 320L, i83Var);
        String M0 = on6.M0(2131744853, null);
        this.T = M0;
        this.U = on6.M0(2131744809, null);
        this.V = on6.M0(2131744796, null);
        this.W = M0;
        this.a0 = new RectF();
        this.b0 = new RectF();
        this.c0 = new Path();
        hn hnVar2 = new hn(this, 0L, 300L, i83Var);
        this.d0 = hnVar2;
        hn hnVar3 = new hn(this, 0L, 420L, i83Var);
        this.e0 = hnVar3;
        hn hnVar4 = new hn(this, 0L, 420L, i83Var);
        this.f0 = hnVar4;
        this.g0 = new hn(this, 0L, 380L, i83Var);
        this.h0 = new Path();
        this.i0 = new PathMeasure();
        this.j0 = new Path();
        this.k0 = new Paint(1);
        this.m0 = new v61(this);
        setWillNotDraw(false);
        this.a = str;
        this.b = str2;
        this.I = z;
        this.K = z2;
        yr3 Z = str != null ? DictationAsr.Z(str) : null;
        this.L = Z;
        String[] d = Z != null ? Z.d(str) : new String[0];
        this.x0 = d;
        if (d.length > 1) {
            View view = new View(context);
            this.y0 = view;
            addView(view, new FrameLayout.LayoutParams(0, 0));
            this.b = ns3.R(DictationAsr.A0(Z, str));
            fr1.r(paint, Paint.Style.STROKE, 1.66f);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        }
        textPaint.setTextSize(cm.M(16.0f));
        g();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(cm.O(2.0f));
        textPaint2.setTextSize(cm.M(14.0f));
        kr4Var.w(cm.M(14.0f));
        kr4Var.m(0.3f, 400L, 6.0f, i83Var);
        kr4Var.B = 0.2f;
        kr4Var.K = true;
        kr4Var.b = on6.a0 ? 5 : 3;
        textPaint2.setTypeface(cm.o());
        ck2 ck2Var = new ck2(26, null, context);
        this.M = ck2Var;
        ck2Var.setDrawUnchecked(false);
        ck2Var.b(-1, -1, j6c.xi);
        ck2Var.setDrawBackgroundAsArc(-1);
        addView(ck2Var, zdf.d(26, 26.0f, (on6.a0 ? 3 : 5) | 16, 20.0f, 0.0f, 20.0f, 0.0f));
        ck2Var.setImportantForAccessibility(2);
        View view2 = this.y0;
        if (view2 != null) {
            view2.setImportantForAccessibility(2);
        }
        setFocusable(true);
        f();
        hnVar2.e(true, this.w0);
        float f = 1.0f;
        hnVar.e(true, this.p0 ? 0.0f : 1.0f);
        hnVar3.e(true, d() ? 0.0f : 1.0f);
        if (!this.r0 && !e() && (d() || !this.v0)) {
            f = 0.0f;
        }
        hnVar4.e(true, f);
    }

    public final float a() {
        float M = cm.M(16.0f);
        TextPaint textPaint = this.N;
        textPaint.setTextSize(M);
        this.R.setTextSize(cm.M(14.0f));
        float measureText = textPaint.measureText(this.b);
        if (getWidth() > 0) {
            String str = this.T;
            TextPaint textPaint2 = this.Q;
            float width = (((((getWidth() - cm.M(21.0f)) - (this.h != null ? cm.M(26.0f) : 0)) - (this.y0 != null ? cm.M(18.0f) : 0)) - cm.M(21.0f)) - (Math.max(Math.max(textPaint2.measureText(str), textPaint2.measureText(this.V)), textPaint2.measureText(this.U)) + cm.M(28.0f))) - cm.M(17.0f);
            if (measureText > width && width > 0.0f) {
                textPaint.setTextSize(Math.max(0.6f, width / measureText) * cm.M(16.0f));
                return textPaint.measureText(this.b);
            }
        }
        return measureText;
    }

    public final void b() {
        yr3 yr3Var = this.L;
        float M = cm.M(yr3Var == null ? 50.0f : 64.0f);
        float M2 = cm.M(16.0f);
        TextPaint textPaint = this.r;
        textPaint.setTextSize(M2);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        if (yr3Var == null) {
            float f = fontMetrics.descent;
            float f2 = fontMetrics.ascent;
            this.y = ((M - (f - f2)) / 2.0f) - f2;
            this.x = M / 2.0f;
            return;
        }
        kr4 kr4Var = this.S;
        kr4Var.a.getFontMetricsInt();
        int C = wz8.C(5.5f, cm.M(21.5f), cm.M(43.0f) - cm.M(12.0f));
        if (this.s < 0) {
            this.s = new StaticLayout("0", kr4Var.a, cm.M(100.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineBaseline(0);
            Rect rect = new Rect();
            textPaint.getTextBounds("H", 0, 1, rect);
            this.w = -rect.top;
        }
        float f3 = ((M - ((r0 + C) + this.s)) / 2.0f) + this.w;
        this.y = f3;
        this.x = nk4.x(fontMetrics.ascent, fontMetrics.descent, 2.0f, f3);
        this.H = f3 + C;
    }

    public final void c() {
        if (this.r0) {
            return;
        }
        if (this.p0) {
            if (this.s0) {
                this.t0 = true;
                yr3 x0 = DictationAsr.x0(this.a);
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
        } else if (this.q0) {
            String str = this.a;
            DictationAsr.V(str);
            if (DictationAsr.C()) {
                DictationAsr.r0(str);
            } else {
                DictationAsr.t0(str, true);
            }
        } else {
            DictationAsr.v(this.L, this.a);
        }
        g6b g6bVar = this.A0;
        if (g6bVar != null) {
            g6bVar.run();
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
        yr3 yr3Var;
        String str;
        boolean z5;
        yr3 yr3Var2;
        if (this.y0 != null) {
            String R = ns3.R(DictationAsr.A0(this.L, this.a));
            if (!R.equals(this.b)) {
                this.b = R;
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
            this.u0 = DictationAsr.C();
        } else {
            String str2 = this.a;
            yr3[] a0 = DictationAsr.a0();
            int length = a0.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                }
                yr3 yr3Var3 = a0[i];
                if (yr3Var3.c(str2) && DictationAsr.D(yr3Var3)) {
                    z = true;
                    break;
                }
                i++;
            }
            this.q0 = z;
            String str3 = this.a;
            if (str3 != null) {
                yr3[] a02 = DictationAsr.a0();
                int length2 = a02.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        break;
                    }
                    yr3 yr3Var4 = a02[i2];
                    if (!yr3Var4.c(str3) || !DictationAsr.D(yr3Var4)) {
                        i2++;
                    } else if (ep7.e1().getBoolean("tinyasr_user_lang_".concat(str3), false)) {
                        z2 = true;
                    }
                }
            }
            z2 = false;
            this.p0 = z2;
            this.u0 = z2 && !DictationAsr.C() && DictationAsr.G(this.a);
        }
        if (this.L != null) {
            boolean z8 = this.t0;
            String str4 = this.a;
            if (z8) {
                for (yr3 yr3Var5 : DictationAsr.a0()) {
                    if (yr3Var5.c(str4) && DictationAsr.E(yr3Var5)) {
                        if (this.p0 || this.t0) {
                            z3 = true;
                            this.r0 = z3;
                            this.s0 = (this.p0 || z3 || DictationAsr.x0(this.a) == null) ? false : true;
                            if (d() && !this.r0) {
                                this.W = !this.p0 ? this.V : this.q0 ? this.U : this.T;
                            }
                            this.J = (this.I || (yr3Var2 = this.L) == null || yr3Var2.e <= 0) ? null : cm.j0(this.L.e, false, false);
                            if (this.L == null) {
                                boolean z9 = this.t0;
                                String str5 = this.a;
                                if (z9) {
                                    f = 0.0f;
                                    for (yr3 yr3Var6 : DictationAsr.a0()) {
                                        if (yr3Var6.c(str5) && DictationAsr.E(yr3Var6)) {
                                            f = Math.max(f, yr3Var6.n);
                                        }
                                    }
                                } else {
                                    f = DictationAsr.y0(str5);
                                }
                            } else {
                                f = 0.0f;
                            }
                            this.w0 = f;
                            if (z6 && !this.r0 && this.p0 && isAttachedToWindow()) {
                                this.l0 = SystemClock.uptimeMillis();
                                postDelayed(new cla(this, (byte) 23), 1820L);
                            }
                            z4 = this.r0;
                            if (z4) {
                                this.l0 = 0L;
                            }
                            if (z7 && !this.p0 && !z4) {
                                this.l0 = 0L;
                                this.v0 = false;
                                this.g0.e(true, 0.0f);
                                this.f0.e(true, 0.0f);
                            }
                            if (!this.r0 || e()) {
                                this.v0 = true;
                            } else if (d()) {
                                this.v0 = false;
                            }
                            this.M.a(this.u0, (isAttachedToWindow() || e()) ? false : true);
                            yr3Var = this.L;
                            if (yr3Var != null) {
                                if (this.r0) {
                                    str = on6.a0(null, null, 2131744842, Integer.valueOf(Math.round(this.w0 * 100.0f)));
                                } else if (this.p0 || this.q0) {
                                    str = on6.M0(2131744843, null);
                                } else if (yr3Var.e > 0) {
                                    str = cm.j0(this.L.e, false, false);
                                }
                                kr4 kr4Var = this.S;
                                if (str == null) {
                                    str = "";
                                }
                                kr4Var.t(str, (isAttachedToWindow() || on6.a0) ? false : true, true);
                                if (z6 && !this.r0 && this.p0 && isAttachedToWindow() && cm.D1()) {
                                    announceForAccessibility(on6.a0(null, null, 2131744867, this.b));
                                }
                                z5 = this.p0;
                                if (z5 != (getBackground() != null)) {
                                    setBackground(z5 ? j6c.K0(false) : null);
                                }
                                invalidate();
                            }
                            str = null;
                            kr4 kr4Var2 = this.S;
                            if (str == null) {
                            }
                            kr4Var2.t(str, (isAttachedToWindow() || on6.a0) ? false : true, true);
                            if (z6) {
                                announceForAccessibility(on6.a0(null, null, 2131744867, this.b));
                            }
                            z5 = this.p0;
                            if (z5 != (getBackground() != null)) {
                            }
                            invalidate();
                        }
                        z3 = false;
                        this.r0 = z3;
                        this.s0 = (this.p0 || z3 || DictationAsr.x0(this.a) == null) ? false : true;
                        if (d()) {
                            this.W = !this.p0 ? this.V : this.q0 ? this.U : this.T;
                        }
                        this.J = (this.I || (yr3Var2 = this.L) == null || yr3Var2.e <= 0) ? null : cm.j0(this.L.e, false, false);
                        if (this.L == null) {
                        }
                        this.w0 = f;
                        if (z6) {
                            this.l0 = SystemClock.uptimeMillis();
                            postDelayed(new cla(this, (byte) 23), 1820L);
                        }
                        z4 = this.r0;
                        if (z4) {
                        }
                        if (z7) {
                            this.l0 = 0L;
                            this.v0 = false;
                            this.g0.e(true, 0.0f);
                            this.f0.e(true, 0.0f);
                        }
                        if (this.r0) {
                        }
                        this.v0 = true;
                        this.M.a(this.u0, (isAttachedToWindow() || e()) ? false : true);
                        yr3Var = this.L;
                        if (yr3Var != null) {
                        }
                        str = null;
                        kr4 kr4Var22 = this.S;
                        if (str == null) {
                        }
                        kr4Var22.t(str, (isAttachedToWindow() || on6.a0) ? false : true, true);
                        if (z6) {
                        }
                        z5 = this.p0;
                        if (z5 != (getBackground() != null)) {
                        }
                        invalidate();
                    }
                }
            } else if (str4 != null) {
                for (yr3 yr3Var7 : DictationAsr.a0()) {
                    if (yr3Var7.c(str4) && DictationAsr.E(yr3Var7)) {
                        synchronized (yr3Var7.p) {
                            if (yr3Var7.p.contains(str4)) {
                            }
                        }
                        if (this.p0) {
                        }
                        z3 = true;
                        this.r0 = z3;
                        this.s0 = (this.p0 || z3 || DictationAsr.x0(this.a) == null) ? false : true;
                        if (d()) {
                        }
                        this.J = (this.I || (yr3Var2 = this.L) == null || yr3Var2.e <= 0) ? null : cm.j0(this.L.e, false, false);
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
                        yr3Var = this.L;
                        if (yr3Var != null) {
                        }
                        str = null;
                        kr4 kr4Var222 = this.S;
                        if (str == null) {
                        }
                        kr4Var222.t(str, (isAttachedToWindow() || on6.a0) ? false : true, true);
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
        this.s0 = (this.p0 || z3 || DictationAsr.x0(this.a) == null) ? false : true;
        if (d()) {
        }
        this.J = (this.I || (yr3Var2 = this.L) == null || yr3Var2.e <= 0) ? null : cm.j0(this.L.e, false, false);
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
        yr3Var = this.L;
        if (yr3Var != null) {
        }
        str = null;
        kr4 kr4Var2222 = this.S;
        if (str == null) {
        }
        kr4Var2222.t(str, (isAttachedToWindow() || on6.a0) ? false : true, true);
        if (z6) {
        }
        z5 = this.p0;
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
        i14 i14Var;
        yr3 yr3Var = this.L;
        if (yr3Var != null) {
            View view = this.y0;
            String str2 = this.a;
            if (view != null) {
                str2 = DictationAsr.A0(yr3Var, str2);
            }
            i83 i83Var = ns3.M0;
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
                    str3 = (String) ns3.N0.get(split[0].toLowerCase(Locale.ROOT));
                }
                if (str3 != null) {
                    str = on6.E0(str3);
                    if (str == null && str.equals(this.d)) {
                        return;
                    }
                    this.d = str;
                    if (str == null) {
                        i14Var = m14.g(str);
                        m14.k(str);
                    } else {
                        i14Var = null;
                    }
                    if (this.h == null && i14Var != null && !i14Var.a()) {
                        this.n = i14Var;
                        m14.k(str);
                        invalidate();
                        return;
                    }
                    if (this.h != null && i14Var != null && isAttachedToWindow()) {
                        this.e = this.h;
                        this.f.e(true, 0.0f);
                    }
                    this.h = i14Var;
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
        this.h = i14Var;
        this.n = null;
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
        float d;
        float f4;
        float f5;
        float M2;
        float f6;
        float f7;
        int i;
        boolean z2 = on6.a0;
        int v0 = j6c.v0(null, j6c.xi, false);
        float M3 = cm.M(this.L == null ? 25.0f : 32.0f);
        b();
        int i2 = j6c.A6;
        int v02 = j6c.v0(null, i2, false);
        TextPaint textPaint2 = this.N;
        textPaint2.setColor(v02);
        int v03 = j6c.v0(null, j6c.t6, false);
        TextPaint textPaint3 = this.R;
        textPaint3.setColor(v03);
        float a = a();
        float f8 = this.x;
        float textSize = ((textPaint2.getTextSize() * (this.y - f8)) / cm.M(16.0f)) + f8;
        int M4 = this.h != null ? cm.M(26.0f) : 0;
        i14 i14Var = this.n;
        hn hnVar = this.f;
        if (i14Var != null) {
            if (!i14Var.a()) {
                textPaint = textPaint2;
                postInvalidateDelayed(50L);
                if (this.h == null) {
                    int M5 = cm.M(20.0f);
                    int y = z2 ? ny6.y(21.0f, getWidth(), M5) : cm.M(21.0f);
                    float f9 = M5 / 2.0f;
                    int round = Math.round(this.x - f9);
                    f = M3;
                    f2 = a;
                    if (this.e != null) {
                        f6 = 1.0f;
                        f7 = hnVar.e(false, 1.0f);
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
                        canvas.scale(f11, f11, y + f9, round + f9);
                        i = M5;
                        this.e.setBounds(y, round, y + M5, round + i);
                        this.e.setAlpha((int) (f11 * 255.0f));
                        this.e.draw(canvas);
                        this.e.setAlpha(v18.d4);
                        canvas.restore();
                    }
                    canvas.save();
                    canvas.scale(f7, f7, y + f9, round + f9);
                    this.h.setBounds(y, round, y + i, round + i);
                    this.h.setAlpha((int) (f7 * 255.0f));
                    this.h.draw(canvas);
                    this.h.setAlpha(v18.d4);
                    canvas.restore();
                    if (!this.h.a()) {
                        postInvalidateDelayed(100L);
                    }
                } else {
                    f = M3;
                    f2 = a;
                    z = z2;
                }
                canvas.drawText(this.b, !z ? ny6.y(21.0f, getWidth(), M4) - f2 : cm.M(21.0f) + M4, textSize, textPaint);
                if (this.y0 != null) {
                    Drawable drawable = this.c;
                    if (drawable == null) {
                        drawable = getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
                        this.c = drawable;
                    }
                    drawable.setColorFilter(new PorterDuffColorFilter(j6c.v0(null, i2, false), PorterDuff.Mode.MULTIPLY));
                    float y2 = z ? (ny6.y(21.0f, getWidth(), M4) - f2) - cm.M(11.0f) : cm.M(21.0f) + M4 + f2 + cm.M(11.0f);
                    int M6 = cm.M(16.0f);
                    float f12 = M6 / 2.0f;
                    float f13 = y2 - f12;
                    this.c.setBounds(Math.round(f13), Math.round(this.x - f12), Math.round(f13) + M6, Math.round(this.x - f12) + M6);
                    this.c.draw(canvas);
                }
                float M7 = cm.M(!d() ? 130.0f : 64.0f);
                int color = textPaint3.getColor();
                kr4 kr4Var = this.S;
                kr4Var.u(color);
                int floor = (int) Math.floor(this.H);
                if (z) {
                    f3 = 21.0f;
                    M = cm.M(21.0f);
                } else {
                    M = M7;
                    f3 = 21.0f;
                }
                float f14 = floor;
                kr4Var.o(M, f14, !z ? getWidth() - cm.M(f3) : getWidth() - M7, cm.M(24.0f) + floor);
                canvas.save();
                canvas.translate(0.0f, this.H - f14);
                kr4Var.draw(canvas);
                canvas.restore();
                d = this.e0.d(!d());
                float d2 = this.f0.d(!this.r0 || e() || (!d() && this.v0));
                float e = this.d0.e(false, this.w0);
                float d3 = this.g0.d(this.l0 == 0);
                this.M.setAlpha(d);
                if (d >= 1.0f) {
                    String str = this.W;
                    TextPaint textPaint4 = this.Q;
                    float measureText = textPaint4.measureText(str);
                    float M8 = cm.M(30.0f);
                    float U1 = cm.U1(cm.M(28.0f) + measureText, M8, d2);
                    float M9 = z ? cm.M(17.0f) + U1 : getWidth() - cm.M(17.0f);
                    float f15 = M8 / 2.0f;
                    RectF rectF = this.b0;
                    rectF.set(M9 - U1, f - f15, M9, f + f15);
                    float f16 = 1.0f - (d * d);
                    float a2 = this.m0.a(0.08f) * (1.0f - d);
                    canvas.save();
                    canvas.scale(a2, a2, rectF.centerX(), rectF.centerY());
                    int p1 = j6c.p1(f16, v0);
                    Paint paint = this.P;
                    paint.setColor(p1);
                    canvas.drawRoundRect(rectF, f15, f15, paint);
                    int v04 = j6c.v0(null, j6c.Bi, false);
                    canvas.save();
                    this.c0.rewind();
                    this.c0.addRoundRect(rectF, f15, f15, Path.Direction.CW);
                    canvas.clipPath(this.c0);
                    float M10 = cm.M(16.0f);
                    if (d2 < 1.0f) {
                        textPaint4.setColor(j6c.p1((1.0f - d2) * f16, v04));
                        canvas.save();
                        canvas.translate(0.0f, (-d2) * M10);
                        canvas.scale(1.0f, 1.0f - (0.4f * d2), rectF.centerX(), rectF.centerY());
                        canvas.drawText(this.W, rectF.centerX() - (measureText / 2.0f), rectF.centerY() + cm.M(5.0f), textPaint4);
                        canvas.restore();
                    }
                    if (d2 > 0.0f) {
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (this.o0 != 0) {
                            this.n0 = (((uptimeMillis - r13) * 0.36f) + this.n0) % 360.0f;
                        }
                        this.o0 = uptimeMillis;
                        float M11 = cm.M(8.0f);
                        float z3 = nk4.z(1.0f, d2, M10, rectF.centerY());
                        float centerX = rectF.centerX() - M11;
                        float f17 = z3 - M11;
                        float centerX2 = rectF.centerX() + M11;
                        float f18 = z3 + M11;
                        RectF rectF2 = this.a0;
                        rectF2.set(centerX, f17, centerX2, f18);
                        if (d3 < 1.0f) {
                            canvas.save();
                            float f19 = 1.0f - (d3 * 0.5f);
                            canvas.scale(f19, f19, rectF2.centerX(), rectF2.centerY());
                            int p12 = j6c.p1((1.0f - d3) * d2 * f16, v04);
                            Paint paint2 = this.O;
                            paint2.setColor(p12);
                            canvas.drawArc(rectF2, this.n0 - 90.0f, Math.max(0.1f, Math.min(0.9f, e)) * 360.0f, false, paint2);
                            canvas.restore();
                        }
                        if (d3 > 0.0f) {
                            float centerX3 = rectF.centerX();
                            float centerY = rectF.centerY();
                            this.h0.rewind();
                            this.h0.moveTo(centerX3 - cm.M(5.5f), cm.M(0.5f) + centerY);
                            this.h0.lineTo(centerX3 - cm.M(1.75f), cm.M(4.25f) + centerY);
                            this.h0.lineTo(centerX3 + cm.M(5.75f), centerY - cm.M(3.75f));
                            Path path = this.h0;
                            PathMeasure pathMeasure = this.i0;
                            pathMeasure.setPath(path, false);
                            this.j0.rewind();
                            pathMeasure.getSegment(0.0f, pathMeasure.getLength() * d3, this.j0, true);
                            Paint.Style style = Paint.Style.STROKE;
                            Paint paint3 = this.k0;
                            fr1.r(paint3, style, 2.33f);
                            paint3.setStrokeCap(Paint.Cap.ROUND);
                            paint3.setStrokeJoin(Paint.Join.ROUND);
                            paint3.setColor(j6c.p1(f16, v04));
                            canvas.drawPath(this.j0, paint3);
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
                    M2 = cm.M(21.0f);
                }
                float height = getHeight() - 1;
                int width = getWidth();
                if (z) {
                    width -= cm.M(f5);
                }
                canvas.drawLine(M2, height, width, getHeight() - 1, j6c.h0);
                return;
            }
            this.e = this.h;
            hnVar.e(true, 0.0f);
            this.h = this.n;
            this.n = null;
        }
        textPaint = textPaint2;
        if (this.h == null) {
        }
        canvas.drawText(this.b, !z ? ny6.y(21.0f, getWidth(), M4) - f2 : cm.M(21.0f) + M4, textSize, textPaint);
        if (this.y0 != null) {
        }
        float M72 = cm.M(!d() ? 130.0f : 64.0f);
        int color2 = textPaint3.getColor();
        kr4 kr4Var2 = this.S;
        kr4Var2.u(color2);
        int floor2 = (int) Math.floor(this.H);
        if (z) {
        }
        float f142 = floor2;
        kr4Var2.o(M, f142, !z ? getWidth() - cm.M(f3) : getWidth() - M72, cm.M(24.0f) + floor2);
        canvas.save();
        canvas.translate(0.0f, this.H - f142);
        kr4Var2.draw(canvas);
        canvas.restore();
        d = this.e0.d(!d());
        float d22 = this.f0.d(!this.r0 || e() || (!d() && this.v0));
        float e2 = this.d0.e(false, this.w0);
        float d32 = this.g0.d(this.l0 == 0);
        this.M.setAlpha(d);
        if (d >= 1.0f) {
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
            sb.append(on6.a0(null, null, 2131744866, Integer.valueOf(Math.round(this.w0 * 100.0f))));
        } else if (!this.p0) {
            sb.append(", ");
            sb.append(on6.M0(this.q0 ? 2131744843 : 2131744865, null));
        } else if (this.s0) {
            sb.append(", ");
            sb.append(on6.M0(2131744864, null));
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
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_speech_variants, on6.M0(2131744863, null)));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        super.onLayout(z, i, i2, i3, i4);
        View view = this.y0;
        if (view != null) {
            b();
            int a = (int) (a() + cm.M(18.0f));
            int M2 = cm.M(34.0f);
            int round = Math.round(this.x - (M2 / 2.0f));
            if (on6.a0) {
                M = ((getWidth() - cm.M(21.0f)) - (this.h != null ? cm.M(26.0f) : 0)) - a;
            } else {
                M = cm.M(21.0f) + (this.h != null ? cm.M(26.0f) : 0);
            }
            view.layout(M - cm.M(6.0f), round, cm.M(6.0f) + M + a, M2 + round);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(this.L == null ? 50.0f : 64.0f) + (this.K ? 1 : 0), TLObject.FLAG_30));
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
        v61 v61Var = this.m0;
        if (action == 1) {
            float x = motionEvent.getX();
            if (this.y0 != null && this.z0 != null && x >= r5.getLeft() - cm.M(8.0f)) {
                if (x <= cm.M(8.0f) + r5.getRight() && !v61Var.i) {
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
            v61Var.c(z);
        } else {
            if (action != 2) {
                if (action == 1 || action == 3) {
                    boolean z2 = v61Var.i;
                    v61Var.c(false);
                    if (z2) {
                        if (action == 1) {
                            performHapticFeedback(3);
                            c();
                            return true;
                        }
                    }
                }
                return v61Var.i || super.onTouchEvent(motionEvent);
            }
            if (v61Var.i && !rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                v61Var.c(false);
            }
        }
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        gka gkaVar;
        if (i == R.id.acc_action_speech_update && this.s0) {
            c();
            return true;
        }
        if (i != R.id.acc_action_speech_variants || this.y0 == null || (gkaVar = this.z0) == null) {
            return super.performAccessibilityAction(i, bundle);
        }
        gkaVar.run();
        return true;
    }
}
