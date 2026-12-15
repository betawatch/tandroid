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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class i02 extends View implements s06 {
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
    public final ip2[] R;
    public final gn S;
    public final e61 T;
    public boolean U;
    public final vb4 V;
    public boolean W;
    public boolean a;
    public float a0;
    public final gn b;
    public final gn b0;
    public final ayb c;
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
    public rm0 s0;
    public boolean t0;
    public int u0;
    public int v0;
    public long w;
    public int w0;
    public int x;
    public ValueAnimator x0;
    public boolean y;
    public final RectF y0;

    public i02(int i, ayb aybVar, Context context, boolean z) {
        super(context);
        f73 f73Var = f73.h;
        this.b = new gn(this, 0L, 260L, f73Var);
        this.F = new gn(this, 0L, 320L, f73Var);
        this.G = new Paint(1);
        this.L = -1;
        this.M = -1;
        this.O = new Paint(1);
        this.R = new ip2[1];
        this.S = new gn(this, 0L, 420L, f73Var);
        this.T = new e61(this);
        this.V = new vb4((byte) 1);
        this.b0 = new gn(this, 0L, 420L, f73Var);
        this.c0 = new gn(this, 0L, 500L, f73Var);
        this.d0 = new Path();
        Paint paint = new Paint(1);
        this.e0 = paint;
        io ioVar = new io(true, true, true);
        this.f0 = ioVar;
        this.g0 = 1.0f;
        this.i0 = new RectF();
        this.q0 = new gn(1.0f, this, 0L, 320L, f73Var);
        this.y0 = new RectF();
        this.d = i;
        this.c = aybVar;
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
        ofFloat.addUpdateListener(new h02(this, (byte) 0));
        this.x0.addListener(new o91((Object) this, (byte) 12));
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

    @Override // s06
    public final void d(RectF rectF) {
        float circleWidth = getCircleWidth();
        float circleHeight = getCircleHeight();
        float measuredWidth = (getMeasuredWidth() - bm.M(4.0f)) - this.P;
        float measuredHeight = (getMeasuredHeight() - bm.M(4.0f)) - this.Q;
        rectF.set(measuredWidth - circleWidth, measuredHeight - circleHeight, measuredWidth, measuredHeight);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (!this.I) {
            super.draw(canvas);
            return;
        }
        canvas.saveLayerAlpha(-bm.M(6.0f), -bm.M(6.0f), getWidth(), getHeight(), sv7.d4, 31);
        super.draw(canvas);
        float M = bm.M(18.0f);
        RectF rectF = this.y0;
        float f = M / 2.0f;
        float M2 = (rectF.left + f) - bm.M(6.0f);
        float M3 = (rectF.top + f) - bm.M(6.0f);
        canvas.drawCircle(M2, M3, bm.M(2.0f) + f, eyb.ym);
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

    @Override // s06
    public final void e(Canvas canvas, float f) {
        float U1;
        float U12;
        float X1;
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
                U1 = bm.U1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - bm.M(4.0f), f4) - this.P;
                X1 = getCircleHeight() * f4;
                U12 = ((getMeasuredHeight() - this.Q) - bm.M(4.0f)) - (X1 / 2.0f);
            } else {
                U1 = bm.U1(bm.U1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - bm.M(4.0f), f4) - this.P, getMeasuredWidth() - bm.M(9.0f), f5);
                U12 = bm.U1(((getMeasuredHeight() - this.Q) - bm.M(4.0f)) - (getCircleHeight() / 2.0f), getMeasuredHeight() - bm.M(24.0f), f5);
                X1 = bm.X1(f5, getCircleHeight(), bm.M(32.0f)) * f4;
            }
            float U13 = bm.U1(getCircleWidth(), this.E.c() + bm.M(this.H ? 20.0f : 22.0f), f5) * f4;
            if (f4 > 0.0f && U13 > 0.0f && X1 > 0.0f) {
                RectF rectF = bm.P;
                float f6 = X1 / 2.0f;
                rectF.set(U1 - U13, U12 - f6, U1, f6 + U12);
                rectF.inset(-bm.M(4.0f), -bm.M(4.0f));
                float min = (Math.min(U13, X1) / 2.0f) + bm.M(4.0f);
                canvas.drawRoundRect(rectF, min, min, paint);
            }
            io ioVar = this.f0;
            float i2 = (1.0f - f5) * ioVar.i();
            if (i2 > 0.0f) {
                float max = Math.max(ioVar.c() + bm.M(9.0f), bm.M(18.0f));
                if (this.t0) {
                    f2 = U1 - bm.M(50.0f);
                    f3 = (max / 2.0f) + (U12 - (getCircleHeight() / 2.0f));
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

    public boolean f() {
        return true;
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
        return eyb.u0(eyb.Je, this.c);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [int, short] */
    public final void h(boolean z) {
        if (this.W != z || ((z && Math.abs(this.a0 - (-3.0f)) >= 0.01f) || !this.U)) {
            this.U = true;
            if (!this.W && z) {
                this.c0.e(true, 0.0f);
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
            ioVar.t(k9b.a1(false, "⭐️".concat(ii6.E(j * Math.max(1, i), ',')), this.R), z, true);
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
        return this instanceof d22;
    }

    public final void k() {
        boolean z = this.H;
        ayb aybVar = this.c;
        int u0 = z ? -1 : eyb.u0(eyb.Je, aybVar);
        int u02 = eyb.u0(eyb.Fl, aybVar);
        int u03 = eyb.u0(eyb.Nf, aybVar);
        if (u0 != this.u0 || u02 != this.v0 || u03 != this.w0) {
            this.u0 = u0;
            this.v0 = u02;
            this.w0 = u03;
            Drawable drawable = this.e;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            drawable.setColorFilter(new PorterDuffColorFilter(u0, mode));
            this.f.setColorFilter(new PorterDuffColorFilter(Color.argb(sv7.J2, Color.red(u02), Color.green(u02), Color.blue(u02)), mode));
            this.h.setColorFilter(new PorterDuffColorFilter(u03, mode));
        }
        boolean z2 = this.H;
        Paint paint = this.G;
        if (z2) {
            paint.setColor(eyb.u0(eyb.Je, aybVar));
        } else if (j()) {
            paint.setColor(getFillColor());
        } else {
            paint.setColor(hp2.o(-1, 75));
        }
    }

    public final int l() {
        getMeasuredHeight();
        return m();
    }

    public final int m() {
        return (int) bm.U1(this.P + getCircleWidth() + this.P, bm.M(this.H ? 20.0f : 22.0f) + bm.M(18.0f) + this.E.d, (this.w > 0 ? 1.0f : 0.0f) * (f() ? 1.0f : 0.0f));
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
        zp3 zp3Var;
        int save = canvas.save();
        if (this.H) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), sv7.d4, 31);
        }
        k();
        float O = bm.O(3.0f);
        float O2 = bm.O(38.0f);
        float O3 = bm.O(20.0f);
        io ioVar = this.E;
        RectF rectF = this.y0;
        rectF.set((getMeasuredWidth() - bm.U1(Math.max(O2, ioVar.c() + O3), O2, this.s)) - O, (getMeasuredHeight() - O2) - O, getMeasuredWidth() - O, getMeasuredHeight() - O);
        if (this.h0 != null && this.H && this.w <= 0 && Math.abs(rectF.width() - rectF.height()) < 1.0f) {
            ChatActivityEnterView chatActivityEnterView2 = this.j0;
            if (chatActivityEnterView2 != null) {
                boolean z3 = chatActivityEnterView2.T1 || chatActivityEnterView2.S1 != null || ((zp3Var = chatActivityEnterView2.j1) != null && zp3Var.q());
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
                canvas2.drawRoundRect(rectF, bm.M(19.0f), bm.M(19.0f), paint);
            }
            if (z) {
                this.h0.c(canvas2, rectF, paint.getColor());
            }
            Drawable drawable = !c() ? this.f : this.e;
            if (this.H) {
                A = ds1.A(2, getMeasuredWidth() - (getMeasuredHeight() / 2), drawable);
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
            float d2 = this.b0.d(this.W);
            d = this.S.d(f());
            float d3 = (1.0f - this.r) * this.F.d(this.w <= j2 && !this.y);
            float e = this.q0.e(false, 1.0f);
            if (d < 1.0f) {
                canvas2.save();
                float f14 = 1.0f - e;
                canvas2.translate((-bm.M(24.0f)) * f14, bm.M(24.0f) * f14);
                float U13 = bm.U1(0.35f, 1.0f, e);
                float f15 = A;
                float f16 = measuredHeight;
                canvas2.scale(U13, U13, (drawable.getIntrinsicWidth() / 2.0f) + f15, (drawable.getIntrinsicHeight() / 2.0f) + f16);
                canvas2.rotate(60.0f * f14, (drawable.getIntrinsicWidth() / 2.0f) + f15, (drawable.getIntrinsicHeight() / 2.0f) + f16);
                if (z) {
                    float f17 = this.h0.f.c;
                    if (f17 <= 0.001f) {
                        f13 = 0.001f;
                        sin = 0.0f;
                    } else {
                        f13 = 0.001f;
                        double f18 = r5.f() * 6.283185307179586d;
                        sin = ((float) Math.sin((Math.sin(f18 / 3.0999999046325684d) * 0.6000000238418579d) + (f18 / 1.2999999523162842d))) * bm.M(1.25f) * f17;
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
                drawable.setAlpha((int) (bm.U1(1.0f, 0.6f, this.b.d(this.a)) * (1.0f - d3) * 255.0f));
                drawable.draw(canvas2);
                canvas2.restore();
            }
            if (z && d < 1.0f) {
                this.h0.b(canvas2, rectF, this.u0, paint.getColor());
            }
            if (this.t0) {
                f = 9.0f;
                U1 = bm.U1(bm.U1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - bm.M(4.0f), d) - this.P, getMeasuredWidth() - bm.M(9.0f), d3);
                U12 = bm.U1(((getMeasuredHeight() - this.Q) - bm.M(4.0f)) - (getCircleHeight() / 2.0f), getMeasuredHeight() - bm.M(24.0f), d3);
                X1 = bm.X1(d3, getCircleHeight(), bm.M(32.0f)) * d;
            } else {
                U1 = bm.U1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - bm.M(4.0f), d) - this.P;
                X1 = getCircleHeight() * d;
                f = 9.0f;
                U12 = ((getMeasuredHeight() - this.Q) - bm.M(4.0f)) - (X1 / 2.0f);
            }
            float f21 = U12;
            float f22 = U1;
            Drawable drawable2 = drawable;
            float U14 = bm.U1(getCircleWidth(), ioVar.c() + bm.M(!this.H ? 20.0f : 22.0f), d3);
            float U15 = bm.U1(U14, X1, this.s) * d;
            float f23 = U14 - U15;
            float f24 = f22 - (U15 / 2.0f);
            setPivotX(f24);
            setPivotY(f21);
            int i5 = A;
            int i6 = measuredHeight;
            float U16 = bm.U1(1.0f, 0.79f, this.r);
            if (d <= 0.0f) {
                canvas2.save();
                this.d0.rewind();
                float min = Math.min(U15, X1) / 2.0f;
                RectF rectF2 = bm.P;
                float f25 = f22 - U15;
                float f26 = X1 / 2.0f;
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
                    bu3.d(this.r0, centerX, centerY, 17);
                    bu3.b(canvas2, this.r0, this.r);
                } else {
                    i = save;
                    f3 = d3;
                }
                canvas2.scale(U16, U16, centerX, centerY);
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
                int i7 = (d2 > 0.0f ? 1 : (d2 == 0.0f ? 0 : -1));
                if (i7 > 0) {
                    Paint paint3 = this.e0;
                    paint3.setColor(-1);
                    paint3.setAlpha((int) (d2 * 255.0f));
                    float M = bm.M(8.66f);
                    rectF2.set(f24 - M, f21 - M, f24 + M, M + f21);
                    if (this.U) {
                        long currentTimeMillis = System.currentTimeMillis() % 5400;
                        float f29 = (1520 * currentTimeMillis) / 5400.0f;
                        float max = Math.max(0.0f, f29 - 20.0f);
                        int i8 = 0;
                        while (i8 < 4) {
                            int i9 = i8 * 1350;
                            vb4 vb4Var = this.V;
                            f29 += vb4Var.getInterpolation((r38 - i9) / 667.0f) * 250.0f;
                            max += vb4Var.getInterpolation((r38 - (i9 + 667)) / 667.0f) * 250.0f;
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
                        canvas2.drawArc(bm.P, max, f29 - max, false, paint3);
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
                    float U17 = bm.U1(1.0f, f12, f8);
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
                    if (this.t0) {
                        ioVar.o((f6 - ioVar.d) - bm.M(11.0f), f27, f6 - bm.M(11.0f), f28);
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
                    drawable4.setBounds((int) (f7 - (drawable4.getIntrinsicWidth() / 2.0f)), (int) (f21 - (this.h.getIntrinsicHeight() / 2.0f)), (int) ((this.h.getIntrinsicWidth() / 2.0f) + f7), (int) ((this.h.getIntrinsicHeight() / 2.0f) + f21));
                } else {
                    drawable4.setBounds(i3, i6, drawable2.getIntrinsicWidth() + i3, drawable2.getIntrinsicHeight() + i6);
                }
                if (d >= 1.0f && f3 <= f4 && f8 <= f4 && U15 > f4) {
                    this.k0 = f7;
                    this.l0 = f21;
                    this.m0 = f10;
                    this.n0 = this.h.getBounds().left;
                    this.o0 = this.h.getBounds().top;
                    this.p0 = true;
                }
                this.h.draw(canvas2);
                if (!z4 || f8 > f4 || f3 > f4 || U15 <= f4) {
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
            io ioVar2 = this.f0;
            i2 = (1.0f - f3) * ioVar2.i();
            if (!this.I) {
                float max2 = Math.max(ioVar2.c() + bm.M(f), bm.M(18.0f));
                if (this.t0) {
                    measuredWidth = (f2 - bm.M(50.0f)) + f23;
                    measuredHeight2 = (max2 / 2.0f) + (f21 - (getCircleHeight() / 2.0f));
                    f5 = bm.M(0.66f);
                } else {
                    float f30 = max2 / 2.0f;
                    measuredWidth = (getMeasuredWidth() - this.P) - f30;
                    measuredHeight2 = (getMeasuredHeight() - this.Q) - f30;
                    f5 = f4;
                }
                float f31 = max2 / 2.0f;
                ioVar2.setBounds((int) (measuredWidth - f31), (int) ((measuredHeight2 - f31) - f5), (int) (measuredWidth + f31), (int) ((measuredHeight2 + f31) - f5));
                if (i2 > f4) {
                    float U18 = bm.U1(1.0f, 0.85f, this.r);
                    canvas2.save();
                    canvas2.scale(U18, U18, measuredWidth, measuredHeight2);
                    if (!this.H) {
                        canvas2.drawCircle(measuredWidth, measuredHeight2, (bm.M(2.0f) + f31) * i2 * this.g0, eyb.ym);
                        canvas2.drawCircle(measuredWidth, measuredHeight2, f31 * i2 * this.g0, paint2);
                    }
                    ioVar2.C = (int) (i2 * 255.0f);
                    ioVar2.draw(canvas2);
                    canvas2.restore();
                }
            }
            if (i2 < 1.0f) {
                int M2 = bm.M(8.0f);
                float f32 = f3;
                int U19 = (int) bm.U1(((getMeasuredWidth() - (getCircleWidth() / 2.0f)) - this.P) + bm.M(12.0f), f2 - bm.M(2.0f), f32);
                int U110 = (int) bm.U1(((getMeasuredHeight() - (getCircleHeight() / 2.0f)) - this.Q) + bm.M(10.0f), getMeasuredHeight() - bm.M(12.0f), f32);
                int i11 = U19 - M2;
                int i12 = U110 - M2;
                int i13 = U19 + M2;
                int i14 = U110 + M2;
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
        float f212 = U12;
        float f222 = U1;
        Drawable drawable22 = drawable;
        float U142 = bm.U1(getCircleWidth(), ioVar.c() + bm.M(!this.H ? 20.0f : 22.0f), d32);
        float U152 = bm.U1(U142, X1, this.s) * d;
        float f232 = U142 - U152;
        float f242 = f222 - (U152 / 2.0f);
        setPivotX(f242);
        setPivotY(f212);
        int i52 = A;
        int i62 = measuredHeight;
        float U162 = bm.U1(1.0f, 0.79f, this.r);
        if (d <= 0.0f) {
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
    
        if (r0 < (r3 - ((int) bm.U1((r8.Q + getCircleHeight()) + r8.Q, bm.M(32.0f), r8.w > 0 ? 1.0f : 0.0f)))) goto L14;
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

    public void setBlurredBackgroundDrawable(rm0 rm0Var) {
        this.s0 = rm0Var;
        rm0Var.s(bm.M(22.0f));
        this.s0.r(bm.M(4.0f));
    }

    public void setCircleSize(int i) {
        this.L = i;
        this.M = i;
    }

    public void setEffect(long j) {
        TLRPC.TL_availableEffect Z0 = mj7.s1(glc.t0).Z0(j);
        setEmoji(Z0 != null ? ry3.g(Z0.emoticon) : null);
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

    @Override // s06
    public /* bridge */ /* synthetic */ void setScrimHidden(boolean z) {
        jo4.a(this, z);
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
