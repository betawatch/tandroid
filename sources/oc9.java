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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class oc9 extends View {
    public final um A0;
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
    public final s2b H0;
    public final RectF I;
    public final s2b I0;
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
    public final um O;
    public float[] O0;
    public final um P;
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
    public jy1 V0;
    public boolean W;
    public boolean W0;
    public final Paint X0;
    public boolean Y0;
    public boolean Z0;
    public final hvb a;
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
    public nc9 e0;
    public float e1;
    public final zl8 f;
    public final RectF f0;
    public boolean f1;
    public final RectF g0;
    public final un h;
    public final RectF h0;
    public final Paint i0;
    public final Paint j0;
    public final Paint k0;
    public final Paint l0;
    public final um m0;
    public bnc n;
    public final um n0;
    public final um o0;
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
    public final l79 y;
    public final um y0;
    public final um z0;

    public oc9(Context context, hvb hvbVar) {
        super(context);
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.s = 0.0f;
        this.w = 1.0f;
        this.x = false;
        this.y = new l79(this, (byte) 9);
        this.E = new RectF();
        this.F = new RectF();
        this.G = new RectF();
        this.H = new Path();
        this.I = new RectF();
        this.J = new RectF();
        this.K = new RectF();
        this.N = new Path();
        j63 j63Var = j63.h;
        this.O = new um(this, 0L, 340L, j63Var);
        this.P = new um(this, 0L, 340L, j63Var);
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
        this.m0 = new um(this, 0L, 340L, j63Var);
        this.n0 = new um(this, 0L, 220L, j63Var);
        this.o0 = new um(this, 0L, 260L, j63Var);
        this.s0 = 1.0f;
        this.t0 = new Path();
        this.u0 = new Path();
        this.w0 = new Paint(1);
        this.x0 = new float[8];
        this.y0 = new um(this, 0L, 160L, j63.g);
        this.z0 = new um(this, 0L, 260L, j63Var);
        this.A0 = new um(this, 0L, 200L, j63Var);
        this.F0 = new RectF();
        new Paint(1);
        this.G0 = new float[0];
        this.H0 = new s2b(2400);
        this.I0 = new s2b(2200);
        this.J0 = new int[6];
        this.K0 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 6, 0);
        this.L0 = new Paint(1);
        this.M0 = 625341585;
        this.N0 = new float[0];
        this.O0 = new float[0];
        this.P0 = -1;
        this.X0 = new Paint(2);
        this.d1 = -1;
        this.a = hvbVar;
        zl8 zl8Var = new zl8(12);
        this.f = zl8Var;
        zl8Var.f = this;
        zl8Var.setCallback(this);
        un unVar = new un(false, false, false);
        this.h = unVar;
        unVar.n(0.5f, 200L, j63Var);
        unVar.setCallback(this);
        unVar.w(pl.M(12.0f));
        unVar.x(pl.o());
        unVar.N = pl.q.x;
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
        un unVar;
        zl8 zl8Var;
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
        int i3 = lvb.bg;
        hvb hvbVar = this.a;
        int v0 = lvb.v0(i3, hvbVar);
        Paint paint5 = this.b;
        paint5.setColor(v0);
        int v02 = lvb.v0(lvb.cg, hvbVar);
        Paint paint6 = this.c;
        paint6.setColor(v02);
        int i4 = lvb.Zf;
        int v03 = lvb.v0(i4, hvbVar);
        un unVar2 = this.h;
        unVar2.u(v03);
        int v04 = lvb.v0(lvb.Xf, hvbVar);
        zl8 zl8Var2 = this.f;
        zl8Var2.a.setColor(v04);
        int v05 = lvb.v0(lvb.Yf, hvbVar);
        Paint paint7 = this.d;
        paint7.setColor(v05);
        int v06 = lvb.v0(i4, hvbVar);
        Paint paint8 = this.e;
        paint8.setColor(v06);
        int T1 = (int) pl.T1(rectF.left + pl.M(11.33f), rectF.right - pl.M(11.33f), Utilities.l(this.s));
        int T12 = (int) pl.T1(rectF.left + pl.M(11.33f), rectF.right - pl.M(11.33f), Utilities.l(this.w));
        int measuredWidth = getMeasuredWidth() - pl.M(27.0f);
        if (this.L == measuredWidth) {
            paint = paint6;
            paint2 = paint5;
            unVar = unVar2;
            zl8Var = zl8Var2;
            paint3 = paint8;
        } else {
            int M = measuredWidth / pl.M(3.0f);
            int M2 = pl.M(2.0f);
            int M3 = pl.M(12.0f);
            paint = paint6;
            byte b4 = Byte.MAX_VALUE;
            paint2 = paint5;
            byte b5 = Byte.MIN_VALUE;
            unVar = unVar2;
            int i5 = 0;
            while (true) {
                zl8Var = zl8Var2;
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
                zl8Var2 = zl8Var;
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
                float W1 = pl.W1(Utilities.l((b2 - b) / (b5 - b)), M2, M3);
                float M4 = pl.M(3.0f) * i6;
                RectF rectF2 = pl.P;
                rectF2.set(M4, (-W1) / 2.0f, pl.M(2.0f) + M4, W1 / 2.0f);
                this.N.addRoundRect(rectF2, pl.M(1.0f), pl.M(1.0f), Path.Direction.CW);
                i6++;
                b4 = b;
                M2 = M2;
                M3 = M3;
            }
            this.L = measuredWidth;
        }
        canvas.save();
        this.H.rewind();
        this.H.addRoundRect(rectF, pl.M(8.0f), pl.M(8.0f), Path.Direction.CW);
        canvas.clipPath(this.H);
        Paint paint9 = paint;
        canvas.drawRect(rectF.left, rectF.top, T1 - pl.M(1.33f), rectF.bottom, paint9);
        canvas.drawRect(pl.M(1.33f) + T12, rectF.top, rectF.right, rectF.bottom, paint9);
        canvas.save();
        canvas.translate(rectF.left + pl.M(14.0f), rectF.centerY());
        int i7 = lvb.Yf;
        paint7.setColor(lvb.p1(0.3f, lvb.v0(i7, hvbVar)));
        canvas.drawPath(this.N, paint7);
        canvas.restore();
        float f2 = T1;
        float f3 = T12;
        canvas.drawRect(f2, rectF.top, f3, rectF.bottom, paint2);
        if (this.a0) {
            i2 = this.c0;
        } else {
            i2 = Utilities.i(this.n != null ? r3.S() / this.n.U() : 1.0f, this.w, this.s);
        }
        float i8 = Utilities.i(pl.T1(rectF.left + pl.M(13.0f), rectF.right - pl.M(14.0f), i2), f3, f2);
        if (i8 < f3) {
            canvas.save();
            canvas.clipRect(i8, rectF.top, f3, rectF.bottom);
            canvas.translate(rectF.left + pl.M(14.0f), rectF.centerY());
            if (!this.x || i2 >= this.s || this.a0) {
                paint7.setColor(lvb.v0(i7, hvbVar));
            } else {
                paint7.setColor(lvb.v0(lvb.Zf, hvbVar));
            }
            canvas.drawPath(this.N, paint7);
            canvas.restore();
        }
        if (i8 > f2) {
            canvas.save();
            canvas.clipRect(f2, rectF.top, i8, rectF.bottom);
            canvas.translate(rectF.left + pl.M(14.0f), rectF.centerY());
            if (g() || this.x || this.a0) {
                paint7.setColor(lvb.v0(lvb.Zf, hvbVar));
            } else {
                paint7.setColor(lvb.v0(i7, hvbVar));
            }
            canvas.drawPath(this.N, paint7);
            canvas.restore();
        }
        float M5 = T1 - pl.M(7.0f);
        float centerY = rectF.centerY() - pl.M(5.33f);
        float M6 = T1 - pl.M(5.33f);
        float centerY2 = rectF.centerY() + pl.M(5.33f);
        RectF rectF3 = this.G;
        rectF3.set(M5, centerY, M6, centerY2);
        Paint paint10 = paint3;
        canvas.drawRoundRect(rectF3, rectF3.width() / 2.0f, rectF3.width() / 2.0f, paint10);
        rectF3.set(pl.M(5.33f) + T12, rectF.centerY() - pl.M(5.33f), pl.M(7.0f) + T12, rectF.centerY() + pl.M(5.33f));
        canvas.drawRoundRect(rectF3, rectF3.width() / 2.0f, rectF3.width() / 2.0f, paint10);
        this.J.set(T1 - pl.M(24.0f), 0.0f, pl.M(6.0f) + T1, getHeight());
        this.K.set(T12 - pl.M(6.0f), 0.0f, pl.M(24.0f) + T12, getHeight());
        float d = this.P.d(!this.a0);
        if (d > 0.0f) {
            float c = (int) (unVar.c() + pl.M(30.0f));
            float d2 = this.O.d(c <= ((float) ((T12 - T1) - pl.M(8.0f))));
            float T13 = pl.T1(pl.M(24.0f), c, d2);
            float f4 = T1 + T12;
            float f5 = (f4 - T13) / 2.0f;
            float M7 = pl.M(20.0f) / 2.0f;
            float centerY3 = rectF.centerY() - M7;
            float f6 = (f4 + T13) / 2.0f;
            float centerY4 = rectF.centerY() + M7;
            RectF rectF4 = this.F;
            rectF4.set(f5, centerY3, f6, centerY4);
            int alpha = paint9.getAlpha();
            paint9.setAlpha((int) (alpha * d));
            canvas.drawRoundRect(rectF4, rectF4.height() / 2.0f, rectF4.height() / 2.0f, paint9);
            paint9.setAlpha(alpha);
            RectF rectF5 = this.I;
            rectF5.set(rectF4);
            rectF5.inset(-pl.M(6.0f), -pl.M(6.0f));
            canvas.save();
            int M8 = pl.M(12.0f);
            canvas.translate(pl.T1(rectF4.centerX() - (M8 / 2.0f), rectF4.left + pl.M(6.0f), d2), rectF4.centerY());
            zl8 zl8Var3 = zl8Var;
            zl8Var3.setBounds(0, (-M8) / 2, M8, M8 / 2);
            zl8Var3.g = (int) (d * 255.0f);
            zl8Var3.draw(canvas);
            canvas.restore();
            if (d2 > 0.0f) {
                canvas.save();
                canvas.translate(rectF4.left + pl.M(21.66f), rectF4.centerY() - pl.M(1.0f));
                un unVar3 = unVar;
                unVar3.setBounds(-1, -1, 1, 1);
                unVar3.C = (int) (d2 * 255.0f * d);
                unVar3.draw(canvas);
                canvas.restore();
            }
        }
        canvas.restore();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x061b A[EDGE_INSN: B:132:0x061b->B:133:0x061b BREAK  A[LOOP:0: B:73:0x042f->B:109:0x0606], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0661 A[LOOP:2: B:134:0x0658->B:136:0x0661, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0668 A[EDGE_INSN: B:137:0x0668->B:138:0x0668 BREAK  A[LOOP:2: B:134:0x0658->B:136:0x0661], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0677  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x08fe  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x094f  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x09ce  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0a02  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0a0c  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0adb  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0aeb  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0b18  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0add  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x09e4  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0920  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x043a  */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v34 */
    /* JADX WARN: Type inference failed for: r10v76 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas, RectF rectF, float f) {
        Paint paint;
        int i;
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
        float e;
        RectF rectF2;
        float f6;
        float f7;
        int i3;
        boolean z;
        float f8;
        s2b s2bVar;
        float pow;
        int i4;
        int[] iArr;
        float f9;
        int i5;
        RectF rectF3;
        boolean z2;
        float f10;
        float f11;
        Paint paint2;
        Canvas canvas2;
        int i6;
        int i7;
        float f12;
        char c;
        int i8;
        int i9;
        float d;
        float[] fArr2;
        float f13;
        float f14;
        Paint paint3;
        int i10;
        float f15;
        float f16;
        int i11;
        float f17;
        float[] fArr3;
        int i12;
        float f18;
        float f19;
        float f20;
        int i13;
        int i14;
        boolean z3;
        float f21;
        float f22;
        float max;
        float l;
        AnimatorSet animatorSet;
        if (this.W0) {
            return;
        }
        byte b4 = 8;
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
            Paint paint4 = this.X0;
            paint4.setAlpha(rt7.d4);
            canvas.drawBitmap(this.S0, 0.0f, 0.0f, paint4);
            canvas.restore();
            s2b s2bVar2 = this.I0;
            s2bVar2.b(canvas, 1.0f);
            int i15 = this.T0;
            int min2 = i15 - Math.min(i15, s2bVar2.E);
            int i16 = this.T0;
            float f25 = i16 == 0 ? 1.0f : min2 / i16;
            jy1 jy1Var = this.V0;
            if (jy1Var != null) {
                ChatActivityEnterView chatActivityEnterView = jy1Var.a;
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
            if ((uptimeMillis <= 1.0f || s2bVar2.E > 0) && uptimeMillis <= 1.6f) {
                postInvalidateOnAnimation();
                return;
            }
            s2bVar2.a();
            this.S0.recycle();
            this.S0 = null;
            this.V0 = null;
            this.W0 = true;
            if (jy1Var != null) {
                pl.e3(new l79(jy1Var, b4));
                return;
            }
            return;
        }
        int v0 = lvb.v0(lvb.Pe, this.a);
        int argb = Color.argb(rt7.d4, Math.max(0, Color.red(v0) - 17), Math.max(0, Color.green(v0) - 18), Math.max(0, Color.blue(v0) - 18));
        int f26 = mo2.f(0.46f, v0, -1);
        boolean z4 = this.p0;
        um umVar = this.m0;
        umVar.d(z4);
        float d2 = this.n0.d(this.W);
        boolean z5 = true;
        float d3 = this.A0.d(this.p0);
        float l3 = Utilities.l(f);
        float f27 = 0.0f;
        float min3 = Math.min(rectF.height(), pl.M(32.0f));
        float f28 = rectF.left;
        float f29 = 0.55f;
        float f30 = min3 / 2.0f;
        float centerY = rectF.centerY() - f30;
        float f31 = 2.0f;
        float f32 = rectF.right;
        float centerY2 = rectF.centerY() + f30;
        RectF rectF4 = this.g0;
        rectF4.set(f28, centerY, f32, centerY2);
        float centerY3 = rectF4.centerY();
        float T1 = pl.T1(f30, Math.min(pl.M(9.0f), f30), Utilities.l((l3 - 0.4f) / 0.6f));
        float l4 = Utilities.l((l3 - 0.35f) / 0.65f) * this.s0;
        float M = pl.M(10.0f);
        this.D0 = rectF4.left + M + pl.M(4.0f);
        float M2 = (rectF4.right - M) - pl.M(4.0f);
        this.E0 = M2;
        float max2 = Math.max(1.0f, M2 - this.D0);
        float M3 = ((this.s * max2) + this.D0) - pl.M(4.0f);
        float M4 = pl.M(4.0f) + (this.w * max2) + this.D0;
        this.B0 = M3;
        this.C0 = M4;
        this.q0 = (M3 + M4) / 2.0f;
        this.r0 = rectF4.top;
        float f33 = M3 - M;
        float f34 = M4 + M;
        int p1 = lvb.p1(this.s0, v0);
        Paint paint5 = this.i0;
        paint5.setColor(p1);
        float f35 = rectF4.top;
        float f36 = rectF4.bottom;
        RectF rectF5 = this.h0;
        rectF5.set(f33, f35, f34, f36);
        canvas.drawRoundRect(rectF5, T1, T1, paint5);
        float f37 = d3;
        if (l4 <= 0.0f) {
            this.R0 = 0L;
            return;
        }
        long uptimeMillis2 = SystemClock.uptimeMillis();
        long j = this.R0;
        if (j == 0) {
            paint = paint5;
            i = argb;
            min = 16.0f;
        } else {
            paint = paint5;
            i = argb;
            min = Math.min(64L, uptimeMillis2 - j);
        }
        this.R0 = uptimeMillis2;
        int max3 = Math.max(12, (int) (max2 / pl.M(4.0f)));
        int i17 = this.P0;
        float[][] fArr4 = this.K0;
        if (max3 == i17) {
            f2 = 0.5f;
            if (this.Q0 == this.M) {
                f3 = T1;
                f4 = min;
                float f38 = max3;
                float f39 = max2 / f38;
                float min4 = Math.min(pl.M(2.0f), f39 * f2);
                float M5 = pl.M(2.0f);
                float M6 = pl.M(13.0f);
                if (this.a0) {
                    bnc bncVar = this.n;
                    if (bncVar == null || bncVar.U() <= 0) {
                        fArr = fArr4;
                        f5 = this.s;
                    } else if (g() || this.x) {
                        fArr = fArr4;
                        f5 = Utilities.i(this.n.S() / this.n.U(), this.w, this.s);
                    } else {
                        f5 = this.s;
                    }
                    float f40 = f5;
                    e = this.o0.e(false, (!g() || this.x || this.a0) ? 1.0f : 0.0f);
                    un unVar = this.h;
                    float M7 = pl.M(33.0f) + unVar.c();
                    float f41 = M4 - M3;
                    float d4 = this.z0.d(M7 <= f41 - ((float) pl.M(8.0f)));
                    float T12 = pl.T1(pl.M(24.0f), M7, d4);
                    float M8 = pl.M(22.0f);
                    float f42 = this.q0;
                    float f43 = T12 / 2.0f;
                    float f44 = M8 / 2.0f;
                    rectF2 = this.F0;
                    rectF2.set(f42 - f43, centerY3 - f44, f42 + f43, centerY3 + f44);
                    canvas.save();
                    f6 = f4 / 250.0f;
                    f7 = f4 / 300.0f;
                    i3 = 0;
                    z = false;
                    boolean z6 = false;
                    while (true) {
                        f8 = f7;
                        s2bVar = this.H0;
                        if (i3 >= max3) {
                            break;
                        }
                        float f45 = f6;
                        float f46 = i3;
                        float f47 = (f46 + f2) / f38;
                        float f48 = (f47 < this.s || f47 > this.w) ? 1.0f : f27;
                        RectF rectF6 = rectF2;
                        float f49 = this.O0[i3];
                        if (f49 != f48) {
                            f20 = f49;
                            f49 = f48 > f49 ? Math.min(f48, f20 + f45) : Math.max(f48, f20 - f8);
                            f19 = f48;
                            this.O0[i3] = f49;
                            z6 = true;
                        } else {
                            f19 = f48;
                            f20 = f49;
                        }
                        int i18 = (f19 > f27 ? 1 : (f19 == f27 ? 0 : -1));
                        if (i18 > 0) {
                            z = true;
                        }
                        if (f20 <= f27 && f49 > f27) {
                            d(i3);
                            if (i18 > 0) {
                                i13 = i18;
                                float T13 = pl.T1(M5, M6, this.N0[i3]);
                                i14 = i3;
                                float f50 = (f39 / f31) + (f46 * f39) + this.D0;
                                float f51 = f47 < (this.s + this.w) / f31 ? -1.0f : 1.0f;
                                int round = Math.round((this.N0[i14] * 44.0f) + 16.0f);
                                z3 = z;
                                s2bVar.e(f());
                                s2bVar.b = s2b.l(v0, f());
                                int i19 = 0;
                                while (i19 < round) {
                                    int i20 = round;
                                    float d5 = s2bVar.d() - f2;
                                    float d6 = ((s2bVar.d() - f2) * f39 * 1.1f) + f50;
                                    int i21 = i19;
                                    float x = a10.x(d5, T13, 1.05f, centerY3);
                                    float d7 = (s2bVar.d() + 0.3f) * pl.M(13.0f) * f51;
                                    s2b s2bVar3 = this.H0;
                                    s2bVar3.h(d6, x, ((s2bVar3.d() * 0.8f) + 0.4f) * d7, (d5 * pl.M(8.0f)) + ((-pl.M(5.0f)) - (s2bVar.d() * pl.M(17.0f))), (s2bVar.d() * 0.45f) + f29, s2bVar.d() * 0.05f);
                                    i19 = i21 + 1;
                                    round = i20;
                                    T13 = T13;
                                }
                                if (f49 < 1.0f) {
                                    f21 = e;
                                } else {
                                    float T14 = pl.T1(M5, M6, this.N0[i14]);
                                    float y = cq1.y(f39, min4, f31, (f46 * f39) + this.D0);
                                    int f52 = (f47 > f40 || f47 < this.s) ? f26 : mo2.f(e, f26, -1);
                                    if (i13 > 0) {
                                        float interpolation = j63.g.getInterpolation(f49);
                                        float f53 = f29;
                                        f21 = e;
                                        float T15 = pl.T1(1.0f, f53, interpolation);
                                        float f54 = 1.0f - interpolation;
                                        l = f54 * f54;
                                        f22 = f27;
                                        max = T15;
                                    } else {
                                        f21 = e;
                                        float f55 = 1.0f - f49;
                                        float f56 = f55 - 1.0f;
                                        f22 = f27;
                                        max = Math.max(f22, (1.4f * f56 * f56) + (2.4f * f56 * f56 * f56) + 1.0f);
                                        l = Utilities.l(f55 * 2.5f);
                                    }
                                    if (l > f22 && max > f22) {
                                        float max4 = Math.max(min4, T14 * max);
                                        int p12 = lvb.p1(l * l4, f52);
                                        Paint paint6 = this.j0;
                                        paint6.setColor(p12);
                                        float f57 = max4 / 2.0f;
                                        rectF5.set(y, centerY3 - f57, y + min4, f57 + centerY3);
                                        float f58 = min4 / 2.0f;
                                        canvas.drawRoundRect(rectF5, f58, f58, paint6);
                                    }
                                }
                                i3 = i14 + 1;
                                e = f21;
                                f7 = f8;
                                f6 = f45;
                                rectF2 = rectF6;
                                z = z3;
                                f31 = 2.0f;
                                f27 = 0.0f;
                                f29 = 0.55f;
                            }
                        }
                        i13 = i18;
                        i14 = i3;
                        z3 = z;
                        if (f49 < 1.0f) {
                        }
                        i3 = i14 + 1;
                        e = f21;
                        f7 = f8;
                        f6 = f45;
                        rectF2 = rectF6;
                        z = z3;
                        f31 = 2.0f;
                        f27 = 0.0f;
                        f29 = 0.55f;
                    }
                    RectF rectF7 = rectF2;
                    canvas.restore();
                    float f59 = f4 / 1000.0f;
                    pow = (float) Math.pow(0.2d, f59);
                    float M9 = pl.M(70.0f);
                    float M10 = pl.M(9.0f);
                    float f60 = 1.2f;
                    float M11 = f30 - pl.M(1.2f);
                    float M12 = pl.M(1.7f);
                    boolean z7 = z;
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
                        float f61 = this.O0[i5];
                        if (f61 <= 0.0f) {
                            i10 = i5;
                            paint3 = paint7;
                            f15 = M9;
                            f16 = min4;
                            i11 = max3;
                        } else {
                            paint3 = paint7;
                            float f62 = i5;
                            float f63 = (f62 + f2) / f38;
                            i10 = i5;
                            boolean z8 = f63 >= this.s && f63 <= this.w;
                            float T16 = pl.T1(M5, M6, this.N0[i10]);
                            float f64 = (f39 / 2.0f) + (f62 * f39) + this.D0;
                            float l5 = Utilities.l((f63 < (this.s + this.w) / 2.0f ? f33 - f64 : f64 - f34) / pl.M(52.0f));
                            f15 = M9;
                            float f65 = 1.0f - (l5 * 0.35f);
                            f16 = min4;
                            int max5 = Math.max(3, Math.min(18, Math.round((this.N0[i10] * 13.0f * f65) + 5.0f)));
                            float interpolation2 = (z8 ? j63.j : j63.g).getInterpolation(f61);
                            boolean z9 = f61 >= 1.0f;
                            i11 = max3;
                            int i22 = 0;
                            while (i22 < max5) {
                                int i23 = ((i10 * 18) + i22) * 10;
                                int i24 = max5;
                                float[] fArr5 = this.G0;
                                int i25 = i23 + 4;
                                float f66 = fArr5[i25] + f59;
                                fArr5[i25] = f66;
                                int i26 = i23 + 5;
                                if (f66 >= fArr5[i26]) {
                                    int i27 = i23 + 6;
                                    boolean isNaN = Float.isNaN(fArr5[i27]);
                                    fArr3 = fArr5;
                                    i12 = i22;
                                    f18 = M5;
                                    fArr3[i27] = wub.A(l5, pl.M(10.0f), f16 + pl.M(1.0f), h() - f2);
                                    int i28 = i23 + 7;
                                    fArr3[i28] = wub.A(l5, 0.6f, 1.0f, (h() - f2) * T16);
                                    if (isNaN) {
                                        fArr3[i23] = (h() - f2) * f16;
                                        fArr3[i23 + 1] = fArr3[i23 + 9] * T16;
                                        f17 = l5;
                                    } else {
                                        fArr3[i23] = ((h() - f2) * pl.M(2.0f)) + fArr3[i27];
                                        f17 = l5;
                                        fArr3[i23 + 1] = ((h() - f2) * pl.M(2.0f)) + fArr3[i28];
                                    }
                                    fArr3[i23 + 2] = (h() - f2) * pl.M(6.0f);
                                    fArr3[i23 + 3] = (h() - f2) * pl.M(6.0f);
                                    fArr3[i26] = (h() * 1.3f) + 0.7f;
                                    fArr3[i25] = isNaN ? h() * fArr3[i26] * f2 : 0.0f;
                                    fArr3[i23 + 8] = ((h() * 0.45f) + 0.2f) * f65;
                                } else {
                                    f17 = l5;
                                    fArr3 = fArr5;
                                    i12 = i22;
                                    f18 = M5;
                                }
                                int i29 = i23 + 2;
                                fArr3[i29] = ((((fArr3[i23 + 6] - fArr3[i23]) * 3.2f) + ((h() - f2) * f15)) * f59) + fArr3[i29];
                                int i30 = i23 + 3;
                                int i31 = i23 + 1;
                                fArr3[i30] = ((((fArr3[i23 + 7] - fArr3[i31]) * 3.2f) + ((h() - f2) * f15)) * f59) + fArr3[i30];
                                float f67 = -M10;
                                fArr3[i29] = Utilities.i(fArr3[i29] * f9, M10, f67);
                                fArr3[i30] = Utilities.i(fArr3[i30] * f9, M10, f67);
                                fArr3[i23] = (fArr3[i29] * f59) + fArr3[i23];
                                fArr3[i31] = Utilities.i((fArr3[i30] * f59) + fArr3[i31], M11, -M11);
                                float f68 = M10;
                                float sin2 = fArr3[i23 + 8] * ((float) Math.sin(Utilities.l(fArr3[i25] / fArr3[i26]) * 3.141592653589793d));
                                float T17 = pl.T1(f64, fArr3[i23] + f64, interpolation2);
                                float T18 = pl.T1((fArr3[i23 + 9] * T16) + centerY3, fArr3[i31] + centerY3, interpolation2);
                                if (z9) {
                                    float f69 = sin2 * l4;
                                    if (f69 >= 0.02f) {
                                        int min5 = Math.min(5, (int) ((f69 * 6.0f) / 0.6f));
                                        int i32 = iArr[min5];
                                        float[] fArr6 = fArr[min5];
                                        fArr6[i32] = T17;
                                        fArr6[i32 + 1] = T18;
                                        iArr[min5] = i32 + 2;
                                    }
                                }
                                i22 = i12 + 1;
                                M10 = f68;
                                max5 = i24;
                                l5 = f17;
                                M5 = f18;
                            }
                        }
                        i5 = i10 + 1;
                        M10 = M10;
                        paint7 = paint3;
                        M9 = f15;
                        max3 = i11;
                        min4 = f16;
                        M5 = M5;
                    }
                    Paint paint8 = paint7;
                    canvas.save();
                    canvas.clipRect(rectF4);
                    if (Build.VERSION.SDK_INT >= 26) {
                        canvas.clipOutRect(f33 + pl.M(2.0f), rectF4.top, f34 - pl.M(2.0f), rectF4.bottom);
                        rectF3 = rectF4;
                        canvas2 = canvas;
                        z2 = false;
                        f10 = l4;
                        f11 = f33;
                        paint2 = paint8;
                    } else {
                        rectF3 = rectF4;
                        z2 = false;
                        f10 = l4;
                        f11 = f33;
                        paint2 = paint8;
                        canvas2 = canvas;
                        canvas2.clipRect(f33 + pl.M(2.0f), rectF4.top, f34 - pl.M(2.0f), rectF4.bottom, Region.Op.DIFFERENCE);
                    }
                    boolean f70 = f();
                    i6 = z2 ? 1 : 0;
                    while (i6 < 6) {
                        if (iArr[i6] != 0) {
                            float f71 = ((i6 + f2) / 6.0f) * 0.6f;
                            if (f70) {
                                int[] l6 = s2b.l(v0, z5);
                                paint2.setColor(lvb.p1(Math.min(1.0f, f71 * 1.6f), l6[i6 % l6.length]));
                                paint2.setStrokeWidth(M12 * 0.8f);
                            } else {
                                int[] l7 = s2b.l(v0, z2);
                                paint2.setColor(lvb.p1(Math.min(1.0f, f71 * 1.6f), i6 >= 4 ? l7[6] : (i6 & 1) == 0 ? l7[1] : l7[3]));
                                paint2.setStrokeWidth(Math.max(1.0f, pl.M(1.0f)));
                            }
                            canvas2.drawPoints(fArr[i6], z2 ? 1 : 0, iArr[i6], paint2);
                        }
                        i6++;
                        z5 = true;
                    }
                    canvas2.restore();
                    canvas2.save();
                    i7 = Build.VERSION.SDK_INT;
                    float f72 = rectF3.top;
                    if (i7 >= 26) {
                        canvas2.clipOutRect(f11, f72 - pl.M(40.0f), f34, rectF3.bottom + pl.M(40.0f));
                        f12 = f11;
                        c = 4;
                    } else {
                        f12 = f11;
                        c = 4;
                        canvas2.clipRect(f12, f72 - pl.M(40.0f), f34, pl.M(40.0f) + rectF3.bottom, Region.Op.DIFFERENCE);
                    }
                    if (s2bVar.b(canvas2, f10)) {
                        z6 = true;
                    }
                    canvas2.restore();
                    i8 = z2 ? 1 : 0;
                    i9 = 2;
                    ?? r10 = z2;
                    while (i8 < i9) {
                        float f73 = i8 == 0 ? f12 : M4;
                        float f74 = f73 + M;
                        int i33 = r10;
                        while (true) {
                            fArr2 = this.x0;
                            if (i33 >= 8) {
                                break;
                            }
                            fArr2[i33] = 0.0f;
                            i33++;
                        }
                        if (i8 == 0) {
                            fArr2[7] = f3;
                            fArr2[6] = f3;
                            fArr2[1] = f3;
                            fArr2[r10] = f3;
                        } else {
                            fArr2[5] = f3;
                            fArr2[c] = f3;
                            fArr2[3] = f3;
                            fArr2[2] = f3;
                        }
                        this.t0.rewind();
                        rectF5.set(f73, rectF3.top, f74, rectF3.bottom);
                        this.t0.addRoundRect(rectF5, fArr2, Path.Direction.CW);
                        int i34 = i;
                        Paint paint9 = paint;
                        paint9.setColor(lvb.p1(f10, i34));
                        canvas2.drawPath(this.t0, paint9);
                        boolean z10 = (this.p0 && this.d1 == i8) ? true : r10;
                        float M13 = pl.M(10.0f);
                        if (z10) {
                            f13 = f37;
                            f14 = pl.T1(1.0f, f60, f13);
                        } else {
                            f13 = f37;
                            f14 = 1.0f;
                        }
                        paint9.setColor(lvb.p1(f10 * 0.8f, -1));
                        float f75 = (f73 + f74) / 2.0f;
                        float f76 = (M13 * f14) / 2.0f;
                        rectF5.set(f75 - pl.M(0.8f), centerY3 - f76, f75 + pl.M(0.8f), f76 + centerY3);
                        canvas2.drawRoundRect(rectF5, pl.M(1.0f), pl.M(1.0f), paint9);
                        i8++;
                        i = i34;
                        f37 = f13;
                        paint = paint9;
                        i9 = 2;
                        r10 = 0;
                        c = 4;
                        f60 = 1.2f;
                    }
                    int i35 = i;
                    Paint paint10 = paint;
                    d = this.y0.d(f41 >= ((float) (pl.M(6.0f) + pl.M(24.0f))));
                    if (d <= 0.01f) {
                        nc9 nc9Var = this.e0;
                        if (nc9Var != null && (umVar.c > 0.0f || this.p0)) {
                            ChatActivityEnterView chatActivityEnterView2 = ((hy1) nc9Var).a;
                            l lVar = chatActivityEnterView2.D2;
                            if (lVar != null) {
                                lVar.invalidate();
                            }
                            chatActivityEnterView2.invalidate();
                        }
                        if (z6 || z7) {
                            postInvalidateOnAnimation();
                            return;
                        } else {
                            this.R0 = 0L;
                            return;
                        }
                    }
                    float f77 = f10 * d;
                    float T19 = pl.T1(f2, 1.0f, d) * (1.0f - (d2 * 0.06f));
                    canvas2.save();
                    canvas2.scale(T19, T19, rectF7.centerX(), rectF7.centerY());
                    paint10.setColor(lvb.p1(f77, i35));
                    canvas2.drawRoundRect(rectF7, f44, f44, paint10);
                    int M14 = pl.M(12.0f);
                    canvas2.save();
                    float f78 = M14 / 2.0f;
                    canvas2.translate(pl.T1(rectF7.centerX() - f78, rectF7.left + pl.M(7.0f), d4), centerY3);
                    zl8 zl8Var = this.f;
                    zl8Var.a.setColor(-1);
                    zl8Var.setBounds(0, (-M14) / 2, M14, M14 / 2);
                    float f79 = f77 * 255.0f;
                    int i36 = (int) f79;
                    zl8Var.g = i36;
                    if (zl8Var.d > 0.0f || g()) {
                        zl8Var.draw(canvas2);
                    } else {
                        Path path = this.v0;
                        Paint paint11 = this.w0;
                        if (path == null) {
                            this.v0 = new Path();
                            float O = pl.O(9.6f);
                            float O2 = pl.O(11.0f);
                            float O3 = pl.O(1.0f) + (f78 - (O / 2.0f));
                            this.v0.moveTo(O3, (-O2) / 2.0f);
                            this.v0.lineTo(O + O3, 0.0f);
                            this.v0.lineTo(O3, O2 / 2.0f);
                            this.v0.close();
                            paint11.setPathEffect(new CornerPathEffect(pl.O(1.6f)));
                        }
                        paint11.setColor(-1);
                        paint11.setAlpha(i36);
                        canvas2.drawPath(this.v0, paint11);
                    }
                    canvas2.restore();
                    if (d4 > 0.0f) {
                        unVar.u(-1);
                        unVar.C = (int) (f79 * d4);
                        canvas2.save();
                        canvas2.translate(rectF7.left + pl.M(24.0f), centerY3 - pl.M(1.0f));
                        unVar.setBounds(-1, -1, 1, 1);
                        unVar.draw(canvas2);
                        canvas2.restore();
                    }
                    canvas2.restore();
                    nc9 nc9Var2 = this.e0;
                    if (nc9Var2 != null && (umVar.c > 0.0f || this.p0)) {
                        ChatActivityEnterView chatActivityEnterView3 = ((hy1) nc9Var2).a;
                        l lVar2 = chatActivityEnterView3.D2;
                        if (lVar2 != null) {
                            lVar2.invalidate();
                        }
                        chatActivityEnterView3.invalidate();
                    }
                    if (z6 || z7) {
                        postInvalidateOnAnimation();
                        return;
                    } else {
                        this.R0 = 0L;
                        return;
                    }
                }
                f5 = this.c0;
                fArr = fArr4;
                float f402 = f5;
                e = this.o0.e(false, (!g() || this.x || this.a0) ? 1.0f : 0.0f);
                un unVar2 = this.h;
                float M72 = pl.M(33.0f) + unVar2.c();
                float f412 = M4 - M3;
                float d42 = this.z0.d(M72 <= f412 - ((float) pl.M(8.0f)));
                float T122 = pl.T1(pl.M(24.0f), M72, d42);
                float M82 = pl.M(22.0f);
                float f422 = this.q0;
                float f432 = T122 / 2.0f;
                float f442 = M82 / 2.0f;
                rectF2 = this.F0;
                rectF2.set(f422 - f432, centerY3 - f442, f422 + f432, centerY3 + f442);
                canvas.save();
                f6 = f4 / 250.0f;
                f7 = f4 / 300.0f;
                i3 = 0;
                z = false;
                boolean z62 = false;
                while (true) {
                    f8 = f7;
                    s2bVar = this.H0;
                    if (i3 >= max3) {
                    }
                    i3 = i14 + 1;
                    e = f21;
                    f7 = f8;
                    f6 = f45;
                    rectF2 = rectF6;
                    z = z3;
                    f31 = 2.0f;
                    f27 = 0.0f;
                    f29 = 0.55f;
                }
                RectF rectF72 = rectF2;
                canvas.restore();
                float f592 = f4 / 1000.0f;
                pow = (float) Math.pow(0.2d, f592);
                float M92 = pl.M(70.0f);
                float M102 = pl.M(9.0f);
                float f602 = 1.2f;
                float M112 = f30 - pl.M(1.2f);
                float M122 = pl.M(1.7f);
                boolean z72 = z;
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
                canvas.clipRect(rectF4);
                if (Build.VERSION.SDK_INT >= 26) {
                }
                boolean f702 = f();
                i6 = z2 ? 1 : 0;
                while (i6 < 6) {
                }
                canvas2.restore();
                canvas2.save();
                i7 = Build.VERSION.SDK_INT;
                float f722 = rectF3.top;
                if (i7 >= 26) {
                }
                if (s2bVar.b(canvas2, f10)) {
                }
                canvas2.restore();
                i8 = z2 ? 1 : 0;
                i9 = 2;
                ?? r102 = z2;
                while (i8 < i9) {
                }
                int i352 = i;
                Paint paint102 = paint;
                d = this.y0.d(f412 >= ((float) (pl.M(6.0f) + pl.M(24.0f))));
                if (d <= 0.01f) {
                }
            }
        } else {
            f2 = 0.5f;
        }
        if (this.N0.length < max3) {
            float[] fArr7 = new float[max3];
            float[] fArr8 = this.O0;
            f3 = T1;
            System.arraycopy(fArr8, 0, fArr7, 0, Math.min(fArr8.length, max3));
            this.O0 = fArr7;
            this.N0 = new float[max3];
            this.G0 = new float[max3 * rt7.J2];
            for (int i37 = 0; i37 < 6; i37++) {
                fArr4[i37] = new float[max3 * 36];
            }
            for (int i38 = 0; i38 < max3; i38++) {
                d(i38);
            }
        } else {
            f3 = T1;
        }
        byte[] bArr = this.M;
        if (bArr != null && bArr.length > 0) {
            int length = bArr.length;
            b = Byte.MIN_VALUE;
            b2 = Byte.MAX_VALUE;
            int i39 = 0;
            while (true) {
                f4 = min;
                if (i39 >= length) {
                    break;
                }
                byte b5 = bArr[i39];
                b2 = (byte) Math.min((int) b2, (int) b5);
                b = (byte) Math.max((int) b, (int) b5);
                i39++;
                min = f4;
            }
        } else {
            f4 = min;
            b = 1;
            b2 = 0;
        }
        int i40 = 0;
        while (i40 < max3) {
            float f80 = (i40 + f2) / max3;
            byte[] bArr2 = this.M;
            byte b6 = b2;
            if (bArr2 == null || bArr2.length == 0) {
                i2 = i40;
                b3 = 0;
            } else {
                i2 = i40;
                b3 = bArr2[Math.min(bArr2.length - 1, (int) (bArr2.length * f80))];
            }
            float[] fArr9 = this.N0;
            Typeface typeface = pl.a;
            fArr9[i2] = Utilities.l((b3 - b6) / (b - b6));
            if (this.P0 != max3) {
                this.O0[i2] = (f80 < this.s || f80 > this.w) ? 1.0f : 0.0f;
            }
            i40 = i2 + 1;
            b2 = b6;
        }
        this.P0 = max3;
        this.Q0 = this.M;
        float f382 = max3;
        float f392 = max2 / f382;
        float min42 = Math.min(pl.M(2.0f), f392 * f2);
        float M52 = pl.M(2.0f);
        float M62 = pl.M(13.0f);
        if (this.a0) {
        }
        fArr = fArr4;
        float f4022 = f5;
        e = this.o0.e(false, (!g() || this.x || this.a0) ? 1.0f : 0.0f);
        un unVar22 = this.h;
        float M722 = pl.M(33.0f) + unVar22.c();
        float f4122 = M4 - M3;
        float d422 = this.z0.d(M722 <= f4122 - ((float) pl.M(8.0f)));
        float T1222 = pl.T1(pl.M(24.0f), M722, d422);
        float M822 = pl.M(22.0f);
        float f4222 = this.q0;
        float f4322 = T1222 / 2.0f;
        float f4422 = M822 / 2.0f;
        rectF2 = this.F0;
        rectF2.set(f4222 - f4322, centerY3 - f4422, f4222 + f4322, centerY3 + f4422);
        canvas.save();
        f6 = f4 / 250.0f;
        f7 = f4 / 300.0f;
        i3 = 0;
        z = false;
        boolean z622 = false;
        while (true) {
            f8 = f7;
            s2bVar = this.H0;
            if (i3 >= max3) {
            }
            i3 = i14 + 1;
            e = f21;
            f7 = f8;
            f6 = f45;
            rectF2 = rectF6;
            z = z3;
            f31 = 2.0f;
            f27 = 0.0f;
            f29 = 0.55f;
        }
        RectF rectF722 = rectF2;
        canvas.restore();
        float f5922 = f4 / 1000.0f;
        pow = (float) Math.pow(0.2d, f5922);
        float M922 = pl.M(70.0f);
        float M1022 = pl.M(9.0f);
        float f6022 = 1.2f;
        float M1122 = f30 - pl.M(1.2f);
        float M1222 = pl.M(1.7f);
        boolean z722 = z;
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
        canvas.clipRect(rectF4);
        if (Build.VERSION.SDK_INT >= 26) {
        }
        boolean f7022 = f();
        i6 = z2 ? 1 : 0;
        while (i6 < 6) {
        }
        canvas2.restore();
        canvas2.save();
        i7 = Build.VERSION.SDK_INT;
        float f7222 = rectF3.top;
        if (i7 >= 26) {
        }
        if (s2bVar.b(canvas2, f10)) {
        }
        canvas2.restore();
        i8 = z2 ? 1 : 0;
        i9 = 2;
        ?? r1022 = z2;
        while (i8 < i9) {
        }
        int i3522 = i;
        Paint paint1022 = paint;
        d = this.y0.d(f4122 >= ((float) (pl.M(6.0f) + pl.M(24.0f))));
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
        bnc bncVar;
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
                    this.s = Utilities.i(pl.z1(motionEvent.getX(), rectF3.left + pl.M(11.33f), rectF3.right - pl.M(11.33f)), Utilities.l(this.w - Math.max(1.0f / this.r, pl.M(30.0f) / (rectF3.width() - pl.M(22.66f)))), 0.0f);
                    invalidate();
                } else if (this.V) {
                    this.w = Utilities.i(pl.z1(motionEvent.getX(), rectF3.left + pl.M(11.33f), rectF3.right - pl.M(11.33f)), 1.0f, Utilities.l(Math.max(1.0f / this.r, pl.M(30.0f) / (rectF3.width() - pl.M(22.66f))) + this.s));
                    invalidate();
                } else if (this.a0) {
                    bnc bncVar2 = this.n;
                    if (bncVar2 != null) {
                        float i = Utilities.i(pl.z1(motionEvent.getX(), rectF3.left + pl.M(11.33f), rectF3.right - pl.M(11.33f)), this.w, this.s);
                        this.c0 = i;
                        bncVar2.p0((long) (i * this.n.U()), false);
                    }
                    invalidate();
                }
                this.h.t(pl.h0(Math.round(Math.max(1.0f, (this.w - this.s) * this.r)), false, false), false, true);
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.W) {
                    setPlaying(!g());
                } else if (this.U && this.x) {
                    bnc bncVar3 = this.n;
                    if (bncVar3 != null) {
                        bncVar3.p0((long) (this.s * bncVar3.U()), false);
                    }
                    setPlaying(true);
                } else if (this.V && this.x) {
                    bnc bncVar4 = this.n;
                    if (bncVar4 != null) {
                        bncVar4.p0(Math.max((long) (this.s * bncVar4.U()), ((long) (this.w * this.n.U())) - 1500), false);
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
            if (y >= rectF4.top - pl.M(10.0f) && y <= rectF4.bottom + pl.M(10.0f) && x >= rectF4.left - pl.M(8.0f) && x <= rectF4.right + pl.M(8.0f)) {
                this.a1 = x;
                this.c1 = false;
                this.d1 = -1;
                float M = pl.M(10.0f) / 2.0f;
                float f = this.B0 - M;
                float f2 = this.C0 + M;
                float abs = Math.abs(x - f);
                float abs2 = Math.abs(x - f2);
                if (Math.min(abs, abs2) >= pl.M(22.0f) || this.F0.contains(x, y)) {
                    this.W = true;
                } else {
                    int i2 = abs <= abs2 ? 0 : 1;
                    this.d1 = i2;
                    this.e1 = x - (i2 == 0 ? this.B0 : this.C0);
                    this.p0 = true;
                    this.f1 = g();
                    setPlaying(false);
                    nc9 nc9Var = this.e0;
                    if (nc9Var != null) {
                        ((hy1) nc9Var).a(true);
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
                    float max2 = Math.max(1.0f / Math.max(1.0f, this.r), pl.M(40.0f) / max);
                    float f3 = x - this.e1;
                    if (this.d1 == 0) {
                        this.s = Utilities.i(((f3 + pl.M(4.0f)) - this.D0) / max, this.w - max2, 0.0f);
                    } else {
                        this.w = Utilities.i(((f3 - pl.M(4.0f)) - this.D0) / max, 1.0f, this.s + max2);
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
                    bnc bncVar5 = this.n;
                    if (bncVar5 != null) {
                        bncVar5.t0(false);
                    }
                }
                if (this.c1) {
                    this.c0 = Utilities.i((x - this.D0) / max, this.w, this.s);
                    bnc bncVar6 = this.n;
                    if (bncVar6 != null && bncVar6.U() > 0) {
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
                    bnc bncVar7 = this.n;
                    if (bncVar7 != null && bncVar7.U() > 0) {
                        this.n.p0((long) (this.s * r13.U()), false);
                    }
                    if (this.f1) {
                        setPlaying(true);
                    }
                    nc9 nc9Var2 = this.e0;
                    if (nc9Var2 != null) {
                        ((hy1) nc9Var2).a(false);
                    }
                } else if (this.c1) {
                    this.a0 = false;
                    if (this.b0 && (bncVar = this.n) != null) {
                        bncVar.t0(true);
                        l79 l79Var = this.y;
                        pl.r(l79Var);
                        pl.f3(l79Var, 16L);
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
        int v0 = lvb.v0(lvb.Pe, this.a);
        return (Color.blue(i) + ((Color.green(i) * 6) + (Color.red(i) * 3))) / 10 > ((Color.blue(v0) + ((Color.green(v0) * 6) + (Color.red(v0) * 3))) / 10) + 40;
    }

    public final boolean f() {
        return pl.B(lvb.v0(lvb.d6, this.a)) < 0.5f;
    }

    public final boolean g() {
        bnc bncVar = this.n;
        return bncVar != null && bncVar.c0();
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
        bnc bncVar = this.n;
        if (bncVar == null) {
            return 0L;
        }
        return bncVar.U();
    }

    public double getNewDuration() {
        return ((this.w - this.s) * getDuration()) / 1000.0d;
    }

    public String getTrimBubbleText() {
        return pl.h0((int) Math.floor(this.s * r0), false, false) + " - " + pl.h0(Math.round(this.r * this.w), false, false);
    }

    public float getTrimHandleX() {
        float M = pl.M(10.0f);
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
            String h0 = pl.h0(round, false, false);
            if (z && !ag6.a0) {
                z2 = true;
            }
            this.h.t(h0, z2, true);
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float M = pl.M(32.0f);
        this.E.set(0.0f, (getHeight() - M) / 2.0f, getWidth(), (getHeight() + M) / 2.0f);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        float M = pl.M(32.0f);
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
            float M = pl.M(14.0f);
            un unVar = this.h;
            unVar.w(M);
            unVar.x(pl.o());
            unVar.n(0.35f, 260L, j63.h);
            this.f.h = 260.0f;
        }
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.k0;
        paint.setStyle(style);
        paint.setStrokeWidth(pl.M(2.0f));
        Paint paint2 = this.l0;
        paint2.setStyle(style);
        paint2.setStrokeWidth(pl.M(1.5f));
        paint2.setColor(-1);
        invalidate();
    }

    public void setNewStyleDelegate(nc9 nc9Var) {
        this.e0 = nc9Var;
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
        l79 l79Var = this.y;
        pl.r(l79Var);
        if (z) {
            pl.f3(l79Var, 16L);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.h == drawable || this.f == drawable || super.verifyDrawable(drawable);
    }
}
