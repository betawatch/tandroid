// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class iwa extends FrameLayout {
    public final ym4 E;
    public final String F;
    public final String G;
    public final String H;
    public String I;
    public final RectF J;
    public final RectF K;
    private final Path L;
    public final zm M;
    public final zm N;
    public final zm O;
    public final zm P;
    private final Path Q;
    public final PathMeasure R;
    private final Path S;
    public final Paint T;
    public long U;
    public final z51 V;
    public float W;
    public final String a;
    public long a0;
    public String b;
    public boolean b0;
    public Drawable c;
    public boolean c0;
    public final boolean d;
    public boolean d0;
    public String e;
    public boolean e0;
    public boolean f;
    public boolean f0;
    public boolean g0;
    public final so3 h;
    public boolean h0;
    public float i0;
    public final String[] j0;
    public final View k0;
    public b4a l0;
    public fwa m0;
    public final ii2 n;
    public final TextPaint r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public iwa(Context context, String str, String str2, boolean z, boolean z2) {
        super(context);
        Paint paint = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.r = textPaint;
        Paint paint2 = new Paint(1);
        this.s = paint2;
        this.w = new Paint(1);
        TextPaint textPaint2 = new TextPaint(1);
        this.x = textPaint2;
        this.y = new TextPaint(1);
        ym4 ym4Var = new ym4(this, (byte) 2);
        this.E = ym4Var;
        n63 n63Var = n63.h;
        zm zmVar = new zm(this, 0L, 320L, n63Var);
        String M0 = fg6.M0(2131744928, null);
        this.F = M0;
        this.G = fg6.M0(2131744884, null);
        this.H = fg6.M0(2131744871, null);
        this.I = M0;
        this.J = new RectF();
        this.K = new RectF();
        this.L = new Path();
        zm zmVar2 = new zm(this, 0L, 300L, n63Var);
        this.M = zmVar2;
        zm zmVar3 = new zm(this, 0L, 420L, n63Var);
        this.N = zmVar3;
        zm zmVar4 = new zm(this, 0L, 420L, n63Var);
        this.O = zmVar4;
        this.P = new zm(this, 0L, 380L, n63Var);
        this.Q = new Path();
        this.R = new PathMeasure();
        this.S = new Path();
        this.T = new Paint(1);
        this.V = new z51(this);
        setWillNotDraw(false);
        this.a = str;
        this.b = str2;
        this.d = z;
        this.f = z2;
        so3 V = str != null ? DictationAsr.V(str) : null;
        this.h = V;
        String[] d = V != null ? V.d(str) : new String[0];
        this.j0 = d;
        if (d.length > 1) {
            View view = new View(context);
            this.k0 = view;
            addView(view, new FrameLayout.LayoutParams(0, 0));
            this.b = ip3.R(DictationAsr.v0(V, str));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(ul.O(1.66f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        }
        textPaint.setTextSize(ul.M(16.0f));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(ul.O(2.0f));
        textPaint2.setTextSize(ul.M(14.0f));
        ym4Var.w(ul.M(14.0f));
        ym4Var.m(0.3f, 400L, 6.0f, n63Var);
        ym4Var.B = 0.2f;
        ym4Var.K = true;
        ym4Var.b = fg6.a0 ? 5 : 3;
        textPaint2.setTypeface(ul.o());
        ii2 ii2Var = new ii2(26, null, context);
        this.n = ii2Var;
        ii2Var.setDrawUnchecked(false);
        ii2Var.b(-1, -1, svb.Di);
        ii2Var.setDrawBackgroundAsArc(-1);
        addView(ii2Var, n0f.d(26, 26.0f, (fg6.a0 ? 3 : 5) | 16, 20.0f, 0.0f, 20.0f, 0.0f));
        ii2Var.setImportantForAccessibility(2);
        View view2 = this.k0;
        if (view2 != null) {
            view2.setImportantForAccessibility(2);
        }
        setFocusable(true);
        e();
        zmVar2.e(true, this.i0);
        float f = 1.0f;
        zmVar.e(true, this.b0 ? 0.0f : 1.0f);
        zmVar3.e(true, c() ? 0.0f : 1.0f);
        if (!this.d0 && !d() && (c() || !this.h0)) {
            f = 0.0f;
        }
        zmVar4.e(true, f);
    }

    public final float a() {
        float M = ul.M(16.0f);
        TextPaint textPaint = this.r;
        textPaint.setTextSize(M);
        this.y.setTextSize(ul.M(14.0f));
        float measureText = textPaint.measureText(this.b);
        if (getWidth() > 0) {
            String str = this.F;
            TextPaint textPaint2 = this.x;
            float width = ((((getWidth() - ul.M(21.0f)) - (this.k0 != null ? ul.M(18.0f) : 0)) - ul.M(21.0f)) - (Math.max(Math.max(textPaint2.measureText(str), textPaint2.measureText(this.H)), textPaint2.measureText(this.G)) + ul.M(28.0f))) - ul.M(17.0f);
            if (measureText > width && width > 0.0f) {
                textPaint.setTextSize(Math.max(0.6f, width / measureText) * ul.M(16.0f));
                return textPaint.measureText(this.b);
            }
        }
        return measureText;
    }

    public final void b() {
        if (this.d0) {
            return;
        }
        if (this.b0) {
            if (this.e0) {
                this.f0 = true;
                so3 s0 = DictationAsr.s0(this.a);
                if (s0 != null && DictationAsr.B(s0)) {
                    DictationAsr.v(s0, true);
                    Context context = a.b;
                    if (context == null) {
                        ExecutorService executorService = DictationLid.a;
                    } else {
                        DictationLid.a(context, true, true);
                    }
                }
            }
        } else if (this.c0) {
            String str = this.a;
            DictationAsr.R(str);
            if (DictationAsr.A()) {
                DictationAsr.m0(str);
            } else {
                DictationAsr.o0(str, true);
            }
        } else {
            DictationAsr.u(this.h, this.a);
        }
        fwa fwaVar = this.m0;
        if (fwaVar != null) {
            fwaVar.run();
        } else {
            e();
        }
    }

    public final boolean c() {
        return !this.b0 || this.e0 || this.d0 || d();
    }

    public final boolean d() {
        return this.U != 0 && SystemClock.uptimeMillis() - this.U < 1800;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00fd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e() {
        boolean z;
        boolean z2;
        boolean z3;
        float f;
        boolean z4;
        so3 so3Var;
        String str;
        boolean z5;
        so3 so3Var2;
        if (this.k0 != null) {
            String R = ip3.R(DictationAsr.v0(this.h, this.a));
            if (!R.equals(this.b)) {
                this.b = R;
                requestLayout();
            }
        }
        boolean z6 = this.d0;
        boolean z7 = this.b0;
        if (this.h == null) {
            this.b0 = true;
            this.c0 = true;
            this.g0 = DictationAsr.A();
        } else {
            String str2 = this.a;
            so3[] W = DictationAsr.W();
            int length = W.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                }
                so3 so3Var3 = W[i];
                if (so3Var3.c(str2) && DictationAsr.B(so3Var3)) {
                    z = true;
                    break;
                }
                i++;
            }
            this.c0 = z;
            String str3 = this.a;
            if (str3 != null) {
                so3[] W2 = DictationAsr.W();
                int length2 = W2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        break;
                    }
                    so3 so3Var4 = W2[i2];
                    if (!so3Var4.c(str3) || !DictationAsr.B(so3Var4)) {
                        i2++;
                    } else if (qh7.e1().getBoolean("tinyasr_user_lang_".concat(str3), false)) {
                        z2 = true;
                    }
                }
            }
            z2 = false;
            this.b0 = z2;
            this.g0 = z2 && !DictationAsr.A() && DictationAsr.E(this.a);
        }
        if (this.h != null) {
            boolean z8 = this.f0;
            String str4 = this.a;
            if (z8) {
                for (so3 so3Var5 : DictationAsr.W()) {
                    if (so3Var5.c(str4) && DictationAsr.C(so3Var5)) {
                        if (this.b0 || this.f0) {
                            z3 = true;
                            this.d0 = z3;
                            this.e0 = (this.b0 || z3 || DictationAsr.s0(this.a) == null) ? false : true;
                            if (c() && !this.d0) {
                                this.I = !this.b0 ? this.H : this.c0 ? this.G : this.F;
                            }
                            this.e = (this.d || (so3Var2 = this.h) == null || so3Var2.e <= 0) ? null : ul.j0(this.h.e, false, false);
                            if (this.h == null) {
                                boolean z9 = this.f0;
                                String str5 = this.a;
                                if (z9) {
                                    f = 0.0f;
                                    for (so3 so3Var6 : DictationAsr.W()) {
                                        if (so3Var6.c(str5) && DictationAsr.C(so3Var6)) {
                                            f = Math.max(f, so3Var6.n);
                                        }
                                    }
                                } else {
                                    f = DictationAsr.t0(str5);
                                }
                            } else {
                                f = 0.0f;
                            }
                            this.i0 = f;
                            if (z6 && !this.d0 && this.b0 && isAttachedToWindow()) {
                                this.U = SystemClock.uptimeMillis();
                                postDelayed(new kna(this, (byte) 10), 1820L);
                            }
                            z4 = this.d0;
                            if (z4) {
                                this.U = 0L;
                            }
                            if (z7 && !this.b0 && !z4) {
                                this.U = 0L;
                                this.h0 = false;
                                this.P.e(true, 0.0f);
                                this.O.e(true, 0.0f);
                            }
                            if (!this.d0 || d()) {
                                this.h0 = true;
                            } else if (c()) {
                                this.h0 = false;
                            }
                            this.n.a(this.g0, (isAttachedToWindow() || d()) ? false : true);
                            so3Var = this.h;
                            if (so3Var != null) {
                                if (this.d0) {
                                    str = fg6.a0(null, null, 2131744917, Integer.valueOf(Math.round(this.i0 * 100.0f)));
                                } else if (this.b0 || this.c0) {
                                    str = fg6.M0(2131744918, null);
                                } else if (so3Var.e > 0) {
                                    str = ul.j0(this.h.e, false, false);
                                }
                                ym4 ym4Var = this.E;
                                if (str == null) {
                                    str = "";
                                }
                                ym4Var.t(str, (isAttachedToWindow() || fg6.a0) ? false : true, true);
                                if (z6 && !this.d0 && this.b0 && isAttachedToWindow() && ul.C1()) {
                                    announceForAccessibility(fg6.a0(null, null, 2131744942, this.b));
                                }
                                z5 = this.b0;
                                if (z5 != (getBackground() != null)) {
                                    setBackground(z5 ? svb.M0(false) : null);
                                }
                                invalidate();
                            }
                            str = null;
                            ym4 ym4Var2 = this.E;
                            if (str == null) {
                            }
                            ym4Var2.t(str, (isAttachedToWindow() || fg6.a0) ? false : true, true);
                            if (z6) {
                                announceForAccessibility(fg6.a0(null, null, 2131744942, this.b));
                            }
                            z5 = this.b0;
                            if (z5 != (getBackground() != null)) {
                            }
                            invalidate();
                        }
                        z3 = false;
                        this.d0 = z3;
                        this.e0 = (this.b0 || z3 || DictationAsr.s0(this.a) == null) ? false : true;
                        if (c()) {
                            this.I = !this.b0 ? this.H : this.c0 ? this.G : this.F;
                        }
                        this.e = (this.d || (so3Var2 = this.h) == null || so3Var2.e <= 0) ? null : ul.j0(this.h.e, false, false);
                        if (this.h == null) {
                        }
                        this.i0 = f;
                        if (z6) {
                            this.U = SystemClock.uptimeMillis();
                            postDelayed(new kna(this, (byte) 10), 1820L);
                        }
                        z4 = this.d0;
                        if (z4) {
                        }
                        if (z7) {
                            this.U = 0L;
                            this.h0 = false;
                            this.P.e(true, 0.0f);
                            this.O.e(true, 0.0f);
                        }
                        if (this.d0) {
                        }
                        this.h0 = true;
                        this.n.a(this.g0, (isAttachedToWindow() || d()) ? false : true);
                        so3Var = this.h;
                        if (so3Var != null) {
                        }
                        str = null;
                        ym4 ym4Var22 = this.E;
                        if (str == null) {
                        }
                        ym4Var22.t(str, (isAttachedToWindow() || fg6.a0) ? false : true, true);
                        if (z6) {
                        }
                        z5 = this.b0;
                        if (z5 != (getBackground() != null)) {
                        }
                        invalidate();
                    }
                }
            } else if (str4 != null) {
                for (so3 so3Var7 : DictationAsr.W()) {
                    if (so3Var7.c(str4) && DictationAsr.C(so3Var7)) {
                        synchronized (so3Var7.p) {
                            if (so3Var7.p.contains(str4)) {
                            }
                        }
                        if (this.b0) {
                        }
                        z3 = true;
                        this.d0 = z3;
                        this.e0 = (this.b0 || z3 || DictationAsr.s0(this.a) == null) ? false : true;
                        if (c()) {
                        }
                        this.e = (this.d || (so3Var2 = this.h) == null || so3Var2.e <= 0) ? null : ul.j0(this.h.e, false, false);
                        if (this.h == null) {
                        }
                        this.i0 = f;
                        if (z6) {
                        }
                        z4 = this.d0;
                        if (z4) {
                        }
                        if (z7) {
                        }
                        if (this.d0) {
                        }
                        this.h0 = true;
                        this.n.a(this.g0, (isAttachedToWindow() || d()) ? false : true);
                        so3Var = this.h;
                        if (so3Var != null) {
                        }
                        str = null;
                        ym4 ym4Var222 = this.E;
                        if (str == null) {
                        }
                        ym4Var222.t(str, (isAttachedToWindow() || fg6.a0) ? false : true, true);
                        if (z6) {
                        }
                        z5 = this.b0;
                        if (z5 != (getBackground() != null)) {
                        }
                        invalidate();
                    }
                }
            }
        }
        this.f0 = false;
        z3 = false;
        this.d0 = z3;
        this.e0 = (this.b0 || z3 || DictationAsr.s0(this.a) == null) ? false : true;
        if (c()) {
        }
        this.e = (this.d || (so3Var2 = this.h) == null || so3Var2.e <= 0) ? null : ul.j0(this.h.e, false, false);
        if (this.h == null) {
        }
        this.i0 = f;
        if (z6) {
        }
        z4 = this.d0;
        if (z4) {
        }
        if (z7) {
        }
        if (this.d0) {
        }
        this.h0 = true;
        this.n.a(this.g0, (isAttachedToWindow() || d()) ? false : true);
        so3Var = this.h;
        if (so3Var != null) {
        }
        str = null;
        ym4 ym4Var2222 = this.E;
        if (str == null) {
        }
        ym4Var2222.t(str, (isAttachedToWindow() || fg6.a0) ? false : true, true);
        if (z6) {
        }
        z5 = this.b0;
        if (z5 != (getBackground() != null)) {
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float M;
        float f;
        float f2;
        float M2;
        boolean z;
        float f3;
        int i;
        boolean z2 = fg6.a0;
        int x0 = svb.x0(null, svb.Di, false);
        if (this.h == null) {
            f = 25.0f;
            M = ul.M(25.0f);
        } else {
            M = ul.M(32.0f);
            f = 21.5f;
        }
        float M3 = ul.M(f);
        int i2 = svb.G6;
        int x02 = svb.x0(null, i2, false);
        TextPaint textPaint = this.r;
        textPaint.setColor(x02);
        int x03 = svb.x0(null, svb.z6, false);
        TextPaint textPaint2 = this.y;
        textPaint2.setColor(x03);
        float a = a();
        float textSize = ((textPaint.getTextSize() * ul.M(5.5f)) / ul.M(16.0f)) + M3;
        String str = this.b;
        if (z2) {
            f2 = 5.5f;
            M2 = (getWidth() - ul.M(21.0f)) - a;
        } else {
            f2 = 5.5f;
            M2 = ul.M(21.0f);
        }
        canvas.drawText(str, M2, textSize, textPaint);
        if (this.k0 != null) {
            Drawable drawable = this.c;
            if (drawable == null) {
                drawable = getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
                this.c = drawable;
            }
            drawable.setColorFilter(new PorterDuffColorFilter(svb.x0(null, i2, false), PorterDuff.Mode.MULTIPLY));
            float width = z2 ? ((getWidth() - ul.M(21.0f)) - a) - ul.M(11.0f) : ul.M(21.0f) + a + ul.M(11.0f);
            int M4 = ul.M(16.0f);
            float f4 = M4 / 2.0f;
            float f5 = width - f4;
            float f6 = M3 - f4;
            this.c.setBounds(Math.round(f5), Math.round(f6), Math.round(f5) + M4, Math.round(f6) + M4);
            this.c.draw(canvas);
        }
        float M5 = ul.M(c() ? 130.0f : 64.0f);
        int color = textPaint2.getColor();
        ym4 ym4Var = this.E;
        ym4Var.u(color);
        ym4Var.o(z2 ? M5 : ul.M(21.0f), ul.M(43.0f) - ul.M(12.0f), z2 ? getWidth() - ul.M(21.0f) : getWidth() - M5, ul.M(12.0f) + ul.M(43.0f));
        ym4Var.draw(canvas);
        float d = this.N.d(!c());
        float d2 = this.O.d(this.d0 || d() || (!c() && this.h0));
        float e = this.M.e(false, this.i0);
        float d3 = this.P.d(this.U != 0);
        this.n.setAlpha(d);
        if (d < 1.0f) {
            String str2 = this.I;
            TextPaint textPaint3 = this.x;
            float measureText = textPaint3.measureText(str2);
            float M6 = ul.M(30.0f);
            float T1 = ul.T1(ul.M(28.0f) + measureText, M6, d2);
            float M7 = z2 ? ul.M(17.0f) + T1 : getWidth() - ul.M(17.0f);
            float f7 = M6 / 2.0f;
            RectF rectF = this.K;
            rectF.set(M7 - T1, M - f7, M7, M + f7);
            float f8 = 1.0f - (d * d);
            float a2 = this.V.a(0.08f) * (1.0f - d);
            canvas.save();
            canvas.scale(a2, a2, rectF.centerX(), rectF.centerY());
            int r1 = svb.r1(f8, x0);
            Paint paint = this.w;
            paint.setColor(r1);
            canvas.drawRoundRect(rectF, f7, f7, paint);
            int x04 = svb.x0(null, svb.Hi, false);
            canvas.save();
            this.L.rewind();
            this.L.addRoundRect(rectF, f7, f7, Path.Direction.CW);
            canvas.clipPath(this.L);
            float M8 = ul.M(16.0f);
            if (d2 < 1.0f) {
                textPaint3.setColor(svb.r1((1.0f - d2) * f8, x04));
                canvas.save();
                canvas.translate(0.0f, (-d2) * M8);
                z = z2;
                canvas.scale(1.0f, 1.0f - (0.4f * d2), rectF.centerX(), rectF.centerY());
                canvas.drawText(this.I, rectF.centerX() - (measureText / 2.0f), rectF.centerY() + ul.M(5.0f), textPaint3);
                canvas.restore();
            } else {
                z = z2;
            }
            int i3 = (d2 > 0.0f ? 1 : (d2 == 0.0f ? 0 : -1));
            if (i3 > 0) {
                long uptimeMillis = SystemClock.uptimeMillis();
                i = i3;
                if (this.a0 != 0) {
                    this.W = (((uptimeMillis - r7) * 0.36f) + this.W) % 360.0f;
                }
                this.a0 = uptimeMillis;
                float M9 = ul.M(8.0f);
                float A = xg4.A(1.0f, d2, M8, rectF.centerY());
                float centerX = rectF.centerX() - M9;
                float f9 = A - M9;
                float centerX2 = rectF.centerX() + M9;
                float f10 = A + M9;
                RectF rectF2 = this.J;
                rectF2.set(centerX, f9, centerX2, f10);
                if (d3 < 1.0f) {
                    canvas.save();
                    float f11 = 1.0f - (d3 * 0.5f);
                    canvas.scale(f11, f11, rectF2.centerX(), rectF2.centerY());
                    int r12 = svb.r1((1.0f - d3) * d2 * f8, x04);
                    Paint paint2 = this.s;
                    paint2.setColor(r12);
                    canvas.drawArc(rectF2, this.W - 90.0f, Math.max(0.1f, Math.min(0.9f, e)) * 360.0f, false, paint2);
                    canvas.restore();
                }
                if (d3 > 0.0f) {
                    float centerX3 = rectF.centerX();
                    float centerY = rectF.centerY();
                    this.Q.rewind();
                    this.Q.moveTo(centerX3 - ul.M(f2), ul.M(0.5f) + centerY);
                    this.Q.lineTo(centerX3 - ul.M(1.75f), ul.M(4.25f) + centerY);
                    this.Q.lineTo(centerX3 + ul.M(5.75f), centerY - ul.M(3.75f));
                    Path path = this.Q;
                    PathMeasure pathMeasure = this.R;
                    pathMeasure.setPath(path, false);
                    this.S.rewind();
                    pathMeasure.getSegment(0.0f, pathMeasure.getLength() * d3, this.S, true);
                    Paint.Style style = Paint.Style.STROKE;
                    Paint paint3 = this.T;
                    paint3.setStyle(style);
                    paint3.setStrokeWidth(ul.O(2.33f));
                    paint3.setStrokeCap(Paint.Cap.ROUND);
                    paint3.setStrokeJoin(Paint.Join.ROUND);
                    paint3.setColor(svb.r1(f8, x04));
                    canvas.drawPath(this.S, paint3);
                }
            } else {
                i = i3;
            }
            canvas.restore();
            canvas.restore();
            f3 = 0.0f;
            if (i > 0 || d > 0.0f || d3 > 0.0f) {
                invalidate();
            }
        } else {
            z = z2;
            f3 = 0.0f;
            this.a0 = 0L;
        }
        if (this.f) {
            float M10 = z ? f3 : ul.M(21.0f);
            float height = getHeight() - 1;
            int width2 = getWidth();
            if (z) {
                width2 -= ul.M(21.0f);
            }
            canvas.drawLine(M10, height, width2, getHeight() - 1, svb.j0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder(this.b);
        if (this.e != null && !this.c0) {
            sb.append(", ");
            sb.append(this.e);
        }
        boolean z = false;
        if (this.d0) {
            sb.append(", ");
            sb.append(fg6.a0(null, null, 2131744941, Integer.valueOf(Math.round(this.i0 * 100.0f))));
        } else if (!this.b0) {
            sb.append(", ");
            sb.append(fg6.M0(this.c0 ? 2131744918 : 2131744940, null));
        } else if (this.e0) {
            sb.append(", ");
            sb.append(fg6.M0(2131744939, null));
        }
        accessibilityNodeInfo.setText(sb);
        accessibilityNodeInfo.setClassName(this.b0 ? "android.widget.CheckBox" : "android.widget.Button");
        accessibilityNodeInfo.setCheckable(this.b0);
        if (this.b0 && this.g0) {
            z = true;
        }
        accessibilityNodeInfo.setChecked(z);
        if (!this.b0 && !this.d0) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, this.c0 ? this.G : this.F));
        }
        if (this.e0) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_speech_update, this.H));
        }
        if (this.k0 == null || this.l0 == null) {
            return;
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_speech_variants, fg6.M0(2131744938, null)));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        View view = this.k0;
        if (view != null) {
            int a = (int) (a() + ul.M(18.0f));
            int M = ul.M(34.0f);
            int round = Math.round(ul.M(this.h == null ? 25.0f : 21.5f) - (M / 2.0f));
            int x = fg6.a0 ? ez6.x(21.0f, getWidth(), a) : ul.M(21.0f);
            view.layout(x - ul.M(6.0f), round, ul.M(6.0f) + x + a, M + round);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(this.h == null ? 50.0f : 64.0f) + (this.f ? 1 : 0), TLObject.FLAG_30));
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
        z51 z51Var = this.V;
        if (action == 1) {
            float x = motionEvent.getX();
            if (this.k0 != null && this.l0 != null && x >= r5.getLeft() - ul.M(8.0f)) {
                if (x <= ul.M(8.0f) + r5.getRight() && !z51Var.i) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.setAction(3);
                    super.onTouchEvent(obtain);
                    obtain.recycle();
                    this.l0.run();
                    return true;
                }
            }
        }
        RectF rectF = this.K;
        if (action == 0) {
            boolean z = c() && !this.d0 && rectF.contains(motionEvent.getX(), motionEvent.getY());
            z51Var.c(z);
        } else {
            if (action != 2) {
                if (action == 1 || action == 3) {
                    boolean z2 = z51Var.i;
                    z51Var.c(false);
                    if (z2) {
                        if (action == 1) {
                            performHapticFeedback(3);
                            b();
                            return true;
                        }
                    }
                }
                return z51Var.i || super.onTouchEvent(motionEvent);
            }
            if (z51Var.i && !rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                z51Var.c(false);
            }
        }
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        b4a b4aVar;
        if (i == R.id.acc_action_speech_update && this.e0) {
            b();
            return true;
        }
        if (i != R.id.acc_action_speech_variants || this.k0 == null || (b4aVar = this.l0) == null) {
            return super.performAccessibilityAction(i, bundle);
        }
        b4aVar.run();
        return true;
    }
}
