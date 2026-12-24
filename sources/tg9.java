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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class tg9 extends View implements mo4 {
    public boolean A0;
    public boolean B0;
    public final gn C0;
    public final gn D0;
    public final Paint E;
    public final gn E0;
    public final Paint F;
    public final gn F0;
    public final Paint G;
    public final gn G0;
    public final Paint H;
    public final gn H0;
    public final Matrix I;
    public float I0;
    public final RadialGradient J;
    public final gn J0;
    public final b61 K;
    public final gn K0;
    public final b61 L;
    public final gn L0;
    public final b61 M;
    public final rg9 M0;
    public float N;
    public final rg9 N0;
    public final gn O;
    private final Path O0;
    public boolean P;
    private final Path P0;
    public final gn Q;
    public final PointF Q0;
    public long R;
    public final PointF R0;
    public long S;
    public final PointF S0;
    private final Path T;
    public final PointF T0;
    public final PointF U;
    public final PointF U0;
    public final PointF V;
    public final PointF V0;
    public final PointF W;
    public final PointF W0;
    public final PointF X0;
    public boolean Y0;
    public sg9 a;
    public final hz0 a0;
    public final ImageReceiver b;
    public boolean b0;
    public final jp2 c;
    public boolean c0;
    public final Drawable d;
    public boolean d0;
    public final Drawable e;
    public boolean e0;
    public final Drawable f;
    public boolean f0;
    public boolean g0;
    public final Drawable h;
    public float h0;
    public final gn i0;
    public float j0;
    public float k0;
    public float l0;
    public float m0;
    public final Drawable n;
    public final gn n0;
    public float o0;
    public boolean p0;
    public final gn q0;
    public final Paint r;
    public final gn r0;
    public final Paint s;
    public boolean s0;
    public final float[] t0;
    public final gn u0;
    public boolean v0;
    public final Paint w;
    public long w0;
    public final Paint x;
    public boolean x0;
    public final Paint y;
    public boolean y0;
    public float z0;

    public tg9(Activity activity) {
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
        this.E = paint5;
        Paint paint6 = new Paint(1);
        this.F = paint6;
        Paint paint7 = new Paint(1);
        this.G = paint7;
        Paint paint8 = new Paint(1);
        this.H = paint8;
        Matrix matrix = new Matrix();
        this.I = matrix;
        this.K = new b61(this);
        this.L = new b61(this);
        this.M = new b61(this);
        a73 a73Var = a73.h;
        this.O = new gn(this, 0L, 310L, a73Var);
        this.Q = new gn(this, 0L, 330L, a73Var);
        this.T = new Path();
        this.U = new PointF(-bm.O(9.666667f), bm.O(2.3333333f));
        this.V = new PointF(-bm.O(2.8333333f), bm.O(8.666667f));
        this.W = new PointF(bm.O(9.666667f), bm.O(-3.6666667f));
        this.i0 = new gn(this, 0L, 200L, a73.f);
        this.n0 = new gn(this, 0L, 350L, a73Var);
        this.o0 = -1.0f;
        this.p0 = true;
        this.q0 = new gn(this, 0L, 350L, a73Var);
        this.r0 = new gn(this, 0L, 850L, a73Var);
        this.t0 = new float[2];
        this.u0 = new gn(this, 0L, 350L, a73Var);
        this.C0 = new gn(this, 0L, 350L, a73Var);
        this.D0 = new gn(this, 0L, 650L, a73Var);
        this.E0 = new gn(this, 0L, 160L, a73.i);
        this.F0 = new gn(this, 0L, 750L, a73Var);
        this.G0 = new gn(this, 0L, 650L, a73Var);
        this.H0 = new gn(this, 0L, 320L, a73Var);
        this.J0 = new gn(this, 0L, 320L, a73Var);
        this.K0 = new gn(this, 0L, 320L, a73Var);
        this.L0 = new gn(this, 0L, 320L, a73Var);
        this.M0 = new rg9(this, (byte) 2);
        this.N0 = new rg9(this, (byte) 3);
        this.O0 = new Path();
        this.P0 = new Path();
        this.Q0 = new PointF();
        this.R0 = new PointF();
        this.S0 = new PointF();
        this.T0 = new PointF();
        this.U0 = new PointF();
        this.V0 = new PointF();
        this.W0 = new PointF();
        this.X0 = new PointF();
        setWillNotDraw(false);
        hz0 hz0Var = new hz0(this, this);
        this.a0 = hz0Var;
        cvc.l(this, hz0Var);
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, bm.M(48.0f), new int[]{-577231, -577231, -1}, new float[]{0.0f, 0.64f, 1.0f}, Shader.TileMode.CLAMP);
        this.J = radialGradient;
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
        imageReceiver.B0 = true;
        imageReceiver.o0(bm.M(6.0f));
        Drawable mutate = activity.getResources().getDrawable(R.drawable.msg_media_gallery).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(1308622847, mode));
        jp2 jp2Var = new jp2(p0c.Z(bm.M(6.0f), -13750737), mutate);
        this.c = jp2Var;
        jp2Var.x = false;
        int M = bm.M(24.0f);
        int M2 = bm.M(24.0f);
        jp2Var.e = M;
        jp2Var.f = M2;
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
        return this.I0 >= 1.0f;
    }

    public final boolean c(float f, float f2, float f3, float f4, float f5, boolean z) {
        return this.s0 ? (!z || f4 - f2 <= ((float) bm.M(100.0f))) && Math.abs(f3 - f) <= f5 : s7f.a(f, f2, f3, f4) <= f5;
    }

    public final void d(float f) {
        this.O.g = f > 180.0f ? 620L : 310L;
        this.N += f;
        invalidate();
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        hz0 hz0Var = this.a0;
        if (hz0Var == null || !hz0Var.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final void e(boolean z, float f) {
        if (Math.abs(f - this.I0) < 0.01f) {
            return;
        }
        this.I0 = f;
        if (!z) {
            this.J0.g(f > 0.0f && !this.s0, true);
            this.K0.f(true, f);
        }
        invalidate();
    }

    public final void g(boolean z) {
        this.v0 = false;
        if (!z) {
            gn gnVar = this.u0;
            gnVar.getClass();
            gnVar.f(true, 0.0f);
        }
        invalidate();
    }

    public final void h() {
        px4 px4Var;
        if (this.a != null) {
            ArrayList arrayList = pk7.u1(this.b.d).Q1().w.b;
            this.b.m0(0, 0, true);
            if (arrayList != null && !arrayList.isEmpty() && ((hkb) arrayList.get(0)).O0 != null) {
                this.b.X(gu5.g(((hkb) arrayList.get(0)).O0.getAbsolutePath()), "80_80", null, null, this.c, 0L, null, null, 0);
                return;
            }
        }
        sx4 sx4Var = null;
        sy4 sy4Var = wy4.n != null ? wy4.n.d : null;
        if (sy4Var != null && (px4Var = sy4Var.e) != null) {
            sx4[] sx4VarArr = px4Var.e;
            if (sx4VarArr.length > 0) {
                sx4Var = sx4VarArr[0];
            }
        }
        if (sx4Var == null || sx4Var.e == null) {
            this.b.e0(this.c);
            return;
        }
        boolean z = sx4Var.c;
        ImageReceiver imageReceiver = this.b;
        if (z) {
            imageReceiver.X(gu5.g("vthumb://" + sx4Var.a + ":" + sx4Var.e), "80_80", null, null, this.c, 0L, null, null, 0);
            return;
        }
        imageReceiver.m0(sx4Var.f, 0, true);
        this.b.X(gu5.g("thumb://" + sx4Var.a + ":" + sx4Var.e), "80_80", null, null, this.c, 0L, null, null, 0);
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
        gn gnVar;
        b61 b61Var;
        float f22;
        float f23;
        float f24;
        double d;
        double d2;
        float f25 = this.q0.f(false, this.s0 ? 1.0f : 0.0f);
        float f26 = this.r0.f(false, this.s0 ? 1.0f : 0.0f);
        float f27 = this.o0;
        if (f27 < 0.0f) {
            f27 = this.n0.f(false, this.p0 ? 1.0f : 0.0f);
        }
        float max = Math.max(f25, f27);
        float f28 = this.C0.f(false, this.x0 ? 1.0f : 0.0f);
        float abs = Math.abs(this.z0 - this.j0);
        float M = bm.M(64.0f);
        b61 b61Var2 = this.K;
        float f29 = this.D0.f(false, (abs >= M || !(this.s0 || b61Var2.i)) ? 0.0f : 1.0f) * f28;
        float f30 = this.E0.f(false, Math.abs(this.z0 - this.j0) < ((float) bm.M(64.0f)) ? 1.0f : 0.0f) * f28;
        float i2 = Utilities.i((this.z0 - this.j0) / bm.M(16.0f), 1.0f, -1.0f);
        float i3 = Utilities.i((this.z0 - this.j0) / bm.M(64.0f), 1.0f, -1.0f);
        float f31 = this.G0.f(false, Math.min(Math.abs(this.z0 - this.m0), Math.abs(this.z0 - this.l0)) < ((float) bm.M(16.0f)) ? 1.0f : 0.0f) * f28;
        float f32 = 1.0f - f25;
        float e = this.J0.e(this.I0 > 0.0f) * f32;
        float f33 = this.K0.f(false, this.I0);
        float e2 = this.L0.e(b());
        float f34 = this.A0 ? f25 * max * f28 : 0.0f;
        if (f34 > 0.0f) {
            f4 = 1.0f;
            float M2 = this.j0 - bm.M(50.0f);
            f5 = 0.0f;
            float M3 = this.j0 + bm.M(50.0f);
            float M4 = bm.M(2.0f);
            Paint paint2 = this.F;
            paint2.setStrokeWidth(M4);
            float M5 = bm.M(2.0f);
            Paint paint3 = this.G;
            paint3.setStrokeWidth(M5);
            f7 = e;
            float f35 = f34;
            f6 = f26;
            f2 = f31;
            f = f30;
            z = 1;
            f3 = e2;
            canvas.drawLine(M3, this.k0, bm.V1(M3, this.m0 - bm.M(30.0f), f34), this.k0, paint3);
            canvas.drawLine(M3, this.k0, bm.V1(M3, this.m0 - bm.M(30.0f), f35), this.k0, paint2);
            canvas.drawLine(M2, this.k0, bm.V1(M2, this.l0 + bm.M(30.0f), f35), this.k0, paint3);
            canvas2 = canvas;
            canvas2.drawLine(M2, this.k0, bm.V1(M2, this.l0 + bm.M(30.0f), f35), this.k0, paint2);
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
        float f36 = this.j0;
        float V1 = bm.V1(f36, this.F0.f(false, (bm.M(4.0f) * i2) + f36), f29);
        float V12 = bm.V1(bm.Y1(f25, bm.M(29.0f), bm.M(12.0f)), bm.M(32.0f) - (Math.abs(i3) * bm.M(4.0f)), f29);
        float Y1 = bm.Y1(f29, bm.Y1(f25, bm.M(32.0f), bm.M(7.0f)), bm.M(32.0f));
        float V13 = bm.V1(b61Var2.a(this.p0 ? f5 : 0.2f), (this.i0.f(false, this.h0) * 0.2f) + f4, f25);
        RectF rectF4 = bm.P;
        float f37 = V1 - V12;
        float f38 = this.k0;
        float f39 = V1 + V12;
        rectF4.set(f37, f38 - V12, f39, f38 + V12);
        float f40 = f4 - f3;
        int f41 = fp2.f(max * f40, -1, -577231);
        Paint paint4 = this.r;
        paint4.setColor(f41);
        if (f3 > f5) {
            canvas2.save();
            canvas2.scale(V13, V13, this.j0, this.k0);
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
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), xw7.d4, 31);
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
        canvas2.scale(f13, f13, this.j0, this.k0);
        paint.setAlpha(xw7.d4);
        canvas2.drawRoundRect(rectF, Y1, Y1, paint);
        if (f3 > f5) {
            float M6 = bm.M(4.0f);
            Paint paint5 = this.H;
            paint5.setStrokeWidth(M6);
            this.T.rewind();
            Path path = this.T;
            PointF pointF = this.U;
            f17 = 0.7f;
            path.moveTo(pointF.x, pointF.y);
            Path path2 = this.T;
            float f42 = pointF.x;
            PointF pointF2 = this.V;
            float f43 = f3 / 0.3f;
            f15 = 0.3f;
            rectF2 = rectF;
            f16 = Y1;
            float f44 = f4;
            float f45 = f5;
            path2.lineTo(bm.V1(f42, pointF2.x, Utilities.i(f43, f44, f45)), bm.V1(pointF.y, pointF2.y, Utilities.i(f43, f44, f45)));
            if (f3 > 0.3f) {
                Path path3 = this.T;
                float f46 = pointF2.x;
                PointF pointF3 = this.W;
                float f47 = (f3 - 0.3f) / 0.7f;
                path3.lineTo(bm.V1(f46, pointF3.x, Utilities.i(f47, f44, f45)), bm.V1(pointF2.y, pointF3.y, Utilities.i(f47, f44, f45)));
            }
            canvas2.translate(this.j0, this.k0);
            canvas2.drawPath(this.T, paint5);
        } else {
            f15 = 0.3f;
            rectF2 = rectF;
            f16 = Y1;
            f17 = 0.7f;
        }
        canvas2.restore();
        canvas2.save();
        float max2 = Math.max(f13, 1.0f);
        canvas2.scale(max2, max2, this.j0, this.k0);
        float max3 = Math.max(bm.O(33.5f), ((1.0f - f29) * bm.M(5.0f) * f7) + bm.V1(bm.O(4.5f), bm.M(9.0f), f29) + V12);
        float Y12 = bm.Y1(f7, bm.M(3.0f), bm.M(4.0f));
        float V14 = bm.V1(max3, (V12 - Y12) - bm.M(4.0f), f3);
        float f48 = this.j0;
        float f49 = this.k0;
        RectF rectF5 = rectF2;
        rectF5.set(f48 - V14, f49 - V14, f48 + V14, f49 + V14);
        Paint paint6 = this.s;
        paint6.setStrokeWidth(Y12);
        paint6.setAlpha((int) (bm.V1(1.0f, f15, f7) * 255.0f * f8));
        canvas2.drawCircle(this.j0, this.k0, V14, paint6);
        if ((f7 > 0.0f ? z : false) && (f33 > 0.0f ? z : false)) {
            paint6.setAlpha(xw7.d4);
            rectF3 = rectF5;
            canvas2.drawArc(rectF3, -90.0f, f33 * 360.0f, false, paint6);
        } else {
            rectF3 = rectF5;
        }
        long currentTimeMillis = System.currentTimeMillis() - this.R;
        float f50 = this.s0 ? 0.0f : 1.0f - f6;
        long j = this.a != null ? 177000L : 60000L;
        float min = Math.min((currentTimeMillis / 60000.0f) * 360.0f, 360.0f);
        float e3 = this.u0.e(this.v0);
        Paint paint7 = this.w;
        paint7.setStrokeWidth(Y12);
        paint7.setAlpha((int) (Math.max(e3 * f17, 1.0f - f50) * 255.0f));
        if (e3 <= 0.0f) {
            canvas3 = canvas;
            canvas3.drawArc(rectF3, -90.0f, min, false, paint7);
        } else {
            float elapsedRealtime = (SystemClock.elapsedRealtime() - this.w0) % 5400;
            float[] fArr = this.t0;
            nk2.a(elapsedRealtime, fArr);
            invalidate();
            float f51 = fArr[0];
            float f52 = fArr[z];
            float f53 = (f51 + f52) / 2.0f;
            float abs2 = Math.abs(f52 - f51) / 2.0f;
            if (this.v0) {
                float f54 = min / 2.0f;
                f53 = bm.V1((-90.0f) + f54, f53, e3);
                abs2 = bm.V1(f54, abs2, e3);
            }
            float f55 = f53 - abs2;
            float f56 = abs2 * 2.0f;
            canvas3 = canvas;
            canvas3.drawArc(rectF3, f55, f56, false, paint7);
        }
        if (this.s0) {
            invalidate();
            long j2 = currentTimeMillis / 1000;
            if (j2 != this.S / 1000) {
                ((xmb) this.a).a.K0.a(j2, z);
            }
            if (j > 0 && currentTimeMillis >= j) {
                post(new rg9(this, (byte) 0));
            }
            this.S = currentTimeMillis;
        }
        canvas3.restore();
        boolean z2 = this.B0;
        Paint paint8 = this.x;
        b61 b61Var3 = this.M;
        if (z2) {
            float a = b61Var3.a(0.2f) * f10;
            if (a > 0.0f) {
                canvas3.save();
                canvas3.scale(a, a, this.l0, this.k0);
                canvas3.drawCircle(this.l0, this.k0, bm.M(22.0f), paint8);
                canvas3.rotate(-getRotation(), this.l0, this.k0);
                this.f.draw(canvas3);
                canvas3.restore();
            }
        }
        float a2 = b61Var3.a(0.2f) * f32 * f8;
        if (a2 > 0.0f) {
            canvas3.save();
            canvas3.scale(a2, a2, this.l0, this.k0);
            canvas3.rotate(-getRotation(), this.l0, this.k0);
            this.b.g(canvas3);
            canvas3.restore();
        }
        float f57 = this.Q.f(false, this.P ? 1.0f : 0.0f);
        Drawable drawable2 = this.e;
        Paint paint9 = this.y;
        gn gnVar2 = this.O;
        b61 b61Var4 = this.L;
        if (f57 > 0.0f) {
            canvas3.save();
            float a3 = b61Var4.a(0.2f) * f57 * f8;
            canvas3.scale(a3, a3, this.m0, this.k0);
            canvas3.rotate(gnVar2.f(false, this.N) - getRotation(), this.m0, this.k0);
            canvas3.drawCircle(this.m0, this.k0, bm.M(22.0f), paint9);
            drawable2.draw(canvas3);
            canvas3.restore();
        }
        if (f57 < 1.0f) {
            canvas3.save();
            f18 = f8;
            float f58 = ho4.f(1.0f, f57, b61Var4.a(0.2f), f18);
            canvas3.scale(f58, f58, this.m0, this.k0);
            canvas3.rotate(gnVar2.f(false, this.N) - getRotation(), this.m0, this.k0);
            canvas3.drawCircle(this.m0, this.k0, bm.M(22.0f), paint8);
            this.d.draw(canvas3);
            canvas3.restore();
        } else {
            f18 = f8;
        }
        if (!this.A0 || b()) {
            f19 = 0.0f;
        } else {
            float f59 = f2;
            f19 = bm.V1(bm.M(16.0f), bm.V1((Math.abs(i3) * bm.M(8.0f)) + bm.M(8.0f), bm.M(22.0f), f59), Math.max(f59, f29)) * f11 * f14 * f10;
        }
        float f60 = this.H0.f(false, (this.A0 || !this.s0) ? 0.0f : 1.0f);
        int i4 = (f19 > 0.0f ? 1 : (f19 == 0.0f ? 0 : -1));
        if (i4 > 0) {
            Paint paint10 = this.E;
            paint10.setAlpha(xw7.d4);
            canvas3.drawCircle(this.z0, this.k0, f19, paint10);
            float f61 = this.z0;
            f21 = 22.0f;
            float f62 = f19;
            float i5 = Utilities.i(1.0f - ((Math.abs(i3) * f11) / 1.3f), 1.0f, 0.0f);
            float abs3 = Math.abs(V1 - f61);
            if (abs3 >= V12 + (f62 * 2.0f) || i5 >= 0.6f) {
                f20 = f60;
                i = i4;
                drawable = drawable2;
                gnVar = gnVar2;
                b61Var = b61Var4;
                f22 = f18;
                f23 = f62;
            } else {
                float f63 = V12 + f62;
                if (abs3 < f63) {
                    float f64 = V12 * V12;
                    float f65 = abs3 * abs3;
                    float f66 = f62 * f62;
                    f24 = abs3;
                    f20 = f60;
                    double acos = Math.acos(((f64 + f65) - f66) / ((V12 * 2.0f) * abs3));
                    d2 = Math.acos(((f66 + f65) - f64) / (r6 * f24));
                    d = acos;
                } else {
                    f24 = abs3;
                    f20 = f60;
                    d = 0.0d;
                    d2 = 0.0d;
                }
                double d3 = f61 <= V1 ? 3.141592653589793d : 0.0d;
                double d4 = d;
                double acos2 = (float) Math.acos((V12 - f62) / f24);
                double d5 = acos2 - d4;
                double d6 = i5;
                double d7 = d5 * d6;
                double d8 = d3 + d4 + d7;
                double d9 = (d3 - d4) - d7;
                double d10 = ((3.141592653589793d - d2) - acos2) * d6;
                double d11 = ((d3 + 3.141592653589793d) - d2) - d10;
                double d12 = (d3 - 3.141592653589793d) + d2 + d10;
                float f67 = this.k0;
                PointF pointF4 = this.Q0;
                a(V1, f67, d8, V12, pointF4);
                float f68 = this.k0;
                PointF pointF5 = this.R0;
                a(V1, f68, d9, V12, pointF5);
                float f69 = this.k0;
                PointF pointF6 = this.S0;
                a(f61, f69, d11, f62, pointF6);
                float f70 = this.k0;
                i = i4;
                PointF pointF7 = this.T0;
                a(f61, f70, d12, f62, pointF7);
                f23 = f62;
                f22 = f18;
                drawable = drawable2;
                gnVar = gnVar2;
                b61Var = b61Var4;
                float min2 = Math.min(1.0f, (f24 * 2.0f) / f63) * Math.min(i5 * 2.4f, s7f.a(pointF4.x, pointF4.y, pointF6.x, pointF6.y) / f63);
                float f71 = V12 * min2;
                float f72 = f23 * min2;
                a(pointF4.x, pointF4.y, d8 - 1.5707963705062866d, f71, this.U0);
                a(pointF5.x, pointF5.y, d9 + 1.5707963705062866d, f71, this.V0);
                a(pointF6.x, pointF6.y, d11 + 1.5707963705062866d, f72, this.W0);
                a(pointF7.x, pointF7.y, d12 - 1.5707963705062866d, f72, this.X0);
                float f73 = f10;
                float C = m0c.C(f11, f14, f73, f);
                if (C > 0.0f) {
                    this.O0.rewind();
                    this.O0.moveTo(pointF4.x, pointF4.y);
                    Path path4 = this.O0;
                    PointF pointF8 = this.U0;
                    float f74 = pointF8.x;
                    float f75 = pointF8.y;
                    f10 = f73;
                    PointF pointF9 = this.W0;
                    path4.cubicTo(f74, f75, pointF9.x, pointF9.y, pointF6.x, pointF6.y);
                    this.O0.lineTo(pointF7.x, pointF7.y);
                    Path path5 = this.O0;
                    PointF pointF10 = this.X0;
                    float f76 = pointF10.x;
                    float f77 = pointF10.y;
                    PointF pointF11 = this.V0;
                    path5.cubicTo(f76, f77, pointF11.x, pointF11.y, pointF5.x, pointF5.y);
                    this.O0.lineTo(pointF4.x, pointF4.y);
                    paint10.setAlpha((int) (C * 255.0f));
                    canvas3.drawPath(this.O0, paint10);
                    float f78 = this.k0;
                    rectF3.set(f12, f78 - V12, f9, f78 + V12);
                    float f79 = f16;
                    canvas3.drawRoundRect(rectF3, f79, f79, paint10);
                } else {
                    f10 = f73;
                }
            }
        } else {
            f20 = f60;
            f21 = 22.0f;
            i = i4;
            drawable = drawable2;
            gnVar = gnVar2;
            b61Var = b61Var4;
            f22 = f18;
            f23 = f19;
        }
        if (i > 0 || f20 > 0.0f) {
            float a4 = b61Var3.a(0.2f) * f10 * f22;
            canvas3.save();
            this.P0.rewind();
            if (i > 0) {
                this.P0.addCircle(this.z0, this.k0, f23, Path.Direction.CW);
            }
            if (f20 > 0.0f && this.B0) {
                this.P0.addCircle(this.l0, this.k0, bm.M(f21) * f20 * a4, Path.Direction.CW);
            }
            canvas3.clipPath(this.P0);
            if (this.B0) {
                canvas3.save();
                canvas3.scale(a4, a4, this.l0, this.k0);
                canvas3.drawCircle(this.l0, this.k0, bm.M(f21), paint9);
                canvas3.rotate(-getRotation(), this.l0, this.k0);
                this.h.draw(canvas3);
                canvas3.restore();
            }
            float a5 = b61Var.a(0.2f) * f22;
            canvas3.save();
            canvas3.scale(a5, a5, this.m0, this.k0);
            canvas3.rotate(gnVar.f(false, this.N) - getRotation(), this.m0, this.k0);
            canvas3.drawCircle(this.m0, this.k0, bm.M(f21), paint9);
            drawable.draw(canvas3);
            canvas3.restore();
            canvas3.restore();
        }
        hz0 hz0Var = this.a0;
        if (hz0Var != null) {
            boolean b = b();
            boolean z3 = this.b0;
            boolean z4 = this.s0;
            if (z3 == z4 && this.c0 == b && this.d0 == this.P && this.e0 == this.p0 && this.f0 == this.v0 && this.g0 == this.B0) {
                return;
            }
            this.b0 = z4;
            this.c0 = b;
            this.d0 = this.P;
            this.e0 = this.p0;
            this.f0 = this.v0;
            this.g0 = this.B0;
            hz0Var.i();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = bm.M(100.0f);
        float f = size;
        this.j0 = f / 2.0f;
        this.k0 = M / 2.0f;
        float min = Math.min(bm.M(135.0f), f * 0.35f);
        float f2 = this.j0;
        this.l0 = f2 - min;
        float f3 = f2 + min;
        this.m0 = f3;
        float f4 = this.k0;
        float M2 = bm.M(14.0f);
        this.d.setBounds((int) (f3 - M2), (int) (f4 - M2), (int) (f3 + M2), (int) (f4 + M2));
        float f5 = this.m0;
        float f6 = this.k0;
        float M3 = bm.M(14.0f);
        this.e.setBounds((int) (f5 - M3), (int) (f6 - M3), (int) (f5 + M3), (int) (f6 + M3));
        f(this.f, this.l0, this.k0);
        f(this.h, this.l0, this.k0);
        f(this.n, this.l0, this.k0);
        this.b.g0(this.l0 - bm.M(20.0f), this.k0 - bm.M(20.0f), bm.M(40.0f), bm.M(40.0f));
        Matrix matrix = this.I;
        matrix.reset();
        matrix.postTranslate(this.j0, this.k0);
        this.J.setLocalMatrix(matrix);
        setMeasuredDimension(size, M);
        hz0 hz0Var = this.a0;
        if (hz0Var != null) {
            hz0Var.i();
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
        float i = Utilities.i(motionEvent.getX() + 0.0f, this.m0, this.l0);
        float y = motionEvent.getY() + 0.0f;
        boolean c = c(i, y, this.m0, this.k0, bm.M(7.0f), true);
        boolean z = this.v0;
        b61 b61Var = this.M;
        b61 b61Var2 = this.K;
        b61 b61Var3 = this.L;
        boolean z2 = true;
        z2 = true;
        z2 = true;
        z2 = true;
        z2 = true;
        z2 = true;
        if (z) {
            b61Var2.c(false);
            b61Var3.c(false);
            b61Var.c(false);
        } else if (action == 0 || this.x0) {
            b61Var2.c(c(i, y, this.j0, this.k0, bm.M(60.0f), false));
            b61Var3.c(c(i, y, this.m0, this.k0, (float) bm.M(30.0f), true) && !b());
            b61Var.c(c(i, y, this.l0, this.k0, (float) bm.M(30.0f), false) && !b());
        }
        rg9 rg9Var = this.N0;
        rg9 rg9Var2 = this.M0;
        if (action == 0) {
            this.x0 = true;
            this.y0 = b61Var2.i || b61Var3.i;
            System.currentTimeMillis();
            this.z0 = i;
            if (Math.abs(i - this.j0) < bm.M(50.0f)) {
                bm.h3(rg9Var2, ViewConfiguration.getLongPressTimeout());
            }
            if (b61Var3.i) {
                bm.h3(rg9Var, ViewConfiguration.getLongPressTimeout());
            }
        } else {
            if (action == 2) {
                if (this.x0) {
                    this.z0 = Utilities.i(i, this.m0, this.l0);
                    invalidate();
                    if (this.s0 && !this.Y0 && c) {
                        d(180.0f);
                        ((xmb) this.a).b();
                    }
                    if (this.s0 && this.A0) {
                        float i2 = Utilities.i(((this.k0 - bm.M(48.0f)) - y) / (bm.q.y / 2.0f), 1.0f, 0.0f);
                        xnb xnbVar = ((xmb) this.a).a;
                        xnbVar.W0.b(true, i2);
                        xnbVar.j0(false);
                    }
                }
                return false;
            }
            if (action == 1 || action == 3) {
                if (this.x0) {
                    this.x0 = false;
                    this.y0 = false;
                    bm.r(rg9Var2);
                    bm.r(rg9Var);
                    if (this.s0) {
                        if (this.A0) {
                            if (b61Var.i) {
                                this.A0 = false;
                                this.H0.f(true, 1.0f);
                                en5 en5Var = ((xmb) this.a).a.U0;
                                en5Var.a.t(wi6.M0(2131744139, null), true, true);
                                en5Var.invalidate();
                            } else {
                                this.s0 = false;
                                this.w0 = SystemClock.elapsedRealtime();
                                this.v0 = true;
                                ((xmb) this.a).e(false);
                            }
                            this.A0 = false;
                            if (b61Var3.i) {
                            }
                            b61Var2.c(false);
                            b61Var3.c(false);
                            b61Var.c(false);
                            invalidate();
                        }
                        if (b61Var2.i) {
                        }
                        this.A0 = false;
                        if (b61Var3.i) {
                        }
                        b61Var2.c(false);
                        b61Var3.c(false);
                        b61Var.c(false);
                        invalidate();
                    } else {
                        if (b61Var.i) {
                            ((xmb) this.a).c();
                            this.A0 = false;
                            if (b61Var3.i) {
                                d(180.0f);
                                ((xmb) this.a).b();
                            }
                            b61Var2.c(false);
                            b61Var3.c(false);
                            b61Var.c(false);
                            invalidate();
                        }
                        if (b61Var2.i) {
                            if (b()) {
                                ((xmb) this.a).a();
                            } else if (!this.p0 && !this.s0 && !this.A0) {
                                ((xmb) this.a).d();
                            } else if (this.s0) {
                                this.s0 = false;
                                this.w0 = SystemClock.elapsedRealtime();
                                this.v0 = true;
                                ((xmb) this.a).e(false);
                            } else if (((xmb) this.a).a.Z()) {
                                this.S = 0L;
                                this.R = System.currentTimeMillis();
                                this.B0 = false;
                                ((xmb) this.a).f(new rg9(this, z2 ? (byte) 1 : (byte) 0), false);
                            }
                        }
                        this.A0 = false;
                        if (b61Var3.i) {
                        }
                        b61Var2.c(false);
                        b61Var3.c(false);
                        b61Var.c(false);
                        invalidate();
                    }
                }
                return false;
            }
            z2 = false;
        }
        this.Y0 = c;
        return z2;
    }

    public void setDelegate(sg9 sg9Var) {
        this.a = sg9Var;
    }

    public void setDual(boolean z) {
        if (z != this.P) {
            this.P = z;
            invalidate();
        }
    }

    @Override // mo4
    public void setInvert(float f) {
        this.s.setColor(fp2.f(f, -1, -16777216));
        this.x.setColor(fp2.f(f, 1677721600, 369098752));
        this.F.setColor(fp2.f(f, 1493172223, 285212671));
        this.G.setColor(fp2.f(f, 402653184, 805306368));
        int f2 = fp2.f(f, -1, -16777216);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.d.setColorFilter(new PorterDuffColorFilter(f2, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(fp2.f(f, -1, -16777216), mode));
    }
}
