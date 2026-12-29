// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class tc1 extends Drawable {
    public static final rc1 H = new rc1((byte) 0);
    public int B;
    public int C;
    public int D;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public final sc1 q;
    public final sc1 r;
    public float s;
    public long t;
    public boolean u;
    public float v;
    public float w;
    public float x;
    public final float a = nm.M(18.0f);
    public final float b = nm.M(22.0f);
    public final float c = 2.4f;
    public final float d = nm.M(12.0f);
    public final float e = nm.M(1.5f);
    public final float f = 3600.0f;
    public final float g = 0.25f;
    private final Path y = new Path();
    public final float[] z = new float[4];
    public int A = -1;
    public float E = 1.0f;
    public final nt0 F = new nt0(this, 21);
    public int G = ex7.d4;

    public tc1() {
        sc1 sc1Var = new sc1();
        this.q = sc1Var;
        sc1Var.a = 1.0f;
        sc1Var.b = 0.0f;
        sc1Var.c = nm.M(0.5f);
        sc1Var.d = nm.M(8.5f);
        sc1Var.e = 1.0f;
        sc1Var.f = 1.0f;
        sc1Var.g = (short) 61;
        sc1 sc1Var2 = new sc1();
        this.r = sc1Var2;
        sc1Var2.a = 0.82f;
        sc1Var2.b = 0.6f;
        sc1Var2.c = nm.M(0.0f);
        sc1Var2.d = nm.M(4.25f);
        sc1Var2.e = 0.55f;
        sc1Var2.f = 0.55f;
        sc1Var2.g = (short) 128;
        g(0, false);
    }

    public static int e(int i) {
        return i != 0 ? i != 1 ? i != 3 ? yle.v0(null, yle.Kh, false) : so2.f(0.5f, so2.f(0.5f, yle.v0(null, yle.Rh, false), yle.v0(null, yle.Sh, false)), yle.v0(null, yle.Th, false)) : so2.f(0.5f, yle.v0(null, yle.Ih, false), yle.v0(null, yle.Jh, false)) : so2.f(0.5f, yle.v0(null, yle.Gh, false), yle.v0(null, yle.Hh, false));
    }

    public final void a(int i) {
        this.B = i;
        sc1 sc1Var = this.q;
        sc1Var.h = i;
        sc1 sc1Var2 = this.r;
        sc1Var2.h = i;
        sc1Var.a();
        sc1Var2.a();
    }

    public final void b(float f, float f2, float f3, float[] fArr) {
        double d = f3;
        float cos = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        float f4 = this.j;
        fArr[0] = (f4 * cos) + f;
        fArr[1] = (f4 * sin) + f2;
        fArr[2] = -sin;
        fArr[3] = cos;
    }

    public final void c(Canvas canvas, sc1 sc1Var, float f, float f2, float f3) {
        int i;
        char c;
        int i2 = sc1Var.x;
        if (i2 == 0) {
            return;
        }
        float f4 = sc1Var.c;
        float f5 = sc1Var.d - f4;
        float f6 = this.v;
        float f7 = (f5 * f6) + f4;
        float f8 = 1.0f;
        float f9 = 0.0f;
        float A = mob.A(f6, 1.0f, 0.0f, this.d * sc1Var.e);
        float[] fArr = sc1Var.u;
        float[] fArr2 = sc1Var.v;
        float[] fArr3 = sc1Var.w;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            float interpolation = H.getInterpolation(sc1Var.o[i4]);
            float f10 = 1.0f - interpolation;
            fArr[i4] = (sc1Var.l[i4] * interpolation) + (sc1Var.k[i4] * f10);
            fArr3[i4] = (sc1Var.n[i4] * interpolation) + (sc1Var.m[i4] * f10);
        }
        float f11 = this.g;
        char c2 = 2;
        if (f11 > 0.0f) {
            int i5 = 0;
            while (i5 < 2) {
                int i6 = 0;
                while (i6 < i2) {
                    float f12 = f8;
                    int i7 = i6 + 1;
                    float f13 = (fArr[i6 == 0 ? i2 - 1 : i6 - 1] + fArr[i7 == i2 ? 0 : i7]) * 0.5f;
                    float f14 = f9;
                    float f15 = fArr[i6];
                    fArr2[i6] = sh4.z(f13, f15, f11, f15);
                    i6 = i7;
                    f8 = f12;
                    f9 = f14;
                }
                float f16 = f8;
                i5++;
                float[] fArr4 = fArr2;
                fArr2 = fArr;
                fArr = fArr4;
                f8 = f16;
            }
        }
        float f17 = f8;
        float f18 = f9;
        int i8 = 0;
        while (i8 < i2) {
            float f19 = (i8 / i2) + fArr3[i8];
            float floor = (f19 - ((float) Math.floor(f19))) * this.p;
            float f20 = this.m;
            float[] fArr5 = this.z;
            if (floor < f20) {
                fArr5[i3] = (-this.k) + floor;
                fArr5[1] = -this.i;
                fArr5[c2] = f17;
                fArr5[3] = f18;
                i = i3;
                c = c2;
            } else {
                float f21 = floor - f20;
                float f22 = this.o;
                i = i3;
                float f23 = this.c;
                if (f21 < f22) {
                    c = c2;
                    b(this.k, -this.l, (f21 / (f23 * this.j)) - 1.5707964f, fArr5);
                } else {
                    c = c2;
                    float f24 = f21 - f22;
                    float f25 = this.n;
                    if (f24 < f25) {
                        fArr5[i] = this.h;
                        fArr5[1] = (-this.l) + f24;
                        fArr5[c] = f18;
                        fArr5[3] = f17;
                    } else {
                        float f26 = f24 - f25;
                        if (f26 < f22) {
                            b(this.k, this.l, f26 / (f23 * this.j), fArr5);
                        } else {
                            float f27 = f26 - f22;
                            if (f27 < f20) {
                                fArr5[i] = this.k - f27;
                                fArr5[1] = this.i;
                                fArr5[c] = -1.0f;
                                fArr5[3] = f18;
                            } else {
                                float f28 = f27 - f20;
                                if (f28 < f22) {
                                    b(-this.k, this.l, (f28 / (f23 * this.j)) + 1.5707964f, fArr5);
                                } else {
                                    float f29 = f28 - f22;
                                    if (f29 < f25) {
                                        fArr5[i] = -this.h;
                                        fArr5[1] = this.l - f29;
                                        fArr5[c] = f18;
                                        fArr5[3] = -1.0f;
                                    } else {
                                        b(-this.k, -this.l, ((f29 - f25) / (f23 * this.j)) + 3.1415927f, fArr5);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            float f30 = fArr5[3];
            float f31 = -fArr5[c];
            float f32 = (fArr[i8] * A) + f7 + f3;
            sc1Var.q[i8] = (f30 * f32) + f + fArr5[i];
            sc1Var.r[i8] = (f31 * f32) + f2 + fArr5[1];
            sc1Var.s[i8] = fArr5[c];
            sc1Var.t[i8] = fArr5[3];
            i8++;
            c2 = c;
            i3 = i;
        }
        int i9 = i3;
        this.y.rewind();
        this.y.moveTo(sc1Var.q[i9], sc1Var.r[i9]);
        int i10 = i9;
        while (i10 < i2) {
            int i11 = i10 + 1;
            int i12 = i11 < i2 ? i11 : i9;
            float[] fArr6 = sc1Var.q;
            float f33 = fArr6[i12] - fArr6[i10];
            float[] fArr7 = sc1Var.r;
            float f34 = fArr7[i12] - fArr7[i10];
            float sqrt = ((float) Math.sqrt((f34 * f34) + (f33 * f33))) / 3.0f;
            Path path = this.y;
            float[] fArr8 = sc1Var.q;
            float f35 = fArr8[i10];
            float[] fArr9 = sc1Var.s;
            float f36 = (fArr9[i10] * sqrt) + f35;
            float[] fArr10 = sc1Var.r;
            float f37 = fArr10[i10];
            float[] fArr11 = sc1Var.t;
            float f38 = (fArr11[i10] * sqrt) + f37;
            float f39 = fArr8[i12];
            float f40 = f39 - (fArr9[i12] * sqrt);
            float f41 = fArr10[i12];
            path.cubicTo(f36, f38, f40, f41 - (fArr11[i12] * sqrt), f39, f41);
            i10 = i11;
        }
        this.y.close();
        canvas.drawPath(this.y, sc1Var.i);
    }

    public final float d() {
        sc1 sc1Var = this.q;
        float f = sc1Var.d;
        float f2 = sc1Var.f;
        float f3 = this.e;
        float f4 = (f2 * f3) + f;
        float f5 = sc1Var.e;
        float f6 = this.d;
        float f7 = (f5 * f6) + f4;
        sc1 sc1Var2 = this.r;
        return Math.max(f7, (f6 * sc1Var2.e) + (f3 * sc1Var2.f) + sc1Var2.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        if (bounds.isEmpty() || this.h < 1.0f) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long min = (this.u || this.E < 1.0f) ? Math.min(40L, Math.max(0L, elapsedRealtime - this.t)) : 0L;
        this.t = elapsedRealtime;
        boolean e = tuh.e(512);
        sc1 sc1Var = this.r;
        sc1 sc1Var2 = this.q;
        if (e && min > 0) {
            float f = this.w;
            float f2 = this.v;
            if (f != f2) {
                float f3 = this.x;
                float f4 = (min * f3) + f2;
                this.v = f4;
                if (f3 > 0.0f) {
                    if (f4 > f) {
                        this.v = f;
                    }
                    f = f4;
                } else {
                    if (f4 < f) {
                        this.v = f;
                    }
                    f = f4;
                }
            } else {
                f = f2;
            }
            this.s = h50.B(min, this.f, 6.2831855f, this.s);
            sc1Var2.d(f);
            sc1Var.d(this.v);
        }
        float f5 = this.E;
        if (f5 < 1.0f && min > 0) {
            float f6 = (min / 250.0f) + f5;
            this.E = f6;
            if (f6 > 1.0f) {
                this.E = 1.0f;
                f6 = 1.0f;
            }
            a(so2.f(f6, this.C, this.D));
        }
        float exactCenterX = bounds.exactCenterX();
        float exactCenterY = bounds.exactCenterY();
        float f7 = 1.0f - (this.v * 0.7f);
        float f8 = sc1Var2.f;
        float f9 = this.e;
        float A = mob.A((float) Math.sin(this.s), 0.5f, 0.5f, f8 * f9 * f7);
        float A2 = mob.A((float) Math.sin(this.s + sc1Var.b), 0.5f, 0.5f, f9 * sc1Var.f * f7);
        c(canvas, this.q, exactCenterX, exactCenterY, A);
        c(canvas, this.r, exactCenterX, exactCenterY, A2);
        if (this.E < 1.0f) {
            invalidateSelf();
        }
    }

    public final void f(float f) {
        this.w = f;
        if (tuh.e(512)) {
            float f2 = this.w - this.v;
            this.x = f2 / (((f2 > 0.0f ? 400.0f : 500.0f) * 0.55f) + 100.0f);
        }
    }

    public final void g(int i, boolean z) {
        if (i != this.A || this.E < 1.0f) {
            this.A = i;
            int e = e(i);
            if (z && this.B != 0 && tuh.e(512)) {
                this.C = this.B;
                this.D = e;
                this.E = 0.0f;
            } else {
                this.E = 1.0f;
                a(e);
            }
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.G;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final void h(boolean z) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            return;
        }
        int callState = sharedInstance.getCallState();
        if (!sharedInstance.isSwitchingStream() && (callState == 1 || callState == 2 || callState == 6 || callState == 5)) {
            g(2, z);
            return;
        }
        oe2 oe2Var = sharedInstance.groupCall;
        if (oe2Var == null) {
            g(sharedInstance.isMicMute() ? 1 : 0, z);
            return;
        }
        u3c u3cVar = (u3c) oe2Var.d.f(sharedInstance.getSelfId());
        if ((u3cVar == null || u3cVar.can_self_unmute || !u3cVar.muted || qe2.w(14, sharedInstance.getChat())) && !sharedInstance.groupCall.b.rtmp_stream) {
            g(sharedInstance.isMicMute() ? 1 : 0, z);
        } else {
            sharedInstance.setMicMute(true, false, false);
            g(3, z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (getBounds().isEmpty()) {
            return;
        }
        float d = d() + nm.M(1.0f);
        float min = (Math.min(r6.width(), r6.height()) / 2.0f) - nm.M(2.0f);
        if (d > min) {
            d = Math.max(0.0f, min);
        }
        this.h = (r6.width() / 2.0f) - d;
        float height = (r6.height() / 2.0f) - d;
        this.i = height;
        float f = this.h;
        if (f < 1.0f || height < 1.0f) {
            return;
        }
        float min2 = Math.min(this.a, Math.min(f, height));
        this.j = min2;
        float f2 = this.h - min2;
        this.k = f2;
        float f3 = this.i - min2;
        this.l = f3;
        float f4 = f2 * 2.0f;
        this.m = f4;
        float f5 = f3 * 2.0f;
        this.n = f5;
        float f6 = this.c * 1.5707964f * min2;
        this.o = f6;
        float f7 = (f5 * 2.0f) + (f4 * 2.0f);
        this.p = (f6 * 4.0f) + f7;
        int max = Math.max(12, Math.min(80, Math.round(((min2 * 6.2831855f) + f7) / this.b)));
        sc1 sc1Var = this.q;
        if (max != sc1Var.x) {
            sc1Var.c(max);
            this.r.c(max);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.G != i) {
            this.G = i;
            sc1 sc1Var = this.q;
            sc1Var.y = i;
            sc1Var.a();
            sc1 sc1Var2 = this.r;
            sc1Var2.y = i;
            sc1Var2.a();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.q.i.setColorFilter(colorFilter);
        this.r.i.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
