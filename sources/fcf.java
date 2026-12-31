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
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fcf extends FrameLayout {
    public final Paint H;
    public final am4 I;
    public final String J;
    public final RectF K;
    public final RectF L;
    private final Path M;
    private final Path N;
    private final Path O;
    public final PathMeasure P;
    public final a61 Q;
    public final un R;
    public final un S;
    public final un T;
    public final un U;
    public long V;
    public float W;
    public final String a;
    public long a0;
    public final String[] b;
    public boolean b0;
    public final String[] c;
    public boolean c0;
    public String d;
    public boolean d0;
    public String e;
    public float e0;
    public boolean f;
    public Runnable f0;
    public final View g0;
    public boolean h;
    public mwe h0;
    public Drawable i0;
    public final xg2 n;
    public sx3 r;
    public final TextPaint s;
    public final TextPaint w;
    public final Paint x;
    public final Paint y;

    public fcf(Context context, String str, String[] strArr, boolean z, boolean z2) {
        super(context);
        this.s = new TextPaint(1);
        this.w = new TextPaint(1);
        this.x = new Paint(1);
        this.y = new Paint(1);
        this.H = new Paint(1);
        this.I = new am4(this, (byte) 3);
        this.J = rf6.M0(2131744747, null);
        this.K = new RectF();
        this.L = new RectF();
        this.M = new Path();
        this.N = new Path();
        this.O = new Path();
        this.P = new PathMeasure();
        this.Q = new a61(this);
        t43 t43Var = t43.h;
        this.R = new un(this, 0L, 420L, t43Var);
        this.S = new un(this, 0L, 420L, t43Var);
        this.T = new un(this, 0L, 300L, t43Var);
        this.U = new un(this, 0L, 380L, t43Var);
        setWillNotDraw(false);
        this.a = str;
        this.b = strArr;
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArr) {
            if (!"core".equals(str2)) {
                arrayList.add(str2);
            }
        }
        this.c = (String[]) arrayList.toArray(new String[0]);
        this.f = z;
        String H0 = paf.H0(str, null, null);
        this.d = H0 != null ? paf.A0(H0) : str;
        if (z2 && cf6.x(str) != null) {
            View view = new View(context);
            this.g0 = view;
            view.setImportantForAccessibility(2);
            addView(view, new FrameLayout.LayoutParams(0, 0));
        }
        f();
        this.s.setTextSize(pm.M(16.0f));
        this.w.setTextSize(pm.M(14.0f));
        this.w.setTypeface(pm.o());
        this.y.setStyle(Paint.Style.STROKE);
        this.y.setStrokeCap(Paint.Cap.ROUND);
        this.y.setStrokeWidth(pm.O(2.0f));
        this.I.w(pm.M(14.0f));
        this.I.m(0.3f, 400L, 6.0f, t43.h);
        am4 am4Var = this.I;
        am4Var.B = 0.2f;
        am4Var.K = true;
        am4Var.b = rf6.a0 ? 5 : 3;
        xg2 xg2Var = new xg2(26, null, context);
        this.n = xg2Var;
        xg2Var.setDrawUnchecked(false);
        xg2Var.b(-1, -1, ave.xi);
        xg2Var.setDrawBackgroundAsArc(-1);
        xg2Var.setImportantForAccessibility(2);
        addView(xg2Var, g2i.d(26, 26.0f, (rf6.a0 ? 3 : 5) | 16, 20.0f, 0.0f, 20.0f, 0.0f));
        e();
        float f = 1.0f;
        this.R.f(true, b() ? 0.0f : 1.0f);
        un unVar = this.S;
        if (!this.c0 && !d() && (b() || !this.d0)) {
            f = 0.0f;
        }
        unVar.f(true, f);
        this.T.f(true, this.e0);
    }

    public final float a() {
        int M = this.r != null ? pm.M(26.0f) : 0;
        float measureText = this.w.measureText(this.J) + pm.M(28.0f);
        float M2 = pm.M(16.0f);
        TextPaint textPaint = this.s;
        textPaint.setTextSize(M2);
        float measureText2 = textPaint.measureText(this.d);
        if (getWidth() > 0) {
            float A = (((zo6.A(21.0f, getWidth(), M) - (this.g0 != null ? pm.M(18.0f) : 0)) - pm.M(21.0f)) - measureText) - pm.M(17.0f);
            if (measureText2 > A && A > 0.0f) {
                textPaint.setTextSize(Math.max(0.6f, A / measureText2) * pm.M(16.0f));
                return textPaint.measureText(this.d);
            }
        }
        return measureText2;
    }

    public final boolean b() {
        return !this.b0 || this.c0 || d();
    }

    public final String c() {
        if (this.c0) {
            return rf6.a0(null, null, 2131744736, Integer.valueOf(Math.round(this.e0 * 100.0f)));
        }
        if (this.b0) {
            return rf6.M0(2131744737, null);
        }
        long m = cf6.m(this.b);
        return m > 0 ? pm.j0(m, false, false) : "";
    }

    public final boolean d() {
        return this.V != 0 && SystemClock.uptimeMillis() - this.V < 1500;
    }

    public final void e() {
        f();
        boolean z = this.c0;
        boolean z2 = this.b0;
        String[] strArr = this.b;
        boolean b = cf6.b(strArr);
        this.b0 = b;
        this.c0 = !b && cf6.d(this.c);
        long j = cf6.p(strArr)[1];
        this.e0 = j > 0 ? r2[0] / j : 0.0f;
        if (z && !this.c0 && this.b0 && isAttachedToWindow()) {
            this.V = SystemClock.uptimeMillis();
            postDelayed(new u8f(this, (byte) 7), 1520L);
        }
        if (this.c0) {
            this.V = 0L;
        }
        if (z2 && !this.b0) {
            this.V = 0L;
            this.d0 = false;
            this.U.f(true, 0.0f);
            this.S.f(true, 0.0f);
        }
        if (this.c0 || d()) {
            this.d0 = true;
        } else if (b()) {
            this.d0 = false;
        }
        this.n.a(this.b0 && this.h, isAttachedToWindow() && !d());
        this.I.t(c(), isAttachedToWindow() && !rf6.a0, true);
        boolean z3 = this.b0;
        if (z3 != (getBackground() != null)) {
            setBackground(z3 ? ave.L0(false) : null);
        }
        invalidate();
    }

    public final void f() {
        View view = this.g0;
        String str = this.a;
        if (view != null) {
            int v = cf6.v(str);
            String w = cf6.w(v, str);
            if (!w.equals(this.d)) {
                this.d = w;
                requestLayout();
                invalidate();
            }
            String[] strArr = str == null ? null : (String[]) cf6.d.get(str);
            if (strArr != null && v >= 0 && v < strArr.length) {
                str = strArr[v];
            }
        }
        if (str == null || !str.equals(this.e)) {
            this.e = str;
            String t = xo3.t(str);
            this.r = t != null ? wx3.g(t) : null;
            if (t != null) {
                wx3.k(t);
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        boolean z;
        float f3;
        RectF rectF;
        boolean z2 = rf6.a0;
        int v0 = ave.v0(null, ave.xi, false);
        float M = pm.M(32.0f);
        int i = ave.A6;
        int v02 = ave.v0(null, i, false);
        TextPaint textPaint = this.s;
        textPaint.setColor(v02);
        int M2 = this.r != null ? pm.M(26.0f) : 0;
        float M3 = pm.M(29.0f);
        if (this.r != null) {
            int M4 = pm.M(20.0f);
            int A = z2 ? zo6.A(21.0f, getWidth(), M4) : pm.M(21.0f);
            f = 5.5f;
            f2 = 2.0f;
            int round = Math.round((M3 - pm.M(5.5f)) - (M4 / 2.0f));
            this.r.setBounds(A, round, A + M4, M4 + round);
            this.r.draw(canvas);
            if (!this.r.a()) {
                postInvalidateDelayed(100L);
            }
        } else {
            f = 5.5f;
            f2 = 2.0f;
        }
        float a = a();
        canvas.drawText(this.d, z2 ? zo6.A(21.0f, getWidth(), M2) - a : pm.M(21.0f) + M2, M3, textPaint);
        if (this.g0 != null) {
            Drawable drawable = this.i0;
            if (drawable == null) {
                drawable = getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
                this.i0 = drawable;
            }
            drawable.setColorFilter(new PorterDuffColorFilter(ave.v0(null, i, false), PorterDuff.Mode.MULTIPLY));
            float A2 = z2 ? (zo6.A(21.0f, getWidth(), M2) - a) - pm.M(11.0f) : pm.M(21.0f) + M2 + a + pm.M(11.0f);
            int M5 = pm.M(16.0f);
            float f4 = M5 / f2;
            float f5 = A2 - f4;
            float M6 = (M3 - pm.M(f)) - f4;
            this.i0.setBounds(Math.round(f5), Math.round(M6), Math.round(f5) + M5, Math.round(M6) + M5);
            this.i0.draw(canvas);
        }
        int v03 = ave.v0(null, ave.t6, false);
        am4 am4Var = this.I;
        am4Var.u(v03);
        float M7 = pm.M(b() ? 130.0f : 64.0f);
        am4Var.setBounds(z2 ? (int) M7 : pm.M(21.0f), pm.M(33.0f), z2 ? getWidth() - pm.M(21.0f) : (int) (getWidth() - M7), pm.M(24.0f) + pm.M(33.0f));
        am4Var.draw(canvas);
        float e = this.R.e(!b());
        float e2 = this.S.e(this.c0 || d() || (!b() && this.d0));
        float f6 = this.T.f(false, this.e0);
        float e3 = this.U.e(this.V != 0);
        this.n.setAlpha(e);
        if (e < 1.0f) {
            TextPaint textPaint2 = this.w;
            String str = this.J;
            float measureText = textPaint2.measureText(str);
            float M8 = pm.M(30.0f);
            float V1 = pm.V1(pm.M(28.0f) + measureText, M8, e2);
            float M9 = z2 ? pm.M(17.0f) + V1 : getWidth() - pm.M(17.0f);
            float f7 = M8 / f2;
            z = z2;
            RectF rectF2 = this.K;
            rectF2.set(M9 - V1, M - f7, M9, M + f7);
            float f8 = 1.0f - (e * e);
            float a2 = this.Q.a(0.08f) * (1.0f - e);
            canvas.save();
            canvas.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            int q1 = ave.q1(f8, v0);
            Paint paint = this.x;
            paint.setColor(q1);
            canvas.drawRoundRect(rectF2, f7, f7, paint);
            int v04 = ave.v0(null, ave.Bi, false);
            canvas.save();
            this.M.rewind();
            this.M.addRoundRect(rectF2, f7, f7, Path.Direction.CW);
            canvas.clipPath(this.M);
            float M10 = pm.M(16.0f);
            if (e2 < 1.0f) {
                textPaint2.setColor(ave.q1((1.0f - e2) * f8, v04));
                canvas.save();
                canvas.translate(0.0f, (-e2) * M10);
                rectF = rectF2;
                canvas.scale(1.0f, 1.0f - (0.4f * e2), rectF2.centerX(), rectF2.centerY());
                canvas.drawText(str, rectF.centerX() - (measureText / f2), rectF.centerY() + pm.M(5.0f), textPaint2);
                canvas.restore();
            } else {
                rectF = rectF2;
            }
            if (e2 > 0.0f) {
                long uptimeMillis = SystemClock.uptimeMillis();
                if (this.a0 != 0) {
                    this.W = (((uptimeMillis - r11) * 0.36f) + this.W) % 360.0f;
                }
                this.a0 = uptimeMillis;
                float M11 = pm.M(8.0f);
                float A3 = of4.A(1.0f, e2, M10, rectF.centerY());
                float centerX = rectF.centerX() - M11;
                float f9 = A3 - M11;
                float centerX2 = rectF.centerX() + M11;
                float f10 = A3 + M11;
                RectF rectF3 = this.L;
                rectF3.set(centerX, f9, centerX2, f10);
                if (e3 < 1.0f) {
                    canvas.save();
                    float f11 = 1.0f - (e3 * 0.5f);
                    canvas.scale(f11, f11, rectF3.centerX(), rectF3.centerY());
                    int q12 = ave.q1((1.0f - e3) * e2 * f8, v04);
                    Paint paint2 = this.y;
                    paint2.setColor(q12);
                    canvas.drawArc(rectF3, this.W - 90.0f, Math.max(0.1f, Math.min(0.9f, f6)) * 360.0f, false, paint2);
                    canvas.restore();
                }
                if (e3 > 0.0f) {
                    float centerX3 = rectF.centerX();
                    float centerY = rectF.centerY();
                    this.N.rewind();
                    this.N.moveTo(centerX3 - pm.M(f), pm.M(0.5f) + centerY);
                    this.N.lineTo(centerX3 - pm.M(1.75f), pm.M(4.25f) + centerY);
                    this.N.lineTo(centerX3 + pm.M(5.75f), centerY - pm.M(3.75f));
                    Path path = this.N;
                    PathMeasure pathMeasure = this.P;
                    pathMeasure.setPath(path, false);
                    this.O.rewind();
                    pathMeasure.getSegment(0.0f, pathMeasure.getLength() * e3, this.O, true);
                    Paint.Style style = Paint.Style.STROKE;
                    Paint paint3 = this.H;
                    vp1.r(paint3, style, 2.33f);
                    paint3.setStrokeCap(Paint.Cap.ROUND);
                    paint3.setStrokeJoin(Paint.Join.ROUND);
                    paint3.setColor(ave.q1(f8, v04));
                    canvas.drawPath(this.O, paint3);
                }
            }
            canvas.restore();
            canvas.restore();
            f3 = 0.0f;
            if (e2 > 0.0f || e > 0.0f || e3 > 0.0f) {
                invalidate();
            }
        } else {
            z = z2;
            f3 = 0.0f;
            this.a0 = 0L;
        }
        if (this.f) {
            float M12 = z ? f3 : pm.M(21.0f);
            float height = getHeight() - 1;
            int width = getWidth();
            if (z) {
                width -= pm.M(21.0f);
            }
            canvas.drawLine(M12, height, width, getHeight() - 1, ave.h0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder(this.d);
        String c = c();
        if (c.length() > 0) {
            sb.append(", ");
            sb.append((CharSequence) c);
        }
        accessibilityNodeInfo.setText(sb);
        accessibilityNodeInfo.setClassName(this.b0 ? "android.widget.CheckBox" : "android.widget.Button");
        accessibilityNodeInfo.setCheckable(this.b0);
        accessibilityNodeInfo.setChecked(this.b0 && this.h);
        if (this.g0 == null || this.h0 == null) {
            return;
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_speech_variants, rf6.M0(2131744757, null)));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        View view = this.g0;
        if (view != null) {
            int M = this.r != null ? pm.M(26.0f) : 0;
            int a = (int) (a() + pm.M(18.0f));
            int M2 = pm.M(34.0f);
            int round = Math.round((pm.M(29.0f) - pm.M(5.5f)) - (M2 / 2.0f));
            int width = rf6.a0 ? ((getWidth() - pm.M(21.0f)) - M) - a : pm.M(21.0f) + M;
            view.layout(width - pm.M(6.0f), round, pm.M(6.0f) + width + a, M2 + round);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(64.0f) + (this.f ? 1 : 0), TLObject.FLAG_30));
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006e, code lost:
    
        if (r0 != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008b, code lost:
    
        if (r2.i != false) goto L58;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        a61 a61Var = this.Q;
        if (action == 1) {
            float x = motionEvent.getX();
            if (this.g0 != null && this.h0 != null && x >= r5.getLeft() - pm.M(8.0f)) {
                if (x <= pm.M(8.0f) + r5.getRight() && !a61Var.i) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.setAction(3);
                    super.onTouchEvent(obtain);
                    obtain.recycle();
                    this.h0.run();
                    return true;
                }
            }
        }
        RectF rectF = this.K;
        if (action == 0) {
            boolean z = b() && !this.c0 && rectF.contains(motionEvent.getX(), motionEvent.getY());
            a61Var.c(z);
        } else {
            if (action != 2) {
                if (action == 1 || action == 3) {
                    boolean z2 = a61Var.i;
                    a61Var.c(false);
                    if (z2) {
                        if (action == 1) {
                            performHapticFeedback(3);
                            if (!this.c0 && !this.b0) {
                                Runnable runnable = this.f0;
                                if (runnable != null) {
                                    runnable.run();
                                }
                                e();
                                return true;
                            }
                        }
                    }
                }
                return a61Var.i || super.onTouchEvent(motionEvent);
            }
            if (a61Var.i && !rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                a61Var.c(false);
            }
        }
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        mwe mweVar;
        if (i != R.id.acc_action_speech_variants || this.g0 == null || (mweVar = this.h0) == null) {
            return super.performAccessibilityAction(i, bundle);
        }
        mweVar.run();
        return true;
    }

    public void setChecked(boolean z) {
        this.h = z;
        e();
    }

    public void setDivider(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        requestLayout();
    }
}
