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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class l99 extends View {
    public final mm A0;
    public float B0;
    public float C0;
    public float D0;
    public final RectF E;
    public float E0;
    public final RectF F;
    public final RectF F0;
    public final RectF G;
    public float[] G0;
    private final Path H;
    public final hza H0;
    public final RectF I;
    public final hza I0;
    public final RectF J;
    public final int[] J0;
    public final RectF K;
    public final float[][] K0;
    public int L;
    public final Paint L0;
    public byte[] M;
    public int M0;
    private final Path N;
    public float[] N0;
    public final mm O;
    public float[] O0;
    public final mm P;
    public int P0;
    public final RectF Q;
    public byte[] Q0;
    public float R;
    public long R0;
    public boolean S;
    public Bitmap S0;
    public boolean T;
    public int T0;
    public boolean U;
    public long U0;
    public boolean V;
    public kx1 V0;
    public boolean W;
    public boolean W0;
    public final Paint X0;
    public boolean Y0;
    public boolean Z0;
    public final trb a;
    public boolean a0;
    public float a1;
    public final Paint b;
    public boolean b0;
    public boolean b1;
    public final Paint c;
    public float c0;
    public boolean c1;
    public final Paint d;
    public boolean d0;
    public int d1;
    public final Paint e;
    public k99 e0;
    public float e1;
    public final wi8 f;
    public final RectF f0;
    public boolean f1;
    public final RectF g0;
    public final hn h;
    public final RectF h0;
    public final Paint i0;
    public final Paint j0;
    public final Paint k0;
    public final Paint l0;
    public final mm m0;
    public jjc n;
    public final mm n0;
    public final mm o0;
    public boolean p0;
    public float q0;
    public float r;
    public float r0;
    public float s;
    public float s0;
    private final Path t0;
    private final Path u0;
    private Path v0;
    public float w;
    public final Paint w0;
    public boolean x;
    public final float[] x0;
    public final j99 y;
    public final mm y0;
    public final mm z0;

    public l99(Context context, trb trbVar) {
        super(context);
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.s = 0.0f;
        this.w = 1.0f;
        this.x = false;
        this.y = new j99(this, (byte) 1);
        this.E = new RectF();
        this.F = new RectF();
        this.G = new RectF();
        this.H = new Path();
        this.I = new RectF();
        this.J = new RectF();
        this.K = new RectF();
        this.N = new Path();
        v43 v43Var = v43.h;
        this.O = new mm(this, 0L, 340L, v43Var);
        this.P = new mm(this, 0L, 340L, v43Var);
        this.Q = new RectF();
        this.R = -1.0f;
        this.S = true;
        this.f0 = new RectF();
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new Paint(1);
        this.j0 = new Paint(1);
        this.k0 = new Paint(1);
        this.l0 = new Paint(1);
        this.m0 = new mm(this, 0L, 340L, v43Var);
        this.n0 = new mm(this, 0L, 220L, v43Var);
        this.o0 = new mm(this, 0L, 260L, v43Var);
        this.s0 = 1.0f;
        this.t0 = new Path();
        this.u0 = new Path();
        this.w0 = new Paint(1);
        this.x0 = new float[8];
        this.y0 = new mm(this, 0L, 160L, v43.g);
        this.z0 = new mm(this, 0L, 260L, v43Var);
        this.A0 = new mm(this, 0L, 200L, v43Var);
        this.F0 = new RectF();
        new Paint(1);
        this.G0 = new float[0];
        this.H0 = new hza(2400);
        this.I0 = new hza(2200);
        this.J0 = new int[6];
        this.K0 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 6, 0);
        this.L0 = new Paint(1);
        this.M0 = 625341585;
        this.N0 = new float[0];
        this.O0 = new float[0];
        this.P0 = -1;
        this.X0 = new Paint(2);
        this.d1 = -1;
        this.a = trbVar;
        wi8 wi8Var = new wi8(12);
        this.f = wi8Var;
        wi8Var.f = this;
        wi8Var.setCallback(this);
        hn hnVar = new hn(false, false, false);
        this.h = hnVar;
        hnVar.n(0.5f, 200L, v43Var);
        hnVar.setCallback(this);
        hnVar.w(hl.M(12.0f));
        hnVar.x(hl.o());
        hnVar.N = hl.q.x;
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
        hn hnVar;
        wi8 wi8Var;
        Paint paint3;
        byte b;
        byte b2;
        Paint paint4;
        int i;
        byte b3;
        float i2;
        if (this.d0) {
            b(canvas, rectF, f);
            return;
        }
        int i3 = xrb.bg;
        trb trbVar = this.a;
        int v0 = xrb.v0(i3, trbVar);
        Paint paint5 = this.b;
        paint5.setColor(v0);
        int v02 = xrb.v0(xrb.cg, trbVar);
        Paint paint6 = this.c;
        paint6.setColor(v02);
        int i4 = xrb.Zf;
        int v03 = xrb.v0(i4, trbVar);
        hn hnVar2 = this.h;
        hnVar2.u(v03);
        int v04 = xrb.v0(xrb.Xf, trbVar);
        wi8 wi8Var2 = this.f;
        wi8Var2.a.setColor(v04);
        int v05 = xrb.v0(xrb.Yf, trbVar);
        Paint paint7 = this.d;
        paint7.setColor(v05);
        int v06 = xrb.v0(i4, trbVar);
        Paint paint8 = this.e;
        paint8.setColor(v06);
        int S1 = (int) hl.S1(rectF.left + hl.M(11.33f), rectF.right - hl.M(11.33f), Utilities.l(this.s));
        int S12 = (int) hl.S1(rectF.left + hl.M(11.33f), rectF.right - hl.M(11.33f), Utilities.l(this.w));
        int measuredWidth = getMeasuredWidth() - hl.M(27.0f);
        if (this.L == measuredWidth) {
            paint = paint6;
            paint2 = paint5;
            hnVar = hnVar2;
            wi8Var = wi8Var2;
            paint3 = paint8;
        } else {
            int M = measuredWidth / hl.M(3.0f);
            int M2 = hl.M(2.0f);
            int M3 = hl.M(12.0f);
            paint = paint6;
            byte b4 = Byte.MAX_VALUE;
            paint2 = paint5;
            byte b5 = Byte.MIN_VALUE;
            hnVar = hnVar2;
            int i5 = 0;
            while (true) {
                wi8Var = wi8Var2;
                if (i5 >= M) {
                    break;
                }
                byte[] bArr = this.M;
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
                wi8Var2 = wi8Var;
                paint8 = paint4;
            }
            paint3 = paint8;
            this.N.rewind();
            int i6 = 0;
            while (i6 < M) {
                byte[] bArr2 = this.M;
                if (bArr2 == null) {
                    b = b4;
                    b2 = 0;
                } else {
                    b = b4;
                    b2 = bArr2[(int) ((i6 / M) * bArr2.length)];
                }
                float V1 = hl.V1(Utilities.l((b2 - b) / (b5 - b)), M2, M3);
                float M4 = hl.M(3.0f) * i6;
                RectF rectF2 = hl.P;
                rectF2.set(M4, (-V1) / 2.0f, hl.M(2.0f) + M4, V1 / 2.0f);
                this.N.addRoundRect(rectF2, hl.M(1.0f), hl.M(1.0f), Path.Direction.CW);
                i6++;
                b4 = b;
                M2 = M2;
                M3 = M3;
            }
            this.L = measuredWidth;
        }
        canvas.save();
        this.H.rewind();
        this.H.addRoundRect(rectF, hl.M(8.0f), hl.M(8.0f), Path.Direction.CW);
        canvas.clipPath(this.H);
        Paint paint9 = paint;
        canvas.drawRect(rectF.left, rectF.top, S1 - hl.M(1.33f), rectF.bottom, paint9);
        canvas.drawRect(hl.M(1.33f) + S12, rectF.top, rectF.right, rectF.bottom, paint9);
        canvas.save();
        canvas.translate(rectF.left + hl.M(14.0f), rectF.centerY());
        int i7 = xrb.Yf;
        paint7.setColor(xrb.p1(0.3f, xrb.v0(i7, trbVar)));
        canvas.drawPath(this.N, paint7);
        canvas.restore();
        float f2 = S1;
        float f3 = S12;
        canvas.drawRect(f2, rectF.top, f3, rectF.bottom, paint2);
        if (this.a0) {
            i2 = this.c0;
        } else {
            i2 = Utilities.i(this.n != null ? r3.S() / this.n.U() : 1.0f, this.w, this.s);
        }
        float i8 = Utilities.i(hl.S1(rectF.left + hl.M(13.0f), rectF.right - hl.M(14.0f), i2), f3, f2);
        if (i8 < f3) {
            canvas.save();
            canvas.clipRect(i8, rectF.top, f3, rectF.bottom);
            canvas.translate(rectF.left + hl.M(14.0f), rectF.centerY());
            if (!this.x || i2 >= this.s || this.a0) {
                paint7.setColor(xrb.v0(i7, trbVar));
            } else {
                paint7.setColor(xrb.v0(xrb.Zf, trbVar));
            }
            canvas.drawPath(this.N, paint7);
            canvas.restore();
        }
        if (i8 > f2) {
            canvas.save();
            canvas.clipRect(f2, rectF.top, i8, rectF.bottom);
            canvas.translate(rectF.left + hl.M(14.0f), rectF.centerY());
            if (g() || this.x || this.a0) {
                paint7.setColor(xrb.v0(xrb.Zf, trbVar));
            } else {
                paint7.setColor(xrb.v0(i7, trbVar));
            }
            canvas.drawPath(this.N, paint7);
            canvas.restore();
        }
        float M5 = S1 - hl.M(7.0f);
        float centerY = rectF.centerY() - hl.M(5.33f);
        float M6 = S1 - hl.M(5.33f);
        float centerY2 = rectF.centerY() + hl.M(5.33f);
        RectF rectF3 = this.G;
        rectF3.set(M5, centerY, M6, centerY2);
        Paint paint10 = paint3;
        canvas.drawRoundRect(rectF3, rectF3.width() / 2.0f, rectF3.width() / 2.0f, paint10);
        rectF3.set(hl.M(5.33f) + S12, rectF.centerY() - hl.M(5.33f), hl.M(7.0f) + S12, rectF.centerY() + hl.M(5.33f));
        canvas.drawRoundRect(rectF3, rectF3.width() / 2.0f, rectF3.width() / 2.0f, paint10);
        this.J.set(S1 - hl.M(24.0f), 0.0f, hl.M(6.0f) + S1, getHeight());
        this.K.set(S12 - hl.M(6.0f), 0.0f, hl.M(24.0f) + S12, getHeight());
        float d = this.P.d(!this.a0);
        if (d > 0.0f) {
            float c = (int) (hnVar.c() + hl.M(30.0f));
            float d2 = this.O.d(c <= ((float) ((S12 - S1) - hl.M(8.0f))));
            float S13 = hl.S1(hl.M(24.0f), c, d2);
            float f4 = S1 + S12;
            float f5 = (f4 - S13) / 2.0f;
            float M7 = hl.M(20.0f) / 2.0f;
            float centerY3 = rectF.centerY() - M7;
            float f6 = (f4 + S13) / 2.0f;
            float centerY4 = rectF.centerY() + M7;
            RectF rectF4 = this.F;
            rectF4.set(f5, centerY3, f6, centerY4);
            int alpha = paint9.getAlpha();
            paint9.setAlpha((int) (alpha * d));
            canvas.drawRoundRect(rectF4, rectF4.height() / 2.0f, rectF4.height() / 2.0f, paint9);
            paint9.setAlpha(alpha);
            RectF rectF5 = this.I;
            rectF5.set(rectF4);
            rectF5.inset(-hl.M(6.0f), -hl.M(6.0f));
            canvas.save();
            int M8 = hl.M(12.0f);
            canvas.translate(hl.S1(rectF4.centerX() - (M8 / 2.0f), rectF4.left + hl.M(6.0f), d2), rectF4.centerY());
            wi8 wi8Var3 = wi8Var;
            wi8Var3.setBounds(0, (-M8) / 2, M8, M8 / 2);
            wi8Var3.g = (int) (d * 255.0f);
            wi8Var3.draw(canvas);
            canvas.restore();
            if (d2 > 0.0f) {
                canvas.save();
                canvas.translate(rectF4.left + hl.M(21.66f), rectF4.centerY() - hl.M(1.0f));
                hn hnVar3 = hnVar;
                hnVar3.setBounds(-1, -1, 1, 1);
                hnVar3.C = (int) (d2 * 255.0f * d);
                hnVar3.draw(canvas);
                canvas.restore();
            }
        }
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0600 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0613 A[EDGE_INSN: B:131:0x0613->B:132:0x0613 BREAK  A[LOOP:0: B:73:0x0430->B:120:0x0600], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0656 A[LOOP:2: B:133:0x064f->B:135:0x0656, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x065f A[EDGE_INSN: B:136:0x065f->B:137:0x065f BREAK  A[LOOP:2: B:133:0x064f->B:135:0x0656], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x066d  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x08f3  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0945  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x09c6  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x09f8  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0a02  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0ad1  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0ae1  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0b0e  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0ad3  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x09db  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0916  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x043b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas, RectF rectF, float f) {
        int i;
        mm mmVar;
        float min;
        float f2;
        float f3;
        float f4;
        byte b;
        byte b2;
        int i2;
        byte b3;
        float[][] fArr;
        float f5;
        float f6;
        float f7;
        float f8;
        int i3;
        boolean z;
        boolean z2;
        boolean z3;
        hza hzaVar;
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
        float d;
        float[] fArr2;
        float f14;
        float f15;
        Paint paint2;
        int i10;
        float f16;
        int i11;
        float f17;
        float f18;
        float[] fArr3;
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
        if (this.W0) {
            return;
        }
        byte b4 = 0;
        if (this.S0 != null) {
            float uptimeMillis = (SystemClock.uptimeMillis() - this.U0) / 760.0f;
            int width = this.S0.getWidth();
            float l2 = 1.0f - Utilities.l(uptimeMillis / 0.45f);
            float f23 = 1.0f - (l2 * l2);
            if (!this.Y0) {
                f23 = 1.0f - f23;
            }
            float f24 = f23 * width;
            canvas.save();
            if (this.Y0) {
                canvas.clipRect(f24, 0.0f, width, getHeight());
            } else {
                canvas.clipRect(0.0f, 0.0f, f24, getHeight());
            }
            Paint paint3 = this.X0;
            paint3.setAlpha(lq7.d4);
            canvas.drawBitmap(this.S0, 0.0f, 0.0f, paint3);
            canvas.restore();
            hza hzaVar2 = this.I0;
            hzaVar2.b(canvas, 1.0f);
            int i14 = this.T0;
            int min2 = i14 - Math.min(i14, hzaVar2.E);
            int i15 = this.T0;
            float f25 = i15 == 0 ? 1.0f : min2 / i15;
            kx1 kx1Var = this.V0;
            if (kx1Var != null) {
                ChatActivityEnterView chatActivityEnterView = kx1Var.a;
                chatActivityEnterView.H5 = f25;
                chatActivityEnterView.p();
                if (f25 >= 0.881f && !chatActivityEnterView.C5 && (animatorSet = chatActivityEnterView.B5) != null) {
                    chatActivityEnterView.C5 = true;
                    chatActivityEnterView.B5 = null;
                    animatorSet.start();
                }
                if (!chatActivityEnterView.C5 && f25 < 0.98f) {
                    float sin = (((float) Math.sin(Utilities.i((f25 - 0.55f) / 0.43f, 1.0f, 0.0f) * 3.141592653589793d)) * 0.14f) + 1.0f;
                    chatActivityEnterView.h1.setScaleX(sin);
                    chatActivityEnterView.h1.setScaleY(sin);
                }
            }
            if ((uptimeMillis <= 1.0f || hzaVar2.E > 0) && uptimeMillis <= 1.6f) {
                postInvalidateOnAnimation();
                return;
            }
            hzaVar2.a();
            this.S0.recycle();
            this.S0 = null;
            this.V0 = null;
            this.W0 = true;
            if (kx1Var != null) {
                hl.d3(new j99(kx1Var, b4));
                return;
            }
            return;
        }
        int v0 = xrb.v0(xrb.Pe, this.a);
        int argb = Color.argb(lq7.d4, Math.max(0, Color.red(v0) - 17), Math.max(0, Color.green(v0) - 18), Math.max(0, Color.blue(v0) - 18));
        int f26 = fn2.f(0.46f, v0, -1);
        boolean z7 = this.p0;
        mm mmVar2 = this.m0;
        mmVar2.d(z7);
        float d2 = this.n0.d(this.W);
        boolean z8 = true;
        float d3 = this.A0.d(this.p0);
        float l3 = Utilities.l(f);
        float f27 = 0.0f;
        float min3 = Math.min(rectF.height(), hl.M(32.0f));
        float f28 = rectF.left;
        float f29 = 0.55f;
        float f30 = min3 / 2.0f;
        float centerY = rectF.centerY() - f30;
        float f31 = 2.0f;
        float f32 = rectF.right;
        float centerY2 = rectF.centerY() + f30;
        RectF rectF2 = this.g0;
        rectF2.set(f28, centerY, f32, centerY2);
        float centerY3 = rectF2.centerY();
        float S1 = hl.S1(f30, Math.min(hl.M(9.0f), f30), Utilities.l((l3 - 0.4f) / 0.6f));
        float l4 = Utilities.l((l3 - 0.35f) / 0.65f) * this.s0;
        float M = hl.M(10.0f);
        this.D0 = rectF2.left + M + hl.M(4.0f);
        float M2 = (rectF2.right - M) - hl.M(4.0f);
        this.E0 = M2;
        float max2 = Math.max(1.0f, M2 - this.D0);
        float M3 = ((this.s * max2) + this.D0) - hl.M(4.0f);
        float M4 = hl.M(4.0f) + (this.w * max2) + this.D0;
        this.B0 = M3;
        this.C0 = M4;
        this.q0 = (M3 + M4) / 2.0f;
        this.r0 = rectF2.top;
        float f33 = M3 - M;
        float f34 = M4 + M;
        int p1 = xrb.p1(this.s0, v0);
        Paint paint4 = this.i0;
        paint4.setColor(p1);
        float f35 = rectF2.top;
        float f36 = rectF2.bottom;
        RectF rectF3 = this.h0;
        rectF3.set(f33, f35, f34, f36);
        canvas.drawRoundRect(rectF3, S1, S1, paint4);
        float f37 = d3;
        Paint paint5 = paint4;
        if (l4 <= 0.0f) {
            this.R0 = 0L;
            return;
        }
        long uptimeMillis2 = SystemClock.uptimeMillis();
        long j = this.R0;
        if (j == 0) {
            i = argb;
            mmVar = mmVar2;
            min = 16.0f;
        } else {
            i = argb;
            mmVar = mmVar2;
            min = Math.min(64L, uptimeMillis2 - j);
        }
        this.R0 = uptimeMillis2;
        int max3 = Math.max(12, (int) (max2 / hl.M(4.0f)));
        int i16 = this.P0;
        float[][] fArr4 = this.K0;
        if (max3 == i16) {
            f2 = 0.5f;
            if (this.Q0 == this.M) {
                f3 = S1;
                f4 = min;
                float f38 = max3;
                float f39 = max2 / f38;
                float min4 = Math.min(hl.M(2.0f), f39 * f2);
                float M5 = hl.M(2.0f);
                float M6 = hl.M(13.0f);
                if (this.a0) {
                    jjc jjcVar = this.n;
                    if (jjcVar == null || jjcVar.U() <= 0) {
                        fArr = fArr4;
                        f5 = f34;
                        f6 = this.s;
                    } else if (g() || this.x) {
                        fArr = fArr4;
                        f5 = f34;
                        f6 = Utilities.i(this.n.S() / this.n.U(), this.w, this.s);
                    } else {
                        f6 = this.s;
                    }
                    float f40 = f6;
                    float e = this.o0.e(false, (!g() || this.x || this.a0) ? 1.0f : 0.0f);
                    hn hnVar = this.h;
                    float M7 = hl.M(33.0f) + hnVar.c();
                    float f41 = M4 - M3;
                    float d4 = this.z0.d(M7 <= f41 - ((float) hl.M(8.0f)));
                    float S12 = hl.S1(hl.M(24.0f), M7, d4);
                    float M8 = hl.M(22.0f);
                    float f42 = this.q0;
                    float f43 = S12 / 2.0f;
                    float f44 = M8 / 2.0f;
                    RectF rectF4 = this.F0;
                    rectF4.set(f42 - f43, centerY3 - f44, f42 + f43, centerY3 + f44);
                    canvas.save();
                    f7 = f4 / 250.0f;
                    f8 = f4 / 300.0f;
                    i3 = 0;
                    z = false;
                    z2 = false;
                    while (true) {
                        z3 = z;
                        hzaVar = this.H0;
                        if (i3 >= max3) {
                            break;
                        }
                        float f45 = f7;
                        float f46 = i3;
                        float f47 = (f46 + f2) / f38;
                        float f48 = (f47 < this.s || f47 > this.w) ? 1.0f : f27;
                        float f49 = f8;
                        float f50 = this.O0[i3];
                        if (f50 != f48) {
                            f20 = f48 > f50 ? Math.min(f48, f50 + f45) : Math.max(f48, f50 - f49);
                            f19 = f48;
                            this.O0[i3] = f20;
                            z5 = true;
                        } else {
                            f19 = f48;
                            z5 = z2;
                            f20 = f50;
                        }
                        if (f19 > f27) {
                            z3 = true;
                        }
                        if (f50 <= f27 && f20 > f27) {
                            d(i3);
                            if (f19 > f27) {
                                float S13 = hl.S1(M5, M6, this.N0[i3]);
                                i13 = i3;
                                float f51 = (f39 / f31) + (f46 * f39) + this.D0;
                                float f52 = f47 < (this.s + this.w) / f31 ? -1.0f : 1.0f;
                                int round = Math.round((this.N0[i13] * 44.0f) + 16.0f);
                                z6 = z5;
                                hzaVar.e(f());
                                hzaVar.b = hza.l(v0, f());
                                int i17 = 0;
                                while (i17 < round) {
                                    int i18 = round;
                                    float d5 = hzaVar.d() - f2;
                                    float d6 = ((hzaVar.d() - f2) * f39 * 1.1f) + f51;
                                    int i19 = i17;
                                    float x = b00.x(d5, S13, 1.05f, centerY3);
                                    float d7 = (hzaVar.d() + 0.3f) * hl.M(13.0f) * f52;
                                    hza hzaVar3 = this.H0;
                                    hzaVar3.h(d6, x, ((hzaVar3.d() * 0.8f) + 0.4f) * d7, (hl.M(8.0f) * d5) + ((-hl.M(5.0f)) - (hzaVar.d() * hl.M(17.0f))), (hzaVar.d() * 0.45f) + f29, hzaVar.d() * 0.05f);
                                    i17 = i19 + 1;
                                    round = i18;
                                }
                                if (f20 >= 1.0f) {
                                    float S14 = hl.S1(M5, M6, this.N0[i13]);
                                    float z9 = dp1.z(f39, min4, f31, (f46 * f39) + this.D0);
                                    int f53 = (f47 > f40 || f47 < this.s) ? f26 : fn2.f(e, f26, -1);
                                    if (f19 > f27) {
                                        float interpolation = v43.g.getInterpolation(f20);
                                        float f54 = f29;
                                        f21 = S14;
                                        float S15 = hl.S1(1.0f, f54, interpolation);
                                        float f55 = 1.0f - interpolation;
                                        l = f55 * f55;
                                        f22 = f27;
                                        max = S15;
                                    } else {
                                        f21 = S14;
                                        float f56 = 1.0f - f20;
                                        float f57 = f56 - 1.0f;
                                        f22 = f27;
                                        max = Math.max(f22, (1.4f * f57 * f57) + (2.4f * f57 * f57 * f57) + 1.0f);
                                        l = Utilities.l(f56 * 2.5f);
                                    }
                                    if (l > f22 && max > f22) {
                                        float max4 = Math.max(min4, max * f21);
                                        int p12 = xrb.p1(l * l4, f53);
                                        Paint paint6 = this.j0;
                                        paint6.setColor(p12);
                                        float f58 = max4 / 2.0f;
                                        rectF3.set(z9, centerY3 - f58, z9 + min4, f58 + centerY3);
                                        float f59 = min4 / 2.0f;
                                        canvas.drawRoundRect(rectF3, f59, f59, paint6);
                                    }
                                }
                                i3 = i13 + 1;
                                z = z3;
                                f7 = f45;
                                f8 = f49;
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
                        f7 = f45;
                        f8 = f49;
                        z2 = z6;
                        f31 = 2.0f;
                        f27 = 0.0f;
                        f29 = 0.55f;
                    }
                    canvas.restore();
                    float f60 = f4 / 1000.0f;
                    float f61 = min4;
                    pow = (float) Math.pow(0.2d, f60);
                    float M9 = hl.M(70.0f);
                    float M10 = hl.M(9.0f);
                    float f62 = 1.2f;
                    float M11 = f30 - hl.M(1.2f);
                    float M12 = hl.M(1.7f);
                    boolean z10 = z2;
                    i4 = 0;
                    while (true) {
                        iArr = this.J0;
                        f9 = pow;
                        if (i4 >= 6) {
                            break;
                        }
                        iArr[i4] = 0;
                        i4++;
                        pow = f9;
                    }
                    Paint.Cap cap = Paint.Cap.ROUND;
                    Paint paint7 = this.L0;
                    paint7.setStrokeCap(cap);
                    i5 = 0;
                    while (i5 < max3) {
                        float f63 = this.O0[i5];
                        if (f63 <= 0.0f) {
                            i10 = i5;
                            paint2 = paint7;
                            f16 = M9;
                            i11 = max3;
                            f17 = f61;
                        } else {
                            paint2 = paint7;
                            float f64 = i5;
                            float f65 = (f64 + f2) / f38;
                            i10 = i5;
                            boolean z11 = f65 >= this.s && f65 <= this.w;
                            float S16 = hl.S1(M5, M6, this.N0[i10]);
                            float f66 = (f39 / 2.0f) + (f64 * f39) + this.D0;
                            float l5 = Utilities.l((f65 < (this.s + this.w) / 2.0f ? f33 - f66 : f66 - f5) / hl.M(52.0f));
                            f16 = M9;
                            float f67 = 1.0f - (l5 * 0.35f);
                            i11 = max3;
                            int max5 = Math.max(3, Math.min(18, Math.round((this.N0[i10] * 13.0f * f67) + 5.0f)));
                            float interpolation2 = (z11 ? v43.j : v43.g).getInterpolation(f63);
                            boolean z12 = f63 >= 1.0f;
                            f17 = f61;
                            int i20 = 0;
                            while (i20 < max5) {
                                int i21 = ((i10 * 18) + i20) * 10;
                                int i22 = max5;
                                float[] fArr5 = this.G0;
                                int i23 = i21 + 4;
                                float f68 = fArr5[i23] + f60;
                                fArr5[i23] = f68;
                                int i24 = i21 + 5;
                                if (f68 >= fArr5[i24]) {
                                    int i25 = i21 + 6;
                                    boolean isNaN = Float.isNaN(fArr5[i25]);
                                    fArr3 = fArr5;
                                    i12 = i20;
                                    z4 = z12;
                                    fArr3[i25] = irb.A(l5, hl.M(10.0f), f17 + hl.M(1.0f), h() - f2);
                                    int i26 = i21 + 7;
                                    fArr3[i26] = irb.A(l5, 0.6f, 1.0f, (h() - f2) * S16);
                                    if (isNaN) {
                                        fArr3[i21] = (h() - f2) * f17;
                                        fArr3[i21 + 1] = fArr3[i21 + 9] * S16;
                                        f18 = l5;
                                    } else {
                                        fArr3[i21] = ((h() - f2) * hl.M(2.0f)) + fArr3[i25];
                                        f18 = l5;
                                        fArr3[i21 + 1] = ((h() - f2) * hl.M(2.0f)) + fArr3[i26];
                                    }
                                    fArr3[i21 + 2] = (h() - f2) * hl.M(6.0f);
                                    fArr3[i21 + 3] = (h() - f2) * hl.M(6.0f);
                                    fArr3[i24] = (h() * 1.3f) + 0.7f;
                                    fArr3[i23] = isNaN ? h() * fArr3[i24] * f2 : 0.0f;
                                    fArr3[i21 + 8] = ((h() * 0.45f) + 0.2f) * f67;
                                } else {
                                    f18 = l5;
                                    fArr3 = fArr5;
                                    i12 = i20;
                                    z4 = z12;
                                }
                                int i27 = i21 + 2;
                                fArr3[i27] = ((((fArr3[i21 + 6] - fArr3[i21]) * 3.2f) + ((h() - f2) * f16)) * f60) + fArr3[i27];
                                int i28 = i21 + 3;
                                int i29 = i21 + 1;
                                fArr3[i28] = ((((fArr3[i21 + 7] - fArr3[i29]) * 3.2f) + ((h() - f2) * f16)) * f60) + fArr3[i28];
                                float f69 = -M10;
                                fArr3[i27] = Utilities.i(fArr3[i27] * f9, M10, f69);
                                fArr3[i28] = Utilities.i(fArr3[i28] * f9, M10, f69);
                                fArr3[i21] = (fArr3[i27] * f60) + fArr3[i21];
                                fArr3[i29] = Utilities.i((fArr3[i28] * f60) + fArr3[i29], M11, -M11);
                                float f70 = M10;
                                float f71 = M11;
                                float sin2 = fArr3[i21 + 8] * ((float) Math.sin(Utilities.l(fArr3[i23] / fArr3[i24]) * 3.141592653589793d));
                                float S17 = hl.S1(f66, fArr3[i21] + f66, interpolation2);
                                float S18 = hl.S1((fArr3[i21 + 9] * S16) + centerY3, fArr3[i29] + centerY3, interpolation2);
                                if (z4) {
                                    float f72 = sin2 * l4;
                                    if (f72 >= 0.02f) {
                                        int min5 = Math.min(5, (int) ((f72 * 6.0f) / 0.6f));
                                        int i30 = iArr[min5];
                                        float[] fArr6 = fArr[min5];
                                        fArr6[i30] = S17;
                                        fArr6[i30 + 1] = S18;
                                        iArr[min5] = i30 + 2;
                                    }
                                }
                                M10 = f70;
                                M11 = f71;
                                max5 = i22;
                                z12 = z4;
                                i20 = i12 + 1;
                                l5 = f18;
                            }
                        }
                        i5 = i10 + 1;
                        M10 = M10;
                        M11 = M11;
                        paint7 = paint2;
                        M9 = f16;
                        f61 = f17;
                        max3 = i11;
                    }
                    Paint paint8 = paint7;
                    canvas.save();
                    canvas.clipRect(rectF2);
                    if (Build.VERSION.SDK_INT >= 26) {
                        canvas.clipOutRect(f33 + hl.M(2.0f), rectF2.top, f5 - hl.M(2.0f), rectF2.bottom);
                        canvas2 = canvas;
                        f10 = centerY3;
                        f11 = l4;
                        f12 = f33;
                        f13 = f44;
                        paint = paint8;
                    } else {
                        canvas2 = canvas;
                        f10 = centerY3;
                        f11 = l4;
                        f12 = f33;
                        f13 = f44;
                        paint = paint8;
                        canvas2.clipRect(f33 + hl.M(2.0f), rectF2.top, f5 - hl.M(2.0f), rectF2.bottom, Region.Op.DIFFERENCE);
                    }
                    boolean f73 = f();
                    i6 = 0;
                    while (i6 < 6) {
                        if (iArr[i6] != 0) {
                            float f74 = ((i6 + f2) / 6.0f) * 0.6f;
                            if (f73) {
                                int[] l6 = hza.l(v0, z8);
                                paint.setColor(xrb.p1(Math.min(1.0f, f74 * 1.6f), l6[i6 % l6.length]));
                                paint.setStrokeWidth(M12 * 0.8f);
                            } else {
                                int[] l7 = hza.l(v0, false);
                                paint.setColor(xrb.p1(Math.min(1.0f, f74 * 1.6f), i6 >= 4 ? l7[6] : (i6 & 1) == 0 ? l7[1] : l7[3]));
                                paint.setStrokeWidth(Math.max(1.0f, hl.M(1.0f)));
                            }
                            canvas2.drawPoints(fArr[i6], 0, iArr[i6], paint);
                        }
                        i6++;
                        z8 = true;
                    }
                    canvas2.restore();
                    canvas2.save();
                    i7 = Build.VERSION.SDK_INT;
                    float f75 = rectF2.top;
                    if (i7 >= 26) {
                        canvas2.clipOutRect(f12, f75 - hl.M(40.0f), f5, rectF2.bottom + hl.M(40.0f));
                        c = 4;
                    } else {
                        c = 4;
                        canvas2.clipRect(f12, f75 - hl.M(40.0f), f5, hl.M(40.0f) + rectF2.bottom, Region.Op.DIFFERENCE);
                    }
                    if (hzaVar.b(canvas2, f11)) {
                        z10 = true;
                    }
                    canvas2.restore();
                    i8 = 2;
                    i9 = 0;
                    while (i9 < i8) {
                        float f76 = i9 == 0 ? f12 : M4;
                        float f77 = f76 + M;
                        int i31 = 0;
                        while (true) {
                            fArr2 = this.x0;
                            if (i31 >= 8) {
                                break;
                            }
                            fArr2[i31] = 0.0f;
                            i31++;
                        }
                        if (i9 == 0) {
                            fArr2[7] = f3;
                            fArr2[6] = f3;
                            fArr2[1] = f3;
                            fArr2[0] = f3;
                        } else {
                            fArr2[5] = f3;
                            fArr2[c] = f3;
                            fArr2[3] = f3;
                            fArr2[2] = f3;
                        }
                        this.t0.rewind();
                        rectF3.set(f76, rectF2.top, f77, rectF2.bottom);
                        this.t0.addRoundRect(rectF3, fArr2, Path.Direction.CW);
                        int i32 = i;
                        Paint paint9 = paint5;
                        paint9.setColor(xrb.p1(f11, i32));
                        canvas2.drawPath(this.t0, paint9);
                        boolean z13 = this.p0 && this.d1 == i9;
                        float M13 = hl.M(10.0f);
                        if (z13) {
                            f14 = f37;
                            f15 = hl.S1(1.0f, f62, f14);
                        } else {
                            f14 = f37;
                            f15 = 1.0f;
                        }
                        paint9.setColor(xrb.p1(f11 * 0.8f, -1));
                        float f78 = (f76 + f77) / 2.0f;
                        float f79 = (M13 * f15) / 2.0f;
                        rectF3.set(f78 - hl.M(0.8f), f10 - f79, f78 + hl.M(0.8f), f10 + f79);
                        canvas2.drawRoundRect(rectF3, hl.M(1.0f), hl.M(1.0f), paint9);
                        i9++;
                        i = i32;
                        f37 = f14;
                        paint5 = paint9;
                        i8 = 2;
                        c = 4;
                        f62 = 1.2f;
                    }
                    Paint paint10 = paint5;
                    int i33 = i;
                    d = this.y0.d(f41 >= ((float) (hl.M(6.0f) + hl.M(24.0f))));
                    if (d <= 0.01f) {
                        k99 k99Var = this.e0;
                        if (k99Var != null && (mmVar.c > 0.0f || this.p0)) {
                            ChatActivityEnterView chatActivityEnterView2 = ((ix1) k99Var).a;
                            l lVar = chatActivityEnterView2.D2;
                            if (lVar != null) {
                                lVar.invalidate();
                            }
                            chatActivityEnterView2.invalidate();
                        }
                        if (z10 || z3) {
                            postInvalidateOnAnimation();
                            return;
                        } else {
                            this.R0 = 0L;
                            return;
                        }
                    }
                    mm mmVar3 = mmVar;
                    float f80 = f11 * d;
                    float S19 = hl.S1(f2, 1.0f, d) * (1.0f - (d2 * 0.06f));
                    canvas2.save();
                    canvas2.scale(S19, S19, rectF4.centerX(), rectF4.centerY());
                    paint10.setColor(xrb.p1(f80, i33));
                    canvas2.drawRoundRect(rectF4, f13, f13, paint10);
                    int M14 = hl.M(12.0f);
                    canvas2.save();
                    float f81 = M14 / 2.0f;
                    float f82 = f10;
                    canvas2.translate(hl.S1(rectF4.centerX() - f81, rectF4.left + hl.M(7.0f), d4), f82);
                    wi8 wi8Var = this.f;
                    wi8Var.a.setColor(-1);
                    wi8Var.setBounds(0, (-M14) / 2, M14, M14 / 2);
                    float f83 = f80 * 255.0f;
                    int i34 = (int) f83;
                    wi8Var.g = i34;
                    if (wi8Var.d > 0.0f || g()) {
                        wi8Var.draw(canvas2);
                    } else {
                        Path path = this.v0;
                        Paint paint11 = this.w0;
                        if (path == null) {
                            this.v0 = new Path();
                            float O = hl.O(9.6f);
                            float O2 = hl.O(11.0f);
                            float O3 = hl.O(1.0f) + (f81 - (O / 2.0f));
                            this.v0.moveTo(O3, (-O2) / 2.0f);
                            this.v0.lineTo(O + O3, 0.0f);
                            this.v0.lineTo(O3, O2 / 2.0f);
                            this.v0.close();
                            paint11.setPathEffect(new CornerPathEffect(hl.O(1.6f)));
                        }
                        paint11.setColor(-1);
                        paint11.setAlpha(i34);
                        canvas2.drawPath(this.v0, paint11);
                    }
                    canvas2.restore();
                    if (d4 > 0.0f) {
                        hnVar.u(-1);
                        hnVar.C = (int) (f83 * d4);
                        canvas2.save();
                        canvas2.translate(rectF4.left + hl.M(24.0f), f82 - hl.M(1.0f));
                        hnVar.setBounds(-1, -1, 1, 1);
                        hnVar.draw(canvas2);
                        canvas2.restore();
                    }
                    canvas2.restore();
                    k99 k99Var2 = this.e0;
                    if (k99Var2 != null && (mmVar3.c > 0.0f || this.p0)) {
                        ChatActivityEnterView chatActivityEnterView3 = ((ix1) k99Var2).a;
                        l lVar2 = chatActivityEnterView3.D2;
                        if (lVar2 != null) {
                            lVar2.invalidate();
                        }
                        chatActivityEnterView3.invalidate();
                    }
                    if (z10 || z3) {
                        postInvalidateOnAnimation();
                        return;
                    } else {
                        this.R0 = 0L;
                        return;
                    }
                }
                f6 = this.c0;
                fArr = fArr4;
                f5 = f34;
                float f402 = f6;
                float e2 = this.o0.e(false, (!g() || this.x || this.a0) ? 1.0f : 0.0f);
                hn hnVar2 = this.h;
                float M72 = hl.M(33.0f) + hnVar2.c();
                float f412 = M4 - M3;
                float d42 = this.z0.d(M72 <= f412 - ((float) hl.M(8.0f)));
                float S122 = hl.S1(hl.M(24.0f), M72, d42);
                float M82 = hl.M(22.0f);
                float f422 = this.q0;
                float f432 = S122 / 2.0f;
                float f442 = M82 / 2.0f;
                RectF rectF42 = this.F0;
                rectF42.set(f422 - f432, centerY3 - f442, f422 + f432, centerY3 + f442);
                canvas.save();
                f7 = f4 / 250.0f;
                f8 = f4 / 300.0f;
                i3 = 0;
                z = false;
                z2 = false;
                while (true) {
                    z3 = z;
                    hzaVar = this.H0;
                    if (i3 >= max3) {
                    }
                    i3 = i13 + 1;
                    z = z3;
                    f7 = f45;
                    f8 = f49;
                    z2 = z6;
                    f31 = 2.0f;
                    f27 = 0.0f;
                    f29 = 0.55f;
                }
                canvas.restore();
                float f602 = f4 / 1000.0f;
                float f612 = min4;
                pow = (float) Math.pow(0.2d, f602);
                float M92 = hl.M(70.0f);
                float M102 = hl.M(9.0f);
                float f622 = 1.2f;
                float M112 = f30 - hl.M(1.2f);
                float M122 = hl.M(1.7f);
                boolean z102 = z2;
                i4 = 0;
                while (true) {
                    iArr = this.J0;
                    f9 = pow;
                    if (i4 >= 6) {
                    }
                    iArr[i4] = 0;
                    i4++;
                    pow = f9;
                }
                Paint.Cap cap2 = Paint.Cap.ROUND;
                Paint paint72 = this.L0;
                paint72.setStrokeCap(cap2);
                i5 = 0;
                while (i5 < max3) {
                }
                Paint paint82 = paint72;
                canvas.save();
                canvas.clipRect(rectF2);
                if (Build.VERSION.SDK_INT >= 26) {
                }
                boolean f732 = f();
                i6 = 0;
                while (i6 < 6) {
                }
                canvas2.restore();
                canvas2.save();
                i7 = Build.VERSION.SDK_INT;
                float f752 = rectF2.top;
                if (i7 >= 26) {
                }
                if (hzaVar.b(canvas2, f11)) {
                }
                canvas2.restore();
                i8 = 2;
                i9 = 0;
                while (i9 < i8) {
                }
                Paint paint102 = paint5;
                int i332 = i;
                d = this.y0.d(f412 >= ((float) (hl.M(6.0f) + hl.M(24.0f))));
                if (d <= 0.01f) {
                }
            }
        } else {
            f2 = 0.5f;
        }
        if (this.N0.length < max3) {
            float[] fArr7 = new float[max3];
            float[] fArr8 = this.O0;
            f3 = S1;
            System.arraycopy(fArr8, 0, fArr7, 0, Math.min(fArr8.length, max3));
            this.O0 = fArr7;
            this.N0 = new float[max3];
            this.G0 = new float[max3 * lq7.J2];
            for (int i35 = 0; i35 < 6; i35++) {
                fArr4[i35] = new float[max3 * 36];
            }
            for (int i36 = 0; i36 < max3; i36++) {
                d(i36);
            }
        } else {
            f3 = S1;
        }
        byte[] bArr = this.M;
        if (bArr != null && bArr.length > 0) {
            int length = bArr.length;
            b = Byte.MIN_VALUE;
            b2 = Byte.MAX_VALUE;
            int i37 = 0;
            while (true) {
                f4 = min;
                if (i37 >= length) {
                    break;
                }
                byte b5 = bArr[i37];
                b2 = (byte) Math.min((int) b2, (int) b5);
                b = (byte) Math.max((int) b, (int) b5);
                i37++;
                min = f4;
            }
        } else {
            f4 = min;
            b = 1;
            b2 = 0;
        }
        int i38 = 0;
        while (i38 < max3) {
            float f84 = (i38 + f2) / max3;
            byte[] bArr2 = this.M;
            byte b6 = b2;
            if (bArr2 == null || bArr2.length == 0) {
                i2 = i38;
                b3 = 0;
            } else {
                i2 = i38;
                b3 = bArr2[Math.min(bArr2.length - 1, (int) (bArr2.length * f84))];
            }
            float[] fArr9 = this.N0;
            Typeface typeface = hl.a;
            fArr9[i2] = Utilities.l((b3 - b6) / (b - b6));
            if (this.P0 != max3) {
                this.O0[i2] = (f84 < this.s || f84 > this.w) ? 1.0f : 0.0f;
            }
            i38 = i2 + 1;
            b2 = b6;
        }
        this.P0 = max3;
        this.Q0 = this.M;
        float f382 = max3;
        float f392 = max2 / f382;
        float min42 = Math.min(hl.M(2.0f), f392 * f2);
        float M52 = hl.M(2.0f);
        float M62 = hl.M(13.0f);
        if (this.a0) {
        }
        fArr = fArr4;
        f5 = f34;
        float f4022 = f6;
        float e22 = this.o0.e(false, (!g() || this.x || this.a0) ? 1.0f : 0.0f);
        hn hnVar22 = this.h;
        float M722 = hl.M(33.0f) + hnVar22.c();
        float f4122 = M4 - M3;
        float d422 = this.z0.d(M722 <= f4122 - ((float) hl.M(8.0f)));
        float S1222 = hl.S1(hl.M(24.0f), M722, d422);
        float M822 = hl.M(22.0f);
        float f4222 = this.q0;
        float f4322 = S1222 / 2.0f;
        float f4422 = M822 / 2.0f;
        RectF rectF422 = this.F0;
        rectF422.set(f4222 - f4322, centerY3 - f4422, f4222 + f4322, centerY3 + f4422);
        canvas.save();
        f7 = f4 / 250.0f;
        f8 = f4 / 300.0f;
        i3 = 0;
        z = false;
        z2 = false;
        while (true) {
            z3 = z;
            hzaVar = this.H0;
            if (i3 >= max3) {
            }
            i3 = i13 + 1;
            z = z3;
            f7 = f45;
            f8 = f49;
            z2 = z6;
            f31 = 2.0f;
            f27 = 0.0f;
            f29 = 0.55f;
        }
        canvas.restore();
        float f6022 = f4 / 1000.0f;
        float f6122 = min42;
        pow = (float) Math.pow(0.2d, f6022);
        float M922 = hl.M(70.0f);
        float M1022 = hl.M(9.0f);
        float f6222 = 1.2f;
        float M1122 = f30 - hl.M(1.2f);
        float M1222 = hl.M(1.7f);
        boolean z1022 = z2;
        i4 = 0;
        while (true) {
            iArr = this.J0;
            f9 = pow;
            if (i4 >= 6) {
            }
            iArr[i4] = 0;
            i4++;
            pow = f9;
        }
        Paint.Cap cap22 = Paint.Cap.ROUND;
        Paint paint722 = this.L0;
        paint722.setStrokeCap(cap22);
        i5 = 0;
        while (i5 < max3) {
        }
        Paint paint822 = paint722;
        canvas.save();
        canvas.clipRect(rectF2);
        if (Build.VERSION.SDK_INT >= 26) {
        }
        boolean f7322 = f();
        i6 = 0;
        while (i6 < 6) {
        }
        canvas2.restore();
        canvas2.save();
        i7 = Build.VERSION.SDK_INT;
        float f7522 = rectF2.top;
        if (i7 >= 26) {
        }
        if (hzaVar.b(canvas2, f11)) {
        }
        canvas2.restore();
        i8 = 2;
        i9 = 0;
        while (i9 < i8) {
        }
        Paint paint1022 = paint5;
        int i3322 = i;
        d = this.y0.d(f4122 >= ((float) (hl.M(6.0f) + hl.M(24.0f))));
        if (d <= 0.01f) {
        }
    }

    public final void d(int i) {
        for (int i2 = 0; i2 < 18; i2++) {
            int i3 = ((18 * i) + i2) * 10;
            this.G0[i3 + 9] = h() - 0.5f;
            float[] fArr = this.G0;
            fArr[i3 + 5] = 0.0f;
            fArr[i3 + 4] = 1.0f;
            fArr[i3 + 6] = Float.NaN;
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        boolean z = this.d0;
        if (z && !this.S) {
            float f = this.R;
            if (f >= 0.0f) {
                a(canvas, this.Q, f);
                return;
            }
        }
        if (this.S) {
            if (!z) {
                a(canvas, this.E, 1.0f);
                return;
            }
            float width = getWidth();
            float height = getHeight();
            RectF rectF = this.f0;
            rectF.set(0.0f, 0.0f, width, height);
            a(canvas, rectF, 1.0f);
        }
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        jjc jjcVar;
        if (!this.d0) {
            boolean contains = this.I.contains(motionEvent.getX(), motionEvent.getY());
            RectF rectF = this.J;
            boolean z = !contains && rectF.contains(motionEvent.getX(), motionEvent.getY());
            RectF rectF2 = this.K;
            boolean z2 = !contains && rectF2.contains(motionEvent.getX(), motionEvent.getY());
            boolean z3 = (contains || z || z2 || motionEvent.getX() <= rectF.right || motionEvent.getX() >= rectF2.left) ? false : true;
            if (motionEvent.getAction() == 0) {
                this.W = contains;
                this.U = z;
                this.V = z2;
                if (z || z2) {
                    this.b0 = g();
                    setPlaying(false);
                }
                this.a0 = z3;
                if (z3) {
                    this.b0 = g();
                    this.c0 = this.n != null ? r0.S() / this.n.U() : 1.0f;
                    setPlaying(false);
                }
                if (getParent() != null && (this.W || this.U || this.V || this.a0)) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            } else if (motionEvent.getAction() == 2) {
                boolean z4 = this.U;
                RectF rectF3 = this.E;
                if (z4) {
                    this.s = Utilities.i(hl.y1(motionEvent.getX(), rectF3.left + hl.M(11.33f), rectF3.right - hl.M(11.33f)), Utilities.l(this.w - Math.max(1.0f / this.r, hl.M(30.0f) / (rectF3.width() - hl.M(22.66f)))), 0.0f);
                    invalidate();
                } else if (this.V) {
                    this.w = Utilities.i(hl.y1(motionEvent.getX(), rectF3.left + hl.M(11.33f), rectF3.right - hl.M(11.33f)), 1.0f, Utilities.l(Math.max(1.0f / this.r, hl.M(30.0f) / (rectF3.width() - hl.M(22.66f))) + this.s));
                    invalidate();
                } else if (this.a0) {
                    jjc jjcVar2 = this.n;
                    if (jjcVar2 != null) {
                        float i = Utilities.i(hl.y1(motionEvent.getX(), rectF3.left + hl.M(11.33f), rectF3.right - hl.M(11.33f)), this.w, this.s);
                        this.c0 = i;
                        jjcVar2.p0((long) (i * this.n.U()), false);
                    }
                    invalidate();
                }
                this.h.t(hl.h0(Math.round(Math.max(1.0f, (this.w - this.s) * this.r)), false, false), false, true);
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.W) {
                    setPlaying(!g());
                } else if (this.U && this.x) {
                    jjc jjcVar3 = this.n;
                    if (jjcVar3 != null) {
                        jjcVar3.p0((long) (this.s * jjcVar3.U()), false);
                    }
                    setPlaying(true);
                } else if (this.V && this.x) {
                    jjc jjcVar4 = this.n;
                    if (jjcVar4 != null) {
                        jjcVar4.p0(Math.max((long) (this.s * jjcVar4.U()), ((long) (this.w * this.n.U())) - 1500), false);
                    }
                    setPlaying(true);
                } else if (this.a0 && !g()) {
                    setPlaying(true);
                }
                this.W = false;
                this.U = false;
                this.V = false;
                this.a0 = false;
            }
            return this.W || this.U || this.V || this.a0 || super.dispatchTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (this.S0 != null || this.W0) {
            if (actionMasked != 0) {
                return this.b1;
            }
        } else if (actionMasked == 0) {
            RectF rectF4 = this.g0;
            if (y >= rectF4.top - hl.M(10.0f) && y <= rectF4.bottom + hl.M(10.0f) && x >= rectF4.left - hl.M(8.0f) && x <= rectF4.right + hl.M(8.0f)) {
                this.a1 = x;
                this.c1 = false;
                this.d1 = -1;
                float M = hl.M(10.0f) / 2.0f;
                float f = this.B0 - M;
                float f2 = this.C0 + M;
                float abs = Math.abs(x - f);
                float abs2 = Math.abs(x - f2);
                if (Math.min(abs, abs2) >= hl.M(22.0f) || this.F0.contains(x, y)) {
                    this.W = true;
                } else {
                    int i2 = abs <= abs2 ? 0 : 1;
                    this.d1 = i2;
                    this.e1 = x - (i2 == 0 ? this.B0 : this.C0);
                    this.p0 = true;
                    this.f1 = g();
                    setPlaying(false);
                    k99 k99Var = this.e0;
                    if (k99Var != null) {
                        ((ix1) k99Var).a(true);
                    }
                    try {
                        performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                this.b1 = true;
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                invalidate();
                return true;
            }
        } else if (actionMasked == 2) {
            if (this.b1) {
                float max = Math.max(1.0f, this.E0 - this.D0);
                if (this.p0) {
                    float max2 = Math.max(1.0f / Math.max(1.0f, this.r), hl.M(40.0f) / max);
                    float f3 = x - this.e1;
                    if (this.d1 == 0) {
                        this.s = Utilities.i(((f3 + hl.M(4.0f)) - this.D0) / max, this.w - max2, 0.0f);
                    } else {
                        this.w = Utilities.i(((f3 - hl.M(4.0f)) - this.D0) / max, 1.0f, this.s + max2);
                    }
                    i(true);
                    invalidate();
                    return true;
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                if (!this.c1 && Math.abs(x - this.a1) > scaledTouchSlop) {
                    this.W = false;
                    this.c1 = true;
                    this.a0 = true;
                    this.b0 = g();
                    jjc jjcVar5 = this.n;
                    if (jjcVar5 != null) {
                        jjcVar5.t0(false);
                    }
                }
                if (this.c1) {
                    this.c0 = Utilities.i((x - this.D0) / max, this.w, this.s);
                    jjc jjcVar6 = this.n;
                    if (jjcVar6 != null && jjcVar6.U() > 0) {
                        this.n.p0((long) (this.c0 * r13.U()), false);
                    }
                    this.x = true;
                    invalidate();
                    return true;
                }
            }
        } else {
            if (actionMasked != 1 && actionMasked != 3) {
                return this.b1;
            }
            if (this.b1) {
                if (this.p0) {
                    this.p0 = false;
                    jjc jjcVar7 = this.n;
                    if (jjcVar7 != null && jjcVar7.U() > 0) {
                        this.n.p0((long) (this.s * r13.U()), false);
                    }
                    if (this.f1) {
                        setPlaying(true);
                    }
                    k99 k99Var2 = this.e0;
                    if (k99Var2 != null) {
                        ((ix1) k99Var2).a(false);
                    }
                } else if (this.c1) {
                    this.a0 = false;
                    if (this.b0 && (jjcVar = this.n) != null) {
                        jjcVar.t0(true);
                        j99 j99Var = this.y;
                        hl.r(j99Var);
                        hl.e3(j99Var, 16L);
                    }
                } else if (actionMasked == 1) {
                    setPlaying(!g());
                }
                i(true);
                this.b1 = false;
                this.c1 = false;
                this.W = false;
                invalidate();
                return true;
            }
        }
    }

    public final boolean e(int i) {
        int v0 = xrb.v0(xrb.Pe, this.a);
        return (Color.blue(i) + ((Color.green(i) * 6) + (Color.red(i) * 3))) / 10 > ((Color.blue(v0) + ((Color.green(v0) * 6) + (Color.red(v0) * 3))) / 10) + 40;
    }

    public final boolean f() {
        return hl.B(xrb.v0(xrb.d6, this.a)) < 0.5f;
    }

    public final boolean g() {
        jjc jjcVar = this.n;
        return jjcVar != null && jjcVar.c0();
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
        jjc jjcVar = this.n;
        if (jjcVar == null) {
            return 0L;
        }
        return jjcVar.U();
    }

    public double getNewDuration() {
        return ((this.w - this.s) * getDuration()) / 1000.0d;
    }

    public String getTrimBubbleText() {
        return hl.h0((int) Math.floor(this.s * r0), false, false) + " - " + hl.h0(Math.round(this.r * this.w), false, false);
    }

    public float getTrimHandleX() {
        float M = hl.M(10.0f);
        if (this.d1 != 1) {
            return this.B0 - (M / 2.0f);
        }
        return (M / 2.0f) + this.C0;
    }

    public float getTrimProgress() {
        return this.m0.c;
    }

    public float getTrimWindowCenterX() {
        return this.q0;
    }

    public float getTrimWindowTop() {
        return this.r0;
    }

    public final float h() {
        int i = this.M0;
        int i2 = i ^ (i << 13);
        int i3 = i2 ^ (i2 >>> 17);
        this.M0 = i3 ^ (i3 << 5);
        return (r0 >>> 8) / 1.6777216E7f;
    }

    public final void i(boolean z) {
        int round;
        if (this.d0) {
            if (this.n == null || (!g() && (!this.x || this.f == null || this.n.S() <= (this.s * this.n.U()) + 30.0f || this.n.S() >= (this.w * this.n.U()) - 60.0f))) {
                round = Math.round(Math.max(1.0f, (this.w - this.s) * this.r));
            } else {
                round = (int) Math.floor(Math.max(0.0f, this.n.S() - (this.s * this.n.U())) / 1000.0f);
            }
            boolean z2 = false;
            String h0 = hl.h0(round, false, false);
            if (z && !xd6.a0) {
                z2 = true;
            }
            this.h.t(h0, z2, true);
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float M = hl.M(32.0f);
        this.E.set(0.0f, (getHeight() - M) / 2.0f, getWidth(), (getHeight() + M) / 2.0f);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        float M = hl.M(32.0f);
        this.E.set(0.0f, (getMeasuredHeight() - M) / 2.0f, getMeasuredWidth(), (getMeasuredHeight() + M) / 2.0f);
    }

    public void setAllowDraw(boolean z) {
        this.R = -1.0f;
        if (this.S != z) {
            this.S = z;
            invalidate();
        }
    }

    public void setNewContentAlpha(float f) {
        if (this.s0 != f) {
            this.s0 = f;
            invalidate();
        }
    }

    public void setNewStyle(boolean z) {
        if (this.d0 == z) {
            return;
        }
        this.d0 = z;
        if (z) {
            float M = hl.M(14.0f);
            hn hnVar = this.h;
            hnVar.w(M);
            hnVar.x(hl.o());
            hnVar.n(0.35f, 260L, v43.h);
            this.f.h = 260.0f;
        }
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.k0;
        paint.setStyle(style);
        paint.setStrokeWidth(hl.M(2.0f));
        Paint paint2 = this.l0;
        paint2.setStyle(style);
        paint2.setStrokeWidth(hl.M(1.5f));
        paint2.setColor(-1);
        invalidate();
    }

    public void setNewStyleDelegate(k99 k99Var) {
        this.e0 = k99Var;
    }

    public void setPlaying(boolean z) {
        if (this.T) {
            z = false;
        }
        if (this.n != null) {
            float S = r0.S() / this.n.U();
            if (S < this.s || S > this.w || (this.d0 && z && this.n.S() >= ((long) (this.w * this.n.U())) - 60)) {
                this.n.p0((long) (this.s * r0.U()), false);
            }
            this.n.t0(z);
        }
        this.f.a(z, true);
        if (this.d0) {
            if (z) {
                this.x = true;
            }
            i(true);
        }
        j99 j99Var = this.y;
        hl.r(j99Var);
        if (z) {
            hl.e3(j99Var, 16L);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.h == drawable || this.f == drawable || super.verifyDrawable(drawable);
    }
}
