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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hya extends FrameLayout {
    public final pn4 E;
    public final String F;
    public final String G;
    public final String H;
    public String I;
    public final RectF J;
    public final RectF K;
    private final Path L;
    public final gn M;
    public final gn N;
    public final gn O;
    public final gn P;
    private final Path Q;
    public final PathMeasure R;
    private final Path S;
    public final Paint T;
    public long U;
    public final e61 V;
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
    public final hp3 h;
    public boolean h0;
    public float i0;
    public final String[] j0;
    public final View k0;
    public hra l0;
    public eya m0;
    public final yi2 n;
    public final TextPaint r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public hya(Context context, String str, String str2, boolean z, boolean z2) {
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
        pn4 pn4Var = new pn4(this, (byte) 2);
        this.E = pn4Var;
        f73 f73Var = f73.h;
        gn gnVar = new gn(this, 0L, 320L, f73Var);
        String M0 = fi6.M0(2131744889, null);
        this.F = M0;
        this.G = fi6.M0(2131744845, null);
        this.H = fi6.M0(2131744832, null);
        this.I = M0;
        this.J = new RectF();
        this.K = new RectF();
        this.L = new Path();
        gn gnVar2 = new gn(this, 0L, 300L, f73Var);
        this.M = gnVar2;
        gn gnVar3 = new gn(this, 0L, 420L, f73Var);
        this.N = gnVar3;
        gn gnVar4 = new gn(this, 0L, 420L, f73Var);
        this.O = gnVar4;
        this.P = new gn(this, 0L, 380L, f73Var);
        this.Q = new Path();
        this.R = new PathMeasure();
        this.S = new Path();
        this.T = new Paint(1);
        this.V = new e61(this);
        setWillNotDraw(false);
        this.a = str;
        this.b = str2;
        this.d = z;
        this.f = z2;
        hp3 W = str != null ? DictationAsr.W(str) : null;
        this.h = W;
        String[] d = W != null ? W.d(str) : new String[0];
        this.j0 = d;
        if (d.length > 1) {
            View view = new View(context);
            this.k0 = view;
            addView(view, new FrameLayout.LayoutParams(0, 0));
            this.b = xp3.R(DictationAsr.x0(W, str));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(bm.O(1.66f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        }
        textPaint.setTextSize(bm.M(16.0f));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(bm.O(2.0f));
        textPaint2.setTextSize(bm.M(14.0f));
        pn4Var.w(bm.M(14.0f));
        pn4Var.m(0.3f, 400L, 6.0f, f73Var);
        pn4Var.B = 0.2f;
        pn4Var.K = true;
        pn4Var.b = fi6.a0 ? 5 : 3;
        textPaint2.setTypeface(bm.o());
        yi2 yi2Var = new yi2(26, null, context);
        this.n = yi2Var;
        yi2Var.setDrawUnchecked(false);
        yi2Var.b(-1, -1, vxb.xi);
        yi2Var.setDrawBackgroundAsArc(-1);
        addView(yi2Var, x2f.d(26, 26.0f, (fi6.a0 ? 3 : 5) | 16, 20.0f, 0.0f, 20.0f, 0.0f));
        yi2Var.setImportantForAccessibility(2);
        View view2 = this.k0;
        if (view2 != null) {
            view2.setImportantForAccessibility(2);
        }
        setFocusable(true);
        e();
        gnVar2.e(true, this.i0);
        float f = 1.0f;
        gnVar.e(true, this.b0 ? 0.0f : 1.0f);
        gnVar3.e(true, c() ? 0.0f : 1.0f);
        if (!this.d0 && !d() && (c() || !this.h0)) {
            f = 0.0f;
        }
        gnVar4.e(true, f);
    }

    public final float a() {
        float M = bm.M(16.0f);
        TextPaint textPaint = this.r;
        textPaint.setTextSize(M);
        this.y.setTextSize(bm.M(14.0f));
        float measureText = textPaint.measureText(this.b);
        if (getWidth() > 0) {
            String str = this.F;
            TextPaint textPaint2 = this.x;
            float width = ((((getWidth() - bm.M(21.0f)) - (this.k0 != null ? bm.M(18.0f) : 0)) - bm.M(21.0f)) - (Math.max(Math.max(textPaint2.measureText(str), textPaint2.measureText(this.H)), textPaint2.measureText(this.G)) + bm.M(28.0f))) - bm.M(17.0f);
            if (measureText > width && width > 0.0f) {
                textPaint.setTextSize(Math.max(0.6f, width / measureText) * bm.M(16.0f));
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
                hp3 u0 = DictationAsr.u0(this.a);
                if (u0 != null && DictationAsr.B(u0)) {
                    DictationAsr.v(u0, true);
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
            DictationAsr.S(str);
            if (DictationAsr.A()) {
                DictationAsr.o0(str);
            } else {
                DictationAsr.q0(str, true);
            }
        } else {
            DictationAsr.u(this.h, this.a);
        }
        eya eyaVar = this.m0;
        if (eyaVar != null) {
            eyaVar.run();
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
        hp3 hp3Var;
        String str;
        boolean z5;
        hp3 hp3Var2;
        if (this.k0 != null) {
            String R = xp3.R(DictationAsr.x0(this.h, this.a));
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
            hp3[] X = DictationAsr.X();
            int length = X.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                }
                hp3 hp3Var3 = X[i];
                if (hp3Var3.c(str2) && DictationAsr.B(hp3Var3)) {
                    z = true;
                    break;
                }
                i++;
            }
            this.c0 = z;
            String str3 = this.a;
            if (str3 != null) {
                hp3[] X2 = DictationAsr.X();
                int length2 = X2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        break;
                    }
                    hp3 hp3Var4 = X2[i2];
                    if (!hp3Var4.c(str3) || !DictationAsr.B(hp3Var4)) {
                        i2++;
                    } else if (ij7.e1().getBoolean("tinyasr_user_lang_".concat(str3), false)) {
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
                for (hp3 hp3Var5 : DictationAsr.X()) {
                    if (hp3Var5.c(str4) && DictationAsr.C(hp3Var5)) {
                        if (this.b0 || this.f0) {
                            z3 = true;
                            this.d0 = z3;
                            this.e0 = (this.b0 || z3 || DictationAsr.u0(this.a) == null) ? false : true;
                            if (c() && !this.d0) {
                                this.I = !this.b0 ? this.H : this.c0 ? this.G : this.F;
                            }
                            this.e = (this.d || (hp3Var2 = this.h) == null || hp3Var2.e <= 0) ? null : bm.j0(this.h.e, false, false);
                            if (this.h == null) {
                                boolean z9 = this.f0;
                                String str5 = this.a;
                                if (z9) {
                                    f = 0.0f;
                                    for (hp3 hp3Var6 : DictationAsr.X()) {
                                        if (hp3Var6.c(str5) && DictationAsr.C(hp3Var6)) {
                                            f = Math.max(f, hp3Var6.n);
                                        }
                                    }
                                } else {
                                    f = DictationAsr.v0(str5);
                                }
                            } else {
                                f = 0.0f;
                            }
                            this.i0 = f;
                            if (z6 && !this.d0 && this.b0 && isAttachedToWindow()) {
                                this.U = SystemClock.uptimeMillis();
                                postDelayed(new wea(this, (byte) 17), 1820L);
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
                            hp3Var = this.h;
                            if (hp3Var != null) {
                                if (this.d0) {
                                    str = fi6.a0(null, null, 2131744878, Integer.valueOf(Math.round(this.i0 * 100.0f)));
                                } else if (this.b0 || this.c0) {
                                    str = fi6.M0(2131744879, null);
                                } else if (hp3Var.e > 0) {
                                    str = bm.j0(this.h.e, false, false);
                                }
                                pn4 pn4Var = this.E;
                                if (str == null) {
                                    str = "";
                                }
                                pn4Var.t(str, (isAttachedToWindow() || fi6.a0) ? false : true, true);
                                if (z6 && !this.d0 && this.b0 && isAttachedToWindow() && bm.D1()) {
                                    announceForAccessibility(fi6.a0(null, null, 2131744903, this.b));
                                }
                                z5 = this.b0;
                                if (z5 != (getBackground() != null)) {
                                    setBackground(z5 ? vxb.K0(false) : null);
                                }
                                invalidate();
                            }
                            str = null;
                            pn4 pn4Var2 = this.E;
                            if (str == null) {
                            }
                            pn4Var2.t(str, (isAttachedToWindow() || fi6.a0) ? false : true, true);
                            if (z6) {
                                announceForAccessibility(fi6.a0(null, null, 2131744903, this.b));
                            }
                            z5 = this.b0;
                            if (z5 != (getBackground() != null)) {
                            }
                            invalidate();
                        }
                        z3 = false;
                        this.d0 = z3;
                        this.e0 = (this.b0 || z3 || DictationAsr.u0(this.a) == null) ? false : true;
                        if (c()) {
                            this.I = !this.b0 ? this.H : this.c0 ? this.G : this.F;
                        }
                        this.e = (this.d || (hp3Var2 = this.h) == null || hp3Var2.e <= 0) ? null : bm.j0(this.h.e, false, false);
                        if (this.h == null) {
                        }
                        this.i0 = f;
                        if (z6) {
                            this.U = SystemClock.uptimeMillis();
                            postDelayed(new wea(this, (byte) 17), 1820L);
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
                        hp3Var = this.h;
                        if (hp3Var != null) {
                        }
                        str = null;
                        pn4 pn4Var22 = this.E;
                        if (str == null) {
                        }
                        pn4Var22.t(str, (isAttachedToWindow() || fi6.a0) ? false : true, true);
                        if (z6) {
                        }
                        z5 = this.b0;
                        if (z5 != (getBackground() != null)) {
                        }
                        invalidate();
                    }
                }
            } else if (str4 != null) {
                for (hp3 hp3Var7 : DictationAsr.X()) {
                    if (hp3Var7.c(str4) && DictationAsr.C(hp3Var7)) {
                        synchronized (hp3Var7.p) {
                            if (hp3Var7.p.contains(str4)) {
                            }
                        }
                        if (this.b0) {
                        }
                        z3 = true;
                        this.d0 = z3;
                        this.e0 = (this.b0 || z3 || DictationAsr.u0(this.a) == null) ? false : true;
                        if (c()) {
                        }
                        this.e = (this.d || (hp3Var2 = this.h) == null || hp3Var2.e <= 0) ? null : bm.j0(this.h.e, false, false);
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
                        hp3Var = this.h;
                        if (hp3Var != null) {
                        }
                        str = null;
                        pn4 pn4Var222 = this.E;
                        if (str == null) {
                        }
                        pn4Var222.t(str, (isAttachedToWindow() || fi6.a0) ? false : true, true);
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
        this.e0 = (this.b0 || z3 || DictationAsr.u0(this.a) == null) ? false : true;
        if (c()) {
        }
        this.e = (this.d || (hp3Var2 = this.h) == null || hp3Var2.e <= 0) ? null : bm.j0(this.h.e, false, false);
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
        hp3Var = this.h;
        if (hp3Var != null) {
        }
        str = null;
        pn4 pn4Var2222 = this.E;
        if (str == null) {
        }
        pn4Var2222.t(str, (isAttachedToWindow() || fi6.a0) ? false : true, true);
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
        boolean z2 = fi6.a0;
        int v0 = vxb.v0(null, vxb.xi, false);
        if (this.h == null) {
            f = 25.0f;
            M = bm.M(25.0f);
        } else {
            M = bm.M(32.0f);
            f = 21.5f;
        }
        float M3 = bm.M(f);
        int i2 = vxb.A6;
        int v02 = vxb.v0(null, i2, false);
        TextPaint textPaint = this.r;
        textPaint.setColor(v02);
        int v03 = vxb.v0(null, vxb.t6, false);
        TextPaint textPaint2 = this.y;
        textPaint2.setColor(v03);
        float a = a();
        float textSize = ((textPaint.getTextSize() * bm.M(5.5f)) / bm.M(16.0f)) + M3;
        String str = this.b;
        if (z2) {
            f2 = 5.5f;
            M2 = (getWidth() - bm.M(21.0f)) - a;
        } else {
            f2 = 5.5f;
            M2 = bm.M(21.0f);
        }
        canvas.drawText(str, M2, textSize, textPaint);
        if (this.k0 != null) {
            Drawable drawable = this.c;
            if (drawable == null) {
                drawable = getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
                this.c = drawable;
            }
            drawable.setColorFilter(new PorterDuffColorFilter(vxb.v0(null, i2, false), PorterDuff.Mode.MULTIPLY));
            float width = z2 ? ((getWidth() - bm.M(21.0f)) - a) - bm.M(11.0f) : bm.M(21.0f) + a + bm.M(11.0f);
            int M4 = bm.M(16.0f);
            float f4 = M4 / 2.0f;
            float f5 = width - f4;
            float f6 = M3 - f4;
            this.c.setBounds(Math.round(f5), Math.round(f6), Math.round(f5) + M4, Math.round(f6) + M4);
            this.c.draw(canvas);
        }
        float M5 = bm.M(c() ? 130.0f : 64.0f);
        int color = textPaint2.getColor();
        pn4 pn4Var = this.E;
        pn4Var.u(color);
        pn4Var.o(z2 ? M5 : bm.M(21.0f), bm.M(43.0f) - bm.M(12.0f), z2 ? getWidth() - bm.M(21.0f) : getWidth() - M5, bm.M(12.0f) + bm.M(43.0f));
        pn4Var.draw(canvas);
        float d = this.N.d(!c());
        float d2 = this.O.d(this.d0 || d() || (!c() && this.h0));
        float e = this.M.e(false, this.i0);
        float d3 = this.P.d(this.U != 0);
        this.n.setAlpha(d);
        if (d < 1.0f) {
            String str2 = this.I;
            TextPaint textPaint3 = this.x;
            float measureText = textPaint3.measureText(str2);
            float M6 = bm.M(30.0f);
            float U1 = bm.U1(bm.M(28.0f) + measureText, M6, d2);
            float M7 = z2 ? bm.M(17.0f) + U1 : getWidth() - bm.M(17.0f);
            float f7 = M6 / 2.0f;
            RectF rectF = this.K;
            rectF.set(M7 - U1, M - f7, M7, M + f7);
            float f8 = 1.0f - (d * d);
            float a2 = this.V.a(0.08f) * (1.0f - d);
            canvas.save();
            canvas.scale(a2, a2, rectF.centerX(), rectF.centerY());
            int p1 = vxb.p1(f8, v0);
            Paint paint = this.w;
            paint.setColor(p1);
            canvas.drawRoundRect(rectF, f7, f7, paint);
            int v04 = vxb.v0(null, vxb.Bi, false);
            canvas.save();
            this.L.rewind();
            this.L.addRoundRect(rectF, f7, f7, Path.Direction.CW);
            canvas.clipPath(this.L);
            float M8 = bm.M(16.0f);
            if (d2 < 1.0f) {
                textPaint3.setColor(vxb.p1((1.0f - d2) * f8, v04));
                canvas.save();
                canvas.translate(0.0f, (-d2) * M8);
                z = z2;
                canvas.scale(1.0f, 1.0f - (0.4f * d2), rectF.centerX(), rectF.centerY());
                canvas.drawText(this.I, rectF.centerX() - (measureText / 2.0f), rectF.centerY() + bm.M(5.0f), textPaint3);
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
                float M9 = bm.M(8.0f);
                float z3 = go4.z(1.0f, d2, M8, rectF.centerY());
                float centerX = rectF.centerX() - M9;
                float f9 = z3 - M9;
                float centerX2 = rectF.centerX() + M9;
                float f10 = z3 + M9;
                RectF rectF2 = this.J;
                rectF2.set(centerX, f9, centerX2, f10);
                if (d3 < 1.0f) {
                    canvas.save();
                    float f11 = 1.0f - (d3 * 0.5f);
                    canvas.scale(f11, f11, rectF2.centerX(), rectF2.centerY());
                    int p12 = vxb.p1((1.0f - d3) * d2 * f8, v04);
                    Paint paint2 = this.s;
                    paint2.setColor(p12);
                    canvas.drawArc(rectF2, this.W - 90.0f, Math.max(0.1f, Math.min(0.9f, e)) * 360.0f, false, paint2);
                    canvas.restore();
                }
                if (d3 > 0.0f) {
                    float centerX3 = rectF.centerX();
                    float centerY = rectF.centerY();
                    this.Q.rewind();
                    this.Q.moveTo(centerX3 - bm.M(f2), bm.M(0.5f) + centerY);
                    this.Q.lineTo(centerX3 - bm.M(1.75f), bm.M(4.25f) + centerY);
                    this.Q.lineTo(centerX3 + bm.M(5.75f), centerY - bm.M(3.75f));
                    Path path = this.Q;
                    PathMeasure pathMeasure = this.R;
                    pathMeasure.setPath(path, false);
                    this.S.rewind();
                    pathMeasure.getSegment(0.0f, pathMeasure.getLength() * d3, this.S, true);
                    Paint.Style style = Paint.Style.STROKE;
                    Paint paint3 = this.T;
                    paint3.setStyle(style);
                    paint3.setStrokeWidth(bm.O(2.33f));
                    paint3.setStrokeCap(Paint.Cap.ROUND);
                    paint3.setStrokeJoin(Paint.Join.ROUND);
                    paint3.setColor(vxb.p1(f8, v04));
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
            float M10 = z ? f3 : bm.M(21.0f);
            float height = getHeight() - 1;
            int width2 = getWidth();
            if (z) {
                width2 -= bm.M(21.0f);
            }
            canvas.drawLine(M10, height, width2, getHeight() - 1, vxb.h0);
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
            sb.append(fi6.a0(null, null, 2131744902, Integer.valueOf(Math.round(this.i0 * 100.0f))));
        } else if (!this.b0) {
            sb.append(", ");
            sb.append(fi6.M0(this.c0 ? 2131744879 : 2131744901, null));
        } else if (this.e0) {
            sb.append(", ");
            sb.append(fi6.M0(2131744900, null));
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
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_speech_variants, fi6.M0(2131744899, null)));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        View view = this.k0;
        if (view != null) {
            int a = (int) (a() + bm.M(18.0f));
            int M = bm.M(34.0f);
            int round = Math.round(bm.M(this.h == null ? 25.0f : 21.5f) - (M / 2.0f));
            int x = fi6.a0 ? a37.x(21.0f, getWidth(), a) : bm.M(21.0f);
            view.layout(x - bm.M(6.0f), round, bm.M(6.0f) + x + a, M + round);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(this.h == null ? 50.0f : 64.0f) + (this.f ? 1 : 0), TLObject.FLAG_30));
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
        e61 e61Var = this.V;
        if (action == 1) {
            float x = motionEvent.getX();
            if (this.k0 != null && this.l0 != null && x >= r5.getLeft() - bm.M(8.0f)) {
                if (x <= bm.M(8.0f) + r5.getRight() && !e61Var.i) {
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
            e61Var.c(z);
        } else {
            if (action != 2) {
                if (action == 1 || action == 3) {
                    boolean z2 = e61Var.i;
                    e61Var.c(false);
                    if (z2) {
                        if (action == 1) {
                            performHapticFeedback(3);
                            b();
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
        hra hraVar;
        if (i == R.id.acc_action_speech_update && this.e0) {
            b();
            return true;
        }
        if (i != R.id.acc_action_speech_variants || this.k0 == null || (hraVar = this.l0) == null) {
            return super.performAccessibilityAction(i, bundle);
        }
        hraVar.run();
        return true;
    }
}
