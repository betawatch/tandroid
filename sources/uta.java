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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class uta extends FrameLayout {
    public final sl4 E;
    public final String F;
    public final String G;
    public String H;
    public final RectF I;
    public final RectF J;
    private final Path K;
    public final lm L;
    public final lm M;
    public final lm N;
    public final lm O;
    private final Path P;
    public final PathMeasure Q;
    private final Path R;
    public final Paint S;
    public long T;
    public final h51 U;
    public float V;
    public long W;
    public final String a;
    public boolean a0;
    public String b;
    public boolean b0;
    public Drawable c;
    public boolean c0;
    public final boolean d;
    public boolean d0;
    public String e;
    public boolean e0;
    public boolean f;
    public float f0;
    public final String[] g0;
    public final sn3 h;
    public final View h0;
    public vba i0;
    public final qh2 n;
    public final TextPaint r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public uta(Context context, String str, String str2, boolean z, boolean z2) {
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
        sl4 sl4Var = new sl4(this);
        this.E = sl4Var;
        q53 q53Var = q53.h;
        lm lmVar = new lm(this, 0L, 320L, q53Var);
        String M0 = ue6.M0(2131744973, null);
        this.F = M0;
        this.G = ue6.M0(2131744919, null);
        this.H = M0;
        this.I = new RectF();
        this.J = new RectF();
        this.K = new Path();
        lm lmVar2 = new lm(this, 0L, 300L, q53Var);
        this.L = lmVar2;
        lm lmVar3 = new lm(this, 0L, 420L, q53Var);
        this.M = lmVar3;
        lm lmVar4 = new lm(this, 0L, 420L, q53Var);
        this.N = lmVar4;
        this.O = new lm(this, 0L, 380L, q53Var);
        this.P = new Path();
        this.Q = new PathMeasure();
        this.R = new Path();
        this.S = new Paint(1);
        this.U = new h51(this);
        setWillNotDraw(false);
        this.a = str;
        this.b = str2;
        this.d = z;
        this.f = z2;
        sn3 N = str != null ? DictationAsr.N(str) : null;
        this.h = N;
        String[] d = N != null ? N.d(str) : new String[0];
        this.g0 = d;
        if (d.length > 1) {
            View view = new View(context);
            this.h0 = view;
            addView(view, new FrameLayout.LayoutParams(0, 0));
            this.b = ho3.R(DictationAsr.j0(N, str));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(gl.O(1.66f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        }
        textPaint.setTextSize(gl.M(16.0f));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(gl.O(2.0f));
        textPaint2.setTextSize(gl.M(14.0f));
        sl4Var.w(gl.M(14.0f));
        sl4Var.m(0.3f, 400L, 6.0f, q53Var);
        sl4Var.B = 0.2f;
        sl4Var.K = true;
        sl4Var.b = ue6.a0 ? 5 : 3;
        textPaint2.setTypeface(gl.o());
        qh2 qh2Var = new qh2(26, null, context);
        this.n = qh2Var;
        qh2Var.setDrawUnchecked(false);
        qh2Var.b(-1, -1, etb.Fi);
        qh2Var.setDrawBackgroundAsArc(-1);
        addView(qh2Var, vxe.d(26, 26.0f, (ue6.a0 ? 3 : 5) | 16, 20.0f, 0.0f, 20.0f, 0.0f));
        qh2Var.setImportantForAccessibility(2);
        View view2 = this.h0;
        if (view2 != null) {
            view2.setImportantForAccessibility(2);
        }
        setFocusable(true);
        e();
        lmVar2.e(true, this.f0);
        float f = 1.0f;
        lmVar.e(true, this.a0 ? 0.0f : 1.0f);
        lmVar3.e(true, c() ? 0.0f : 1.0f);
        if (!this.b0 && !d() && c()) {
            f = 0.0f;
        }
        lmVar4.e(true, f);
    }

    public final float a() {
        float M = gl.M(16.0f);
        TextPaint textPaint = this.r;
        textPaint.setTextSize(M);
        this.y.setTextSize(gl.M(14.0f));
        float measureText = textPaint.measureText(this.b);
        if (getWidth() > 0) {
            String str = this.F;
            TextPaint textPaint2 = this.x;
            float width = ((((getWidth() - gl.M(21.0f)) - (this.h0 != null ? gl.M(18.0f) : 0)) - gl.M(21.0f)) - (Math.max(textPaint2.measureText(str), textPaint2.measureText(this.G)) + gl.M(28.0f))) - gl.M(17.0f);
            if (measureText > width && width > 0.0f) {
                textPaint.setTextSize(Math.max(0.6f, width / measureText) * gl.M(16.0f));
                return textPaint.measureText(this.b);
            }
        }
        return measureText;
    }

    public final void b() {
        if (this.b0) {
            return;
        }
        if (!this.a0) {
            DictationAsr.t(this.h);
        } else if (this.c0) {
            this.d0 = true;
            sn3 h0 = DictationAsr.h0(this.a);
            if (h0 != null && DictationAsr.z(h0)) {
                DictationAsr.u(h0, true);
                Context context = a.b;
                if (context == null) {
                    ExecutorService executorService = DictationLid.a;
                } else {
                    DictationLid.a(context, true, true);
                }
            }
        }
        e();
    }

    public final boolean c() {
        return !this.a0 || this.c0 || this.b0 || d();
    }

    public final boolean d() {
        return this.T != 0 && SystemClock.uptimeMillis() - this.T < 1800;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0095 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e() {
        boolean z;
        boolean z2;
        float f;
        boolean z3;
        sn3 sn3Var;
        String str;
        boolean z4;
        sn3 sn3Var2;
        if (this.h0 != null) {
            String R = ho3.R(DictationAsr.j0(this.h, this.a));
            if (!R.equals(this.b)) {
                this.b = R;
                requestLayout();
            }
        }
        boolean z5 = this.b0;
        boolean z6 = this.a0;
        if (this.h == null) {
            this.a0 = true;
            this.e0 = DictationAsr.y();
        } else {
            String str2 = this.a;
            sn3[] O = DictationAsr.O();
            int length = O.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                }
                sn3 sn3Var3 = O[i];
                if (sn3Var3.c(str2) && DictationAsr.z(sn3Var3)) {
                    z = true;
                    break;
                }
                i++;
            }
            this.a0 = z;
            this.e0 = z && !DictationAsr.y() && DictationAsr.A(this.a);
        }
        if (this.h != null) {
            String str3 = this.a;
            for (sn3 sn3Var4 : DictationAsr.O()) {
                if (sn3Var4.c(str3) && sn3Var4.j) {
                    if (!this.a0 || this.d0) {
                        z2 = true;
                        this.b0 = z2;
                        this.c0 = (this.a0 || z2 || DictationAsr.h0(this.a) == null) ? false : true;
                        if (c() && !this.b0) {
                            this.H = !this.a0 ? this.G : this.F;
                        }
                        this.e = (this.d || (sn3Var2 = this.h) == null || sn3Var2.e <= 0) ? null : gl.j0(this.h.e, false, false);
                        if (this.h != null) {
                            String str4 = this.a;
                            f = 0.0f;
                            for (sn3 sn3Var5 : DictationAsr.O()) {
                                if (sn3Var5.c(str4) && sn3Var5.j) {
                                    f = Math.max(f, sn3Var5.k);
                                }
                            }
                        } else {
                            f = 0.0f;
                        }
                        this.f0 = f;
                        if (z5 && !this.b0 && this.a0 && isAttachedToWindow()) {
                            this.T = SystemClock.uptimeMillis();
                            postDelayed(new ona((Object) this, (byte) 6), 1820L);
                        }
                        z3 = this.b0;
                        if (z3) {
                            this.T = 0L;
                        }
                        if (z6 && !this.a0 && !z3) {
                            this.T = 0L;
                            this.O.e(true, 0.0f);
                            this.N.e(true, 0.0f);
                        }
                        this.n.a(this.e0, (isAttachedToWindow() || d()) ? false : true);
                        sn3Var = this.h;
                        if (sn3Var != null) {
                            if (this.b0) {
                                str = ue6.a0(null, null, 2131744962, Integer.valueOf(Math.round(this.f0 * 100.0f)));
                            } else if (this.a0) {
                                str = ue6.M0(2131744963, null);
                            } else if (sn3Var.e > 0) {
                                str = gl.j0(this.h.e, false, false);
                            }
                            sl4 sl4Var = this.E;
                            if (str == null) {
                                str = "";
                            }
                            sl4Var.t(str, (isAttachedToWindow() || ue6.a0) ? false : true, true);
                            if (z5 && !this.b0 && this.a0 && isAttachedToWindow() && gl.B1()) {
                                announceForAccessibility(ue6.a0(null, null, 2131744987, this.b));
                            }
                            z4 = this.a0;
                            if (z4 != (getBackground() != null)) {
                                setBackground(z4 ? etb.L0(false) : null);
                            }
                            invalidate();
                        }
                        str = null;
                        sl4 sl4Var2 = this.E;
                        if (str == null) {
                        }
                        sl4Var2.t(str, (isAttachedToWindow() || ue6.a0) ? false : true, true);
                        if (z5) {
                            announceForAccessibility(ue6.a0(null, null, 2131744987, this.b));
                        }
                        z4 = this.a0;
                        if (z4 != (getBackground() != null)) {
                        }
                        invalidate();
                    }
                    z2 = false;
                    this.b0 = z2;
                    this.c0 = (this.a0 || z2 || DictationAsr.h0(this.a) == null) ? false : true;
                    if (c()) {
                        this.H = !this.a0 ? this.G : this.F;
                    }
                    this.e = (this.d || (sn3Var2 = this.h) == null || sn3Var2.e <= 0) ? null : gl.j0(this.h.e, false, false);
                    if (this.h != null) {
                    }
                    this.f0 = f;
                    if (z5) {
                        this.T = SystemClock.uptimeMillis();
                        postDelayed(new ona((Object) this, (byte) 6), 1820L);
                    }
                    z3 = this.b0;
                    if (z3) {
                    }
                    if (z6) {
                        this.T = 0L;
                        this.O.e(true, 0.0f);
                        this.N.e(true, 0.0f);
                    }
                    this.n.a(this.e0, (isAttachedToWindow() || d()) ? false : true);
                    sn3Var = this.h;
                    if (sn3Var != null) {
                    }
                    str = null;
                    sl4 sl4Var22 = this.E;
                    if (str == null) {
                    }
                    sl4Var22.t(str, (isAttachedToWindow() || ue6.a0) ? false : true, true);
                    if (z5) {
                    }
                    z4 = this.a0;
                    if (z4 != (getBackground() != null)) {
                    }
                    invalidate();
                }
            }
        }
        this.d0 = false;
        z2 = false;
        this.b0 = z2;
        this.c0 = (this.a0 || z2 || DictationAsr.h0(this.a) == null) ? false : true;
        if (c()) {
        }
        this.e = (this.d || (sn3Var2 = this.h) == null || sn3Var2.e <= 0) ? null : gl.j0(this.h.e, false, false);
        if (this.h != null) {
        }
        this.f0 = f;
        if (z5) {
        }
        z3 = this.b0;
        if (z3) {
        }
        if (z6) {
        }
        this.n.a(this.e0, (isAttachedToWindow() || d()) ? false : true);
        sn3Var = this.h;
        if (sn3Var != null) {
        }
        str = null;
        sl4 sl4Var222 = this.E;
        if (str == null) {
        }
        sl4Var222.t(str, (isAttachedToWindow() || ue6.a0) ? false : true, true);
        if (z5) {
        }
        z4 = this.a0;
        if (z4 != (getBackground() != null)) {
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
        boolean z2 = ue6.a0;
        int w0 = etb.w0(null, etb.Fi, false);
        if (this.h == null) {
            f = 25.0f;
            M = gl.M(25.0f);
        } else {
            M = gl.M(32.0f);
            f = 21.5f;
        }
        float M3 = gl.M(f);
        int i2 = etb.G6;
        int w02 = etb.w0(null, i2, false);
        TextPaint textPaint = this.r;
        textPaint.setColor(w02);
        int w03 = etb.w0(null, etb.z6, false);
        TextPaint textPaint2 = this.y;
        textPaint2.setColor(w03);
        float a = a();
        float textSize = ((textPaint.getTextSize() * gl.M(5.5f)) / gl.M(16.0f)) + M3;
        String str = this.b;
        if (z2) {
            f2 = 5.5f;
            M2 = (getWidth() - gl.M(21.0f)) - a;
        } else {
            f2 = 5.5f;
            M2 = gl.M(21.0f);
        }
        canvas.drawText(str, M2, textSize, textPaint);
        if (this.h0 != null) {
            Drawable drawable = this.c;
            if (drawable == null) {
                drawable = getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
                this.c = drawable;
            }
            drawable.setColorFilter(new PorterDuffColorFilter(etb.w0(null, i2, false), PorterDuff.Mode.MULTIPLY));
            float width = z2 ? ((getWidth() - gl.M(21.0f)) - a) - gl.M(11.0f) : gl.M(21.0f) + a + gl.M(11.0f);
            int M4 = gl.M(16.0f);
            float f4 = M4 / 2.0f;
            float f5 = width - f4;
            float f6 = M3 - f4;
            this.c.setBounds(Math.round(f5), Math.round(f6), Math.round(f5) + M4, Math.round(f6) + M4);
            this.c.draw(canvas);
        }
        float M5 = gl.M(c() ? 130.0f : 64.0f);
        int color = textPaint2.getColor();
        sl4 sl4Var = this.E;
        sl4Var.u(color);
        sl4Var.o(z2 ? M5 : gl.M(21.0f), gl.M(43.0f) - gl.M(12.0f), z2 ? getWidth() - gl.M(21.0f) : getWidth() - M5, gl.M(12.0f) + gl.M(43.0f));
        sl4Var.draw(canvas);
        float d = this.M.d(!c());
        float d2 = this.N.d(this.b0 || d() || !c());
        float e = this.L.e(false, this.f0);
        float d3 = this.O.d(this.T != 0);
        this.n.setAlpha(d);
        if (d < 1.0f) {
            String str2 = this.H;
            TextPaint textPaint3 = this.x;
            float measureText = textPaint3.measureText(str2);
            float M6 = gl.M(30.0f);
            float S1 = gl.S1(gl.M(28.0f) + measureText, M6, d2);
            float M7 = z2 ? gl.M(17.0f) + S1 : getWidth() - gl.M(17.0f);
            float f7 = M6 / 2.0f;
            RectF rectF = this.J;
            rectF.set(M7 - S1, M - f7, M7, M + f7);
            float f8 = 1.0f - (d * d);
            float a2 = this.U.a(0.08f) * (1.0f - d);
            canvas.save();
            canvas.scale(a2, a2, rectF.centerX(), rectF.centerY());
            int p1 = etb.p1(f8, w0);
            Paint paint = this.w;
            paint.setColor(p1);
            canvas.drawRoundRect(rectF, f7, f7, paint);
            int w04 = etb.w0(null, etb.Ji, false);
            canvas.save();
            this.K.rewind();
            this.K.addRoundRect(rectF, f7, f7, Path.Direction.CW);
            canvas.clipPath(this.K);
            float M8 = gl.M(16.0f);
            if (d2 < 1.0f) {
                textPaint3.setColor(etb.p1((1.0f - d2) * f8, w04));
                canvas.save();
                canvas.translate(0.0f, (-d2) * M8);
                z = z2;
                canvas.scale(1.0f, 1.0f - (0.4f * d2), rectF.centerX(), rectF.centerY());
                canvas.drawText(this.H, rectF.centerX() - (measureText / 2.0f), rectF.centerY() + gl.M(5.0f), textPaint3);
                canvas.restore();
            } else {
                z = z2;
            }
            int i3 = (d2 > 0.0f ? 1 : (d2 == 0.0f ? 0 : -1));
            if (i3 > 0) {
                long uptimeMillis = SystemClock.uptimeMillis();
                i = i3;
                if (this.W != 0) {
                    this.V = (((uptimeMillis - r7) * 0.36f) + this.V) % 360.0f;
                }
                this.W = uptimeMillis;
                float M9 = gl.M(8.0f);
                float A = nf4.A(1.0f, d2, M8, rectF.centerY());
                float centerX = rectF.centerX() - M9;
                float f9 = A - M9;
                float centerX2 = rectF.centerX() + M9;
                float f10 = A + M9;
                RectF rectF2 = this.I;
                rectF2.set(centerX, f9, centerX2, f10);
                if (d3 < 1.0f) {
                    canvas.save();
                    float f11 = 1.0f - (d3 * 0.5f);
                    canvas.scale(f11, f11, rectF2.centerX(), rectF2.centerY());
                    int p12 = etb.p1((1.0f - d3) * d2 * f8, w04);
                    Paint paint2 = this.s;
                    paint2.setColor(p12);
                    canvas.drawArc(rectF2, this.V - 90.0f, Math.max(0.1f, Math.min(0.9f, e)) * 360.0f, false, paint2);
                    canvas.restore();
                }
                if (d3 > 0.0f) {
                    float centerX3 = rectF.centerX();
                    float centerY = rectF.centerY();
                    this.P.rewind();
                    this.P.moveTo(centerX3 - gl.M(f2), gl.M(0.5f) + centerY);
                    this.P.lineTo(centerX3 - gl.M(1.75f), gl.M(4.25f) + centerY);
                    this.P.lineTo(centerX3 + gl.M(5.75f), centerY - gl.M(3.75f));
                    Path path = this.P;
                    PathMeasure pathMeasure = this.Q;
                    pathMeasure.setPath(path, false);
                    this.R.rewind();
                    pathMeasure.getSegment(0.0f, pathMeasure.getLength() * d3, this.R, true);
                    Paint.Style style = Paint.Style.STROKE;
                    Paint paint3 = this.S;
                    paint3.setStyle(style);
                    paint3.setStrokeWidth(gl.O(2.33f));
                    paint3.setStrokeCap(Paint.Cap.ROUND);
                    paint3.setStrokeJoin(Paint.Join.ROUND);
                    paint3.setColor(etb.p1(f8, w04));
                    canvas.drawPath(this.R, paint3);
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
            this.W = 0L;
        }
        if (this.f) {
            float M10 = z ? f3 : gl.M(21.0f);
            float height = getHeight() - 1;
            int width2 = getWidth();
            if (z) {
                width2 -= gl.M(21.0f);
            }
            canvas.drawLine(M10, height, width2, getHeight() - 1, etb.j0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder(this.b);
        if (this.e != null && !this.a0) {
            sb.append(", ");
            sb.append(this.e);
        }
        boolean z = false;
        if (this.b0) {
            sb.append(", ");
            sb.append(ue6.a0(null, null, 2131744986, Integer.valueOf(Math.round(this.f0 * 100.0f))));
        } else if (!this.a0) {
            sb.append(", ");
            sb.append(ue6.M0(2131744985, null));
        } else if (this.c0) {
            sb.append(", ");
            sb.append(ue6.M0(2131744984, null));
        }
        accessibilityNodeInfo.setText(sb);
        accessibilityNodeInfo.setClassName(this.a0 ? "android.widget.CheckBox" : "android.widget.Button");
        accessibilityNodeInfo.setCheckable(this.a0);
        if (this.a0 && this.e0) {
            z = true;
        }
        accessibilityNodeInfo.setChecked(z);
        if (!this.a0 && !this.b0) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, this.F));
        }
        if (this.c0) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_speech_update, this.G));
        }
        if (this.h0 == null || this.i0 == null) {
            return;
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_speech_variants, ue6.M0(2131744983, null)));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        View view = this.h0;
        if (view != null) {
            int a = (int) (a() + gl.M(18.0f));
            int M = gl.M(34.0f);
            int round = Math.round(gl.M(this.h == null ? 25.0f : 21.5f) - (M / 2.0f));
            int y = ue6.a0 ? rw6.y(21.0f, getWidth(), a) : gl.M(21.0f);
            view.layout(y - gl.M(6.0f), round, gl.M(6.0f) + y + a, M + round);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(this.h == null ? 50.0f : 64.0f) + (this.f ? 1 : 0), TLObject.FLAG_30));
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
        h51 h51Var = this.U;
        if (action == 1) {
            float x = motionEvent.getX();
            if (this.h0 != null && this.i0 != null && x >= r5.getLeft() - gl.M(8.0f)) {
                if (x <= gl.M(8.0f) + r5.getRight() && !h51Var.i) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.setAction(3);
                    super.onTouchEvent(obtain);
                    obtain.recycle();
                    this.i0.run();
                    return true;
                }
            }
        }
        RectF rectF = this.J;
        if (action == 0) {
            boolean z = c() && !this.b0 && rectF.contains(motionEvent.getX(), motionEvent.getY());
            h51Var.c(z);
        } else {
            if (action != 2) {
                if (action == 1 || action == 3) {
                    boolean z2 = h51Var.i;
                    h51Var.c(false);
                    if (z2) {
                        if (action == 1) {
                            performHapticFeedback(3);
                            b();
                            return true;
                        }
                    }
                }
                return h51Var.i || super.onTouchEvent(motionEvent);
            }
            if (h51Var.i && !rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                h51Var.c(false);
            }
        }
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        vba vbaVar;
        if (i == R.id.acc_action_speech_update && this.c0) {
            b();
            return true;
        }
        if (i != R.id.acc_action_speech_variants || this.h0 == null || (vbaVar = this.i0) == null) {
            return super.performAccessibilityAction(i, bundle);
        }
        vbaVar.run();
        return true;
    }
}
