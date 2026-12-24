// default package

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.reflect.Array;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pn9 extends View {
    public final float[] A0;
    public final io B0;
    public final io C0;
    public final io D0;
    public float E0;
    public float F0;
    public float G0;
    public final RectF H;
    public float H0;
    public final RectF I;
    public final RectF I0;
    public final RectF J;
    public float[] J0;
    private final Path K;
    public final bfb K0;
    public final RectF L;
    public final bfb L0;
    public final RectF M;
    public final int[] M0;
    public final RectF N;
    public final float[][] N0;
    public int O;
    public final Paint O0;
    public byte[] P;
    public int P0;
    private final Path Q;
    public float[] Q0;
    public final io R;
    public float[] R0;
    public final io S;
    public int S0;
    public final RectF T;
    public byte[] T0;
    public float U;
    public long U0;
    public boolean V;
    public Bitmap V0;
    public boolean W;
    public int W0;
    public long X0;
    public l02 Y0;
    public boolean Z0;
    public final h8c a;
    public boolean a0;
    public final Paint a1;
    public final Paint b;
    public boolean b0;
    public boolean b1;
    public final Paint c;
    public boolean c0;
    public boolean c1;
    public final Paint d;
    public boolean d0;
    public float d1;
    public final Paint e;
    public boolean e0;
    public boolean e1;
    public final mw8 f;
    public float f0;
    public boolean f1;
    public boolean g0;
    public int g1;
    public final jp h;
    public on9 h0;
    public float h1;
    public final RectF i0;
    public boolean i1;
    public final RectF j0;
    public final RectF k0;
    public final Paint l0;
    public final Paint m0;
    public m2d n;
    public final Paint n0;
    public final Paint o0;
    public final io p0;
    public final io q0;
    public float r;
    public final io r0;
    public float s;
    public boolean s0;
    public float t0;
    public float u0;
    public float v0;
    public float w;
    private final Path w0;
    public boolean x;
    private final Path x0;
    public final h99 y;
    private Path y0;
    public final Paint z0;

    public pn9(Context context, h8c h8cVar) {
        super(context);
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.s = 0.0f;
        this.w = 1.0f;
        this.x = false;
        this.y = new h99(this, (byte) 20);
        this.H = new RectF();
        this.I = new RectF();
        this.J = new RectF();
        this.K = new Path();
        this.L = new RectF();
        this.M = new RectF();
        this.N = new RectF();
        this.Q = new Path();
        m93 m93Var = m93.h;
        this.R = new io(this, 0L, 340L, m93Var);
        this.S = new io(this, 0L, 340L, m93Var);
        this.T = new RectF();
        this.U = -1.0f;
        this.V = true;
        this.i0 = new RectF();
        this.j0 = new RectF();
        this.k0 = new RectF();
        this.l0 = new Paint(1);
        this.m0 = new Paint(1);
        this.n0 = new Paint(1);
        this.o0 = new Paint(1);
        this.p0 = new io(this, 0L, 340L, m93Var);
        this.q0 = new io(this, 0L, 220L, m93Var);
        this.r0 = new io(this, 0L, 260L, m93Var);
        this.v0 = 1.0f;
        this.w0 = new Path();
        this.x0 = new Path();
        this.z0 = new Paint(1);
        this.A0 = new float[8];
        this.B0 = new io(this, 0L, 160L, m93.g);
        this.C0 = new io(this, 0L, 260L, m93Var);
        this.D0 = new io(this, 0L, 200L, m93Var);
        this.I0 = new RectF();
        new Paint(1);
        this.J0 = new float[0];
        this.K0 = new bfb(2400);
        this.L0 = new bfb(2200);
        this.M0 = new int[6];
        this.N0 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 6, 0);
        this.O0 = new Paint(1);
        this.P0 = 625341585;
        this.Q0 = new float[0];
        this.R0 = new float[0];
        this.S0 = -1;
        this.a1 = new Paint(2);
        this.g1 = -1;
        this.a = h8cVar;
        mw8 mw8Var = new mw8(12);
        this.f = mw8Var;
        mw8Var.f = this;
        mw8Var.setCallback(this);
        jp jpVar = new jp(false, false, false);
        this.h = jpVar;
        jpVar.n(0.5f, 200L, m93Var);
        jpVar.setCallback(this);
        jpVar.w(cn.M(12.0f));
        jpVar.x(cn.o());
        jpVar.N = cn.q.x;
    }

    public static float c(int i) {
        int i2 = i * (-1640531535);
        int i3 = (i2 ^ (i2 >>> 15)) * (-2048144777);
        int i4 = (i3 ^ (i3 >>> 13)) * (-1028477379);
        return ((i4 ^ (i4 >>> 16)) >>> 8) / 1.6777216E7f;
    }

    public final void a(Canvas canvas, RectF rectF, float f) {
        Paint paint;
        Paint paint2;
        jp jpVar;
        mw8 mw8Var;
        Paint paint3;
        byte b;
        byte b2;
        Paint paint4;
        int i;
        byte b3;
        float i2;
        if (this.g0) {
            b(canvas, rectF, f);
            return;
        }
        int i3 = l8c.Vf;
        h8c h8cVar = this.a;
        int u0 = l8c.u0(i3, h8cVar);
        Paint paint5 = this.b;
        paint5.setColor(u0);
        int u02 = l8c.u0(l8c.Wf, h8cVar);
        Paint paint6 = this.c;
        paint6.setColor(u02);
        int i4 = l8c.Tf;
        int u03 = l8c.u0(i4, h8cVar);
        jp jpVar2 = this.h;
        jpVar2.u(u03);
        int u04 = l8c.u0(l8c.Rf, h8cVar);
        mw8 mw8Var2 = this.f;
        mw8Var2.a.setColor(u04);
        int u05 = l8c.u0(l8c.Sf, h8cVar);
        Paint paint7 = this.d;
        paint7.setColor(u05);
        int u06 = l8c.u0(i4, h8cVar);
        Paint paint8 = this.e;
        paint8.setColor(u06);
        int V1 = (int) cn.V1(rectF.left + cn.M(11.33f), rectF.right - cn.M(11.33f), Utilities.l(this.s));
        int V12 = (int) cn.V1(rectF.left + cn.M(11.33f), rectF.right - cn.M(11.33f), Utilities.l(this.w));
        int measuredWidth = getMeasuredWidth() - cn.M(27.0f);
        if (this.O == measuredWidth) {
            paint = paint6;
            paint2 = paint5;
            jpVar = jpVar2;
            mw8Var = mw8Var2;
            paint3 = paint8;
        } else {
            int M = measuredWidth / cn.M(3.0f);
            int M2 = cn.M(2.0f);
            int M3 = cn.M(12.0f);
            paint = paint6;
            byte b4 = Byte.MAX_VALUE;
            paint2 = paint5;
            byte b5 = Byte.MIN_VALUE;
            jpVar = jpVar2;
            int i5 = 0;
            while (true) {
                mw8Var = mw8Var2;
                if (i5 >= M) {
                    break;
                }
                byte[] bArr = this.P;
                if (bArr == null) {
                    i = i5;
                    paint4 = paint8;
                    b3 = 0;
                } else {
                    paint4 = paint8;
                    i = i5;
                    b3 = bArr[(int) ((i5 / M) * bArr.length)];
                }
                b4 = (byte) Math.min((int) b4, (int) b3);
                b5 = (byte) Math.max((int) b5, (int) b3);
                i5 = i + 1;
                mw8Var2 = mw8Var;
                paint8 = paint4;
            }
            paint3 = paint8;
            this.Q.rewind();
            int i6 = 0;
            while (i6 < M) {
                byte[] bArr2 = this.P;
                if (bArr2 == null) {
                    b = b4;
                    b2 = 0;
                } else {
                    b = b4;
                    b2 = bArr2[(int) ((i6 / M) * bArr2.length)];
                }
                float Y1 = cn.Y1(Utilities.l((b2 - b) / (b5 - b)), M2, M3);
                float M4 = cn.M(3.0f) * i6;
                RectF rectF2 = cn.P;
                rectF2.set(M4, (-Y1) / 2.0f, cn.M(2.0f) + M4, Y1 / 2.0f);
                this.Q.addRoundRect(rectF2, cn.M(1.0f), cn.M(1.0f), Path.Direction.CW);
                i6++;
                b4 = b;
                M2 = M2;
                M3 = M3;
            }
            this.O = measuredWidth;
        }
        canvas.save();
        this.K.rewind();
        this.K.addRoundRect(rectF, cn.M(8.0f), cn.M(8.0f), Path.Direction.CW);
        canvas.clipPath(this.K);
        Paint paint9 = paint;
        canvas.drawRect(rectF.left, rectF.top, V1 - cn.M(1.33f), rectF.bottom, paint9);
        canvas.drawRect(cn.M(1.33f) + V12, rectF.top, rectF.right, rectF.bottom, paint9);
        canvas.save();
        canvas.translate(rectF.left + cn.M(14.0f), rectF.centerY());
        int i7 = l8c.Sf;
        paint7.setColor(l8c.q1(0.3f, l8c.u0(i7, h8cVar)));
        canvas.drawPath(this.Q, paint7);
        canvas.restore();
        float f2 = V1;
        float f3 = V12;
        canvas.drawRect(f2, rectF.top, f3, rectF.bottom, paint2);
        if (this.d0) {
            i2 = this.f0;
        } else {
            i2 = Utilities.i(this.n != null ? r3.S() / this.n.U() : 1.0f, this.w, this.s);
        }
        float i8 = Utilities.i(cn.V1(rectF.left + cn.M(13.0f), rectF.right - cn.M(14.0f), i2), f3, f2);
        if (i8 < f3) {
            canvas.save();
            canvas.clipRect(i8, rectF.top, f3, rectF.bottom);
            canvas.translate(rectF.left + cn.M(14.0f), rectF.centerY());
            if (!this.x || i2 >= this.s || this.d0) {
                paint7.setColor(l8c.u0(i7, h8cVar));
            } else {
                paint7.setColor(l8c.u0(l8c.Tf, h8cVar));
            }
            canvas.drawPath(this.Q, paint7);
            canvas.restore();
        }
        if (i8 > f2) {
            canvas.save();
            canvas.clipRect(f2, rectF.top, i8, rectF.bottom);
            canvas.translate(rectF.left + cn.M(14.0f), rectF.centerY());
            if (g() || this.x || this.d0) {
                paint7.setColor(l8c.u0(l8c.Tf, h8cVar));
            } else {
                paint7.setColor(l8c.u0(i7, h8cVar));
            }
            canvas.drawPath(this.Q, paint7);
            canvas.restore();
        }
        float M5 = V1 - cn.M(7.0f);
        float centerY = rectF.centerY() - cn.M(5.33f);
        float M6 = V1 - cn.M(5.33f);
        float centerY2 = rectF.centerY() + cn.M(5.33f);
        RectF rectF3 = this.J;
        rectF3.set(M5, centerY, M6, centerY2);
        Paint paint10 = paint3;
        canvas.drawRoundRect(rectF3, rectF3.width() / 2.0f, rectF3.width() / 2.0f, paint10);
        rectF3.set(cn.M(5.33f) + V12, rectF.centerY() - cn.M(5.33f), cn.M(7.0f) + V12, rectF.centerY() + cn.M(5.33f));
        canvas.drawRoundRect(rectF3, rectF3.width() / 2.0f, rectF3.width() / 2.0f, paint10);
        this.M.set(V1 - cn.M(24.0f), 0.0f, cn.M(6.0f) + V1, getHeight());
        this.N.set(V12 - cn.M(6.0f), 0.0f, cn.M(24.0f) + V12, getHeight());
        float e = this.S.e(!this.d0);
        if (e > 0.0f) {
            float c = (int) (jpVar.c() + cn.M(30.0f));
            float e2 = this.R.e(c <= ((float) ((V12 - V1) - cn.M(8.0f))));
            float V13 = cn.V1(cn.M(24.0f), c, e2);
            float f4 = V1 + V12;
            float f5 = (f4 - V13) / 2.0f;
            float M7 = cn.M(20.0f) / 2.0f;
            float centerY3 = rectF.centerY() - M7;
            float f6 = (f4 + V13) / 2.0f;
            float centerY4 = rectF.centerY() + M7;
            RectF rectF4 = this.I;
            rectF4.set(f5, centerY3, f6, centerY4);
            int alpha = paint9.getAlpha();
            paint9.setAlpha((int) (alpha * e));
            canvas.drawRoundRect(rectF4, rectF4.height() / 2.0f, rectF4.height() / 2.0f, paint9);
            paint9.setAlpha(alpha);
            RectF rectF5 = this.L;
            rectF5.set(rectF4);
            rectF5.inset(-cn.M(6.0f), -cn.M(6.0f));
            canvas.save();
            int M8 = cn.M(12.0f);
            canvas.translate(cn.V1(rectF4.centerX() - (M8 / 2.0f), rectF4.left + cn.M(6.0f), e2), rectF4.centerY());
            mw8 mw8Var3 = mw8Var;
            mw8Var3.setBounds(0, (-M8) / 2, M8, M8 / 2);
            mw8Var3.g = (int) (e * 255.0f);
            mw8Var3.draw(canvas);
            canvas.restore();
            if (e2 > 0.0f) {
                canvas.save();
                canvas.translate(rectF4.left + cn.M(21.66f), rectF4.centerY() - cn.M(1.0f));
                jp jpVar3 = jpVar;
                jpVar3.setBounds(-1, -1, 1, 1);
                jpVar3.C = (int) (e2 * 255.0f * e);
                jpVar3.draw(canvas);
                canvas.restore();
            }
        }
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x05fc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x060f A[EDGE_INSN: B:131:0x060f->B:132:0x060f BREAK  A[LOOP:0: B:73:0x042c->B:120:0x05fc], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0651 A[LOOP:2: B:133:0x064a->B:135:0x0651, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x065a A[EDGE_INSN: B:136:0x065a->B:137:0x065a BREAK  A[LOOP:2: B:133:0x064a->B:135:0x0651], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x08e9  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x093b  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x09bc  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x09ee  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x09f8  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0ac4  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0ad4  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0b01  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0ac6  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x09d1  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x090c  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0437  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas, RectF rectF, float f) {
        io ioVar;
        float f2;
        float min;
        float f3;
        float f4;
        float f5;
        byte b;
        byte b2;
        int i;
        byte b3;
        RectF rectF2;
        int i2;
        float f6;
        float f7;
        float f8;
        int i3;
        boolean z;
        boolean z2;
        boolean z3;
        bfb bfbVar;
        float pow;
        int i4;
        int[] iArr;
        float f9;
        int i5;
        Canvas canvas2;
        float f10;
        float f11;
        float f12;
        float f13;
        Paint paint;
        int i6;
        int i7;
        char c;
        int i8;
        int i9;
        float e;
        float[] fArr;
        float f14;
        float f15;
        Paint paint2;
        int i10;
        float f16;
        int i11;
        float f17;
        float f18;
        float[] fArr2;
        int i12;
        boolean z4;
        float f19;
        boolean z5;
        float f20;
        int i13;
        boolean z6;
        float f21;
        float f22;
        float max;
        float l;
        AnimatorSet animatorSet;
        if (this.Z0) {
            return;
        }
        if (this.V0 != null) {
            float uptimeMillis = (SystemClock.uptimeMillis() - this.X0) / 760.0f;
            int width = this.V0.getWidth();
            float l2 = 1.0f - Utilities.l(uptimeMillis / 0.45f);
            float f23 = 1.0f - (l2 * l2);
            if (!this.b1) {
                f23 = 1.0f - f23;
            }
            float f24 = f23 * width;
            canvas.save();
            if (this.b1) {
                canvas.clipRect(f24, 0.0f, width, getHeight());
            } else {
                canvas.clipRect(0.0f, 0.0f, f24, getHeight());
            }
            Paint paint3 = this.a1;
            paint3.setAlpha(j38.d4);
            canvas.drawBitmap(this.V0, 0.0f, 0.0f, paint3);
            canvas.restore();
            bfb bfbVar2 = this.L0;
            bfbVar2.b(canvas, 1.0f);
            int i14 = this.W0;
            int min2 = i14 - Math.min(i14, bfbVar2.E);
            int i15 = this.W0;
            float f25 = i15 == 0 ? 1.0f : min2 / i15;
            l02 l02Var = this.Y0;
            if (l02Var != null) {
                ChatActivityEnterView chatActivityEnterView = l02Var.a;
                chatActivityEnterView.K5 = f25;
                chatActivityEnterView.r();
                if (f25 >= 0.881f && !chatActivityEnterView.F5 && (animatorSet = chatActivityEnterView.E5) != null) {
                    chatActivityEnterView.F5 = true;
                    chatActivityEnterView.E5 = null;
                    animatorSet.start();
                }
                if (!chatActivityEnterView.F5 && f25 < 0.98f) {
                    float sin = (((float) Math.sin(Utilities.i((f25 - 0.55f) / 0.43f, 1.0f, 0.0f) * 3.141592653589793d)) * 0.14f) + 1.0f;
                    chatActivityEnterView.k1.setScaleX(sin);
                    chatActivityEnterView.k1.setScaleY(sin);
                }
            }
            if ((uptimeMillis <= 1.0f || bfbVar2.E > 0) && uptimeMillis <= 1.6f) {
                postInvalidateOnAnimation();
                return;
            }
            bfbVar2.a();
            this.V0.recycle();
            this.V0 = null;
            this.Y0 = null;
            this.Z0 = true;
            if (l02Var != null) {
                cn.g3(new h99(l02Var, (byte) 19));
                return;
            }
            return;
        }
        int u0 = l8c.u0(l8c.Je, this.a);
        int argb = Color.argb(j38.d4, Math.max(0, Color.red(u0) - 17), Math.max(0, Color.green(u0) - 18), Math.max(0, Color.blue(u0) - 18));
        int f26 = or2.f(0.46f, u0, -1);
        boolean z7 = this.s0;
        io ioVar2 = this.p0;
        ioVar2.e(z7);
        float e2 = this.q0.e(this.c0);
        boolean z8 = true;
        float e3 = this.D0.e(this.s0);
        float l3 = Utilities.l(f);
        float f27 = 0.0f;
        float min3 = Math.min(rectF.height(), cn.M(32.0f));
        float f28 = rectF.left;
        float f29 = 0.55f;
        float f30 = min3 / 2.0f;
        float centerY = rectF.centerY() - f30;
        float f31 = 2.0f;
        float f32 = rectF.right;
        float centerY2 = rectF.centerY() + f30;
        RectF rectF3 = this.j0;
        rectF3.set(f28, centerY, f32, centerY2);
        float centerY3 = rectF3.centerY();
        float V1 = cn.V1(f30, Math.min(cn.M(9.0f), f30), Utilities.l((l3 - 0.4f) / 0.6f));
        float l4 = Utilities.l((l3 - 0.35f) / 0.65f) * this.v0;
        float M = cn.M(10.0f);
        this.G0 = rectF3.left + M + cn.M(4.0f);
        float M2 = (rectF3.right - M) - cn.M(4.0f);
        this.H0 = M2;
        float max2 = Math.max(1.0f, M2 - this.G0);
        float M3 = ((this.s * max2) + this.G0) - cn.M(4.0f);
        float M4 = cn.M(4.0f) + (this.w * max2) + this.G0;
        this.E0 = M3;
        this.F0 = M4;
        this.t0 = (M3 + M4) / 2.0f;
        this.u0 = rectF3.top;
        float f33 = M3 - M;
        float f34 = M4 + M;
        int q1 = l8c.q1(this.v0, u0);
        Paint paint4 = this.l0;
        paint4.setColor(q1);
        float f35 = rectF3.top;
        float f36 = rectF3.bottom;
        RectF rectF4 = this.k0;
        rectF4.set(f33, f35, f34, f36);
        canvas.drawRoundRect(rectF4, V1, V1, paint4);
        Paint paint5 = paint4;
        float f37 = e3;
        if (l4 <= 0.0f) {
            this.U0 = 0L;
            return;
        }
        long uptimeMillis2 = SystemClock.uptimeMillis();
        long j = this.U0;
        if (j == 0) {
            ioVar = ioVar2;
            f2 = f34;
            min = 16.0f;
        } else {
            ioVar = ioVar2;
            f2 = f34;
            min = Math.min(64L, uptimeMillis2 - j);
        }
        this.U0 = uptimeMillis2;
        int max3 = Math.max(12, (int) (max2 / cn.M(4.0f)));
        int i16 = this.S0;
        float[][] fArr3 = this.N0;
        if (max3 == i16) {
            f3 = 0.5f;
            if (this.T0 == this.P) {
                f4 = V1;
                f5 = min;
                float f38 = max3;
                float f39 = max2 / f38;
                float min4 = Math.min(cn.M(2.0f), f39 * f3);
                float M5 = cn.M(2.0f);
                float M6 = cn.M(13.0f);
                if (this.d0) {
                    m2d m2dVar = this.n;
                    if (m2dVar == null || m2dVar.U() <= 0) {
                        rectF2 = rectF3;
                        i2 = argb;
                        f6 = this.s;
                    } else if (g() || this.x) {
                        rectF2 = rectF3;
                        i2 = argb;
                        f6 = Utilities.i(this.n.S() / this.n.U(), this.w, this.s);
                    } else {
                        f6 = this.s;
                    }
                    float f40 = f6;
                    float f41 = this.r0.f(false, (!g() || this.x || this.d0) ? 1.0f : 0.0f);
                    jp jpVar = this.h;
                    float M7 = cn.M(33.0f) + jpVar.c();
                    float f42 = M4 - M3;
                    float e4 = this.C0.e(M7 <= f42 - ((float) cn.M(8.0f)));
                    float V12 = cn.V1(cn.M(24.0f), M7, e4);
                    float M8 = cn.M(22.0f);
                    float f43 = this.t0;
                    float f44 = V12 / 2.0f;
                    float f45 = M8 / 2.0f;
                    RectF rectF5 = this.I0;
                    rectF5.set(f43 - f44, centerY3 - f45, f43 + f44, centerY3 + f45);
                    canvas.save();
                    f7 = f5 / 250.0f;
                    f8 = f5 / 300.0f;
                    i3 = 0;
                    z = false;
                    z2 = false;
                    while (true) {
                        z3 = z;
                        bfbVar = this.K0;
                        if (i3 >= max3) {
                            break;
                        }
                        float f46 = f7;
                        float f47 = i3;
                        float f48 = (f47 + f3) / f38;
                        float f49 = (f48 < this.s || f48 > this.w) ? 1.0f : f27;
                        float f50 = f8;
                        float f51 = this.R0[i3];
                        if (f51 != f49) {
                            f20 = f49 > f51 ? Math.min(f49, f51 + f46) : Math.max(f49, f51 - f50);
                            f19 = f49;
                            this.R0[i3] = f20;
                            z5 = true;
                        } else {
                            f19 = f49;
                            z5 = z2;
                            f20 = f51;
                        }
                        if (f19 > f27) {
                            z3 = true;
                        }
                        if (f51 <= f27 && f20 > f27) {
                            d(i3);
                            if (f19 > f27) {
                                float V13 = cn.V1(M5, M6, this.Q0[i3]);
                                i13 = i3;
                                float f52 = (f39 / f31) + (f47 * f39) + this.G0;
                                float f53 = f48 < (this.s + this.w) / f31 ? -1.0f : 1.0f;
                                int round = Math.round((this.Q0[i13] * 44.0f) + 16.0f);
                                z6 = z5;
                                bfbVar.e(f());
                                bfbVar.b = bfb.l(u0, f());
                                int i17 = 0;
                                while (i17 < round) {
                                    int i18 = round;
                                    float d = bfbVar.d() - f3;
                                    float d2 = ((bfbVar.d() - f3) * f39 * 1.1f) + f52;
                                    int i19 = i17;
                                    float y = y50.y(d, V13, 1.05f, centerY3);
                                    float d3 = (bfbVar.d() + 0.3f) * cn.M(13.0f) * f53;
                                    bfb bfbVar3 = this.K0;
                                    bfbVar3.h(d2, y, ((bfbVar3.d() * 0.8f) + 0.4f) * d3, (cn.M(8.0f) * d) + ((-cn.M(5.0f)) - (bfbVar.d() * cn.M(17.0f))), (bfbVar.d() * 0.45f) + f29, bfbVar.d() * 0.05f);
                                    i17 = i19 + 1;
                                    round = i18;
                                }
                                if (f20 >= 1.0f) {
                                    float V14 = cn.V1(M5, M6, this.Q0[i13]);
                                    float x = ds1.x(f39, min4, f31, (f47 * f39) + this.G0);
                                    int f54 = (f48 > f40 || f48 < this.s) ? f26 : or2.f(f41, f26, -1);
                                    if (f19 > f27) {
                                        float interpolation = m93.g.getInterpolation(f20);
                                        float f55 = f29;
                                        f21 = V14;
                                        float V15 = cn.V1(1.0f, f55, interpolation);
                                        float f56 = 1.0f - interpolation;
                                        l = f56 * f56;
                                        f22 = f27;
                                        max = V15;
                                    } else {
                                        f21 = V14;
                                        float f57 = 1.0f - f20;
                                        float f58 = f57 - 1.0f;
                                        f22 = f27;
                                        max = Math.max(f22, (1.4f * f58 * f58) + (2.4f * f58 * f58 * f58) + 1.0f);
                                        l = Utilities.l(f57 * 2.5f);
                                    }
                                    if (l > f22 && max > f22) {
                                        float max4 = Math.max(min4, max * f21);
                                        int q12 = l8c.q1(l * l4, f54);
                                        Paint paint6 = this.m0;
                                        paint6.setColor(q12);
                                        float f59 = max4 / 2.0f;
                                        rectF4.set(x, centerY3 - f59, x + min4, f59 + centerY3);
                                        float f60 = min4 / 2.0f;
                                        canvas.drawRoundRect(rectF4, f60, f60, paint6);
                                    }
                                }
                                i3 = i13 + 1;
                                z = z3;
                                f7 = f46;
                                f8 = f50;
                                z2 = z6;
                                f31 = 2.0f;
                                f27 = 0.0f;
                                f29 = 0.55f;
                            }
                        }
                        i13 = i3;
                        z6 = z5;
                        if (f20 >= 1.0f) {
                        }
                        i3 = i13 + 1;
                        z = z3;
                        f7 = f46;
                        f8 = f50;
                        z2 = z6;
                        f31 = 2.0f;
                        f27 = 0.0f;
                        f29 = 0.55f;
                    }
                    canvas.restore();
                    float f61 = f5 / 1000.0f;
                    boolean z9 = z2;
                    pow = (float) Math.pow(0.2d, f61);
                    float M9 = cn.M(70.0f);
                    float M10 = cn.M(9.0f);
                    float M11 = f30 - cn.M(1.2f);
                    float M12 = cn.M(1.7f);
                    i4 = 0;
                    while (true) {
                        iArr = this.M0;
                        f9 = pow;
                        if (i4 >= 6) {
                            break;
                        }
                        iArr[i4] = 0;
                        i4++;
                        pow = f9;
                    }
                    Paint.Cap cap = Paint.Cap.ROUND;
                    Paint paint7 = this.O0;
                    paint7.setStrokeCap(cap);
                    i5 = 0;
                    while (i5 < max3) {
                        float f62 = this.R0[i5];
                        if (f62 <= 0.0f) {
                            i10 = i5;
                            paint2 = paint7;
                            f16 = M9;
                            i11 = max3;
                            f17 = M5;
                        } else {
                            paint2 = paint7;
                            float f63 = i5;
                            float f64 = (f63 + f3) / f38;
                            i10 = i5;
                            boolean z10 = f64 >= this.s && f64 <= this.w;
                            float V16 = cn.V1(M5, M6, this.Q0[i10]);
                            float f65 = (f39 / 2.0f) + (f63 * f39) + this.G0;
                            float l5 = Utilities.l((f64 < (this.s + this.w) / 2.0f ? f33 - f65 : f65 - f2) / cn.M(52.0f));
                            f16 = M9;
                            float f66 = 1.0f - (l5 * 0.35f);
                            i11 = max3;
                            int max5 = Math.max(3, Math.min(18, Math.round((this.Q0[i10] * 13.0f * f66) + 5.0f)));
                            float interpolation2 = (z10 ? m93.j : m93.g).getInterpolation(f62);
                            boolean z11 = f62 >= 1.0f;
                            f17 = M5;
                            int i20 = 0;
                            while (i20 < max5) {
                                int i21 = ((i10 * 18) + i20) * 10;
                                int i22 = max5;
                                float[] fArr4 = this.J0;
                                int i23 = i21 + 4;
                                float f67 = fArr4[i23] + f61;
                                fArr4[i23] = f67;
                                int i24 = i21 + 5;
                                if (f67 >= fArr4[i24]) {
                                    int i25 = i21 + 6;
                                    boolean isNaN = Float.isNaN(fArr4[i25]);
                                    fArr2 = fArr4;
                                    i12 = i20;
                                    z4 = z11;
                                    fArr2[i25] = xyb.A(l5, cn.M(10.0f), min4 + cn.M(1.0f), h() - f3);
                                    int i26 = i21 + 7;
                                    fArr2[i26] = xyb.A(l5, 0.6f, 1.0f, (h() - f3) * V16);
                                    if (isNaN) {
                                        fArr2[i21] = (h() - f3) * min4;
                                        fArr2[i21 + 1] = fArr2[i21 + 9] * V16;
                                        f18 = l5;
                                    } else {
                                        fArr2[i21] = ((h() - f3) * cn.M(2.0f)) + fArr2[i25];
                                        f18 = l5;
                                        fArr2[i21 + 1] = ((h() - f3) * cn.M(2.0f)) + fArr2[i26];
                                    }
                                    fArr2[i21 + 2] = (h() - f3) * cn.M(6.0f);
                                    fArr2[i21 + 3] = (h() - f3) * cn.M(6.0f);
                                    fArr2[i24] = (h() * 1.3f) + 0.7f;
                                    fArr2[i23] = isNaN ? h() * fArr2[i24] * f3 : 0.0f;
                                    fArr2[i21 + 8] = ((h() * 0.45f) + 0.2f) * f66;
                                } else {
                                    f18 = l5;
                                    fArr2 = fArr4;
                                    i12 = i20;
                                    z4 = z11;
                                }
                                int i27 = i21 + 2;
                                fArr2[i27] = ((((fArr2[i21 + 6] - fArr2[i21]) * 3.2f) + ((h() - f3) * f16)) * f61) + fArr2[i27];
                                int i28 = i21 + 3;
                                int i29 = i21 + 1;
                                fArr2[i28] = ((((fArr2[i21 + 7] - fArr2[i29]) * 3.2f) + ((h() - f3) * f16)) * f61) + fArr2[i28];
                                float f68 = -M10;
                                fArr2[i27] = Utilities.i(fArr2[i27] * f9, M10, f68);
                                fArr2[i28] = Utilities.i(fArr2[i28] * f9, M10, f68);
                                fArr2[i21] = (fArr2[i27] * f61) + fArr2[i21];
                                fArr2[i29] = Utilities.i((fArr2[i28] * f61) + fArr2[i29], M11, -M11);
                                float f69 = M6;
                                float sin2 = fArr2[i21 + 8] * ((float) Math.sin(Utilities.l(fArr2[i23] / fArr2[i24]) * 3.141592653589793d));
                                float V17 = cn.V1(f65, fArr2[i21] + f65, interpolation2);
                                float V18 = cn.V1((fArr2[i21 + 9] * V16) + centerY3, fArr2[i29] + centerY3, interpolation2);
                                if (z4) {
                                    float f70 = sin2 * l4;
                                    if (f70 >= 0.02f) {
                                        int min5 = Math.min(5, (int) ((f70 * 6.0f) / 0.6f));
                                        int i30 = iArr[min5];
                                        float[] fArr5 = fArr3[min5];
                                        fArr5[i30] = V17;
                                        fArr5[i30 + 1] = V18;
                                        iArr[min5] = i30 + 2;
                                    }
                                }
                                i20 = i12 + 1;
                                M6 = f69;
                                max5 = i22;
                                l5 = f18;
                                z11 = z4;
                            }
                        }
                        i5 = i10 + 1;
                        M6 = M6;
                        paint7 = paint2;
                        M9 = f16;
                        M5 = f17;
                        max3 = i11;
                    }
                    Paint paint8 = paint7;
                    canvas.save();
                    RectF rectF6 = rectF2;
                    canvas.clipRect(rectF6);
                    if (Build.VERSION.SDK_INT >= 26) {
                        canvas.clipOutRect(f33 + cn.M(2.0f), rectF6.top, f2 - cn.M(2.0f), rectF6.bottom);
                        canvas2 = canvas;
                        f10 = M12;
                        f11 = l4;
                        f12 = f33;
                        f13 = f45;
                        paint = paint8;
                    } else {
                        canvas2 = canvas;
                        f10 = M12;
                        f11 = l4;
                        f12 = f33;
                        f13 = f45;
                        paint = paint8;
                        canvas2.clipRect(f33 + cn.M(2.0f), rectF6.top, f2 - cn.M(2.0f), rectF6.bottom, Region.Op.DIFFERENCE);
                    }
                    boolean f71 = f();
                    i6 = 0;
                    while (i6 < 6) {
                        if (iArr[i6] != 0) {
                            float f72 = ((i6 + f3) / 6.0f) * 0.6f;
                            if (f71) {
                                int[] l6 = bfb.l(u0, z8);
                                paint.setColor(l8c.q1(Math.min(1.0f, f72 * 1.6f), l6[i6 % l6.length]));
                                paint.setStrokeWidth(f10 * 0.8f);
                            } else {
                                int[] l7 = bfb.l(u0, false);
                                paint.setColor(l8c.q1(Math.min(1.0f, f72 * 1.6f), i6 >= 4 ? l7[6] : (i6 & 1) == 0 ? l7[1] : l7[3]));
                                paint.setStrokeWidth(Math.max(1.0f, cn.M(1.0f)));
                            }
                            canvas2.drawPoints(fArr3[i6], 0, iArr[i6], paint);
                        }
                        i6++;
                        z8 = true;
                    }
                    canvas2.restore();
                    canvas2.save();
                    i7 = Build.VERSION.SDK_INT;
                    float f73 = rectF6.top;
                    if (i7 >= 26) {
                        canvas2.clipOutRect(f12, f73 - cn.M(40.0f), f2, rectF6.bottom + cn.M(40.0f));
                        c = 4;
                    } else {
                        c = 4;
                        canvas2.clipRect(f12, f73 - cn.M(40.0f), f2, cn.M(40.0f) + rectF6.bottom, Region.Op.DIFFERENCE);
                    }
                    if (bfbVar.b(canvas2, f11)) {
                        z9 = true;
                    }
                    canvas2.restore();
                    i8 = 2;
                    i9 = 0;
                    while (i9 < i8) {
                        float f74 = i9 == 0 ? f12 : M4;
                        float f75 = f74 + M;
                        int i31 = 0;
                        while (true) {
                            fArr = this.A0;
                            if (i31 >= 8) {
                                break;
                            }
                            fArr[i31] = 0.0f;
                            i31++;
                        }
                        if (i9 == 0) {
                            fArr[7] = f4;
                            fArr[6] = f4;
                            fArr[1] = f4;
                            fArr[0] = f4;
                        } else {
                            fArr[5] = f4;
                            fArr[c] = f4;
                            fArr[3] = f4;
                            fArr[2] = f4;
                        }
                        this.w0.rewind();
                        rectF4.set(f74, rectF6.top, f75, rectF6.bottom);
                        this.w0.addRoundRect(rectF4, fArr, Path.Direction.CW);
                        int i32 = i2;
                        Paint paint9 = paint5;
                        paint9.setColor(l8c.q1(f11, i32));
                        canvas2.drawPath(this.w0, paint9);
                        boolean z12 = this.s0 && this.g1 == i9;
                        float M13 = cn.M(10.0f);
                        if (z12) {
                            f14 = f37;
                            f15 = cn.V1(1.0f, 1.2f, f14);
                        } else {
                            f14 = f37;
                            f15 = 1.0f;
                        }
                        paint9.setColor(l8c.q1(f11 * 0.8f, -1));
                        float f76 = (f74 + f75) / 2.0f;
                        float f77 = (M13 * f15) / 2.0f;
                        rectF4.set(f76 - cn.M(0.8f), centerY3 - f77, f76 + cn.M(0.8f), f77 + centerY3);
                        canvas2.drawRoundRect(rectF4, cn.M(1.0f), cn.M(1.0f), paint9);
                        i9++;
                        i2 = i32;
                        f37 = f14;
                        paint5 = paint9;
                        i8 = 2;
                        c = 4;
                    }
                    Paint paint10 = paint5;
                    int i33 = i2;
                    e = this.B0.e(f42 >= ((float) (cn.M(6.0f) + cn.M(24.0f))));
                    if (e <= 0.01f) {
                        on9 on9Var = this.h0;
                        if (on9Var != null && (ioVar.c > 0.0f || this.s0)) {
                            ChatActivityEnterView chatActivityEnterView2 = ((j02) on9Var).a;
                            l lVar = chatActivityEnterView2.G2;
                            if (lVar != null) {
                                lVar.invalidate();
                            }
                            chatActivityEnterView2.invalidate();
                        }
                        if (z9 || z3) {
                            postInvalidateOnAnimation();
                            return;
                        } else {
                            this.U0 = 0L;
                            return;
                        }
                    }
                    io ioVar3 = ioVar;
                    float f78 = f11 * e;
                    float V19 = cn.V1(f3, 1.0f, e) * (1.0f - (0.06f * e2));
                    canvas2.save();
                    canvas2.scale(V19, V19, rectF5.centerX(), rectF5.centerY());
                    paint10.setColor(l8c.q1(f78, i33));
                    float f79 = f13;
                    canvas2.drawRoundRect(rectF5, f79, f79, paint10);
                    int M14 = cn.M(12.0f);
                    canvas2.save();
                    float f80 = M14 / 2.0f;
                    canvas2.translate(cn.V1(rectF5.centerX() - f80, rectF5.left + cn.M(7.0f), e4), centerY3);
                    mw8 mw8Var = this.f;
                    mw8Var.a.setColor(-1);
                    mw8Var.setBounds(0, (-M14) / 2, M14, M14 / 2);
                    float f81 = f78 * 255.0f;
                    int i34 = (int) f81;
                    mw8Var.g = i34;
                    if (mw8Var.d > 0.0f || g()) {
                        mw8Var.draw(canvas2);
                    } else {
                        Path path = this.y0;
                        Paint paint11 = this.z0;
                        if (path == null) {
                            this.y0 = new Path();
                            float O = cn.O(9.6f);
                            float O2 = cn.O(11.0f);
                            float O3 = cn.O(1.0f) + (f80 - (O / 2.0f));
                            this.y0.moveTo(O3, (-O2) / 2.0f);
                            this.y0.lineTo(O + O3, 0.0f);
                            this.y0.lineTo(O3, O2 / 2.0f);
                            this.y0.close();
                            paint11.setPathEffect(new CornerPathEffect(cn.O(1.6f)));
                        }
                        paint11.setColor(-1);
                        paint11.setAlpha(i34);
                        canvas2.drawPath(this.y0, paint11);
                    }
                    canvas2.restore();
                    if (e4 > 0.0f) {
                        jpVar.u(-1);
                        jpVar.C = (int) (f81 * e4);
                        canvas2.save();
                        canvas2.translate(rectF5.left + cn.M(24.0f), centerY3 - cn.M(1.0f));
                        jpVar.setBounds(-1, -1, 1, 1);
                        jpVar.draw(canvas2);
                        canvas2.restore();
                    }
                    canvas2.restore();
                    on9 on9Var2 = this.h0;
                    if (on9Var2 != null && (ioVar3.c > 0.0f || this.s0)) {
                        ChatActivityEnterView chatActivityEnterView3 = ((j02) on9Var2).a;
                        l lVar2 = chatActivityEnterView3.G2;
                        if (lVar2 != null) {
                            lVar2.invalidate();
                        }
                        chatActivityEnterView3.invalidate();
                    }
                    if (z9 || z3) {
                        postInvalidateOnAnimation();
                        return;
                    } else {
                        this.U0 = 0L;
                        return;
                    }
                }
                f6 = this.f0;
                rectF2 = rectF3;
                i2 = argb;
                float f402 = f6;
                float f412 = this.r0.f(false, (!g() || this.x || this.d0) ? 1.0f : 0.0f);
                jp jpVar2 = this.h;
                float M72 = cn.M(33.0f) + jpVar2.c();
                float f422 = M4 - M3;
                float e42 = this.C0.e(M72 <= f422 - ((float) cn.M(8.0f)));
                float V122 = cn.V1(cn.M(24.0f), M72, e42);
                float M82 = cn.M(22.0f);
                float f432 = this.t0;
                float f442 = V122 / 2.0f;
                float f452 = M82 / 2.0f;
                RectF rectF52 = this.I0;
                rectF52.set(f432 - f442, centerY3 - f452, f432 + f442, centerY3 + f452);
                canvas.save();
                f7 = f5 / 250.0f;
                f8 = f5 / 300.0f;
                i3 = 0;
                z = false;
                z2 = false;
                while (true) {
                    z3 = z;
                    bfbVar = this.K0;
                    if (i3 >= max3) {
                    }
                    i3 = i13 + 1;
                    z = z3;
                    f7 = f46;
                    f8 = f50;
                    z2 = z6;
                    f31 = 2.0f;
                    f27 = 0.0f;
                    f29 = 0.55f;
                }
                canvas.restore();
                float f612 = f5 / 1000.0f;
                boolean z92 = z2;
                pow = (float) Math.pow(0.2d, f612);
                float M92 = cn.M(70.0f);
                float M102 = cn.M(9.0f);
                float M112 = f30 - cn.M(1.2f);
                float M122 = cn.M(1.7f);
                i4 = 0;
                while (true) {
                    iArr = this.M0;
                    f9 = pow;
                    if (i4 >= 6) {
                    }
                    iArr[i4] = 0;
                    i4++;
                    pow = f9;
                }
                Paint.Cap cap2 = Paint.Cap.ROUND;
                Paint paint72 = this.O0;
                paint72.setStrokeCap(cap2);
                i5 = 0;
                while (i5 < max3) {
                }
                Paint paint82 = paint72;
                canvas.save();
                RectF rectF62 = rectF2;
                canvas.clipRect(rectF62);
                if (Build.VERSION.SDK_INT >= 26) {
                }
                boolean f712 = f();
                i6 = 0;
                while (i6 < 6) {
                }
                canvas2.restore();
                canvas2.save();
                i7 = Build.VERSION.SDK_INT;
                float f732 = rectF62.top;
                if (i7 >= 26) {
                }
                if (bfbVar.b(canvas2, f11)) {
                }
                canvas2.restore();
                i8 = 2;
                i9 = 0;
                while (i9 < i8) {
                }
                Paint paint102 = paint5;
                int i332 = i2;
                e = this.B0.e(f422 >= ((float) (cn.M(6.0f) + cn.M(24.0f))));
                if (e <= 0.01f) {
                }
            }
        } else {
            f3 = 0.5f;
        }
        if (this.Q0.length < max3) {
            float[] fArr6 = new float[max3];
            float[] fArr7 = this.R0;
            f4 = V1;
            System.arraycopy(fArr7, 0, fArr6, 0, Math.min(fArr7.length, max3));
            this.R0 = fArr6;
            this.Q0 = new float[max3];
            this.J0 = new float[max3 * j38.J2];
            for (int i35 = 0; i35 < 6; i35++) {
                fArr3[i35] = new float[max3 * 36];
            }
            for (int i36 = 0; i36 < max3; i36++) {
                d(i36);
            }
        } else {
            f4 = V1;
        }
        byte[] bArr = this.P;
        if (bArr != null && bArr.length > 0) {
            int length = bArr.length;
            b = Byte.MIN_VALUE;
            b2 = Byte.MAX_VALUE;
            int i37 = 0;
            while (true) {
                f5 = min;
                if (i37 >= length) {
                    break;
                }
                byte b4 = bArr[i37];
                b2 = (byte) Math.min((int) b2, (int) b4);
                b = (byte) Math.max((int) b, (int) b4);
                i37++;
                min = f5;
            }
        } else {
            f5 = min;
            b = 1;
            b2 = 0;
        }
        int i38 = 0;
        while (i38 < max3) {
            float f82 = (i38 + f3) / max3;
            byte[] bArr2 = this.P;
            byte b5 = b2;
            if (bArr2 == null || bArr2.length == 0) {
                i = i38;
                b3 = 0;
            } else {
                i = i38;
                b3 = bArr2[Math.min(bArr2.length - 1, (int) (bArr2.length * f82))];
            }
            float[] fArr8 = this.Q0;
            Typeface typeface = cn.a;
            fArr8[i] = Utilities.l((b3 - b5) / (b - b5));
            if (this.S0 != max3) {
                this.R0[i] = (f82 < this.s || f82 > this.w) ? 1.0f : 0.0f;
            }
            i38 = i + 1;
            b2 = b5;
        }
        this.S0 = max3;
        this.T0 = this.P;
        float f382 = max3;
        float f392 = max2 / f382;
        float min42 = Math.min(cn.M(2.0f), f392 * f3);
        float M52 = cn.M(2.0f);
        float M62 = cn.M(13.0f);
        if (this.d0) {
        }
        rectF2 = rectF3;
        i2 = argb;
        float f4022 = f6;
        float f4122 = this.r0.f(false, (!g() || this.x || this.d0) ? 1.0f : 0.0f);
        jp jpVar22 = this.h;
        float M722 = cn.M(33.0f) + jpVar22.c();
        float f4222 = M4 - M3;
        float e422 = this.C0.e(M722 <= f4222 - ((float) cn.M(8.0f)));
        float V1222 = cn.V1(cn.M(24.0f), M722, e422);
        float M822 = cn.M(22.0f);
        float f4322 = this.t0;
        float f4422 = V1222 / 2.0f;
        float f4522 = M822 / 2.0f;
        RectF rectF522 = this.I0;
        rectF522.set(f4322 - f4422, centerY3 - f4522, f4322 + f4422, centerY3 + f4522);
        canvas.save();
        f7 = f5 / 250.0f;
        f8 = f5 / 300.0f;
        i3 = 0;
        z = false;
        z2 = false;
        while (true) {
            z3 = z;
            bfbVar = this.K0;
            if (i3 >= max3) {
            }
            i3 = i13 + 1;
            z = z3;
            f7 = f46;
            f8 = f50;
            z2 = z6;
            f31 = 2.0f;
            f27 = 0.0f;
            f29 = 0.55f;
        }
        canvas.restore();
        float f6122 = f5 / 1000.0f;
        boolean z922 = z2;
        pow = (float) Math.pow(0.2d, f6122);
        float M922 = cn.M(70.0f);
        float M1022 = cn.M(9.0f);
        float M1122 = f30 - cn.M(1.2f);
        float M1222 = cn.M(1.7f);
        i4 = 0;
        while (true) {
            iArr = this.M0;
            f9 = pow;
            if (i4 >= 6) {
            }
            iArr[i4] = 0;
            i4++;
            pow = f9;
        }
        Paint.Cap cap22 = Paint.Cap.ROUND;
        Paint paint722 = this.O0;
        paint722.setStrokeCap(cap22);
        i5 = 0;
        while (i5 < max3) {
        }
        Paint paint822 = paint722;
        canvas.save();
        RectF rectF622 = rectF2;
        canvas.clipRect(rectF622);
        if (Build.VERSION.SDK_INT >= 26) {
        }
        boolean f7122 = f();
        i6 = 0;
        while (i6 < 6) {
        }
        canvas2.restore();
        canvas2.save();
        i7 = Build.VERSION.SDK_INT;
        float f7322 = rectF622.top;
        if (i7 >= 26) {
        }
        if (bfbVar.b(canvas2, f11)) {
        }
        canvas2.restore();
        i8 = 2;
        i9 = 0;
        while (i9 < i8) {
        }
        Paint paint1022 = paint5;
        int i3322 = i2;
        e = this.B0.e(f4222 >= ((float) (cn.M(6.0f) + cn.M(24.0f))));
        if (e <= 0.01f) {
        }
    }

    public final void d(int i) {
        for (int i2 = 0; i2 < 18; i2++) {
            int i3 = ((18 * i) + i2) * 10;
            this.J0[i3 + 9] = h() - 0.5f;
            float[] fArr = this.J0;
            fArr[i3 + 5] = 0.0f;
            fArr[i3 + 4] = 1.0f;
            fArr[i3 + 6] = Float.NaN;
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        boolean z = this.g0;
        if (z && !this.V) {
            float f = this.U;
            if (f >= 0.0f) {
                a(canvas, this.T, f);
                return;
            }
        }
        if (this.V) {
            if (!z) {
                a(canvas, this.H, 1.0f);
                return;
            }
            float width = getWidth();
            float height = getHeight();
            RectF rectF = this.i0;
            rectF.set(0.0f, 0.0f, width, height);
            a(canvas, rectF, 1.0f);
        }
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        m2d m2dVar;
        if (!this.g0) {
            boolean contains = this.L.contains(motionEvent.getX(), motionEvent.getY());
            RectF rectF = this.M;
            boolean z = !contains && rectF.contains(motionEvent.getX(), motionEvent.getY());
            RectF rectF2 = this.N;
            boolean z2 = !contains && rectF2.contains(motionEvent.getX(), motionEvent.getY());
            boolean z3 = (contains || z || z2 || motionEvent.getX() <= rectF.right || motionEvent.getX() >= rectF2.left) ? false : true;
            if (motionEvent.getAction() == 0) {
                this.c0 = contains;
                this.a0 = z;
                this.b0 = z2;
                if (z || z2) {
                    this.e0 = g();
                    setPlaying(false);
                }
                this.d0 = z3;
                if (z3) {
                    this.e0 = g();
                    this.f0 = this.n != null ? r0.S() / this.n.U() : 1.0f;
                    setPlaying(false);
                }
                if (getParent() != null && (this.c0 || this.a0 || this.b0 || this.d0)) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            } else if (motionEvent.getAction() == 2) {
                boolean z4 = this.a0;
                RectF rectF3 = this.H;
                if (z4) {
                    this.s = Utilities.i(cn.B1(motionEvent.getX(), rectF3.left + cn.M(11.33f), rectF3.right - cn.M(11.33f)), Utilities.l(this.w - Math.max(1.0f / this.r, cn.M(30.0f) / (rectF3.width() - cn.M(22.66f)))), 0.0f);
                    invalidate();
                } else if (this.b0) {
                    this.w = Utilities.i(cn.B1(motionEvent.getX(), rectF3.left + cn.M(11.33f), rectF3.right - cn.M(11.33f)), 1.0f, Utilities.l(Math.max(1.0f / this.r, cn.M(30.0f) / (rectF3.width() - cn.M(22.66f))) + this.s));
                    invalidate();
                } else if (this.d0) {
                    m2d m2dVar2 = this.n;
                    if (m2dVar2 != null) {
                        float i = Utilities.i(cn.B1(motionEvent.getX(), rectF3.left + cn.M(11.33f), rectF3.right - cn.M(11.33f)), this.w, this.s);
                        this.f0 = i;
                        m2dVar2.p0((long) (i * this.n.U()), false);
                    }
                    invalidate();
                }
                this.h.t(cn.h0(Math.round(Math.max(1.0f, (this.w - this.s) * this.r)), false, false), false, true);
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.c0) {
                    setPlaying(!g());
                } else if (this.a0 && this.x) {
                    m2d m2dVar3 = this.n;
                    if (m2dVar3 != null) {
                        m2dVar3.p0((long) (this.s * m2dVar3.U()), false);
                    }
                    setPlaying(true);
                } else if (this.b0 && this.x) {
                    m2d m2dVar4 = this.n;
                    if (m2dVar4 != null) {
                        m2dVar4.p0(Math.max((long) (this.s * m2dVar4.U()), ((long) (this.w * this.n.U())) - 1500), false);
                    }
                    setPlaying(true);
                } else if (this.d0 && !g()) {
                    setPlaying(true);
                }
                this.c0 = false;
                this.a0 = false;
                this.b0 = false;
                this.d0 = false;
            }
            return this.c0 || this.a0 || this.b0 || this.d0 || super.dispatchTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (this.V0 != null || this.Z0) {
            if (actionMasked != 0) {
                return this.e1;
            }
        } else if (actionMasked == 0) {
            RectF rectF4 = this.j0;
            if (y >= rectF4.top - cn.M(10.0f) && y <= rectF4.bottom + cn.M(10.0f) && x >= rectF4.left - cn.M(8.0f) && x <= rectF4.right + cn.M(8.0f)) {
                this.d1 = x;
                this.f1 = false;
                this.g1 = -1;
                float M = cn.M(10.0f) / 2.0f;
                float f = this.E0 - M;
                float f2 = this.F0 + M;
                float abs = Math.abs(x - f);
                float abs2 = Math.abs(x - f2);
                if (Math.min(abs, abs2) >= cn.M(22.0f) || this.I0.contains(x, y)) {
                    this.c0 = true;
                } else {
                    int i2 = abs <= abs2 ? 0 : 1;
                    this.g1 = i2;
                    this.h1 = x - (i2 == 0 ? this.E0 : this.F0);
                    this.s0 = true;
                    this.i1 = g();
                    setPlaying(false);
                    on9 on9Var = this.h0;
                    if (on9Var != null) {
                        ((j02) on9Var).a(true);
                    }
                    try {
                        performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                this.e1 = true;
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                invalidate();
                return true;
            }
        } else if (actionMasked == 2) {
            if (this.e1) {
                float max = Math.max(1.0f, this.H0 - this.G0);
                if (this.s0) {
                    float max2 = Math.max(1.0f / Math.max(1.0f, this.r), cn.M(40.0f) / max);
                    float f3 = x - this.h1;
                    if (this.g1 == 0) {
                        this.s = Utilities.i(((f3 + cn.M(4.0f)) - this.G0) / max, this.w - max2, 0.0f);
                    } else {
                        this.w = Utilities.i(((f3 - cn.M(4.0f)) - this.G0) / max, 1.0f, this.s + max2);
                    }
                    i(true);
                    invalidate();
                    return true;
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                if (!this.f1 && Math.abs(x - this.d1) > scaledTouchSlop) {
                    this.c0 = false;
                    this.f1 = true;
                    this.d0 = true;
                    this.e0 = g();
                    m2d m2dVar5 = this.n;
                    if (m2dVar5 != null) {
                        m2dVar5.t0(false);
                    }
                }
                if (this.f1) {
                    this.f0 = Utilities.i((x - this.G0) / max, this.w, this.s);
                    m2d m2dVar6 = this.n;
                    if (m2dVar6 != null && m2dVar6.U() > 0) {
                        this.n.p0((long) (this.f0 * r13.U()), false);
                    }
                    this.x = true;
                    invalidate();
                    return true;
                }
            }
        } else {
            if (actionMasked != 1 && actionMasked != 3) {
                return this.e1;
            }
            if (this.e1) {
                if (this.s0) {
                    this.s0 = false;
                    m2d m2dVar7 = this.n;
                    if (m2dVar7 != null && m2dVar7.U() > 0) {
                        this.n.p0((long) (this.s * r13.U()), false);
                    }
                    if (this.i1) {
                        setPlaying(true);
                    }
                    on9 on9Var2 = this.h0;
                    if (on9Var2 != null) {
                        ((j02) on9Var2).a(false);
                    }
                } else if (this.f1) {
                    this.d0 = false;
                    if (this.e0 && (m2dVar = this.n) != null) {
                        m2dVar.t0(true);
                        h99 h99Var = this.y;
                        cn.r(h99Var);
                        cn.h3(h99Var, 16L);
                    }
                } else if (actionMasked == 1) {
                    setPlaying(!g());
                }
                i(true);
                this.e1 = false;
                this.f1 = false;
                this.c0 = false;
                invalidate();
                return true;
            }
        }
    }

    public final boolean e(int i) {
        int u0 = l8c.u0(l8c.Je, this.a);
        return (Color.blue(i) + ((Color.green(i) * 6) + (Color.red(i) * 3))) / 10 > ((Color.blue(u0) + ((Color.green(u0) * 6) + (Color.red(u0) * 3))) / 10) + 40;
    }

    public final boolean f() {
        return cn.B(l8c.u0(l8c.X5, this.a)) < 0.5f;
    }

    public final boolean g() {
        m2d m2dVar = this.n;
        return m2dVar != null && m2dVar.c0();
    }

    public float getAudioLeft() {
        return this.s;
    }

    public long getAudioLeftMs() {
        return (long) (this.s * getDuration());
    }

    public float getAudioRight() {
        return this.w;
    }

    public long getAudioRightMs() {
        return (long) (this.w * getDuration());
    }

    public long getDuration() {
        m2d m2dVar = this.n;
        if (m2dVar == null) {
            return 0L;
        }
        return m2dVar.U();
    }

    public double getNewDuration() {
        return ((this.w - this.s) * getDuration()) / 1000.0d;
    }

    public String getTrimBubbleText() {
        return cn.h0((int) Math.floor(this.s * r0), false, false) + " - " + cn.h0(Math.round(this.r * this.w), false, false);
    }

    public float getTrimHandleX() {
        float M = cn.M(10.0f);
        if (this.g1 != 1) {
            return this.E0 - (M / 2.0f);
        }
        return (M / 2.0f) + this.F0;
    }

    public float getTrimProgress() {
        return this.p0.c;
    }

    public float getTrimWindowCenterX() {
        return this.t0;
    }

    public float getTrimWindowTop() {
        return this.u0;
    }

    public final float h() {
        int i = this.P0;
        int i2 = i ^ (i << 13);
        int i3 = i2 ^ (i2 >>> 17);
        this.P0 = i3 ^ (i3 << 5);
        return (r0 >>> 8) / 1.6777216E7f;
    }

    public final void i(boolean z) {
        int round;
        if (this.g0) {
            if (this.n == null || (!g() && (!this.x || this.f == null || this.n.S() <= (this.s * this.n.U()) + 30.0f || this.n.S() >= (this.w * this.n.U()) - 60.0f))) {
                round = Math.round(Math.max(1.0f, (this.w - this.s) * this.r));
            } else {
                round = (int) Math.floor(Math.max(0.0f, this.n.S() - (this.s * this.n.U())) / 1000.0f);
            }
            boolean z2 = false;
            String h0 = cn.h0(round, false, false);
            if (z && !xo6.a0) {
                z2 = true;
            }
            this.h.t(h0, z2, true);
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float M = cn.M(32.0f);
        this.H.set(0.0f, (getHeight() - M) / 2.0f, getWidth(), (getHeight() + M) / 2.0f);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        float M = cn.M(32.0f);
        this.H.set(0.0f, (getMeasuredHeight() - M) / 2.0f, getMeasuredWidth(), (getMeasuredHeight() + M) / 2.0f);
    }

    public void setAllowDraw(boolean z) {
        this.U = -1.0f;
        if (this.V != z) {
            this.V = z;
            invalidate();
        }
    }

    public void setNewContentAlpha(float f) {
        if (this.v0 != f) {
            this.v0 = f;
            invalidate();
        }
    }

    public void setNewStyle(boolean z) {
        if (this.g0 == z) {
            return;
        }
        this.g0 = z;
        if (z) {
            float M = cn.M(14.0f);
            jp jpVar = this.h;
            jpVar.w(M);
            jpVar.x(cn.o());
            jpVar.n(0.35f, 260L, m93.h);
            this.f.h = 260.0f;
        }
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.n0;
        paint.setStyle(style);
        paint.setStrokeWidth(cn.M(2.0f));
        Paint paint2 = this.o0;
        paint2.setStyle(style);
        paint2.setStrokeWidth(cn.M(1.5f));
        paint2.setColor(-1);
        invalidate();
    }

    public void setNewStyleDelegate(on9 on9Var) {
        this.h0 = on9Var;
    }

    public void setPlaying(boolean z) {
        if (this.W) {
            z = false;
        }
        if (this.n != null) {
            float S = r0.S() / this.n.U();
            if (S < this.s || S > this.w || (this.g0 && z && this.n.S() >= ((long) (this.w * this.n.U())) - 60)) {
                this.n.p0((long) (this.s * r0.U()), false);
            }
            this.n.t0(z);
        }
        this.f.a(z, true);
        if (this.g0) {
            if (z) {
                this.x = true;
            }
            i(true);
        }
        h99 h99Var = this.y;
        cn.r(h99Var);
        if (z) {
            cn.h3(h99Var, 16L);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.h == drawable || this.f == drawable || super.verifyDrawable(drawable);
    }
}
