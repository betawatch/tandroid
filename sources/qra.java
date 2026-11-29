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
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qra extends FrameLayout {
    public final yk4 E;
    public final String F;
    public final String G;
    public String H;
    public final RectF I;
    public final RectF J;
    private final Path K;
    public final mn L;
    public final mn M;
    public final mn N;
    public final mn O;
    private final Path P;
    public final PathMeasure Q;
    private final Path R;
    public final Paint S;
    public long T;
    public final v51 U;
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
    public final un3 h;
    public final View h0;
    public naa i0;
    public final vh2 n;
    public final TextPaint r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public qra(Context context, String str, String str2, boolean z, boolean z2) {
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
        yk4 yk4Var = new yk4(this);
        this.E = yk4Var;
        r53 r53Var = r53.h;
        mn mnVar = new mn(this, 0L, 320L, r53Var);
        String M0 = nd6.M0(2131744951, null);
        this.F = M0;
        this.G = nd6.M0(2131744897, null);
        this.H = M0;
        this.I = new RectF();
        this.J = new RectF();
        this.K = new Path();
        mn mnVar2 = new mn(this, 0L, 300L, r53Var);
        this.L = mnVar2;
        mn mnVar3 = new mn(this, 0L, 420L, r53Var);
        this.M = mnVar3;
        mn mnVar4 = new mn(this, 0L, 420L, r53Var);
        this.N = mnVar4;
        this.O = new mn(this, 0L, 380L, r53Var);
        this.P = new Path();
        this.Q = new PathMeasure();
        this.R = new Path();
        this.S = new Paint(1);
        this.U = new v51(this);
        setWillNotDraw(false);
        this.a = str;
        this.b = str2;
        this.d = z;
        this.f = z2;
        un3 N = str != null ? DictationAsr.N(str) : null;
        this.h = N;
        String[] d = N != null ? N.d(str) : new String[0];
        this.g0 = d;
        if (d.length > 1) {
            View view = new View(context);
            this.h0 = view;
            addView(view, new FrameLayout.LayoutParams(0, 0));
            this.b = io3.R(DictationAsr.i0(N, str));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(hm.N(1.66f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        }
        textPaint.setTextSize(hm.L(16.0f));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(hm.N(2.0f));
        textPaint2.setTextSize(hm.L(14.0f));
        yk4Var.w(hm.L(14.0f));
        yk4Var.m(0.3f, 400L, 6.0f, r53Var);
        yk4Var.B = 0.2f;
        yk4Var.K = true;
        yk4Var.b = nd6.a0 ? 5 : 3;
        textPaint2.setTypeface(hm.o());
        vh2 vh2Var = new vh2(26, null, context);
        this.n = vh2Var;
        vh2Var.setDrawUnchecked(false);
        vh2Var.b(-1, -1, brb.Fi);
        vh2Var.setDrawBackgroundAsArc(-1);
        addView(vh2Var, dve.d(26, 26.0f, (nd6.a0 ? 3 : 5) | 16, 20.0f, 0.0f, 20.0f, 0.0f));
        vh2Var.setImportantForAccessibility(2);
        View view2 = this.h0;
        if (view2 != null) {
            view2.setImportantForAccessibility(2);
        }
        setFocusable(true);
        e();
        mnVar2.e(true, this.f0);
        float f = 1.0f;
        mnVar.e(true, this.a0 ? 0.0f : 1.0f);
        mnVar3.e(true, c() ? 0.0f : 1.0f);
        if (!this.b0 && !d() && c()) {
            f = 0.0f;
        }
        mnVar4.e(true, f);
    }

    public final float a() {
        float L = hm.L(16.0f);
        TextPaint textPaint = this.r;
        textPaint.setTextSize(L);
        this.y.setTextSize(hm.L(14.0f));
        float measureText = textPaint.measureText(this.b);
        if (getWidth() > 0) {
            String str = this.F;
            TextPaint textPaint2 = this.x;
            float width = ((((getWidth() - hm.L(21.0f)) - (this.h0 != null ? hm.L(18.0f) : 0)) - hm.L(21.0f)) - (Math.max(textPaint2.measureText(str), textPaint2.measureText(this.G)) + hm.L(28.0f))) - hm.L(17.0f);
            if (measureText > width && width > 0.0f) {
                textPaint.setTextSize(Math.max(0.6f, width / measureText) * hm.L(16.0f));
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
            un3 g0 = DictationAsr.g0(this.a);
            if (g0 != null && DictationAsr.z(g0)) {
                DictationAsr.u(g0, true);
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
        un3 un3Var;
        String str;
        boolean z4;
        un3 un3Var2;
        if (this.h0 != null) {
            String R = io3.R(DictationAsr.i0(this.h, this.a));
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
            un3[] O = DictationAsr.O();
            int length = O.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                }
                un3 un3Var3 = O[i];
                if (un3Var3.c(str2) && DictationAsr.z(un3Var3)) {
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
            for (un3 un3Var4 : DictationAsr.O()) {
                if (un3Var4.c(str3) && un3Var4.j) {
                    if (!this.a0 || this.d0) {
                        z2 = true;
                        this.b0 = z2;
                        this.c0 = (this.a0 || z2 || DictationAsr.g0(this.a) == null) ? false : true;
                        if (c() && !this.b0) {
                            this.H = !this.a0 ? this.G : this.F;
                        }
                        this.e = (this.d || (un3Var2 = this.h) == null || un3Var2.e <= 0) ? null : hm.i0(this.h.e, false, false);
                        if (this.h != null) {
                            String str4 = this.a;
                            f = 0.0f;
                            for (un3 un3Var5 : DictationAsr.O()) {
                                if (un3Var5.c(str4) && un3Var5.j) {
                                    f = Math.max(f, un3Var5.k);
                                }
                            }
                        } else {
                            f = 0.0f;
                        }
                        this.f0 = f;
                        if (z5 && !this.b0 && this.a0 && isAttachedToWindow()) {
                            this.T = SystemClock.uptimeMillis();
                            postDelayed(new mma((Object) this, (byte) 3), 1820L);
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
                        un3Var = this.h;
                        if (un3Var != null) {
                            if (this.b0) {
                                str = nd6.a0(null, null, 2131744940, Integer.valueOf(Math.round(this.f0 * 100.0f)));
                            } else if (this.a0) {
                                str = nd6.M0(2131744941, null);
                            } else if (un3Var.e > 0) {
                                str = hm.i0(this.h.e, false, false);
                            }
                            yk4 yk4Var = this.E;
                            if (str == null) {
                                str = "";
                            }
                            yk4Var.t(str, (isAttachedToWindow() || nd6.a0) ? false : true, true);
                            if (z5 && !this.b0 && this.a0 && isAttachedToWindow() && hm.A1()) {
                                announceForAccessibility(nd6.a0(null, null, 2131744965, this.b));
                            }
                            z4 = this.a0;
                            if (z4 != (getBackground() != null)) {
                                setBackground(z4 ? brb.L0(false) : null);
                            }
                            invalidate();
                        }
                        str = null;
                        yk4 yk4Var2 = this.E;
                        if (str == null) {
                        }
                        yk4Var2.t(str, (isAttachedToWindow() || nd6.a0) ? false : true, true);
                        if (z5) {
                            announceForAccessibility(nd6.a0(null, null, 2131744965, this.b));
                        }
                        z4 = this.a0;
                        if (z4 != (getBackground() != null)) {
                        }
                        invalidate();
                    }
                    z2 = false;
                    this.b0 = z2;
                    this.c0 = (this.a0 || z2 || DictationAsr.g0(this.a) == null) ? false : true;
                    if (c()) {
                        this.H = !this.a0 ? this.G : this.F;
                    }
                    this.e = (this.d || (un3Var2 = this.h) == null || un3Var2.e <= 0) ? null : hm.i0(this.h.e, false, false);
                    if (this.h != null) {
                    }
                    this.f0 = f;
                    if (z5) {
                        this.T = SystemClock.uptimeMillis();
                        postDelayed(new mma((Object) this, (byte) 3), 1820L);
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
                    un3Var = this.h;
                    if (un3Var != null) {
                    }
                    str = null;
                    yk4 yk4Var22 = this.E;
                    if (str == null) {
                    }
                    yk4Var22.t(str, (isAttachedToWindow() || nd6.a0) ? false : true, true);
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
        this.c0 = (this.a0 || z2 || DictationAsr.g0(this.a) == null) ? false : true;
        if (c()) {
        }
        this.e = (this.d || (un3Var2 = this.h) == null || un3Var2.e <= 0) ? null : hm.i0(this.h.e, false, false);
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
        un3Var = this.h;
        if (un3Var != null) {
        }
        str = null;
        yk4 yk4Var222 = this.E;
        if (str == null) {
        }
        yk4Var222.t(str, (isAttachedToWindow() || nd6.a0) ? false : true, true);
        if (z5) {
        }
        z4 = this.a0;
        if (z4 != (getBackground() != null)) {
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float L;
        float f;
        float f2;
        float L2;
        boolean z;
        float f3;
        int i;
        boolean z2 = nd6.a0;
        int w0 = brb.w0(null, brb.Fi, false);
        if (this.h == null) {
            f = 25.0f;
            L = hm.L(25.0f);
        } else {
            L = hm.L(32.0f);
            f = 21.5f;
        }
        float L3 = hm.L(f);
        int i2 = brb.G6;
        int w02 = brb.w0(null, i2, false);
        TextPaint textPaint = this.r;
        textPaint.setColor(w02);
        int w03 = brb.w0(null, brb.z6, false);
        TextPaint textPaint2 = this.y;
        textPaint2.setColor(w03);
        float a = a();
        float textSize = ((textPaint.getTextSize() * hm.L(5.5f)) / hm.L(16.0f)) + L3;
        String str = this.b;
        if (z2) {
            f2 = 5.5f;
            L2 = (getWidth() - hm.L(21.0f)) - a;
        } else {
            f2 = 5.5f;
            L2 = hm.L(21.0f);
        }
        canvas.drawText(str, L2, textSize, textPaint);
        if (this.h0 != null) {
            Drawable drawable = this.c;
            if (drawable == null) {
                drawable = getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
                this.c = drawable;
            }
            drawable.setColorFilter(new PorterDuffColorFilter(brb.w0(null, i2, false), PorterDuff.Mode.MULTIPLY));
            float width = z2 ? ((getWidth() - hm.L(21.0f)) - a) - hm.L(11.0f) : hm.L(21.0f) + a + hm.L(11.0f);
            int L4 = hm.L(16.0f);
            float f4 = L4 / 2.0f;
            float f5 = width - f4;
            float f6 = L3 - f4;
            this.c.setBounds(Math.round(f5), Math.round(f6), Math.round(f5) + L4, Math.round(f6) + L4);
            this.c.draw(canvas);
        }
        float L5 = hm.L(c() ? 130.0f : 64.0f);
        int color = textPaint2.getColor();
        yk4 yk4Var = this.E;
        yk4Var.u(color);
        yk4Var.o(z2 ? L5 : hm.L(21.0f), hm.L(43.0f) - hm.L(12.0f), z2 ? getWidth() - hm.L(21.0f) : getWidth() - L5, hm.L(12.0f) + hm.L(43.0f));
        yk4Var.draw(canvas);
        float d = this.M.d(!c());
        float d2 = this.N.d(this.b0 || d() || !c());
        float e = this.L.e(false, this.f0);
        float d3 = this.O.d(this.T != 0);
        this.n.setAlpha(d);
        if (d < 1.0f) {
            String str2 = this.H;
            TextPaint textPaint3 = this.x;
            float measureText = textPaint3.measureText(str2);
            float L6 = hm.L(30.0f);
            float R1 = hm.R1(hm.L(28.0f) + measureText, L6, d2);
            float L7 = z2 ? hm.L(17.0f) + R1 : getWidth() - hm.L(17.0f);
            float f7 = L6 / 2.0f;
            RectF rectF = this.J;
            rectF.set(L7 - R1, L - f7, L7, L + f7);
            float f8 = 1.0f - (d * d);
            float a2 = this.U.a(0.08f) * (1.0f - d);
            canvas.save();
            canvas.scale(a2, a2, rectF.centerX(), rectF.centerY());
            int p1 = brb.p1(f8, w0);
            Paint paint = this.w;
            paint.setColor(p1);
            canvas.drawRoundRect(rectF, f7, f7, paint);
            int w04 = brb.w0(null, brb.Ji, false);
            canvas.save();
            this.K.rewind();
            this.K.addRoundRect(rectF, f7, f7, Path.Direction.CW);
            canvas.clipPath(this.K);
            float L8 = hm.L(16.0f);
            if (d2 < 1.0f) {
                textPaint3.setColor(brb.p1((1.0f - d2) * f8, w04));
                canvas.save();
                canvas.translate(0.0f, (-d2) * L8);
                z = z2;
                canvas.scale(1.0f, 1.0f - (0.4f * d2), rectF.centerX(), rectF.centerY());
                canvas.drawText(this.H, rectF.centerX() - (measureText / 2.0f), rectF.centerY() + hm.L(5.0f), textPaint3);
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
                float L9 = hm.L(8.0f);
                float A = te4.A(1.0f, d2, L8, rectF.centerY());
                float centerX = rectF.centerX() - L9;
                float f9 = A - L9;
                float centerX2 = rectF.centerX() + L9;
                float f10 = A + L9;
                RectF rectF2 = this.I;
                rectF2.set(centerX, f9, centerX2, f10);
                if (d3 < 1.0f) {
                    canvas.save();
                    float f11 = 1.0f - (d3 * 0.5f);
                    canvas.scale(f11, f11, rectF2.centerX(), rectF2.centerY());
                    int p12 = brb.p1((1.0f - d3) * d2 * f8, w04);
                    Paint paint2 = this.s;
                    paint2.setColor(p12);
                    canvas.drawArc(rectF2, this.V - 90.0f, Math.max(0.1f, Math.min(0.9f, e)) * 360.0f, false, paint2);
                    canvas.restore();
                }
                if (d3 > 0.0f) {
                    float centerX3 = rectF.centerX();
                    float centerY = rectF.centerY();
                    this.P.rewind();
                    this.P.moveTo(centerX3 - hm.L(f2), hm.L(0.5f) + centerY);
                    this.P.lineTo(centerX3 - hm.L(1.75f), hm.L(4.25f) + centerY);
                    this.P.lineTo(centerX3 + hm.L(5.75f), centerY - hm.L(3.75f));
                    Path path = this.P;
                    PathMeasure pathMeasure = this.Q;
                    pathMeasure.setPath(path, false);
                    this.R.rewind();
                    pathMeasure.getSegment(0.0f, pathMeasure.getLength() * d3, this.R, true);
                    Paint.Style style = Paint.Style.STROKE;
                    Paint paint3 = this.S;
                    paint3.setStyle(style);
                    paint3.setStrokeWidth(hm.N(2.33f));
                    paint3.setStrokeCap(Paint.Cap.ROUND);
                    paint3.setStrokeJoin(Paint.Join.ROUND);
                    paint3.setColor(brb.p1(f8, w04));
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
            float L10 = z ? f3 : hm.L(21.0f);
            float height = getHeight() - 1;
            int width2 = getWidth();
            if (z) {
                width2 -= hm.L(21.0f);
            }
            canvas.drawLine(L10, height, width2, getHeight() - 1, brb.j0);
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
            sb.append(nd6.a0(null, null, 2131744964, Integer.valueOf(Math.round(this.f0 * 100.0f))));
        } else if (!this.a0) {
            sb.append(", ");
            sb.append(nd6.M0(2131744963, null));
        } else if (this.c0) {
            sb.append(", ");
            sb.append(nd6.M0(2131744962, null));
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
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_speech_variants, nd6.M0(2131744961, null)));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        View view = this.h0;
        if (view != null) {
            int a = (int) (a() + hm.L(18.0f));
            int L = hm.L(34.0f);
            int round = Math.round(hm.L(this.h == null ? 25.0f : 21.5f) - (L / 2.0f));
            int x = nd6.a0 ? ow6.x(21.0f, getWidth(), a) : hm.L(21.0f);
            view.layout(x - hm.L(6.0f), round, hm.L(6.0f) + x + a, L + round);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(this.h == null ? 50.0f : 64.0f) + (this.f ? 1 : 0), TLObject.FLAG_30));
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
        v51 v51Var = this.U;
        if (action == 1) {
            float x = motionEvent.getX();
            if (this.h0 != null && this.i0 != null && x >= r5.getLeft() - hm.L(8.0f)) {
                if (x <= hm.L(8.0f) + r5.getRight() && !v51Var.i) {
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
            v51Var.c(z);
        } else {
            if (action != 2) {
                if (action == 1 || action == 3) {
                    boolean z2 = v51Var.i;
                    v51Var.c(false);
                    if (z2) {
                        if (action == 1) {
                            performHapticFeedback(3);
                            b();
                            return true;
                        }
                    }
                }
                return v51Var.i || super.onTouchEvent(motionEvent);
            }
            if (v51Var.i && !rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                v51Var.c(false);
            }
        }
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        naa naaVar;
        if (i == R.id.acc_action_speech_update && this.c0) {
            b();
            return true;
        }
        if (i != R.id.acc_action_speech_variants || this.h0 == null || (naaVar = this.i0) == null) {
            return super.performAccessibilityAction(i, bundle);
        }
        naaVar.run();
        return true;
    }
}
