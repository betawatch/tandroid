// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qc1 extends Drawable {
    public static final oc1 H = new oc1((byte) 0);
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
    public final pc1 q;
    public final pc1 r;
    public float s;
    public long t;
    public boolean u;
    public float v;
    public float w;
    public float x;
    public final float a = bm.M(18.0f);
    public final float b = bm.M(22.0f);
    public final float c = 2.4f;
    public final float d = bm.M(12.0f);
    public final float e = bm.M(1.5f);
    public final float f = 3600.0f;
    public final float g = 0.25f;
    private final Path y = new Path();
    public final float[] z = new float[4];
    public int A = -1;
    public float E = 1.0f;
    public final ct0 F = new ct0(this, 20);
    public int G = rv7.d4;

    public qc1() {
        pc1 pc1Var = new pc1();
        this.q = pc1Var;
        pc1Var.a = 1.0f;
        pc1Var.b = 0.0f;
        pc1Var.c = bm.M(0.5f);
        pc1Var.d = bm.M(8.5f);
        pc1Var.e = 1.0f;
        pc1Var.f = 1.0f;
        pc1Var.g = (short) 61;
        pc1 pc1Var2 = new pc1();
        this.r = pc1Var2;
        pc1Var2.a = 0.82f;
        pc1Var2.b = 0.6f;
        pc1Var2.c = bm.M(0.0f);
        pc1Var2.d = bm.M(4.25f);
        pc1Var2.e = 0.55f;
        pc1Var2.f = 0.55f;
        pc1Var2.g = (short) 128;
        g(0, false);
    }

    public static int e(int i) {
        return i != 0 ? i != 1 ? i != 3 ? cyb.v0(null, cyb.Kh, false) : hp2.f(0.5f, hp2.f(0.5f, cyb.v0(null, cyb.Rh, false), cyb.v0(null, cyb.Sh, false)), cyb.v0(null, cyb.Th, false)) : hp2.f(0.5f, cyb.v0(null, cyb.Ih, false), cyb.v0(null, cyb.Jh, false)) : hp2.f(0.5f, cyb.v0(null, cyb.Gh, false), cyb.v0(null, cyb.Hh, false));
    }

    public final void a(int i) {
        this.B = i;
        pc1 pc1Var = this.q;
        pc1Var.h = i;
        pc1 pc1Var2 = this.r;
        pc1Var2.h = i;
        pc1Var.a();
        pc1Var2.a();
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

    public final void c(Canvas canvas, pc1 pc1Var, float f, float f2, float f3) {
        int i;
        char c;
        int i2 = pc1Var.x;
        if (i2 == 0) {
            return;
        }
        float f4 = pc1Var.c;
        float f5 = pc1Var.d - f4;
        float f6 = this.v;
        float f7 = (f5 * f6) + f4;
        float f8 = 1.0f;
        float f9 = 0.0f;
        float f10 = j4c.f(f6, 1.0f, 0.0f, this.d * pc1Var.e);
        float[] fArr = pc1Var.u;
        float[] fArr2 = pc1Var.v;
        float[] fArr3 = pc1Var.w;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            float interpolation = H.getInterpolation(pc1Var.o[i4]);
            float f11 = 1.0f - interpolation;
            fArr[i4] = (pc1Var.l[i4] * interpolation) + (pc1Var.k[i4] * f11);
            fArr3[i4] = (pc1Var.n[i4] * interpolation) + (pc1Var.m[i4] * f11);
        }
        float f12 = this.g;
        char c2 = 2;
        if (f12 > 0.0f) {
            int i5 = 0;
            while (i5 < 2) {
                int i6 = 0;
                while (i6 < i2) {
                    float f13 = f8;
                    int i7 = i6 + 1;
                    float f14 = (fArr[i6 == 0 ? i2 - 1 : i6 - 1] + fArr[i7 == i2 ? 0 : i7]) * 0.5f;
                    float f15 = f9;
                    float f16 = fArr[i6];
                    fArr2[i6] = io4.z(f14, f16, f12, f16);
                    i6 = i7;
                    f8 = f13;
                    f9 = f15;
                }
                float f17 = f8;
                i5++;
                float[] fArr4 = fArr2;
                fArr2 = fArr;
                fArr = fArr4;
                f8 = f17;
            }
        }
        float f18 = f8;
        float f19 = f9;
        int i8 = 0;
        while (i8 < i2) {
            float f20 = (i8 / i2) + fArr3[i8];
            float floor = (f20 - ((float) Math.floor(f20))) * this.p;
            float f21 = this.m;
            float[] fArr5 = this.z;
            if (floor < f21) {
                fArr5[i3] = (-this.k) + floor;
                fArr5[1] = -this.i;
                fArr5[c2] = f18;
                fArr5[3] = f19;
                i = i3;
                c = c2;
            } else {
                float f22 = floor - f21;
                float f23 = this.o;
                i = i3;
                float f24 = this.c;
                if (f22 < f23) {
                    c = c2;
                    b(this.k, -this.l, (f22 / (f24 * this.j)) - 1.5707964f, fArr5);
                } else {
                    c = c2;
                    float f25 = f22 - f23;
                    float f26 = this.n;
                    if (f25 < f26) {
                        fArr5[i] = this.h;
                        fArr5[1] = (-this.l) + f25;
                        fArr5[c] = f19;
                        fArr5[3] = f18;
                    } else {
                        float f27 = f25 - f26;
                        if (f27 < f23) {
                            b(this.k, this.l, f27 / (f24 * this.j), fArr5);
                        } else {
                            float f28 = f27 - f23;
                            if (f28 < f21) {
                                fArr5[i] = this.k - f28;
                                fArr5[1] = this.i;
                                fArr5[c] = -1.0f;
                                fArr5[3] = f19;
                            } else {
                                float f29 = f28 - f21;
                                if (f29 < f23) {
                                    b(-this.k, this.l, (f29 / (f24 * this.j)) + 1.5707964f, fArr5);
                                } else {
                                    float f30 = f29 - f23;
                                    if (f30 < f26) {
                                        fArr5[i] = -this.h;
                                        fArr5[1] = this.l - f30;
                                        fArr5[c] = f19;
                                        fArr5[3] = -1.0f;
                                    } else {
                                        b(-this.k, -this.l, ((f30 - f26) / (f24 * this.j)) + 3.1415927f, fArr5);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            float f31 = fArr5[3];
            float f32 = -fArr5[c];
            float f33 = (fArr[i8] * f10) + f7 + f3;
            pc1Var.q[i8] = (f31 * f33) + f + fArr5[i];
            pc1Var.r[i8] = (f32 * f33) + f2 + fArr5[1];
            pc1Var.s[i8] = fArr5[c];
            pc1Var.t[i8] = fArr5[3];
            i8++;
            c2 = c;
            i3 = i;
        }
        int i9 = i3;
        this.y.rewind();
        this.y.moveTo(pc1Var.q[i9], pc1Var.r[i9]);
        int i10 = i9;
        while (i10 < i2) {
            int i11 = i10 + 1;
            int i12 = i11 < i2 ? i11 : i9;
            float[] fArr6 = pc1Var.q;
            float f34 = fArr6[i12] - fArr6[i10];
            float[] fArr7 = pc1Var.r;
            float f35 = fArr7[i12] - fArr7[i10];
            float sqrt = ((float) Math.sqrt((f35 * f35) + (f34 * f34))) / 3.0f;
            Path path = this.y;
            float[] fArr8 = pc1Var.q;
            float f36 = fArr8[i10];
            float[] fArr9 = pc1Var.s;
            float f37 = (fArr9[i10] * sqrt) + f36;
            float[] fArr10 = pc1Var.r;
            float f38 = fArr10[i10];
            float[] fArr11 = pc1Var.t;
            float f39 = (fArr11[i10] * sqrt) + f38;
            float f40 = fArr8[i12];
            float f41 = f40 - (fArr9[i12] * sqrt);
            float f42 = fArr10[i12];
            path.cubicTo(f37, f39, f41, f42 - (fArr11[i12] * sqrt), f40, f42);
            i10 = i11;
        }
        this.y.close();
        canvas.drawPath(this.y, pc1Var.i);
    }

    public final float d() {
        pc1 pc1Var = this.q;
        float f = pc1Var.d;
        float f2 = pc1Var.f;
        float f3 = this.e;
        float f4 = (f2 * f3) + f;
        float f5 = pc1Var.e;
        float f6 = this.d;
        float f7 = (f5 * f6) + f4;
        pc1 pc1Var2 = this.r;
        return Math.max(f7, (f6 * pc1Var2.e) + (f3 * pc1Var2.f) + pc1Var2.d);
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
        boolean e = ye6.e(512);
        pc1 pc1Var = this.r;
        pc1 pc1Var2 = this.q;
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
            this.s = o40.B(min, this.f, 6.2831855f, this.s);
            pc1Var2.d(f);
            pc1Var.d(this.v);
        }
        float f5 = this.E;
        if (f5 < 1.0f && min > 0) {
            float f6 = (min / 250.0f) + f5;
            this.E = f6;
            if (f6 > 1.0f) {
                this.E = 1.0f;
                f6 = 1.0f;
            }
            a(hp2.f(f6, this.C, this.D));
        }
        float exactCenterX = bounds.exactCenterX();
        float exactCenterY = bounds.exactCenterY();
        float f7 = 1.0f - (this.v * 0.7f);
        float f8 = pc1Var2.f;
        float f9 = this.e;
        float f10 = j4c.f((float) Math.sin(this.s), 0.5f, 0.5f, f8 * f9 * f7);
        float f11 = j4c.f((float) Math.sin(this.s + pc1Var.b), 0.5f, 0.5f, f9 * pc1Var.f * f7);
        c(canvas, this.q, exactCenterX, exactCenterY, f10);
        c(canvas, this.r, exactCenterX, exactCenterY, f11);
        if (this.E < 1.0f) {
            invalidateSelf();
        }
    }

    public final void f(float f) {
        this.w = f;
        if (ye6.e(512)) {
            float f2 = this.w - this.v;
            this.x = f2 / (((f2 > 0.0f ? 400.0f : 500.0f) * 0.55f) + 100.0f);
        }
    }

    public final void g(int i, boolean z) {
        if (i != this.A || this.E < 1.0f) {
            this.A = i;
            int e = e(i);
            if (z && this.B != 0 && ye6.e(512)) {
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
        ze2 ze2Var = sharedInstance.groupCall;
        if (ze2Var == null) {
            g(sharedInstance.isMicMute() ? 1 : 0, z);
            return;
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ze2Var.d.f(sharedInstance.getSelfId());
        if ((groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || bf2.w(14, sharedInstance.getChat())) && !sharedInstance.groupCall.b.rtmp_stream) {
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
        float d = d() + bm.M(1.0f);
        float min = (Math.min(r6.width(), r6.height()) / 2.0f) - bm.M(2.0f);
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
        pc1 pc1Var = this.q;
        if (max != pc1Var.x) {
            pc1Var.c(max);
            this.r.c(max);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.G != i) {
            this.G = i;
            pc1 pc1Var = this.q;
            pc1Var.y = i;
            pc1Var.a();
            pc1 pc1Var2 = this.r;
            pc1Var2.y = i;
            pc1Var2.a();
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
