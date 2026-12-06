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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class h02 extends View implements ry5 {
    public final zn E;
    public final zm F;
    public final Paint G;
    public boolean H;
    public boolean I;
    public Drawable J;
    public int K;
    public int L;
    public int M;
    public int N;
    public final Paint O;
    public float P;
    public float Q;
    public final ro2[] R;
    public final zm S;
    public final z51 T;
    public boolean U;
    public final bb4 V;
    public boolean W;
    public boolean a;
    public float a0;
    public final zm b;
    public final zm b0;
    public final nvb c;
    public final zm c0;
    public int d;
    private final Path d0;
    public Drawable e;
    public final Paint e0;
    public Drawable f;
    public final zn f0;
    public float g0;
    public Drawable h;
    public nc h0;
    public final RectF i0;
    public ChatActivityEnterView j0;
    public float k0;
    public float l0;
    public float m0;
    public final hm n;
    public int n0;
    public int o0;
    public boolean p0;
    public final zm q0;
    public float r;
    public Drawable r0;
    public float s;
    public lm0 s0;
    public boolean t0;
    public int u0;
    public int v0;
    public long w;
    public int w0;
    public int x;
    public ValueAnimator x0;
    public boolean y;
    public final RectF y0;

    public h02(int i, nvb nvbVar, Context context, boolean z) {
        super(context);
        n63 n63Var = n63.h;
        this.b = new zm(this, 0L, 260L, n63Var);
        this.F = new zm(this, 0L, 320L, n63Var);
        this.G = new Paint(1);
        this.L = -1;
        this.M = -1;
        this.O = new Paint(1);
        this.R = new ro2[1];
        this.S = new zm(this, 0L, 420L, n63Var);
        this.T = new z51(this);
        this.V = new bb4((byte) 1);
        this.b0 = new zm(this, 0L, 420L, n63Var);
        this.c0 = new zm(this, 0L, 500L, n63Var);
        this.d0 = new Path();
        Paint paint = new Paint(1);
        this.e0 = paint;
        zn znVar = new zn(true, true, true);
        this.f0 = znVar;
        this.g0 = 1.0f;
        this.i0 = new RectF();
        this.q0 = new zm(1.0f, this, 0L, 320L, n63Var);
        this.y0 = new RectF();
        this.d = i;
        this.c = nvbVar;
        this.H = z;
        zn znVar2 = new zn(false, false, false);
        this.E = znVar2;
        znVar2.w(ul.M(15.0f));
        znVar2.x(ul.o());
        znVar2.u(-1);
        znVar2.b = 3;
        znVar2.setCallback(this);
        znVar2.N = ul.q.x;
        this.e = f10.e(context, i);
        this.f = f10.e(context, i);
        this.h = f10.e(context, i);
        this.n = new hm(ul.M(14.0f), this);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ul.M(2.0f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        znVar.setCallback(this);
        znVar.u(-1);
        znVar.w(ul.M(12.0f));
        znVar.x(ul.o());
        znVar.b = 17;
    }

    public final void a() {
        ValueAnimator valueAnimator = this.x0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.9f, 1.0f);
        this.x0 = ofFloat;
        ofFloat.addUpdateListener(new lt1(this, (byte) 1));
        this.x0.addListener(new f91((Object) this, (byte) 12));
        this.x0.setDuration(180L);
        this.x0.setInterpolator(new OvershootInterpolator());
        this.x0.start();
    }

    public boolean b() {
        return false;
    }

    public boolean c() {
        return false;
    }

    @Override // ry5
    public final void d(RectF rectF) {
        float circleWidth = getCircleWidth();
        float circleHeight = getCircleHeight();
        float measuredWidth = (getMeasuredWidth() - ul.M(4.0f)) - this.P;
        float measuredHeight = (getMeasuredHeight() - ul.M(4.0f)) - this.Q;
        rectF.set(measuredWidth - circleWidth, measuredHeight - circleHeight, measuredWidth, measuredHeight);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (!this.I) {
            super.draw(canvas);
            return;
        }
        canvas.saveLayerAlpha(-ul.M(6.0f), -ul.M(6.0f), getWidth(), getHeight(), yt7.d4, 31);
        super.draw(canvas);
        float M = ul.M(18.0f);
        RectF rectF = this.y0;
        float f = M / 2.0f;
        float M2 = (rectF.left + f) - ul.M(6.0f);
        float M3 = (rectF.top + f) - ul.M(6.0f);
        canvas.drawCircle(M2, M3, ul.M(2.0f) + f, svb.Em);
        canvas.drawCircle(M2, M3, f, this.G);
        if (this.J == null) {
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.mini_switch_lock).mutate();
            this.J = mutate;
            int i = this.u0;
            this.K = i;
            mutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        if (this.K != this.u0) {
            Drawable drawable = this.J;
            int i2 = this.u0;
            this.K = i2;
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        }
        this.J.setBounds((int) (M2 - ul.M(8.0f)), (int) (M3 - ul.M(8.0f)), (int) (M2 + ul.M(8.0f)), (int) (M3 + ul.M(8.0f)));
        this.J.draw(canvas);
        canvas.restore();
    }

    @Override // ry5
    public final void e(Canvas canvas, float f) {
        float T1;
        float T12;
        float W1;
        float f2;
        float f3;
        int i = this.N;
        if (i != 0) {
            Paint paint = this.O;
            paint.setColor(i);
            paint.setAlpha((int) (Color.alpha(this.N) * f));
            float f4 = this.S.c;
            float f5 = this.F.c;
            if (this.t0) {
                T1 = ul.T1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - ul.M(4.0f), f4) - this.P;
                W1 = getCircleHeight() * f4;
                T12 = ((getMeasuredHeight() - this.Q) - ul.M(4.0f)) - (W1 / 2.0f);
            } else {
                T1 = ul.T1(ul.T1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - ul.M(4.0f), f4) - this.P, getMeasuredWidth() - ul.M(9.0f), f5);
                T12 = ul.T1(((getMeasuredHeight() - this.Q) - ul.M(4.0f)) - (getCircleHeight() / 2.0f), getMeasuredHeight() - ul.M(24.0f), f5);
                W1 = ul.W1(f5, getCircleHeight(), ul.M(32.0f)) * f4;
            }
            float T13 = ul.T1(getCircleWidth(), this.E.c() + ul.M(this.H ? 20.0f : 22.0f), f5) * f4;
            if (f4 > 0.0f && T13 > 0.0f && W1 > 0.0f) {
                RectF rectF = ul.P;
                float f6 = W1 / 2.0f;
                rectF.set(T1 - T13, T12 - f6, T1, f6 + T12);
                rectF.inset(-ul.M(4.0f), -ul.M(4.0f));
                float min = (Math.min(T13, W1) / 2.0f) + ul.M(4.0f);
                canvas.drawRoundRect(rectF, min, min, paint);
            }
            zn znVar = this.f0;
            float i2 = (1.0f - f5) * znVar.i();
            if (i2 > 0.0f) {
                float max = Math.max(znVar.c() + ul.M(9.0f), ul.M(18.0f));
                if (this.t0) {
                    f2 = T1 - ul.M(50.0f);
                    f3 = (max / 2.0f) + (T12 - (getCircleHeight() / 2.0f));
                } else {
                    float f7 = max / 2.0f;
                    float measuredWidth = (getMeasuredWidth() - this.P) - f7;
                    float measuredHeight = (getMeasuredHeight() - this.Q) - f7;
                    f2 = measuredWidth;
                    f3 = measuredHeight;
                }
                canvas.drawCircle(f2, f3, ((max / 2.0f) + ul.M(2.0f)) * i2 * this.g0, paint);
            }
        }
        draw(canvas);
    }

    public boolean f() {
        return true;
    }

    public final void g(int i, boolean z) {
        this.f0.t(i <= 0 ? "" : String.valueOf(i), z, true);
        invalidate();
    }

    public int getCircleHeight() {
        int i = this.M;
        return i >= 0 ? i : getMeasuredHeight() - ul.M(8.0f);
    }

    public int getCircleWidth() {
        int i = this.L;
        return i >= 0 ? i : getMeasuredHeight() - ul.M(8.0f);
    }

    public int getFillColor() {
        return svb.w0(svb.Pe, this.c);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [int, short] */
    public final void h(boolean z) {
        if (this.W != z || ((z && Math.abs(this.a0 - (-3.0f)) >= 0.01f) || !this.U)) {
            this.U = true;
            if (!this.W && z) {
                this.c0.e(true, 0.0f);
            }
            zm zmVar = this.b0;
            zmVar.f = (int) ((!z || zmVar.c < 1.0f) ? 0L : 650L);
            this.W = z;
            this.a0 = z ? -3.0f : 1.0f;
            invalidate();
        }
    }

    public final void i(int i, long j, boolean z) {
        if (this.w == j && this.x == i) {
            return;
        }
        this.w = j;
        this.x = i;
        zn znVar = this.E;
        if (j > 0) {
            znVar.t(c7b.Z0(false, "⭐️".concat(fg6.E(j * Math.max(1, i), ',')), this.R), z, true);
        } else {
            znVar.t("", z, true);
        }
        if (z) {
            invalidate();
        } else {
            this.F.a(this.w > 0);
        }
    }

    public boolean j() {
        return this instanceof d22;
    }

    public final void k() {
        boolean z = this.H;
        nvb nvbVar = this.c;
        int w0 = z ? -1 : svb.w0(svb.Pe, nvbVar);
        int w02 = svb.w0(svb.Ll, nvbVar);
        int w03 = svb.w0(svb.Tf, nvbVar);
        if (w0 != this.u0 || w02 != this.v0 || w03 != this.w0) {
            this.u0 = w0;
            this.v0 = w02;
            this.w0 = w03;
            Drawable drawable = this.e;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            drawable.setColorFilter(new PorterDuffColorFilter(w0, mode));
            this.f.setColorFilter(new PorterDuffColorFilter(Color.argb(yt7.J2, Color.red(w02), Color.green(w02), Color.blue(w02)), mode));
            this.h.setColorFilter(new PorterDuffColorFilter(w03, mode));
        }
        boolean z2 = this.H;
        Paint paint = this.G;
        if (z2) {
            paint.setColor(svb.w0(svb.Pe, nvbVar));
        } else if (j()) {
            paint.setColor(getFillColor());
        } else {
            paint.setColor(qo2.o(-1, 75));
        }
    }

    public final int l() {
        getMeasuredHeight();
        return m();
    }

    public final int m() {
        return (int) ul.T1(this.P + getCircleWidth() + this.P, ul.M(this.H ? 20.0f : 22.0f) + ul.M(18.0f) + this.E.d, (this.w > 0 ? 1.0f : 0.0f) * (f() ? 1.0f : 0.0f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c4, code lost:
    
        if ((android.os.SystemClock.uptimeMillis() - r2.E6) < 1200) goto L42;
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
        int A;
        int measuredHeight;
        float d;
        float f;
        float T1;
        float T12;
        float W1;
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
        ip3 ip3Var;
        int save = canvas.save();
        if (this.H) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), yt7.d4, 31);
        }
        k();
        float O = ul.O(3.0f);
        float O2 = ul.O(38.0f);
        float O3 = ul.O(20.0f);
        zn znVar = this.E;
        RectF rectF = this.y0;
        rectF.set((getMeasuredWidth() - ul.T1(Math.max(O2, znVar.c() + O3), O2, this.s)) - O, (getMeasuredHeight() - O2) - O, getMeasuredWidth() - O, getMeasuredHeight() - O);
        if (this.h0 != null && this.H && this.w <= 0 && Math.abs(rectF.width() - rectF.height()) < 1.0f) {
            ChatActivityEnterView chatActivityEnterView2 = this.j0;
            if (chatActivityEnterView2 != null) {
                boolean z3 = chatActivityEnterView2.T1 || chatActivityEnterView2.S1 != null || ((ip3Var = chatActivityEnterView2.j1) != null && ip3Var.q());
                if (chatActivityEnterView2.Q3 != null || chatActivityEnterView2.T3 != null || (chatActivityEnterView2.W0() && !z3)) {
                    j = 1200;
                    chatActivityEnterView2.E6 = SystemClock.uptimeMillis();
                } else if (chatActivityEnterView2.E6 != 0) {
                    j = 1200;
                }
            }
            j = 1200;
            z = true;
            if (!z || this.h0 == null || (chatActivityEnterView = this.j0) == null || chatActivityEnterView.E6 == 0) {
                j2 = 0;
            } else {
                j2 = 0;
                long uptimeMillis = SystemClock.uptimeMillis() - this.j0.E6;
                if (j - uptimeMillis > 0) {
                    postInvalidateDelayed(1216 - uptimeMillis);
                }
            }
            z2 = this.H;
            paint = this.G;
            if (z2) {
                canvas2.drawRoundRect(rectF, ul.M(19.0f), ul.M(19.0f), paint);
            }
            if (z) {
                this.h0.c(canvas2, rectF, paint.getColor());
            }
            Drawable drawable = !c() ? this.f : this.e;
            if (this.H) {
                A = iq1.A(2, getMeasuredWidth() - (getMeasuredHeight() / 2), drawable);
                measuredHeight = (getMeasuredHeight() - drawable.getIntrinsicHeight()) / 2;
                if (b()) {
                    measuredHeight -= ul.M(1.0f);
                } else {
                    A += ul.M(2.0f);
                }
            } else {
                A = Math.round((rectF.right - (rectF.height() / 2.0f)) - (drawable.getIntrinsicWidth() / 2.0f));
                measuredHeight = Math.round(((rectF.height() / 2.0f) + rectF.top) - (drawable.getIntrinsicHeight() / 2.0f));
            }
            float d2 = this.b0.d(this.W);
            d = this.S.d(f());
            float d3 = (1.0f - this.r) * this.F.d(this.w <= j2 && !this.y);
            float e = this.q0.e(false, 1.0f);
            if (d < 1.0f) {
                canvas2.save();
                float f14 = 1.0f - e;
                canvas2.translate((-ul.M(24.0f)) * f14, ul.M(24.0f) * f14);
                float T13 = ul.T1(0.35f, 1.0f, e);
                float f15 = A;
                float f16 = measuredHeight;
                canvas2.scale(T13, T13, (drawable.getIntrinsicWidth() / 2.0f) + f15, (drawable.getIntrinsicHeight() / 2.0f) + f16);
                canvas2.rotate(60.0f * f14, (drawable.getIntrinsicWidth() / 2.0f) + f15, (drawable.getIntrinsicHeight() / 2.0f) + f16);
                if (z) {
                    float f17 = this.h0.f.c;
                    if (f17 <= 0.001f) {
                        f13 = 0.001f;
                        sin = 0.0f;
                    } else {
                        f13 = 0.001f;
                        double f18 = r5.f() * 6.283185307179586d;
                        sin = ((float) Math.sin((Math.sin(f18 / 3.0999999046325684d) * 0.6000000238418579d) + (f18 / 1.2999999523162842d))) * ul.M(1.25f) * f17;
                    }
                    canvas2.translate(0.0f, sin);
                    float f19 = this.h0.f.c;
                    if (f19 <= f13) {
                        sin2 = 0.0f;
                    } else {
                        double f20 = r5.f() * 6.283185307179586d;
                        sin2 = ((float) Math.sin((Math.sin(f20 / 2.9000000953674316d) * 0.5d) + (f20 / 1.7000000476837158d) + 1.100000023841858d)) * f19 * 3.5f;
                    }
                    canvas2.rotate(sin2, (drawable.getIntrinsicWidth() / 2.0f) + f15, (drawable.getIntrinsicHeight() / 2.0f) + f16);
                }
                drawable.setBounds(A, measuredHeight, drawable.getIntrinsicWidth() + A, drawable.getIntrinsicHeight() + measuredHeight);
                drawable.setAlpha((int) (ul.T1(1.0f, 0.6f, this.b.d(this.a)) * (1.0f - d3) * 255.0f));
                drawable.draw(canvas2);
                canvas2.restore();
            }
            if (z && d < 1.0f) {
                this.h0.b(canvas2, rectF, this.u0, paint.getColor());
            }
            if (this.t0) {
                f = 9.0f;
                T1 = ul.T1(ul.T1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - ul.M(4.0f), d) - this.P, getMeasuredWidth() - ul.M(9.0f), d3);
                T12 = ul.T1(((getMeasuredHeight() - this.Q) - ul.M(4.0f)) - (getCircleHeight() / 2.0f), getMeasuredHeight() - ul.M(24.0f), d3);
                W1 = ul.W1(d3, getCircleHeight(), ul.M(32.0f)) * d;
            } else {
                T1 = ul.T1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - ul.M(4.0f), d) - this.P;
                W1 = getCircleHeight() * d;
                f = 9.0f;
                T12 = ((getMeasuredHeight() - this.Q) - ul.M(4.0f)) - (W1 / 2.0f);
            }
            float f21 = T12;
            float f22 = T1;
            Drawable drawable2 = drawable;
            float T14 = ul.T1(getCircleWidth(), znVar.c() + ul.M(!this.H ? 20.0f : 22.0f), d3);
            float T15 = ul.T1(T14, W1, this.s) * d;
            float f23 = T14 - T15;
            float f24 = f22 - (T15 / 2.0f);
            setPivotX(f24);
            setPivotY(f21);
            int i5 = A;
            int i6 = measuredHeight;
            float T16 = ul.T1(1.0f, 0.79f, this.r);
            if (d <= 0.0f) {
                canvas2.save();
                this.d0.rewind();
                float min = Math.min(T15, W1) / 2.0f;
                RectF rectF2 = ul.P;
                float f25 = f22 - T15;
                float f26 = W1 / 2.0f;
                float f27 = f21 - f26;
                boolean z4 = z;
                float f28 = f21 + f26;
                rectF2.set(f25, f27, f22, f28);
                this.d0.addRoundRect(rectF2, min, min, Path.Direction.CW);
                float centerX = rectF2.centerX();
                float centerY = rectF2.centerY();
                if (this.r > 0.0f) {
                    Drawable drawable3 = this.r0;
                    if (drawable3 == null) {
                        i = save;
                        drawable3 = getContext().getResources().getDrawable(R.drawable.send_outline);
                        this.r0 = drawable3;
                    } else {
                        i = save;
                    }
                    f3 = d3;
                    drawable3.setColorFilter(paint.getColor(), PorterDuff.Mode.MULTIPLY);
                    it3.d(this.r0, centerX, centerY, 17);
                    it3.b(canvas2, this.r0, this.r);
                } else {
                    i = save;
                    f3 = d3;
                }
                canvas2.scale(T16, T16, centerX, centerY);
                if (this.s0 != null) {
                    Rect rect = ul.Q;
                    rectF2.round(rect);
                    rect.inset(-ul.M(7.0f), -ul.M(7.0f));
                    this.s0.setBounds(rect);
                    this.s0.draw(canvas2);
                }
                if (!this.H) {
                    canvas2.drawPath(this.d0, paint);
                }
                canvas2.clipPath(this.d0);
                int i7 = (d2 > 0.0f ? 1 : (d2 == 0.0f ? 0 : -1));
                if (i7 > 0) {
                    Paint paint3 = this.e0;
                    paint3.setColor(-1);
                    paint3.setAlpha((int) (d2 * 255.0f));
                    float M = ul.M(8.66f);
                    rectF2.set(f24 - M, f21 - M, f24 + M, M + f21);
                    if (this.U) {
                        long currentTimeMillis = System.currentTimeMillis() % 5400;
                        float f29 = (1520 * currentTimeMillis) / 5400.0f;
                        float max = Math.max(0.0f, f29 - 20.0f);
                        int i8 = 0;
                        while (i8 < 4) {
                            int i9 = i8 * 1350;
                            bb4 bb4Var = this.V;
                            f29 += bb4Var.getInterpolation((r38 - i9) / 667.0f) * 250.0f;
                            max += bb4Var.getInterpolation((r38 - (i9 + 667)) / 667.0f) * 250.0f;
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
                        canvas2.drawArc(ul.P, max, f29 - max, false, paint3);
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
                        canvas2.drawArc(rectF2, (-90.0f) + ((((System.currentTimeMillis() % 3000) / 1000.0f) * 120.0f) % 360.0f), this.c0.e(false, this.a0) * 360.0f, false, paint3);
                    }
                    canvas2.save();
                    float T17 = ul.T1(1.0f, f12, f8);
                    canvas2.scale(T17, T17, f7, f21);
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
                    if (this.t0) {
                        znVar.o((f6 - znVar.d) - ul.M(11.0f), f27, f6 - ul.M(11.0f), f28);
                    } else if (this.H) {
                        znVar.o(rectF.left + ul.M(10.0f), rectF.top, rectF.right, rectF.bottom);
                    } else {
                        znVar.o((getMeasuredWidth() - znVar.d) - ul.M(20.0f), getMeasuredHeight() - ul.M(48.0f), getMeasuredWidth() - ul.M(20.0f), getMeasuredHeight());
                    }
                    f11 = 1.0f;
                    znVar.C = (int) ((1.0f - f8) * f3 * 255.0f);
                    znVar.draw(canvas2);
                } else {
                    f11 = 1.0f;
                }
                this.h.setAlpha((int) ((f11 - f3) * (f11 - f8) * 255.0f));
                int i10 = this.L;
                Drawable drawable4 = this.h;
                if (i10 > 0) {
                    drawable4.setBounds((int) (f7 - (drawable4.getIntrinsicWidth() / 2.0f)), (int) (f21 - (this.h.getIntrinsicHeight() / 2.0f)), (int) ((this.h.getIntrinsicWidth() / 2.0f) + f7), (int) ((this.h.getIntrinsicHeight() / 2.0f) + f21));
                } else {
                    drawable4.setBounds(i3, i6, drawable2.getIntrinsicWidth() + i3, drawable2.getIntrinsicHeight() + i6);
                }
                if (d >= 1.0f && f3 <= f4 && f8 <= f4 && T15 > f4) {
                    this.k0 = f7;
                    this.l0 = f21;
                    this.m0 = f10;
                    this.n0 = this.h.getBounds().left;
                    this.o0 = this.h.getBounds().top;
                    this.p0 = true;
                }
                this.h.draw(canvas2);
                if (!z4 || f8 > f4 || f3 > f4 || T15 <= f4) {
                    f2 = f6;
                } else {
                    RectF rectF3 = this.i0;
                    f2 = f6;
                    rectF3.set(f9, f27, f2, f28);
                    this.h0.b(canvas2, rectF3, this.u0, paint2.getColor());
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
            zn znVar2 = this.f0;
            i2 = (1.0f - f3) * znVar2.i();
            if (!this.I) {
                float max2 = Math.max(znVar2.c() + ul.M(f), ul.M(18.0f));
                if (this.t0) {
                    measuredWidth = (f2 - ul.M(50.0f)) + f23;
                    measuredHeight2 = (max2 / 2.0f) + (f21 - (getCircleHeight() / 2.0f));
                    f5 = ul.M(0.66f);
                } else {
                    float f30 = max2 / 2.0f;
                    measuredWidth = (getMeasuredWidth() - this.P) - f30;
                    measuredHeight2 = (getMeasuredHeight() - this.Q) - f30;
                    f5 = f4;
                }
                float f31 = max2 / 2.0f;
                znVar2.setBounds((int) (measuredWidth - f31), (int) ((measuredHeight2 - f31) - f5), (int) (measuredWidth + f31), (int) ((measuredHeight2 + f31) - f5));
                if (i2 > f4) {
                    float T18 = ul.T1(1.0f, 0.85f, this.r);
                    canvas2.save();
                    canvas2.scale(T18, T18, measuredWidth, measuredHeight2);
                    if (!this.H) {
                        canvas2.drawCircle(measuredWidth, measuredHeight2, (ul.M(2.0f) + f31) * i2 * this.g0, svb.Em);
                        canvas2.drawCircle(measuredWidth, measuredHeight2, f31 * i2 * this.g0, paint2);
                    }
                    znVar2.C = (int) (i2 * 255.0f);
                    znVar2.draw(canvas2);
                    canvas2.restore();
                }
            }
            if (i2 < 1.0f) {
                int M2 = ul.M(8.0f);
                float f32 = f3;
                int T19 = (int) ul.T1(((getMeasuredWidth() - (getCircleWidth() / 2.0f)) - this.P) + ul.M(12.0f), f2 - ul.M(2.0f), f32);
                int T110 = (int) ul.T1(((getMeasuredHeight() - (getCircleHeight() / 2.0f)) - this.Q) + ul.M(10.0f), getMeasuredHeight() - ul.M(12.0f), f32);
                int i11 = T19 - M2;
                int i12 = T110 - M2;
                int i13 = T19 + M2;
                int i14 = T110 + M2;
                hm hmVar = this.n;
                hmVar.setBounds(i11, i12, i13, i14);
                hmVar.w = (int) ((1.0f - i2) * 255.0f);
                hmVar.draw(canvas2);
            }
            if (!this.H) {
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
        z2 = this.H;
        paint = this.G;
        if (z2) {
        }
        if (z) {
        }
        if (!c()) {
        }
        if (this.H) {
        }
        float d22 = this.b0.d(this.W);
        d = this.S.d(f());
        float d32 = (1.0f - this.r) * this.F.d(this.w <= j2 && !this.y);
        float e2 = this.q0.e(false, 1.0f);
        if (d < 1.0f) {
        }
        if (z) {
            this.h0.b(canvas2, rectF, this.u0, paint.getColor());
        }
        if (this.t0) {
        }
        float f212 = T12;
        float f222 = T1;
        Drawable drawable22 = drawable;
        float T142 = ul.T1(getCircleWidth(), znVar.c() + ul.M(!this.H ? 20.0f : 22.0f), d32);
        float T152 = ul.T1(T142, W1, this.s) * d;
        float f232 = T142 - T152;
        float f242 = f222 - (T152 / 2.0f);
        setPivotX(f242);
        setPivotY(f212);
        int i52 = A;
        int i62 = measuredHeight;
        float T162 = ul.T1(1.0f, 0.79f, this.r);
        if (d <= 0.0f) {
        }
        zn znVar22 = this.f0;
        i2 = (1.0f - f3) * znVar22.i();
        if (!this.I) {
        }
        if (i2 < 1.0f) {
        }
        if (!this.H) {
        }
        canvas2.restoreToCount(i);
        super.onDraw(canvas);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0053, code lost:
    
        if (r0 < (r3 - ((int) ul.T1((r8.Q + getCircleHeight()) + r8.Q, ul.M(32.0f), r8.w > 0 ? 1.0f : 0.0f)))) goto L14;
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

    public void setBlurredBackgroundDrawable(lm0 lm0Var) {
        this.s0 = lm0Var;
        lm0Var.s(ul.M(22.0f));
        this.s0.r(ul.M(4.0f));
    }

    public void setCircleSize(int i) {
        this.L = i;
        this.M = i;
    }

    public void setEffect(long j) {
        TLRPC.TL_availableEffect Z0 = qh7.s1(uic.t0).Z0(j);
        setEmoji(Z0 != null ? yx3.g(Z0.emoticon) : null);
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
        if (this.I == z) {
            return;
        }
        this.I = z;
        invalidate();
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        this.T.c(z);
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

    @Override // ry5
    public /* bridge */ /* synthetic */ void setScrimHidden(boolean z) {
        xg4.a(this, z);
    }

    public void setScrimViewBackgroundColor(int i) {
        this.N = i;
        this.O.setColor(i);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.f0 || drawable == this.n || drawable == this.E || super.verifyDrawable(drawable);
    }
}
