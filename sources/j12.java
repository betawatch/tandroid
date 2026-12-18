// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class j12 extends View implements x56 {
    public ValueAnimator A0;
    public final RectF B0;
    public final jo H;
    public final hn I;
    public final Paint J;
    public boolean K;
    public boolean L;
    public Drawable M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public final Paint R;
    public float S;
    public float T;
    public final mq2[] U;
    public final hn V;
    public final v61 W;
    public boolean a;
    public boolean a0;
    public final hn b;
    public final if4 b0;
    public final f6c c;
    public boolean c0;
    public int d;
    public float d0;
    public Drawable e;
    public final hn e0;
    public Drawable f;
    public final hn f0;
    private final Path g0;
    public Drawable h;
    public final Paint h0;
    public final jo i0;
    public float j0;
    public oc k0;
    public final RectF l0;
    public ChatActivityEnterView m0;
    public final pm n;
    public float n0;
    public float o0;
    public float p0;
    public int q0;
    public float r;
    public int r0;
    public float s;
    public boolean s0;
    public final hn t0;
    public Drawable u0;
    public hn0 v0;
    public long w;
    public boolean w0;
    public int x;
    public int x0;
    public boolean y;
    public int y0;
    public int z0;

    public j12(int i, f6c f6cVar, Context context, boolean z) {
        super(context);
        i83 i83Var = i83.h;
        this.b = new hn(this, 0L, 260L, i83Var);
        this.I = new hn(this, 0L, 320L, i83Var);
        this.J = new Paint(1);
        this.O = -1;
        this.P = -1;
        this.R = new Paint(1);
        this.U = new mq2[1];
        this.V = new hn(this, 0L, 420L, i83Var);
        this.W = new v61(this);
        this.b0 = new if4((byte) 1);
        this.e0 = new hn(this, 0L, 420L, i83Var);
        this.f0 = new hn(this, 0L, 500L, i83Var);
        this.g0 = new Path();
        Paint paint = new Paint(1);
        this.h0 = paint;
        jo joVar = new jo(true, true, true);
        this.i0 = joVar;
        this.j0 = 1.0f;
        this.l0 = new RectF();
        this.t0 = new hn(1.0f, this, 0L, 320L, i83Var);
        this.B0 = new RectF();
        this.d = i;
        this.c = f6cVar;
        this.K = z;
        jo joVar2 = new jo(false, false, false);
        this.H = joVar2;
        joVar2.w(cm.M(15.0f));
        joVar2.x(cm.o());
        joVar2.u(-1);
        joVar2.b = 3;
        joVar2.setCallback(this);
        joVar2.N = cm.q.x;
        this.e = y40.e(context, i);
        this.f = y40.e(context, i);
        this.h = y40.e(context, i);
        this.n = new pm(cm.M(14.0f), this);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cm.M(2.0f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        joVar.setCallback(this);
        joVar.u(-1);
        joVar.w(cm.M(12.0f));
        joVar.x(cm.o());
        joVar.b = 17;
    }

    public final void a() {
        ValueAnimator valueAnimator = this.A0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.9f, 1.0f);
        this.A0 = ofFloat;
        ofFloat.addUpdateListener(new h12(this, (byte) 1));
        this.A0.addListener(new fa1((Object) this, (byte) 13));
        this.A0.setDuration(180L);
        this.A0.setInterpolator(new OvershootInterpolator());
        this.A0.start();
    }

    public boolean b() {
        return false;
    }

    public boolean c() {
        return false;
    }

    @Override // x56
    public final void d(RectF rectF) {
        float circleWidth = getCircleWidth();
        float circleHeight = getCircleHeight();
        float measuredWidth = (getMeasuredWidth() - cm.M(4.0f)) - this.S;
        float measuredHeight = (getMeasuredHeight() - cm.M(4.0f)) - this.T;
        rectF.set(measuredWidth - circleWidth, measuredHeight - circleHeight, measuredWidth, measuredHeight);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (!this.L) {
            super.draw(canvas);
            return;
        }
        canvas.saveLayerAlpha(-cm.M(6.0f), -cm.M(6.0f), getWidth(), getHeight(), v18.d4, 31);
        super.draw(canvas);
        float M = cm.M(18.0f);
        RectF rectF = this.B0;
        float f = M / 2.0f;
        float M2 = (rectF.left + f) - cm.M(6.0f);
        float M3 = (rectF.top + f) - cm.M(6.0f);
        canvas.drawCircle(M2, M3, cm.M(2.0f) + f, j6c.ym);
        canvas.drawCircle(M2, M3, f, this.J);
        if (this.M == null) {
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.mini_switch_lock).mutate();
            this.M = mutate;
            int i = this.x0;
            this.N = i;
            mutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        if (this.N != this.x0) {
            Drawable drawable = this.M;
            int i2 = this.x0;
            this.N = i2;
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        }
        this.M.setBounds((int) (M2 - cm.M(8.0f)), (int) (M3 - cm.M(8.0f)), (int) (M2 + cm.M(8.0f)), (int) (M3 + cm.M(8.0f)));
        this.M.draw(canvas);
        canvas.restore();
    }

    public boolean e() {
        return true;
    }

    @Override // x56
    public final void f(Canvas canvas, float f) {
        float U1;
        float U12;
        float X1;
        float f2;
        float f3;
        int i = this.Q;
        if (i != 0) {
            Paint paint = this.R;
            paint.setColor(i);
            paint.setAlpha((int) (Color.alpha(this.Q) * f));
            float f4 = this.V.c;
            float f5 = this.I.c;
            if (this.w0) {
                U1 = cm.U1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - cm.M(4.0f), f4) - this.S;
                X1 = getCircleHeight() * f4;
                U12 = ((getMeasuredHeight() - this.T) - cm.M(4.0f)) - (X1 / 2.0f);
            } else {
                U1 = cm.U1(cm.U1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - cm.M(4.0f), f4) - this.S, getMeasuredWidth() - cm.M(9.0f), f5);
                U12 = cm.U1(((getMeasuredHeight() - this.T) - cm.M(4.0f)) - (getCircleHeight() / 2.0f), getMeasuredHeight() - cm.M(24.0f), f5);
                X1 = cm.X1(f5, getCircleHeight(), cm.M(32.0f)) * f4;
            }
            float U13 = cm.U1(getCircleWidth(), this.H.c() + cm.M(this.K ? 20.0f : 22.0f), f5) * f4;
            if (f4 > 0.0f && U13 > 0.0f && X1 > 0.0f) {
                RectF rectF = cm.P;
                float f6 = X1 / 2.0f;
                rectF.set(U1 - U13, U12 - f6, U1, f6 + U12);
                rectF.inset(-cm.M(4.0f), -cm.M(4.0f));
                float min = (Math.min(U13, X1) / 2.0f) + cm.M(4.0f);
                canvas.drawRoundRect(rectF, min, min, paint);
            }
            jo joVar = this.i0;
            float i2 = (1.0f - f5) * joVar.i();
            if (i2 > 0.0f) {
                float max = Math.max(joVar.c() + cm.M(9.0f), cm.M(18.0f));
                if (this.w0) {
                    f2 = U1 - cm.M(50.0f);
                    f3 = (max / 2.0f) + (U12 - (getCircleHeight() / 2.0f));
                } else {
                    float f7 = max / 2.0f;
                    float measuredWidth = (getMeasuredWidth() - this.S) - f7;
                    float measuredHeight = (getMeasuredHeight() - this.T) - f7;
                    f2 = measuredWidth;
                    f3 = measuredHeight;
                }
                canvas.drawCircle(f2, f3, ((max / 2.0f) + cm.M(2.0f)) * i2 * this.j0, paint);
            }
        }
        draw(canvas);
    }

    public final void g(int i, boolean z) {
        this.i0.t(i <= 0 ? "" : String.valueOf(i), z, true);
        invalidate();
    }

    public int getCircleHeight() {
        int i = this.P;
        return i >= 0 ? i : getMeasuredHeight() - cm.M(8.0f);
    }

    public int getCircleWidth() {
        int i = this.O;
        return i >= 0 ? i : getMeasuredHeight() - cm.M(8.0f);
    }

    public int getFillColor() {
        return j6c.u0(j6c.Je, this.c);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [int, short] */
    public final void h(boolean z) {
        if (this.c0 != z || ((z && Math.abs(this.d0 - (-3.0f)) >= 0.01f) || !this.a0)) {
            this.a0 = true;
            if (!this.c0 && z) {
                this.f0.e(true, 0.0f);
            }
            hn hnVar = this.e0;
            hnVar.f = (int) ((!z || hnVar.c < 1.0f) ? 0L : 650L);
            this.c0 = z;
            this.d0 = z ? -3.0f : 1.0f;
            invalidate();
        }
    }

    public final void i(int i, long j, boolean z) {
        if (this.w == j && this.x == i) {
            return;
        }
        this.w = j;
        this.x = i;
        jo joVar = this.H;
        if (j > 0) {
            joVar.t(fhb.h1(false, "⭐️".concat(on6.E(j * Math.max(1, i), ',')), this.U), z, true);
        } else {
            joVar.t("", z, true);
        }
        if (z) {
            invalidate();
        } else {
            this.I.a(this.w > 0);
        }
    }

    public boolean j() {
        return this instanceof f32;
    }

    public final void k() {
        boolean z = this.K;
        f6c f6cVar = this.c;
        int u0 = z ? -1 : j6c.u0(j6c.Je, f6cVar);
        int u02 = j6c.u0(j6c.Fl, f6cVar);
        int u03 = j6c.u0(j6c.Nf, f6cVar);
        if (u0 != this.x0 || u02 != this.y0 || u03 != this.z0) {
            this.x0 = u0;
            this.y0 = u02;
            this.z0 = u03;
            Drawable drawable = this.e;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            drawable.setColorFilter(new PorterDuffColorFilter(u0, mode));
            this.f.setColorFilter(new PorterDuffColorFilter(Color.argb(v18.J2, Color.red(u02), Color.green(u02), Color.blue(u02)), mode));
            this.h.setColorFilter(new PorterDuffColorFilter(u03, mode));
        }
        boolean z2 = this.K;
        Paint paint = this.J;
        if (z2) {
            paint.setColor(j6c.u0(j6c.Je, f6cVar));
        } else if (j()) {
            paint.setColor(getFillColor());
        } else {
            paint.setColor(lq2.o(-1, 75));
        }
    }

    public final int l() {
        getMeasuredHeight();
        return m();
    }

    public final int m() {
        return (int) cm.U1(this.S + getCircleWidth() + this.S, cm.M(this.K ? 20.0f : 22.0f) + cm.M(18.0f) + this.H.d, (this.w > 0 ? 1.0f : 0.0f) * (e() ? 1.0f : 0.0f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c4, code lost:
    
        if ((android.os.SystemClock.uptimeMillis() - r2.H6) < 1200) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:144:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0760  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x07cc  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x03e1  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        long j;
        boolean z;
        long j2;
        boolean z2;
        Paint paint;
        int z3;
        int measuredHeight;
        float d;
        float f;
        float U1;
        float U12;
        float X1;
        int i;
        float f2;
        float f3;
        Paint paint2;
        float f4;
        float i2;
        float measuredWidth;
        float measuredHeight2;
        float f5;
        float f6;
        float f7;
        float f8;
        int i3;
        float f9;
        float f10;
        int i4;
        float f11;
        float f12;
        float f13;
        float sin;
        float sin2;
        ChatActivityEnterView chatActivityEnterView;
        ns3 ns3Var;
        int save = canvas.save();
        if (this.K) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), v18.d4, 31);
        }
        k();
        float O = cm.O(3.0f);
        float O2 = cm.O(38.0f);
        float O3 = cm.O(20.0f);
        jo joVar = this.H;
        RectF rectF = this.B0;
        rectF.set((getMeasuredWidth() - cm.U1(Math.max(O2, joVar.c() + O3), O2, this.s)) - O, (getMeasuredHeight() - O2) - O, getMeasuredWidth() - O, getMeasuredHeight() - O);
        if (this.k0 != null && this.K && this.w <= 0 && Math.abs(rectF.width() - rectF.height()) < 1.0f) {
            ChatActivityEnterView chatActivityEnterView2 = this.m0;
            if (chatActivityEnterView2 != null) {
                boolean z4 = chatActivityEnterView2.W1 || chatActivityEnterView2.V1 != null || ((ns3Var = chatActivityEnterView2.m1) != null && ns3Var.q());
                if (chatActivityEnterView2.T3 != null || chatActivityEnterView2.W3 != null || (chatActivityEnterView2.Z0() && !z4)) {
                    j = 1200;
                    chatActivityEnterView2.H6 = SystemClock.uptimeMillis();
                } else if (chatActivityEnterView2.H6 != 0) {
                    j = 1200;
                }
            }
            j = 1200;
            z = true;
            if (!z || this.k0 == null || (chatActivityEnterView = this.m0) == null || chatActivityEnterView.H6 == 0) {
                j2 = 0;
            } else {
                j2 = 0;
                long uptimeMillis = SystemClock.uptimeMillis() - this.m0.H6;
                if (j - uptimeMillis > 0) {
                    postInvalidateDelayed(1216 - uptimeMillis);
                }
            }
            z2 = this.K;
            paint = this.J;
            if (z2) {
                canvas2.drawRoundRect(rectF, cm.M(19.0f), cm.M(19.0f), paint);
            }
            if (z) {
                this.k0.c(canvas2, rectF, paint.getColor());
            }
            Drawable drawable = !c() ? this.f : this.e;
            if (this.K) {
                z3 = fr1.z(2, getMeasuredWidth() - (getMeasuredHeight() / 2), drawable);
                measuredHeight = (getMeasuredHeight() - drawable.getIntrinsicHeight()) / 2;
                if (b()) {
                    measuredHeight -= cm.M(1.0f);
                } else {
                    z3 += cm.M(2.0f);
                }
            } else {
                z3 = Math.round((rectF.right - (rectF.height() / 2.0f)) - (drawable.getIntrinsicWidth() / 2.0f));
                measuredHeight = Math.round(((rectF.height() / 2.0f) + rectF.top) - (drawable.getIntrinsicHeight() / 2.0f));
            }
            float d2 = this.e0.d(this.c0);
            d = this.V.d(e());
            float d3 = (1.0f - this.r) * this.I.d(this.w <= j2 && !this.y);
            float e = this.t0.e(false, 1.0f);
            if (d < 1.0f) {
                canvas2.save();
                float f14 = 1.0f - e;
                canvas2.translate((-cm.M(24.0f)) * f14, cm.M(24.0f) * f14);
                float U13 = cm.U1(0.35f, 1.0f, e);
                float f15 = z3;
                float f16 = measuredHeight;
                canvas2.scale(U13, U13, (drawable.getIntrinsicWidth() / 2.0f) + f15, (drawable.getIntrinsicHeight() / 2.0f) + f16);
                canvas2.rotate(60.0f * f14, (drawable.getIntrinsicWidth() / 2.0f) + f15, (drawable.getIntrinsicHeight() / 2.0f) + f16);
                if (z) {
                    float f17 = this.k0.f.c;
                    if (f17 <= 0.001f) {
                        f13 = 0.001f;
                        sin = 0.0f;
                    } else {
                        f13 = 0.001f;
                        double f18 = r5.f() * 6.283185307179586d;
                        sin = ((float) Math.sin((Math.sin(f18 / 3.0999999046325684d) * 0.6000000238418579d) + (f18 / 1.2999999523162842d))) * cm.M(1.25f) * f17;
                    }
                    canvas2.translate(0.0f, sin);
                    float f19 = this.k0.f.c;
                    if (f19 <= f13) {
                        sin2 = 0.0f;
                    } else {
                        double f20 = r5.f() * 6.283185307179586d;
                        sin2 = ((float) Math.sin((Math.sin(f20 / 2.9000000953674316d) * 0.5d) + (f20 / 1.7000000476837158d) + 1.100000023841858d)) * f19 * 3.5f;
                    }
                    canvas2.rotate(sin2, (drawable.getIntrinsicWidth() / 2.0f) + f15, (drawable.getIntrinsicHeight() / 2.0f) + f16);
                }
                drawable.setBounds(z3, measuredHeight, drawable.getIntrinsicWidth() + z3, drawable.getIntrinsicHeight() + measuredHeight);
                drawable.setAlpha((int) (cm.U1(1.0f, 0.6f, this.b.d(this.a)) * (1.0f - d3) * 255.0f));
                drawable.draw(canvas2);
                canvas2.restore();
            }
            if (z && d < 1.0f) {
                this.k0.b(canvas2, rectF, this.x0, paint.getColor());
            }
            if (this.w0) {
                f = 9.0f;
                U1 = cm.U1(cm.U1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - cm.M(4.0f), d) - this.S, getMeasuredWidth() - cm.M(9.0f), d3);
                U12 = cm.U1(((getMeasuredHeight() - this.T) - cm.M(4.0f)) - (getCircleHeight() / 2.0f), getMeasuredHeight() - cm.M(24.0f), d3);
                X1 = cm.X1(d3, getCircleHeight(), cm.M(32.0f)) * d;
            } else {
                U1 = cm.U1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - cm.M(4.0f), d) - this.S;
                X1 = getCircleHeight() * d;
                f = 9.0f;
                U12 = ((getMeasuredHeight() - this.T) - cm.M(4.0f)) - (X1 / 2.0f);
            }
            float f21 = U12;
            float f22 = U1;
            Drawable drawable2 = drawable;
            float U14 = cm.U1(getCircleWidth(), joVar.c() + cm.M(!this.K ? 20.0f : 22.0f), d3);
            float U15 = cm.U1(U14, X1, this.s) * d;
            float f23 = U14 - U15;
            float f24 = f22 - (U15 / 2.0f);
            setPivotX(f24);
            setPivotY(f21);
            int i5 = z3;
            int i6 = measuredHeight;
            float U16 = cm.U1(1.0f, 0.79f, this.r);
            if (d <= 0.0f) {
                canvas2.save();
                this.g0.rewind();
                float min = Math.min(U15, X1) / 2.0f;
                RectF rectF2 = cm.P;
                float f25 = f22 - U15;
                float f26 = X1 / 2.0f;
                float f27 = f21 - f26;
                boolean z5 = z;
                float f28 = f21 + f26;
                rectF2.set(f25, f27, f22, f28);
                this.g0.addRoundRect(rectF2, min, min, Path.Direction.CW);
                float centerX = rectF2.centerX();
                float centerY = rectF2.centerY();
                if (this.r > 0.0f) {
                    Drawable drawable3 = this.u0;
                    if (drawable3 == null) {
                        i = save;
                        drawable3 = getContext().getResources().getDrawable(R.drawable.send_outline);
                        this.u0 = drawable3;
                    } else {
                        i = save;
                    }
                    f3 = d3;
                    drawable3.setColorFilter(paint.getColor(), PorterDuff.Mode.MULTIPLY);
                    rw3.d(this.u0, centerX, centerY, 17);
                    rw3.b(canvas2, this.u0, this.r);
                } else {
                    i = save;
                    f3 = d3;
                }
                canvas2.scale(U16, U16, centerX, centerY);
                if (this.v0 != null) {
                    Rect rect = cm.Q;
                    rectF2.round(rect);
                    rect.inset(-cm.M(7.0f), -cm.M(7.0f));
                    this.v0.setBounds(rect);
                    this.v0.draw(canvas2);
                }
                if (!this.K) {
                    canvas2.drawPath(this.g0, paint);
                }
                canvas2.clipPath(this.g0);
                int i7 = (d2 > 0.0f ? 1 : (d2 == 0.0f ? 0 : -1));
                if (i7 > 0) {
                    Paint paint3 = this.h0;
                    paint3.setColor(-1);
                    paint3.setAlpha((int) (d2 * 255.0f));
                    float M = cm.M(8.66f);
                    rectF2.set(f24 - M, f21 - M, f24 + M, M + f21);
                    if (this.a0) {
                        long currentTimeMillis = System.currentTimeMillis() % 5400;
                        float f29 = (1520 * currentTimeMillis) / 5400.0f;
                        float max = Math.max(0.0f, f29 - 20.0f);
                        int i8 = 0;
                        while (i8 < 4) {
                            int i9 = i8 * 1350;
                            if4 if4Var = this.b0;
                            f29 += if4Var.getInterpolation((r38 - i9) / 667.0f) * 250.0f;
                            max += if4Var.getInterpolation((r38 - (i9 + 667)) / 667.0f) * 250.0f;
                            i8++;
                            currentTimeMillis = currentTimeMillis;
                        }
                        f6 = f22;
                        f7 = f24;
                        canvas2 = canvas;
                        paint2 = paint;
                        f8 = d2;
                        i3 = i5;
                        f9 = f25;
                        f10 = f26;
                        f4 = 0.0f;
                        i4 = i7;
                        f12 = 0.6f;
                        canvas2.drawArc(cm.P, max, f29 - max, false, paint3);
                    } else {
                        f6 = f22;
                        f7 = f24;
                        paint2 = paint;
                        f8 = d2;
                        i3 = i5;
                        f9 = f25;
                        f10 = f26;
                        f4 = 0.0f;
                        i4 = i7;
                        f12 = 0.6f;
                        canvas2 = canvas;
                        canvas2.drawArc(rectF2, (-90.0f) + ((((System.currentTimeMillis() % 3000) / 1000.0f) * 120.0f) % 360.0f), this.f0.e(false, this.d0) * 360.0f, false, paint3);
                    }
                    canvas2.save();
                    float U17 = cm.U1(1.0f, f12, f8);
                    canvas2.scale(U17, U17, f7, f21);
                    invalidate();
                } else {
                    f6 = f22;
                    f7 = f24;
                    paint2 = paint;
                    f8 = d2;
                    i3 = i5;
                    f9 = f25;
                    f10 = f26;
                    f4 = 0.0f;
                    i4 = i7;
                }
                if (f3 > f4) {
                    if (this.w0) {
                        joVar.o((f6 - joVar.d) - cm.M(11.0f), f27, f6 - cm.M(11.0f), f28);
                    } else if (this.K) {
                        joVar.o(rectF.left + cm.M(10.0f), rectF.top, rectF.right, rectF.bottom);
                    } else {
                        joVar.o((getMeasuredWidth() - joVar.d) - cm.M(20.0f), getMeasuredHeight() - cm.M(48.0f), getMeasuredWidth() - cm.M(20.0f), getMeasuredHeight());
                    }
                    f11 = 1.0f;
                    joVar.C = (int) ((1.0f - f8) * f3 * 255.0f);
                    joVar.draw(canvas2);
                } else {
                    f11 = 1.0f;
                }
                this.h.setAlpha((int) ((f11 - f3) * (f11 - f8) * 255.0f));
                int i10 = this.O;
                Drawable drawable4 = this.h;
                if (i10 > 0) {
                    drawable4.setBounds((int) (f7 - (drawable4.getIntrinsicWidth() / 2.0f)), (int) (f21 - (this.h.getIntrinsicHeight() / 2.0f)), (int) ((this.h.getIntrinsicWidth() / 2.0f) + f7), (int) ((this.h.getIntrinsicHeight() / 2.0f) + f21));
                } else {
                    drawable4.setBounds(i3, i6, drawable2.getIntrinsicWidth() + i3, drawable2.getIntrinsicHeight() + i6);
                }
                if (d >= 1.0f && f3 <= f4 && f8 <= f4 && U15 > f4) {
                    this.n0 = f7;
                    this.o0 = f21;
                    this.p0 = f10;
                    this.q0 = this.h.getBounds().left;
                    this.r0 = this.h.getBounds().top;
                    this.s0 = true;
                }
                this.h.draw(canvas2);
                if (!z5 || f8 > f4 || f3 > f4 || U15 <= f4) {
                    f2 = f6;
                } else {
                    RectF rectF3 = this.l0;
                    f2 = f6;
                    rectF3.set(f9, f27, f2, f28);
                    this.k0.b(canvas2, rectF3, this.x0, paint2.getColor());
                }
                if (i4 > 0) {
                    canvas2.restore();
                }
                canvas2.restore();
            } else {
                i = save;
                f2 = f22;
                f3 = d3;
                paint2 = paint;
                f4 = 0.0f;
            }
            jo joVar2 = this.i0;
            i2 = (1.0f - f3) * joVar2.i();
            if (!this.L) {
                float max2 = Math.max(joVar2.c() + cm.M(f), cm.M(18.0f));
                if (this.w0) {
                    measuredWidth = (f2 - cm.M(50.0f)) + f23;
                    measuredHeight2 = (max2 / 2.0f) + (f21 - (getCircleHeight() / 2.0f));
                    f5 = cm.M(0.66f);
                } else {
                    float f30 = max2 / 2.0f;
                    measuredWidth = (getMeasuredWidth() - this.S) - f30;
                    measuredHeight2 = (getMeasuredHeight() - this.T) - f30;
                    f5 = f4;
                }
                float f31 = max2 / 2.0f;
                joVar2.setBounds((int) (measuredWidth - f31), (int) ((measuredHeight2 - f31) - f5), (int) (measuredWidth + f31), (int) ((measuredHeight2 + f31) - f5));
                if (i2 > f4) {
                    float U18 = cm.U1(1.0f, 0.85f, this.r);
                    canvas2.save();
                    canvas2.scale(U18, U18, measuredWidth, measuredHeight2);
                    if (!this.K) {
                        canvas2.drawCircle(measuredWidth, measuredHeight2, (cm.M(2.0f) + f31) * i2 * this.j0, j6c.ym);
                        canvas2.drawCircle(measuredWidth, measuredHeight2, f31 * i2 * this.j0, paint2);
                    }
                    joVar2.C = (int) (i2 * 255.0f);
                    joVar2.draw(canvas2);
                    canvas2.restore();
                }
            }
            if (i2 < 1.0f) {
                int M2 = cm.M(8.0f);
                float f32 = f3;
                int U19 = (int) cm.U1(((getMeasuredWidth() - (getCircleWidth() / 2.0f)) - this.S) + cm.M(12.0f), f2 - cm.M(2.0f), f32);
                int U110 = (int) cm.U1(((getMeasuredHeight() - (getCircleHeight() / 2.0f)) - this.T) + cm.M(10.0f), getMeasuredHeight() - cm.M(12.0f), f32);
                int i11 = U19 - M2;
                int i12 = U110 - M2;
                int i13 = U19 + M2;
                int i14 = U110 + M2;
                pm pmVar = this.n;
                pmVar.setBounds(i11, i12, i13, i14);
                pmVar.w = (int) ((1.0f - i2) * 255.0f);
                pmVar.draw(canvas2);
            }
            if (!this.K) {
                canvas2.restore();
            }
            canvas2.restoreToCount(i);
            super.onDraw(canvas);
        }
        j = 1200;
        z = false;
        if (z) {
        }
        j2 = 0;
        z2 = this.K;
        paint = this.J;
        if (z2) {
        }
        if (z) {
        }
        if (!c()) {
        }
        if (this.K) {
        }
        float d22 = this.e0.d(this.c0);
        d = this.V.d(e());
        float d32 = (1.0f - this.r) * this.I.d(this.w <= j2 && !this.y);
        float e2 = this.t0.e(false, 1.0f);
        if (d < 1.0f) {
        }
        if (z) {
            this.k0.b(canvas2, rectF, this.x0, paint.getColor());
        }
        if (this.w0) {
        }
        float f212 = U12;
        float f222 = U1;
        Drawable drawable22 = drawable;
        float U142 = cm.U1(getCircleWidth(), joVar.c() + cm.M(!this.K ? 20.0f : 22.0f), d32);
        float U152 = cm.U1(U142, X1, this.s) * d;
        float f232 = U142 - U152;
        float f242 = f222 - (U152 / 2.0f);
        setPivotX(f242);
        setPivotY(f212);
        int i52 = z3;
        int i62 = measuredHeight;
        float U162 = cm.U1(1.0f, 0.79f, this.r);
        if (d <= 0.0f) {
        }
        jo joVar22 = this.i0;
        i2 = (1.0f - f3) * joVar22.i();
        if (!this.L) {
        }
        if (i2 < 1.0f) {
        }
        if (!this.K) {
        }
        canvas2.restoreToCount(i);
        super.onDraw(canvas);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0053, code lost:
    
        if (r0 < (r3 - ((int) cm.U1((r8.T + getCircleHeight()) + r8.T, cm.M(32.0f), r8.w > 0 ? 1.0f : 0.0f)))) goto L14;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() <= 0.0f) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            if (motionEvent.getX() >= getWidth() - l()) {
                float y = motionEvent.getY();
                int height = getHeight();
                getMeasuredHeight();
            }
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBlurredBackgroundDrawable(hn0 hn0Var) {
        this.v0 = hn0Var;
        hn0Var.s(cm.M(22.0f));
        this.v0.r(cm.M(4.0f));
    }

    public void setCircleSize(int i) {
        this.O = i;
        this.P = i;
    }

    public void setEffect(long j) {
        TLRPC.TL_availableEffect Z0 = ep7.s1(ztc.w0).Z0(j);
        setEmoji(Z0 != null ? m14.g(Z0.emoticon) : null);
    }

    public void setEmoji(Drawable drawable) {
        this.n.g(drawable, true);
    }

    public void setEphemeralFactor(float f) {
        if (this.r != f) {
            this.r = f;
            invalidate();
        }
    }

    public void setIconDimmed(boolean z) {
        if (this.a != z) {
            this.a = z;
            invalidate();
        }
    }

    public void setLocked(boolean z) {
        if (this.L == z) {
            return;
        }
        this.L = z;
        invalidate();
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        this.W.c(z);
    }

    public void setResourceId(int i) {
        if (this.d != i) {
            this.d = i;
            this.e = getContext().getResources().getDrawable(i).mutate();
            this.f = getContext().getResources().getDrawable(i).mutate();
            this.h = getContext().getResources().getDrawable(i).mutate();
            invalidate();
        }
    }

    public void setSameWidthFactor(float f) {
        if (this.s != f) {
            this.s = f;
            invalidate();
        }
    }

    @Override // x56
    public /* bridge */ /* synthetic */ void setScrimHidden(boolean z) {
        nk4.b(this, z);
    }

    public void setScrimViewBackgroundColor(int i) {
        this.Q = i;
        this.R.setColor(i);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.i0 || drawable == this.n || drawable == this.H || super.verifyDrawable(drawable);
    }
}
