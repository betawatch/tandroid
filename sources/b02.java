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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class b02 extends View implements f16 {
    public final io E;
    public final gn F;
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
    public final gp2[] R;
    public final gn S;
    public final b61 T;
    public boolean U;
    public final sb4 V;
    public boolean W;
    public boolean a;
    public float a0;
    public final gn b;
    public final gn b0;
    public final k0c c;
    public final gn c0;
    public int d;
    private final Path d0;
    public Drawable e;
    public final Paint e0;
    public Drawable f;
    public final io f0;
    public float g0;
    public Drawable h;
    public oc h0;
    public final RectF i0;
    public ChatActivityEnterView j0;
    public float k0;
    public float l0;
    public float m0;
    public final om n;
    public int n0;
    public int o0;
    public boolean p0;
    public final gn q0;
    public float r;
    public Drawable r0;
    public float s;
    public qm0 s0;
    public boolean t0;
    public int u0;
    public int v0;
    public long w;
    public int w0;
    public int x;
    public ValueAnimator x0;
    public boolean y;
    public final RectF y0;

    public b02(int i, k0c k0cVar, Context context, boolean z) {
        super(context);
        a73 a73Var = a73.h;
        this.b = new gn(this, 0L, 260L, a73Var);
        this.F = new gn(this, 0L, 320L, a73Var);
        this.G = new Paint(1);
        this.L = -1;
        this.M = -1;
        this.O = new Paint(1);
        this.R = new gp2[1];
        this.S = new gn(this, 0L, 420L, a73Var);
        this.T = new b61(this);
        this.V = new sb4((byte) 1);
        this.b0 = new gn(this, 0L, 420L, a73Var);
        this.c0 = new gn(this, 0L, 500L, a73Var);
        this.d0 = new Path();
        Paint paint = new Paint(1);
        this.e0 = paint;
        io ioVar = new io(true, true, true);
        this.f0 = ioVar;
        this.g0 = 1.0f;
        this.i0 = new RectF();
        this.q0 = new gn(1.0f, this, 0L, 320L, a73Var);
        this.y0 = new RectF();
        this.d = i;
        this.c = k0cVar;
        this.H = z;
        io ioVar2 = new io(false, false, false);
        this.E = ioVar2;
        ioVar2.w(bm.M(15.0f));
        ioVar2.x(bm.o());
        ioVar2.u(-1);
        ioVar2.b = 3;
        ioVar2.setCallback(this);
        ioVar2.N = bm.q.x;
        this.e = o40.e(context, i);
        this.f = o40.e(context, i);
        this.h = o40.e(context, i);
        this.n = new om(bm.M(14.0f), this);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.M(2.0f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        ioVar.setCallback(this);
        ioVar.u(-1);
        ioVar.w(bm.M(12.0f));
        ioVar.x(bm.o());
        ioVar.b = 17;
    }

    public final void a() {
        ValueAnimator valueAnimator = this.x0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.9f, 1.0f);
        this.x0 = ofFloat;
        ofFloat.addUpdateListener(new a02(this, (byte) 0));
        this.x0.addListener(new l91((Object) this, (byte) 12));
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

    public boolean d() {
        return true;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (!this.I) {
            super.draw(canvas);
            return;
        }
        canvas.saveLayerAlpha(-bm.M(6.0f), -bm.M(6.0f), getWidth(), getHeight(), xw7.d4, 31);
        super.draw(canvas);
        float M = bm.M(18.0f);
        RectF rectF = this.y0;
        float f = M / 2.0f;
        float M2 = (rectF.left + f) - bm.M(6.0f);
        float M3 = (rectF.top + f) - bm.M(6.0f);
        canvas.drawCircle(M2, M3, bm.M(2.0f) + f, p0c.ym);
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
        this.J.setBounds((int) (M2 - bm.M(8.0f)), (int) (M3 - bm.M(8.0f)), (int) (M2 + bm.M(8.0f)), (int) (M3 + bm.M(8.0f)));
        this.J.draw(canvas);
        canvas.restore();
    }

    @Override // f16
    public final void e(RectF rectF) {
        float circleWidth = getCircleWidth();
        float circleHeight = getCircleHeight();
        float measuredWidth = (getMeasuredWidth() - bm.M(4.0f)) - this.P;
        float measuredHeight = (getMeasuredHeight() - bm.M(4.0f)) - this.Q;
        rectF.set(measuredWidth - circleWidth, measuredHeight - circleHeight, measuredWidth, measuredHeight);
    }

    @Override // f16
    public final void f(Canvas canvas, float f) {
        float V1;
        float V12;
        float Y1;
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
                V1 = bm.V1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - bm.M(4.0f), f4) - this.P;
                Y1 = getCircleHeight() * f4;
                V12 = ((getMeasuredHeight() - this.Q) - bm.M(4.0f)) - (Y1 / 2.0f);
            } else {
                V1 = bm.V1(bm.V1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - bm.M(4.0f), f4) - this.P, getMeasuredWidth() - bm.M(9.0f), f5);
                V12 = bm.V1(((getMeasuredHeight() - this.Q) - bm.M(4.0f)) - (getCircleHeight() / 2.0f), getMeasuredHeight() - bm.M(24.0f), f5);
                Y1 = bm.Y1(f5, getCircleHeight(), bm.M(32.0f)) * f4;
            }
            float V13 = bm.V1(getCircleWidth(), this.E.c() + bm.M(this.H ? 20.0f : 22.0f), f5) * f4;
            if (f4 > 0.0f && V13 > 0.0f && Y1 > 0.0f) {
                RectF rectF = bm.P;
                float f6 = Y1 / 2.0f;
                rectF.set(V1 - V13, V12 - f6, V1, f6 + V12);
                rectF.inset(-bm.M(4.0f), -bm.M(4.0f));
                float min = (Math.min(V13, Y1) / 2.0f) + bm.M(4.0f);
                canvas.drawRoundRect(rectF, min, min, paint);
            }
            io ioVar = this.f0;
            float i2 = (1.0f - f5) * ioVar.i();
            if (i2 > 0.0f) {
                float max = Math.max(ioVar.c() + bm.M(9.0f), bm.M(18.0f));
                if (this.t0) {
                    f2 = V1 - bm.M(50.0f);
                    f3 = (max / 2.0f) + (V12 - (getCircleHeight() / 2.0f));
                } else {
                    float f7 = max / 2.0f;
                    float measuredWidth = (getMeasuredWidth() - this.P) - f7;
                    float measuredHeight = (getMeasuredHeight() - this.Q) - f7;
                    f2 = measuredWidth;
                    f3 = measuredHeight;
                }
                canvas.drawCircle(f2, f3, ((max / 2.0f) + bm.M(2.0f)) * i2 * this.g0, paint);
            }
        }
        draw(canvas);
    }

    public final void g(int i, boolean z) {
        this.f0.t(i <= 0 ? "" : String.valueOf(i), z, true);
        invalidate();
    }

    public int getCircleHeight() {
        int i = this.M;
        return i >= 0 ? i : getMeasuredHeight() - bm.M(8.0f);
    }

    public int getCircleWidth() {
        int i = this.L;
        return i >= 0 ? i : getMeasuredHeight() - bm.M(8.0f);
    }

    public int getFillColor() {
        return p0c.u0(p0c.Je, this.c);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [int, short] */
    public final void h(boolean z) {
        if (this.W != z || ((z && Math.abs(this.a0 - (-3.0f)) >= 0.01f) || !this.U)) {
            this.U = true;
            if (!this.W && z) {
                this.c0.f(true, 0.0f);
            }
            gn gnVar = this.b0;
            gnVar.f = (int) ((!z || gnVar.c < 1.0f) ? 0L : 650L);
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
        io ioVar = this.E;
        if (j > 0) {
            ioVar.t(fbb.a1(false, "⭐️".concat(wi6.E(j * Math.max(1, i), ',')), this.R), z, true);
        } else {
            ioVar.t("", z, true);
        }
        if (z) {
            invalidate();
        } else {
            this.F.a(this.w > 0);
        }
    }

    public boolean j() {
        return this instanceof w12;
    }

    public final void k() {
        boolean z = this.H;
        k0c k0cVar = this.c;
        int u0 = z ? -1 : p0c.u0(p0c.Je, k0cVar);
        int u02 = p0c.u0(p0c.Fl, k0cVar);
        int u03 = p0c.u0(p0c.Nf, k0cVar);
        if (u0 != this.u0 || u02 != this.v0 || u03 != this.w0) {
            this.u0 = u0;
            this.v0 = u02;
            this.w0 = u03;
            Drawable drawable = this.e;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            drawable.setColorFilter(new PorterDuffColorFilter(u0, mode));
            this.f.setColorFilter(new PorterDuffColorFilter(Color.argb(xw7.J2, Color.red(u02), Color.green(u02), Color.blue(u02)), mode));
            this.h.setColorFilter(new PorterDuffColorFilter(u03, mode));
        }
        boolean z2 = this.H;
        Paint paint = this.G;
        if (z2) {
            paint.setColor(p0c.u0(p0c.Je, k0cVar));
        } else if (j()) {
            paint.setColor(getFillColor());
        } else {
            paint.setColor(fp2.p(-1, 75));
        }
    }

    public final int l() {
        getMeasuredHeight();
        return m();
    }

    public final int m() {
        return (int) bm.V1(this.P + getCircleWidth() + this.P, bm.M(this.H ? 20.0f : 22.0f) + bm.M(18.0f) + this.E.d, (this.w > 0 ? 1.0f : 0.0f) * (d() ? 1.0f : 0.0f));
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
        float e;
        float f;
        float V1;
        float V12;
        float Y1;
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
        cq3 cq3Var;
        int save = canvas.save();
        if (this.H) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), xw7.d4, 31);
        }
        k();
        float O = bm.O(3.0f);
        float O2 = bm.O(38.0f);
        float O3 = bm.O(20.0f);
        io ioVar = this.E;
        RectF rectF = this.y0;
        rectF.set((getMeasuredWidth() - bm.V1(Math.max(O2, ioVar.c() + O3), O2, this.s)) - O, (getMeasuredHeight() - O2) - O, getMeasuredWidth() - O, getMeasuredHeight() - O);
        if (this.h0 != null && this.H && this.w <= 0 && Math.abs(rectF.width() - rectF.height()) < 1.0f) {
            ChatActivityEnterView chatActivityEnterView2 = this.j0;
            if (chatActivityEnterView2 != null) {
                boolean z3 = chatActivityEnterView2.T1 || chatActivityEnterView2.S1 != null || ((cq3Var = chatActivityEnterView2.j1) != null && cq3Var.q());
                if (chatActivityEnterView2.Q3 != null || chatActivityEnterView2.T3 != null || (chatActivityEnterView2.X0() && !z3)) {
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
                canvas2.drawRoundRect(rectF, bm.M(19.0f), bm.M(19.0f), paint);
            }
            if (z) {
                this.h0.c(canvas2, rectF, paint.getColor());
            }
            Drawable drawable = !c() ? this.f : this.e;
            if (this.H) {
                A = xr1.A(2, getMeasuredWidth() - (getMeasuredHeight() / 2), drawable);
                measuredHeight = (getMeasuredHeight() - drawable.getIntrinsicHeight()) / 2;
                if (b()) {
                    measuredHeight -= bm.M(1.0f);
                } else {
                    A += bm.M(2.0f);
                }
            } else {
                A = Math.round((rectF.right - (rectF.height() / 2.0f)) - (drawable.getIntrinsicWidth() / 2.0f));
                measuredHeight = Math.round(((rectF.height() / 2.0f) + rectF.top) - (drawable.getIntrinsicHeight() / 2.0f));
            }
            float e2 = this.b0.e(this.W);
            e = this.S.e(d());
            float e3 = (1.0f - this.r) * this.F.e(this.w <= j2 && !this.y);
            float f14 = this.q0.f(false, 1.0f);
            if (e < 1.0f) {
                canvas2.save();
                float f15 = 1.0f - f14;
                canvas2.translate((-bm.M(24.0f)) * f15, bm.M(24.0f) * f15);
                float V13 = bm.V1(0.35f, 1.0f, f14);
                float f16 = A;
                float f17 = measuredHeight;
                canvas2.scale(V13, V13, (drawable.getIntrinsicWidth() / 2.0f) + f16, (drawable.getIntrinsicHeight() / 2.0f) + f17);
                canvas2.rotate(60.0f * f15, (drawable.getIntrinsicWidth() / 2.0f) + f16, (drawable.getIntrinsicHeight() / 2.0f) + f17);
                if (z) {
                    float f18 = this.h0.f.c;
                    if (f18 <= 0.001f) {
                        f13 = 0.001f;
                        sin = 0.0f;
                    } else {
                        f13 = 0.001f;
                        double f19 = r5.f() * 6.283185307179586d;
                        sin = ((float) Math.sin((Math.sin(f19 / 3.0999999046325684d) * 0.6000000238418579d) + (f19 / 1.2999999523162842d))) * bm.M(1.25f) * f18;
                    }
                    canvas2.translate(0.0f, sin);
                    float f20 = this.h0.f.c;
                    if (f20 <= f13) {
                        sin2 = 0.0f;
                    } else {
                        double f21 = r5.f() * 6.283185307179586d;
                        sin2 = ((float) Math.sin((Math.sin(f21 / 2.9000000953674316d) * 0.5d) + (f21 / 1.7000000476837158d) + 1.100000023841858d)) * f20 * 3.5f;
                    }
                    canvas2.rotate(sin2, (drawable.getIntrinsicWidth() / 2.0f) + f16, (drawable.getIntrinsicHeight() / 2.0f) + f17);
                }
                drawable.setBounds(A, measuredHeight, drawable.getIntrinsicWidth() + A, drawable.getIntrinsicHeight() + measuredHeight);
                drawable.setAlpha((int) (bm.V1(1.0f, 0.6f, this.b.e(this.a)) * (1.0f - e3) * 255.0f));
                drawable.draw(canvas2);
                canvas2.restore();
            }
            if (z && e < 1.0f) {
                this.h0.b(canvas2, rectF, this.u0, paint.getColor());
            }
            if (this.t0) {
                f = 9.0f;
                V1 = bm.V1(bm.V1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - bm.M(4.0f), e) - this.P, getMeasuredWidth() - bm.M(9.0f), e3);
                V12 = bm.V1(((getMeasuredHeight() - this.Q) - bm.M(4.0f)) - (getCircleHeight() / 2.0f), getMeasuredHeight() - bm.M(24.0f), e3);
                Y1 = bm.Y1(e3, getCircleHeight(), bm.M(32.0f)) * e;
            } else {
                V1 = bm.V1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - bm.M(4.0f), e) - this.P;
                Y1 = getCircleHeight() * e;
                f = 9.0f;
                V12 = ((getMeasuredHeight() - this.Q) - bm.M(4.0f)) - (Y1 / 2.0f);
            }
            float f22 = V12;
            float f23 = V1;
            Drawable drawable2 = drawable;
            float V14 = bm.V1(getCircleWidth(), ioVar.c() + bm.M(!this.H ? 20.0f : 22.0f), e3);
            float V15 = bm.V1(V14, Y1, this.s) * e;
            float f24 = V14 - V15;
            float f25 = f23 - (V15 / 2.0f);
            setPivotX(f25);
            setPivotY(f22);
            int i5 = A;
            int i6 = measuredHeight;
            float V16 = bm.V1(1.0f, 0.79f, this.r);
            if (e <= 0.0f) {
                canvas2.save();
                this.d0.rewind();
                float min = Math.min(V15, Y1) / 2.0f;
                RectF rectF2 = bm.P;
                float f26 = f23 - V15;
                float f27 = Y1 / 2.0f;
                float f28 = f22 - f27;
                boolean z4 = z;
                float f29 = f22 + f27;
                rectF2.set(f26, f28, f23, f29);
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
                    f3 = e3;
                    drawable3.setColorFilter(paint.getColor(), PorterDuff.Mode.MULTIPLY);
                    eu3.d(this.r0, centerX, centerY, 17);
                    eu3.b(canvas2, this.r0, this.r);
                } else {
                    i = save;
                    f3 = e3;
                }
                canvas2.scale(V16, V16, centerX, centerY);
                if (this.s0 != null) {
                    Rect rect = bm.Q;
                    rectF2.round(rect);
                    rect.inset(-bm.M(7.0f), -bm.M(7.0f));
                    this.s0.setBounds(rect);
                    this.s0.draw(canvas2);
                }
                if (!this.H) {
                    canvas2.drawPath(this.d0, paint);
                }
                canvas2.clipPath(this.d0);
                int i7 = (e2 > 0.0f ? 1 : (e2 == 0.0f ? 0 : -1));
                if (i7 > 0) {
                    Paint paint3 = this.e0;
                    paint3.setColor(-1);
                    paint3.setAlpha((int) (e2 * 255.0f));
                    float M = bm.M(8.66f);
                    rectF2.set(f25 - M, f22 - M, f25 + M, M + f22);
                    if (this.U) {
                        long currentTimeMillis = System.currentTimeMillis() % 5400;
                        float f30 = (1520 * currentTimeMillis) / 5400.0f;
                        float max = Math.max(0.0f, f30 - 20.0f);
                        int i8 = 0;
                        while (i8 < 4) {
                            int i9 = i8 * 1350;
                            sb4 sb4Var = this.V;
                            f30 += sb4Var.getInterpolation((r38 - i9) / 667.0f) * 250.0f;
                            max += sb4Var.getInterpolation((r38 - (i9 + 667)) / 667.0f) * 250.0f;
                            i8++;
                            currentTimeMillis = currentTimeMillis;
                        }
                        f6 = f23;
                        f7 = f25;
                        canvas2 = canvas;
                        paint2 = paint;
                        f8 = e2;
                        i3 = i5;
                        f9 = f26;
                        f10 = f27;
                        f4 = 0.0f;
                        i4 = i7;
                        f12 = 0.6f;
                        canvas2.drawArc(bm.P, max, f30 - max, false, paint3);
                    } else {
                        f6 = f23;
                        f7 = f25;
                        paint2 = paint;
                        f8 = e2;
                        i3 = i5;
                        f9 = f26;
                        f10 = f27;
                        f4 = 0.0f;
                        i4 = i7;
                        f12 = 0.6f;
                        canvas2 = canvas;
                        canvas2.drawArc(rectF2, (-90.0f) + ((((System.currentTimeMillis() % 3000) / 1000.0f) * 120.0f) % 360.0f), this.c0.f(false, this.a0) * 360.0f, false, paint3);
                    }
                    canvas2.save();
                    float V17 = bm.V1(1.0f, f12, f8);
                    canvas2.scale(V17, V17, f7, f22);
                    invalidate();
                } else {
                    f6 = f23;
                    f7 = f25;
                    paint2 = paint;
                    f8 = e2;
                    i3 = i5;
                    f9 = f26;
                    f10 = f27;
                    f4 = 0.0f;
                    i4 = i7;
                }
                if (f3 > f4) {
                    if (this.t0) {
                        ioVar.o((f6 - ioVar.d) - bm.M(11.0f), f28, f6 - bm.M(11.0f), f29);
                    } else if (this.H) {
                        ioVar.o(rectF.left + bm.M(10.0f), rectF.top, rectF.right, rectF.bottom);
                    } else {
                        ioVar.o((getMeasuredWidth() - ioVar.d) - bm.M(20.0f), getMeasuredHeight() - bm.M(48.0f), getMeasuredWidth() - bm.M(20.0f), getMeasuredHeight());
                    }
                    f11 = 1.0f;
                    ioVar.C = (int) ((1.0f - f8) * f3 * 255.0f);
                    ioVar.draw(canvas2);
                } else {
                    f11 = 1.0f;
                }
                this.h.setAlpha((int) ((f11 - f3) * (f11 - f8) * 255.0f));
                int i10 = this.L;
                Drawable drawable4 = this.h;
                if (i10 > 0) {
                    drawable4.setBounds((int) (f7 - (drawable4.getIntrinsicWidth() / 2.0f)), (int) (f22 - (this.h.getIntrinsicHeight() / 2.0f)), (int) ((this.h.getIntrinsicWidth() / 2.0f) + f7), (int) ((this.h.getIntrinsicHeight() / 2.0f) + f22));
                } else {
                    drawable4.setBounds(i3, i6, drawable2.getIntrinsicWidth() + i3, drawable2.getIntrinsicHeight() + i6);
                }
                if (e >= 1.0f && f3 <= f4 && f8 <= f4 && V15 > f4) {
                    this.k0 = f7;
                    this.l0 = f22;
                    this.m0 = f10;
                    this.n0 = this.h.getBounds().left;
                    this.o0 = this.h.getBounds().top;
                    this.p0 = true;
                }
                this.h.draw(canvas2);
                if (!z4 || f8 > f4 || f3 > f4 || V15 <= f4) {
                    f2 = f6;
                } else {
                    RectF rectF3 = this.i0;
                    f2 = f6;
                    rectF3.set(f9, f28, f2, f29);
                    this.h0.b(canvas2, rectF3, this.u0, paint2.getColor());
                }
                if (i4 > 0) {
                    canvas2.restore();
                }
                canvas2.restore();
            } else {
                i = save;
                f2 = f23;
                f3 = e3;
                paint2 = paint;
                f4 = 0.0f;
            }
            io ioVar2 = this.f0;
            i2 = (1.0f - f3) * ioVar2.i();
            if (!this.I) {
                float max2 = Math.max(ioVar2.c() + bm.M(f), bm.M(18.0f));
                if (this.t0) {
                    measuredWidth = (f2 - bm.M(50.0f)) + f24;
                    measuredHeight2 = (max2 / 2.0f) + (f22 - (getCircleHeight() / 2.0f));
                    f5 = bm.M(0.66f);
                } else {
                    float f31 = max2 / 2.0f;
                    measuredWidth = (getMeasuredWidth() - this.P) - f31;
                    measuredHeight2 = (getMeasuredHeight() - this.Q) - f31;
                    f5 = f4;
                }
                float f32 = max2 / 2.0f;
                ioVar2.setBounds((int) (measuredWidth - f32), (int) ((measuredHeight2 - f32) - f5), (int) (measuredWidth + f32), (int) ((measuredHeight2 + f32) - f5));
                if (i2 > f4) {
                    float V18 = bm.V1(1.0f, 0.85f, this.r);
                    canvas2.save();
                    canvas2.scale(V18, V18, measuredWidth, measuredHeight2);
                    if (!this.H) {
                        canvas2.drawCircle(measuredWidth, measuredHeight2, (bm.M(2.0f) + f32) * i2 * this.g0, p0c.ym);
                        canvas2.drawCircle(measuredWidth, measuredHeight2, f32 * i2 * this.g0, paint2);
                    }
                    ioVar2.C = (int) (i2 * 255.0f);
                    ioVar2.draw(canvas2);
                    canvas2.restore();
                }
            }
            if (i2 < 1.0f) {
                int M2 = bm.M(8.0f);
                float f33 = f3;
                int V19 = (int) bm.V1(((getMeasuredWidth() - (getCircleWidth() / 2.0f)) - this.P) + bm.M(12.0f), f2 - bm.M(2.0f), f33);
                int V110 = (int) bm.V1(((getMeasuredHeight() - (getCircleHeight() / 2.0f)) - this.Q) + bm.M(10.0f), getMeasuredHeight() - bm.M(12.0f), f33);
                int i11 = V19 - M2;
                int i12 = V110 - M2;
                int i13 = V19 + M2;
                int i14 = V110 + M2;
                om omVar = this.n;
                omVar.setBounds(i11, i12, i13, i14);
                omVar.w = (int) ((1.0f - i2) * 255.0f);
                omVar.draw(canvas2);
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
        float e22 = this.b0.e(this.W);
        e = this.S.e(d());
        float e32 = (1.0f - this.r) * this.F.e(this.w <= j2 && !this.y);
        float f142 = this.q0.f(false, 1.0f);
        if (e < 1.0f) {
        }
        if (z) {
            this.h0.b(canvas2, rectF, this.u0, paint.getColor());
        }
        if (this.t0) {
        }
        float f222 = V12;
        float f232 = V1;
        Drawable drawable22 = drawable;
        float V142 = bm.V1(getCircleWidth(), ioVar.c() + bm.M(!this.H ? 20.0f : 22.0f), e32);
        float V152 = bm.V1(V142, Y1, this.s) * e;
        float f242 = V142 - V152;
        float f252 = f232 - (V152 / 2.0f);
        setPivotX(f252);
        setPivotY(f222);
        int i52 = A;
        int i62 = measuredHeight;
        float V162 = bm.V1(1.0f, 0.79f, this.r);
        if (e <= 0.0f) {
        }
        io ioVar22 = this.f0;
        i2 = (1.0f - f3) * ioVar22.i();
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
    
        if (r0 < (r3 - ((int) bm.V1((r8.Q + getCircleHeight()) + r8.Q, bm.M(32.0f), r8.w > 0 ? 1.0f : 0.0f)))) goto L14;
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

    public void setBlurredBackgroundDrawable(qm0 qm0Var) {
        this.s0 = qm0Var;
        qm0Var.s(bm.M(22.0f));
        this.s0.r(bm.M(4.0f));
    }

    public void setCircleSize(int i) {
        this.L = i;
        this.M = i;
    }

    public void setEffect(long j) {
        TLRPC.TL_availableEffect Z0 = pk7.u1(znc.t0).Z0(j);
        setEmoji(Z0 != null ? sy3.g(Z0.emoticon) : null);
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

    @Override // f16
    public /* bridge */ /* synthetic */ void setScrimHidden(boolean z) {
        ho4.a(this, z);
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
