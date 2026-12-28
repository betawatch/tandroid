// default package

import android.app.Activity;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class de9 extends View implements hp4 {
    public boolean A0;
    public boolean B0;
    public float C0;
    public boolean D0;
    public boolean E0;
    public final sn F0;
    public final sn G0;
    public final Paint H;
    public final sn H0;
    public final Paint I;
    public final sn I0;
    public final Paint J;
    public final sn J0;
    public final Paint K;
    public final sn K0;
    public final Matrix L;
    public float L0;
    public final RadialGradient M;
    public final sn M0;
    public final l61 N;
    public final sn N0;
    public final l61 O;
    public final sn O0;
    public final l61 P;
    public final be9 P0;
    public float Q;
    public final be9 Q0;
    public final sn R;
    private final Path R0;
    public boolean S;
    private final Path S0;
    public final sn T;
    public final PointF T0;
    public long U;
    public final PointF U0;
    public long V;
    public final PointF V0;
    private final Path W;
    public final PointF W0;
    public final PointF X0;
    public final PointF Y0;
    public final PointF Z0;
    public ce9 a;
    public final PointF a0;
    public final PointF a1;
    public final ImageReceiver b;
    public final PointF b0;
    public boolean b1;
    public final vo2 c;
    public final PointF c0;
    public final Drawable d;
    public final tz0 d0;
    public final Drawable e;
    public boolean e0;
    public final Drawable f;
    public boolean f0;
    public boolean g0;
    public final Drawable h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public float k0;
    public final sn l0;
    public float m0;
    public final Drawable n;
    public float n0;
    public float o0;
    public float p0;
    public final sn q0;
    public final Paint r;
    public float r0;
    public final Paint s;
    public boolean s0;
    public final sn t0;
    public final sn u0;
    public boolean v0;
    public final Paint w;
    public final float[] w0;
    public final Paint x;
    public final sn x0;
    public final Paint y;
    public boolean y0;
    public long z0;

    public de9(Activity activity) {
        super(activity);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        this.r = new Paint(1);
        Paint paint = new Paint(1);
        this.s = paint;
        Paint paint2 = new Paint(1);
        this.w = paint2;
        Paint paint3 = new Paint(1);
        this.x = paint3;
        Paint paint4 = new Paint(1);
        this.y = paint4;
        Paint paint5 = new Paint(1);
        this.H = paint5;
        Paint paint6 = new Paint(1);
        this.I = paint6;
        Paint paint7 = new Paint(1);
        this.J = paint7;
        Paint paint8 = new Paint(1);
        this.K = paint8;
        Matrix matrix = new Matrix();
        this.L = matrix;
        this.N = new l61(this);
        this.O = new l61(this);
        this.P = new l61(this);
        h63 h63Var = h63.h;
        this.R = new sn(this, 0L, 310L, h63Var);
        this.T = new sn(this, 0L, 330L, h63Var);
        this.W = new Path();
        this.a0 = new PointF(-nm.O(9.666667f), nm.O(2.3333333f));
        this.b0 = new PointF(-nm.O(2.8333333f), nm.O(8.666667f));
        this.c0 = new PointF(nm.O(9.666667f), nm.O(-3.6666667f));
        this.l0 = new sn(this, 0L, 200L, h63.f);
        this.q0 = new sn(this, 0L, 350L, h63Var);
        this.r0 = -1.0f;
        this.s0 = true;
        this.t0 = new sn(this, 0L, 350L, h63Var);
        this.u0 = new sn(this, 0L, 850L, h63Var);
        this.w0 = new float[2];
        this.x0 = new sn(this, 0L, 350L, h63Var);
        this.F0 = new sn(this, 0L, 350L, h63Var);
        this.G0 = new sn(this, 0L, 650L, h63Var);
        this.H0 = new sn(this, 0L, 160L, h63.i);
        this.I0 = new sn(this, 0L, 750L, h63Var);
        this.J0 = new sn(this, 0L, 650L, h63Var);
        this.K0 = new sn(this, 0L, 320L, h63Var);
        this.M0 = new sn(this, 0L, 320L, h63Var);
        this.N0 = new sn(this, 0L, 320L, h63Var);
        this.O0 = new sn(this, 0L, 320L, h63Var);
        this.P0 = new be9(this, (byte) 2);
        this.Q0 = new be9(this, (byte) 3);
        this.R0 = new Path();
        this.S0 = new Path();
        this.T0 = new PointF();
        this.U0 = new PointF();
        this.V0 = new PointF();
        this.W0 = new PointF();
        this.X0 = new PointF();
        this.Y0 = new PointF();
        this.Z0 = new PointF();
        this.a1 = new PointF();
        setWillNotDraw(false);
        tz0 tz0Var = new tz0(this, this);
        this.d0 = tz0Var;
        fef.l(this, tz0Var);
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, nm.M(48.0f), new int[]{-577231, -577231, -1}, new float[]{0.0f, 0.64f, 1.0f}, Shader.TileMode.CLAMP);
        this.M = radialGradient;
        radialGradient.setLocalMatrix(matrix);
        paint5.setShader(radialGradient);
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint2.setColor(-577231);
        paint2.setStrokeCap(cap);
        paint2.setStyle(style);
        paint3.setColor(1677721600);
        paint4.setColor(-1);
        paint6.setColor(1493172223);
        paint7.setColor(402653184);
        paint6.setStyle(style);
        paint6.setStrokeCap(cap);
        paint7.setStyle(style);
        paint7.setStrokeCap(cap);
        paint8.setStyle(style);
        paint8.setStrokeJoin(Paint.Join.ROUND);
        paint8.setStrokeCap(cap);
        if (Build.VERSION.SDK_INT >= 29) {
            paint8.setBlendMode(BlendMode.CLEAR);
        } else {
            paint8.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }
        imageReceiver.n0(this);
        imageReceiver.E0 = true;
        imageReceiver.o0(nm.M(6.0f));
        Drawable mutate = activity.getResources().getDrawable(R.drawable.msg_media_gallery).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(1308622847, mode));
        vo2 vo2Var = new vo2(aje.Z(nm.M(6.0f), -13750737), mutate);
        this.c = vo2Var;
        vo2Var.x = false;
        int M = nm.M(24.0f);
        int M2 = nm.M(24.0f);
        vo2Var.e = M;
        vo2Var.f = M2;
        Drawable mutate2 = activity.getResources().getDrawable(R.drawable.msg_photo_switch2).mutate();
        this.d = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        Drawable mutate3 = activity.getResources().getDrawable(R.drawable.msg_photo_switch2).mutate();
        this.e = mutate3;
        mutate3.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        Drawable mutate4 = activity.getResources().getDrawable(R.drawable.msg_filled_unlockedrecord).mutate();
        this.f = mutate4;
        mutate4.setColorFilter(new PorterDuffColorFilter(-1, mode));
        Drawable mutate5 = activity.getResources().getDrawable(R.drawable.msg_filled_lockedrecord).mutate();
        this.h = mutate5;
        mutate5.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        Drawable mutate6 = activity.getResources().getDrawable(R.drawable.msg_round_pause_m).mutate();
        this.n = mutate6;
        mutate6.setColorFilter(new PorterDuffColorFilter(-1, mode));
        h();
    }

    public static void a(float f, float f2, double d, float f3, PointF pointF) {
        double d2 = f3;
        pointF.x = (float) ((Math.cos(d) * d2) + f);
        pointF.y = (float) ((Math.sin(d) * d2) + f2);
    }

    public static void f(Drawable drawable, float f, float f2) {
        float max = Math.max(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight()) / 2.0f;
        drawable.setBounds((int) (f - max), (int) (f2 - max), (int) (f + max), (int) (f2 + max));
    }

    public final boolean b() {
        return this.L0 >= 1.0f;
    }

    public final boolean c(float f, float f2, float f3, float f4, float f5, boolean z) {
        return this.v0 ? (!z || f4 - f2 <= ((float) nm.M(100.0f))) && Math.abs(f3 - f) <= f5 : srh.a(f, f2, f3, f4) <= f5;
    }

    public final void d(float f) {
        this.R.g = f > 180.0f ? 620L : 310L;
        this.Q += f;
        invalidate();
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        tz0 tz0Var = this.d0;
        if (tz0Var == null || !tz0Var.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final void e(boolean z, float f) {
        if (Math.abs(f - this.L0) < 0.01f) {
            return;
        }
        this.L0 = f;
        if (!z) {
            this.M0.g(f > 0.0f && !this.v0, true);
            this.N0.f(true, f);
        }
        invalidate();
    }

    public final void g(boolean z) {
        this.y0 = false;
        if (!z) {
            sn snVar = this.x0;
            snVar.getClass();
            snVar.f(true, 0.0f);
        }
        invalidate();
    }

    public final void h() {
        ly4 ly4Var;
        if (this.a != null) {
            ArrayList arrayList = gj7.w1(this.b.d).S1().w.b;
            this.b.m0(0, 0, true);
            if (arrayList != null && !arrayList.isEmpty() && ((kgb) arrayList.get(0)).O0 != null) {
                this.b.X(yt5.g(((kgb) arrayList.get(0)).O0.getAbsolutePath()), "80_80", null, null, this.c, 0L, null, null, 0);
                return;
            }
        }
        oy4 oy4Var = null;
        nz4 nz4Var = rz4.n != null ? rz4.n.d : null;
        if (nz4Var != null && (ly4Var = nz4Var.e) != null) {
            oy4[] oy4VarArr = ly4Var.e;
            if (oy4VarArr.length > 0) {
                oy4Var = oy4VarArr[0];
            }
        }
        if (oy4Var == null || oy4Var.e == null) {
            this.b.e0(this.c);
            return;
        }
        boolean z = oy4Var.c;
        ImageReceiver imageReceiver = this.b;
        if (z) {
            imageReceiver.X(yt5.g("vthumb://" + oy4Var.a + ":" + oy4Var.e), "80_80", null, null, this.c, 0L, null, null, 0);
            return;
        }
        imageReceiver.m0(oy4Var.f, 0, true);
        this.b.X(yt5.g("thumb://" + oy4Var.a + ":" + oy4Var.e), "80_80", null, null, this.c, 0L, null, null, 0);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        this.b.J();
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v9 */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z;
        Canvas canvas2;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        RectF rectF;
        Paint paint;
        float f14;
        float f15;
        RectF rectF2;
        float f16;
        float f17;
        RectF rectF3;
        Canvas canvas3;
        float f18;
        float f19;
        float f20;
        float f21;
        int i;
        Drawable drawable;
        sn snVar;
        l61 l61Var;
        float f22;
        float f23;
        float f24;
        double d;
        double d2;
        float f25 = this.t0.f(false, this.v0 ? 1.0f : 0.0f);
        float f26 = this.u0.f(false, this.v0 ? 1.0f : 0.0f);
        float f27 = this.r0;
        if (f27 < 0.0f) {
            f27 = this.q0.f(false, this.s0 ? 1.0f : 0.0f);
        }
        float max = Math.max(f25, f27);
        float f28 = this.F0.f(false, this.A0 ? 1.0f : 0.0f);
        float abs = Math.abs(this.C0 - this.m0);
        float M = nm.M(64.0f);
        l61 l61Var2 = this.N;
        float f29 = this.G0.f(false, (abs >= M || !(this.v0 || l61Var2.i)) ? 0.0f : 1.0f) * f28;
        float f30 = this.H0.f(false, Math.abs(this.C0 - this.m0) < ((float) nm.M(64.0f)) ? 1.0f : 0.0f) * f28;
        float i2 = Utilities.i((this.C0 - this.m0) / nm.M(16.0f), 1.0f, -1.0f);
        float i3 = Utilities.i((this.C0 - this.m0) / nm.M(64.0f), 1.0f, -1.0f);
        float f31 = this.J0.f(false, Math.min(Math.abs(this.C0 - this.p0), Math.abs(this.C0 - this.o0)) < ((float) nm.M(16.0f)) ? 1.0f : 0.0f) * f28;
        float f32 = 1.0f - f25;
        float e = this.M0.e(this.L0 > 0.0f) * f32;
        float f33 = this.N0.f(false, this.L0);
        float e2 = this.O0.e(b());
        float f34 = this.D0 ? f25 * max * f28 : 0.0f;
        if (f34 > 0.0f) {
            f4 = 1.0f;
            float M2 = this.m0 - nm.M(50.0f);
            f5 = 0.0f;
            float M3 = this.m0 + nm.M(50.0f);
            float M4 = nm.M(2.0f);
            Paint paint2 = this.I;
            paint2.setStrokeWidth(M4);
            float M5 = nm.M(2.0f);
            Paint paint3 = this.J;
            paint3.setStrokeWidth(M5);
            f7 = e;
            float f35 = f34;
            f6 = f26;
            f2 = f31;
            f = f30;
            z = 1;
            f3 = e2;
            canvas.drawLine(M3, this.n0, nm.V1(M3, this.p0 - nm.M(30.0f), f34), this.n0, paint3);
            canvas.drawLine(M3, this.n0, nm.V1(M3, this.p0 - nm.M(30.0f), f35), this.n0, paint2);
            canvas.drawLine(M2, this.n0, nm.V1(M2, this.o0 + nm.M(30.0f), f35), this.n0, paint3);
            canvas2 = canvas;
            canvas2.drawLine(M2, this.n0, nm.V1(M2, this.o0 + nm.M(30.0f), f35), this.n0, paint2);
        } else {
            f = f30;
            f2 = f31;
            f3 = e2;
            f4 = 1.0f;
            f5 = 0.0f;
            f6 = f26;
            z = 1;
            canvas2 = canvas;
            f7 = e;
        }
        float f36 = this.m0;
        float V1 = nm.V1(f36, this.I0.f(false, (nm.M(4.0f) * i2) + f36), f29);
        float V12 = nm.V1(nm.Y1(f25, nm.M(29.0f), nm.M(12.0f)), nm.M(32.0f) - (Math.abs(i3) * nm.M(4.0f)), f29);
        float Y1 = nm.Y1(f29, nm.Y1(f25, nm.M(32.0f), nm.M(7.0f)), nm.M(32.0f));
        float V13 = nm.V1(l61Var2.a(this.s0 ? f5 : 0.2f), (this.l0.f(false, this.k0) * 0.2f) + f4, f25);
        RectF rectF4 = nm.P;
        float f37 = V1 - V12;
        float f38 = this.n0;
        float f39 = V1 + V12;
        rectF4.set(f37, f38 - V12, f39, f38 + V12);
        float f40 = f4 - f3;
        int f41 = ro2.f(max * f40, -1, -577231);
        Paint paint4 = this.r;
        paint4.setColor(f41);
        if (f3 > f5) {
            canvas2.save();
            canvas2.scale(V13, V13, this.m0, this.n0);
            paint4.setAlpha((int) (f40 * 255.0f));
            canvas2.drawRoundRect(rectF4, Y1, Y1, paint4);
            canvas2.restore();
            f9 = f39;
            f10 = f25;
            f11 = f28;
            f12 = f37;
            f8 = f40;
            paint = paint4;
            f13 = V13;
            rectF = rectF4;
            f14 = max;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), yv7.d4, 31);
        } else {
            f8 = f40;
            f9 = f39;
            f10 = f25;
            f11 = f28;
            f12 = f37;
            f13 = V13;
            rectF = rectF4;
            paint = paint4;
            f14 = max;
            canvas2.save();
        }
        canvas2.scale(f13, f13, this.m0, this.n0);
        paint.setAlpha(yv7.d4);
        canvas2.drawRoundRect(rectF, Y1, Y1, paint);
        if (f3 > f5) {
            float M6 = nm.M(4.0f);
            Paint paint5 = this.K;
            paint5.setStrokeWidth(M6);
            this.W.rewind();
            Path path = this.W;
            PointF pointF = this.a0;
            f17 = 0.7f;
            path.moveTo(pointF.x, pointF.y);
            Path path2 = this.W;
            float f42 = pointF.x;
            PointF pointF2 = this.b0;
            float f43 = f3 / 0.3f;
            f15 = 0.3f;
            rectF2 = rectF;
            f16 = Y1;
            float f44 = f4;
            float f45 = f5;
            path2.lineTo(nm.V1(f42, pointF2.x, Utilities.i(f43, f44, f45)), nm.V1(pointF.y, pointF2.y, Utilities.i(f43, f44, f45)));
            if (f3 > 0.3f) {
                Path path3 = this.W;
                float f46 = pointF2.x;
                PointF pointF3 = this.c0;
                float f47 = (f3 - 0.3f) / 0.7f;
                path3.lineTo(nm.V1(f46, pointF3.x, Utilities.i(f47, f44, f45)), nm.V1(pointF2.y, pointF3.y, Utilities.i(f47, f44, f45)));
            }
            canvas2.translate(this.m0, this.n0);
            canvas2.drawPath(this.W, paint5);
        } else {
            f15 = 0.3f;
            rectF2 = rectF;
            f16 = Y1;
            f17 = 0.7f;
        }
        canvas2.restore();
        canvas2.save();
        float max2 = Math.max(f13, 1.0f);
        canvas2.scale(max2, max2, this.m0, this.n0);
        float max3 = Math.max(nm.O(33.5f), ((1.0f - f29) * nm.M(5.0f) * f7) + nm.V1(nm.O(4.5f), nm.M(9.0f), f29) + V12);
        float Y12 = nm.Y1(f7, nm.M(3.0f), nm.M(4.0f));
        float V14 = nm.V1(max3, (V12 - Y12) - nm.M(4.0f), f3);
        float f48 = this.m0;
        float f49 = this.n0;
        RectF rectF5 = rectF2;
        rectF5.set(f48 - V14, f49 - V14, f48 + V14, f49 + V14);
        Paint paint6 = this.s;
        paint6.setStrokeWidth(Y12);
        paint6.setAlpha((int) (nm.V1(1.0f, f15, f7) * 255.0f * f8));
        canvas2.drawCircle(this.m0, this.n0, V14, paint6);
        if ((f7 > 0.0f ? z : false) && (f33 > 0.0f ? z : false)) {
            paint6.setAlpha(yv7.d4);
            rectF3 = rectF5;
            canvas2.drawArc(rectF3, -90.0f, f33 * 360.0f, false, paint6);
        } else {
            rectF3 = rectF5;
        }
        long currentTimeMillis = System.currentTimeMillis() - this.U;
        float f50 = this.v0 ? 0.0f : 1.0f - f6;
        long j = this.a != null ? 177000L : 60000L;
        float min = Math.min((currentTimeMillis / 60000.0f) * 360.0f, 360.0f);
        float e3 = this.x0.e(this.y0);
        Paint paint7 = this.w;
        paint7.setStrokeWidth(Y12);
        paint7.setAlpha((int) (Math.max(e3 * f17, 1.0f - f50) * 255.0f));
        if (e3 <= 0.0f) {
            canvas3 = canvas;
            canvas3.drawArc(rectF3, -90.0f, min, false, paint7);
        } else {
            float elapsedRealtime = (SystemClock.elapsedRealtime() - this.z0) % 5400;
            float[] fArr = this.w0;
            xj2.a(elapsedRealtime, fArr);
            invalidate();
            float f51 = fArr[0];
            float f52 = fArr[z];
            float f53 = (f51 + f52) / 2.0f;
            float abs2 = Math.abs(f52 - f51) / 2.0f;
            if (this.y0) {
                float f54 = min / 2.0f;
                f53 = nm.V1((-90.0f) + f54, f53, e3);
                abs2 = nm.V1(f54, abs2, e3);
            }
            float f55 = f53 - abs2;
            float f56 = abs2 * 2.0f;
            canvas3 = canvas;
            canvas3.drawArc(rectF3, f55, f56, false, paint7);
        }
        if (this.v0) {
            invalidate();
            long j2 = currentTimeMillis / 1000;
            if (j2 != this.V / 1000) {
                ((xib) this.a).a.N0.a(j2, z);
            }
            if (j > 0 && currentTimeMillis >= j) {
                post(new be9(this, (byte) 0));
            }
            this.V = currentTimeMillis;
        }
        canvas3.restore();
        boolean z2 = this.E0;
        Paint paint8 = this.x;
        l61 l61Var3 = this.P;
        if (z2) {
            float a = l61Var3.a(0.2f) * f10;
            if (a > 0.0f) {
                canvas3.save();
                canvas3.scale(a, a, this.o0, this.n0);
                canvas3.drawCircle(this.o0, this.n0, nm.M(22.0f), paint8);
                canvas3.rotate(-getRotation(), this.o0, this.n0);
                this.f.draw(canvas3);
                canvas3.restore();
            }
        }
        float a2 = l61Var3.a(0.2f) * f32 * f8;
        if (a2 > 0.0f) {
            canvas3.save();
            canvas3.scale(a2, a2, this.o0, this.n0);
            canvas3.rotate(-getRotation(), this.o0, this.n0);
            this.b.g(canvas3);
            canvas3.restore();
        }
        float f57 = this.T.f(false, this.S ? 1.0f : 0.0f);
        Drawable drawable2 = this.e;
        Paint paint9 = this.y;
        sn snVar2 = this.R;
        l61 l61Var4 = this.O;
        if (f57 > 0.0f) {
            canvas3.save();
            float a3 = l61Var4.a(0.2f) * f57 * f8;
            canvas3.scale(a3, a3, this.p0, this.n0);
            canvas3.rotate(snVar2.f(false, this.Q) - getRotation(), this.p0, this.n0);
            canvas3.drawCircle(this.p0, this.n0, nm.M(22.0f), paint9);
            drawable2.draw(canvas3);
            canvas3.restore();
        }
        if (f57 < 1.0f) {
            canvas3.save();
            f18 = f8;
            float h = rh4.h(1.0f, f57, l61Var4.a(0.2f), f18);
            canvas3.scale(h, h, this.p0, this.n0);
            canvas3.rotate(snVar2.f(false, this.Q) - getRotation(), this.p0, this.n0);
            canvas3.drawCircle(this.p0, this.n0, nm.M(22.0f), paint8);
            this.d.draw(canvas3);
            canvas3.restore();
        } else {
            f18 = f8;
        }
        if (!this.D0 || b()) {
            f19 = 0.0f;
        } else {
            float f58 = f2;
            f19 = nm.V1(nm.M(16.0f), nm.V1((Math.abs(i3) * nm.M(8.0f)) + nm.M(8.0f), nm.M(22.0f), f58), Math.max(f58, f29)) * f11 * f14 * f10;
        }
        float f59 = this.K0.f(false, (this.D0 || !this.v0) ? 0.0f : 1.0f);
        int i4 = (f19 > 0.0f ? 1 : (f19 == 0.0f ? 0 : -1));
        if (i4 > 0) {
            Paint paint10 = this.H;
            paint10.setAlpha(yv7.d4);
            canvas3.drawCircle(this.C0, this.n0, f19, paint10);
            float f60 = this.C0;
            f21 = 22.0f;
            float f61 = f19;
            float i5 = Utilities.i(1.0f - ((Math.abs(i3) * f11) / 1.3f), 1.0f, 0.0f);
            float abs3 = Math.abs(V1 - f60);
            if (abs3 >= V12 + (f61 * 2.0f) || i5 >= 0.6f) {
                f20 = f59;
                i = i4;
                drawable = drawable2;
                snVar = snVar2;
                l61Var = l61Var4;
                f22 = f18;
                f23 = f61;
            } else {
                float f62 = V12 + f61;
                if (abs3 < f62) {
                    float f63 = V12 * V12;
                    float f64 = abs3 * abs3;
                    float f65 = f61 * f61;
                    f24 = abs3;
                    f20 = f59;
                    double acos = Math.acos(((f63 + f64) - f65) / ((V12 * 2.0f) * abs3));
                    d2 = Math.acos(((f65 + f64) - f63) / (r6 * f24));
                    d = acos;
                } else {
                    f24 = abs3;
                    f20 = f59;
                    d = 0.0d;
                    d2 = 0.0d;
                }
                double d3 = f60 <= V1 ? 3.141592653589793d : 0.0d;
                double d4 = d;
                double acos2 = (float) Math.acos((V12 - f61) / f24);
                double d5 = acos2 - d4;
                double d6 = i5;
                double d7 = d5 * d6;
                double d8 = d3 + d4 + d7;
                double d9 = (d3 - d4) - d7;
                double d10 = ((3.141592653589793d - d2) - acos2) * d6;
                double d11 = ((d3 + 3.141592653589793d) - d2) - d10;
                double d12 = (d3 - 3.141592653589793d) + d2 + d10;
                float f66 = this.n0;
                PointF pointF4 = this.T0;
                a(V1, f66, d8, V12, pointF4);
                float f67 = this.n0;
                PointF pointF5 = this.U0;
                a(V1, f67, d9, V12, pointF5);
                float f68 = this.n0;
                PointF pointF6 = this.V0;
                a(f60, f68, d11, f61, pointF6);
                float f69 = this.n0;
                i = i4;
                PointF pointF7 = this.W0;
                a(f60, f69, d12, f61, pointF7);
                f23 = f61;
                f22 = f18;
                drawable = drawable2;
                snVar = snVar2;
                l61Var = l61Var4;
                float min2 = Math.min(1.0f, (f24 * 2.0f) / f62) * Math.min(i5 * 2.4f, srh.a(pointF4.x, pointF4.y, pointF6.x, pointF6.y) / f62);
                float f70 = V12 * min2;
                float f71 = f23 * min2;
                a(pointF4.x, pointF4.y, d8 - 1.5707963705062866d, f70, this.X0);
                a(pointF5.x, pointF5.y, d9 + 1.5707963705062866d, f70, this.Y0);
                a(pointF6.x, pointF6.y, d11 + 1.5707963705062866d, f71, this.Z0);
                a(pointF7.x, pointF7.y, d12 - 1.5707963705062866d, f71, this.a1);
                float f72 = f10;
                float C = emb.C(f11, f14, f72, f);
                if (C > 0.0f) {
                    this.R0.rewind();
                    this.R0.moveTo(pointF4.x, pointF4.y);
                    Path path4 = this.R0;
                    PointF pointF8 = this.X0;
                    float f73 = pointF8.x;
                    float f74 = pointF8.y;
                    f10 = f72;
                    PointF pointF9 = this.Z0;
                    path4.cubicTo(f73, f74, pointF9.x, pointF9.y, pointF6.x, pointF6.y);
                    this.R0.lineTo(pointF7.x, pointF7.y);
                    Path path5 = this.R0;
                    PointF pointF10 = this.a1;
                    float f75 = pointF10.x;
                    float f76 = pointF10.y;
                    PointF pointF11 = this.Y0;
                    path5.cubicTo(f75, f76, pointF11.x, pointF11.y, pointF5.x, pointF5.y);
                    this.R0.lineTo(pointF4.x, pointF4.y);
                    paint10.setAlpha((int) (C * 255.0f));
                    canvas3.drawPath(this.R0, paint10);
                    float f77 = this.n0;
                    rectF3.set(f12, f77 - V12, f9, f77 + V12);
                    float f78 = f16;
                    canvas3.drawRoundRect(rectF3, f78, f78, paint10);
                } else {
                    f10 = f72;
                }
            }
        } else {
            f20 = f59;
            f21 = 22.0f;
            i = i4;
            drawable = drawable2;
            snVar = snVar2;
            l61Var = l61Var4;
            f22 = f18;
            f23 = f19;
        }
        if (i > 0 || f20 > 0.0f) {
            float a4 = l61Var3.a(0.2f) * f10 * f22;
            canvas3.save();
            this.S0.rewind();
            if (i > 0) {
                this.S0.addCircle(this.C0, this.n0, f23, Path.Direction.CW);
            }
            if (f20 > 0.0f && this.E0) {
                this.S0.addCircle(this.o0, this.n0, nm.M(f21) * f20 * a4, Path.Direction.CW);
            }
            canvas3.clipPath(this.S0);
            if (this.E0) {
                canvas3.save();
                canvas3.scale(a4, a4, this.o0, this.n0);
                canvas3.drawCircle(this.o0, this.n0, nm.M(f21), paint9);
                canvas3.rotate(-getRotation(), this.o0, this.n0);
                this.h.draw(canvas3);
                canvas3.restore();
            }
            float a5 = l61Var.a(0.2f) * f22;
            canvas3.save();
            canvas3.scale(a5, a5, this.p0, this.n0);
            canvas3.rotate(snVar.f(false, this.Q) - getRotation(), this.p0, this.n0);
            canvas3.drawCircle(this.p0, this.n0, nm.M(f21), paint9);
            drawable.draw(canvas3);
            canvas3.restore();
            canvas3.restore();
        }
        tz0 tz0Var = this.d0;
        if (tz0Var != null) {
            boolean b = b();
            boolean z3 = this.e0;
            boolean z4 = this.v0;
            if (z3 == z4 && this.f0 == b && this.g0 == this.S && this.h0 == this.s0 && this.i0 == this.y0 && this.j0 == this.E0) {
                return;
            }
            this.e0 = z4;
            this.f0 = b;
            this.g0 = this.S;
            this.h0 = this.s0;
            this.i0 = this.y0;
            this.j0 = this.E0;
            tz0Var.i();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = nm.M(100.0f);
        float f = size;
        this.m0 = f / 2.0f;
        this.n0 = M / 2.0f;
        float min = Math.min(nm.M(135.0f), f * 0.35f);
        float f2 = this.m0;
        this.o0 = f2 - min;
        float f3 = f2 + min;
        this.p0 = f3;
        float f4 = this.n0;
        float M2 = nm.M(14.0f);
        this.d.setBounds((int) (f3 - M2), (int) (f4 - M2), (int) (f3 + M2), (int) (f4 + M2));
        float f5 = this.p0;
        float f6 = this.n0;
        float M3 = nm.M(14.0f);
        this.e.setBounds((int) (f5 - M3), (int) (f6 - M3), (int) (f5 + M3), (int) (f6 + M3));
        f(this.f, this.o0, this.n0);
        f(this.h, this.o0, this.n0);
        f(this.n, this.o0, this.n0);
        this.b.g0(this.o0 - nm.M(20.0f), this.n0 - nm.M(20.0f), nm.M(40.0f), nm.M(40.0f));
        Matrix matrix = this.L;
        matrix.reset();
        matrix.postTranslate(this.m0, this.n0);
        this.M.setLocalMatrix(matrix);
        setMeasuredDimension(size, M);
        tz0 tz0Var = this.d0;
        if (tz0Var != null) {
            tz0Var.i();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0195  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        float i = Utilities.i(motionEvent.getX() + 0.0f, this.p0, this.o0);
        float y = motionEvent.getY() + 0.0f;
        boolean c = c(i, y, this.p0, this.n0, nm.M(7.0f), true);
        boolean z = this.y0;
        l61 l61Var = this.P;
        l61 l61Var2 = this.N;
        l61 l61Var3 = this.O;
        boolean z2 = true;
        z2 = true;
        z2 = true;
        z2 = true;
        z2 = true;
        z2 = true;
        if (z) {
            l61Var2.c(false);
            l61Var3.c(false);
            l61Var.c(false);
        } else if (action == 0 || this.A0) {
            l61Var2.c(c(i, y, this.m0, this.n0, nm.M(60.0f), false));
            l61Var3.c(c(i, y, this.p0, this.n0, (float) nm.M(30.0f), true) && !b());
            l61Var.c(c(i, y, this.o0, this.n0, (float) nm.M(30.0f), false) && !b());
        }
        be9 be9Var = this.Q0;
        be9 be9Var2 = this.P0;
        if (action == 0) {
            this.A0 = true;
            this.B0 = l61Var2.i || l61Var3.i;
            System.currentTimeMillis();
            this.C0 = i;
            if (Math.abs(i - this.m0) < nm.M(50.0f)) {
                nm.i3(be9Var2, ViewConfiguration.getLongPressTimeout());
            }
            if (l61Var3.i) {
                nm.i3(be9Var, ViewConfiguration.getLongPressTimeout());
            }
        } else {
            if (action == 2) {
                if (this.A0) {
                    this.C0 = Utilities.i(i, this.p0, this.o0);
                    invalidate();
                    if (this.v0 && !this.b1 && c) {
                        d(180.0f);
                        ((xib) this.a).b();
                    }
                    if (this.v0 && this.D0) {
                        float i2 = Utilities.i(((this.n0 - nm.M(48.0f)) - y) / (nm.q.y / 2.0f), 1.0f, 0.0f);
                        xjb xjbVar = ((xib) this.a).a;
                        xjbVar.Z0.b(true, i2);
                        xjbVar.j0(false);
                    }
                }
                return false;
            }
            if (action == 1 || action == 3) {
                if (this.A0) {
                    this.A0 = false;
                    this.B0 = false;
                    nm.r(be9Var2);
                    nm.r(be9Var);
                    if (this.v0) {
                        if (this.D0) {
                            if (l61Var.i) {
                                this.D0 = false;
                                this.K0.f(true, 1.0f);
                                um5 um5Var = ((xib) this.a).a.X0;
                                um5Var.a.t(ki6.M0(2131744111, null), true, true);
                                um5Var.invalidate();
                            } else {
                                this.v0 = false;
                                this.z0 = SystemClock.elapsedRealtime();
                                this.y0 = true;
                                ((xib) this.a).e(false);
                            }
                            this.D0 = false;
                            if (l61Var3.i) {
                            }
                            l61Var2.c(false);
                            l61Var3.c(false);
                            l61Var.c(false);
                            invalidate();
                        }
                        if (l61Var2.i) {
                        }
                        this.D0 = false;
                        if (l61Var3.i) {
                        }
                        l61Var2.c(false);
                        l61Var3.c(false);
                        l61Var.c(false);
                        invalidate();
                    } else {
                        if (l61Var.i) {
                            ((xib) this.a).c();
                            this.D0 = false;
                            if (l61Var3.i) {
                                d(180.0f);
                                ((xib) this.a).b();
                            }
                            l61Var2.c(false);
                            l61Var3.c(false);
                            l61Var.c(false);
                            invalidate();
                        }
                        if (l61Var2.i) {
                            if (b()) {
                                ((xib) this.a).a();
                            } else if (!this.s0 && !this.v0 && !this.D0) {
                                ((xib) this.a).d();
                            } else if (this.v0) {
                                this.v0 = false;
                                this.z0 = SystemClock.elapsedRealtime();
                                this.y0 = true;
                                ((xib) this.a).e(false);
                            } else if (((xib) this.a).a.Z()) {
                                this.V = 0L;
                                this.U = System.currentTimeMillis();
                                this.E0 = false;
                                ((xib) this.a).f(new be9(this, z2 ? (byte) 1 : (byte) 0), false);
                            }
                        }
                        this.D0 = false;
                        if (l61Var3.i) {
                        }
                        l61Var2.c(false);
                        l61Var3.c(false);
                        l61Var.c(false);
                        invalidate();
                    }
                }
                return false;
            }
            z2 = false;
        }
        this.b1 = c;
        return z2;
    }

    public void setDelegate(ce9 ce9Var) {
        this.a = ce9Var;
    }

    public void setDual(boolean z) {
        if (z != this.S) {
            this.S = z;
            invalidate();
        }
    }

    @Override // hp4
    public void setInvert(float f) {
        this.s.setColor(ro2.f(f, -1, -16777216));
        this.x.setColor(ro2.f(f, 1677721600, 369098752));
        this.I.setColor(ro2.f(f, 1493172223, 285212671));
        this.J.setColor(ro2.f(f, 402653184, 805306368));
        int f2 = ro2.f(f, -1, -16777216);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.d.setColorFilter(new PorterDuffColorFilter(f2, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(ro2.f(f, -1, -16777216), mode));
    }
}
