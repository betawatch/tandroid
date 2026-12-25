// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.SystemClock;
import java.security.SecureRandom;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gga {
    public static Paint N;
    public static Paint O;
    public long A;
    public io B;
    public Paint C;
    public float D;
    public int E;
    public int F;
    public float[] G;
    public float[] H;
    public float[] I;
    public boolean J;
    public float K;
    public float L;
    public fga M;
    public int a;
    public int b;
    public float c;
    public float d;
    public boolean e;
    public boolean f;
    public int g;
    public int h;
    public int i;
    public int j;
    public dg2 k;
    public byte[] l;
    public qh7 m;
    public dg2 n;
    public boolean o;
    public int p;
    public int q;
    public int r;
    public float s;
    public float t;
    public boolean u;
    public io v;
    public float w;
    private Path x;
    private Path y;
    public boolean z;

    public final void a(float f, float f2, Path path) {
        float O2 = cn.O(2.0f);
        int E = k09.E(14.0f, this.h, 2);
        float f3 = f2 * this.w;
        RectF rectF = cn.P;
        float f4 = O2 / 2.0f;
        rectF.set((cn.O(1.0f) + f) - f4, ((-f3) - f4) + cn.M(7.0f) + E, cn.O(1.0f) + f + f4, f3 + f4 + cn.M(7.0f) + E);
        path.addRoundRect(rectF, O2, O2, Path.Direction.CW);
    }

    public final float[] b(int i) {
        byte[] bArr = this.l;
        if (bArr == null || i <= 0) {
            return null;
        }
        float[] fArr = new float[i];
        int i2 = 5;
        int length = (bArr.length << 3) / 5;
        float f = length / i;
        float f2 = 0.0f;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        loop0: while (i3 < length) {
            if (i3 == i4) {
                int i6 = i4;
                int i7 = 0;
                while (i4 == i6) {
                    f2 += f;
                    i6 = (int) f2;
                    i7++;
                }
                int i8 = i3 * 5;
                int i9 = i8 / 8;
                int i10 = i8 - (i9 << 3);
                int i11 = 5 - (8 - i10);
                byte min = (byte) ((this.l[i9] >> i10) & ((2 << (Math.min(i2, r15) - 1)) - 1));
                if (i11 > 0) {
                    int i12 = i9 + 1;
                    byte[] bArr2 = this.l;
                    if (i12 < bArr2.length) {
                        min = (byte) (((byte) (min << i11)) | (bArr2[i12] & ((2 << (4 - r15)) - 1)));
                    }
                }
                int i13 = 0;
                while (i13 < i7) {
                    if (i5 >= i) {
                        break loop0;
                    }
                    fArr[i5] = Math.max(0.0f, (min * 7) / 31.0f);
                    i13++;
                    i5++;
                }
                i4 = i6;
            }
            i3++;
            i2 = 5;
        }
        return fArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0373 A[LOOP:3: B:119:0x036d->B:121:0x0373, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0282  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Canvas canvas, dg2 dg2Var) {
        int i;
        float f;
        float f2;
        float f3;
        float f4;
        RectF rectF;
        fga fgaVar;
        ArrayList arrayList;
        int i2;
        int i3;
        float[] fArr;
        float[] fArr2;
        qh7 qh7Var;
        if (this.l == null || (i = this.g) == 0 || this.s <= 0.0f) {
            return;
        }
        float O2 = i / cn.O(3.0f);
        if (O2 > 0.1f) {
            float f5 = this.t;
            if (f5 != 1.0f) {
                float f6 = f5 + 0.10666667f;
                this.t = f6;
                if (f6 > 1.0f) {
                    this.t = 1.0f;
                } else {
                    dg2Var.invalidate();
                }
            }
            float f7 = this.v.f(false, 1.0f);
            Path path = this.x;
            if (path == null) {
                this.x = new Path();
            } else {
                path.reset();
            }
            Path path2 = this.y;
            if (path2 == null) {
                this.y = new Path();
            } else {
                path2.reset();
            }
            dg2 dg2Var2 = this.k;
            boolean z = (dg2Var2 == null || (qh7Var = dg2Var2.W5) == null || !qh7Var.e5()) ? false : true;
            float[] fArr3 = this.H;
            if (fArr3 == null || (fArr2 = this.I) == null) {
                f = O2;
                f2 = 3.0f;
                if (this.G != null) {
                    int i4 = 0;
                    while (true) {
                        float f8 = i4;
                        if (f8 >= f || i4 >= this.G.length) {
                            break;
                        }
                        float O3 = cn.O(3.0f) * f8;
                        float a = igf.a((f7 * f) - f8, 0.0f, 1.0f);
                        a(O3, hd9.d(1.0f, a, cn.O(1.0f), cn.O(this.G[z ? (r3.length - 1) - i4 : i4]) * a), this.x);
                        i4++;
                    }
                }
                f3 = 0.0f;
            } else {
                int i5 = this.g;
                int i6 = this.i;
                float f9 = (i5 - i6) / (this.j - i6);
                int max = Math.max(fArr3.length, fArr2.length);
                int min = Math.min(this.H.length, this.I.length);
                float[] fArr4 = this.H;
                int length = fArr4.length;
                float[] fArr5 = this.I;
                f2 = 3.0f;
                float[] fArr6 = length < fArr5.length ? fArr4 : fArr5;
                float[] fArr7 = fArr4.length < fArr5.length ? fArr5 : fArr4;
                if (fArr4.length >= fArr5.length) {
                    f9 = 1.0f - f9;
                }
                int i7 = -1;
                f3 = 0.0f;
                int i8 = 0;
                while (i8 < max) {
                    float f10 = i8;
                    float f11 = O2;
                    int b = igf.b((int) Math.floor((f10 / max) * min), 0, min - 1);
                    float f12 = b;
                    if (i7 < b) {
                        a(cn.O(3.0f) * cn.V1(f12, f10, f9), cn.O(cn.V1(fArr6[z ? (fArr6.length - 1) - b : b], fArr7[z ? (fArr7.length - 1) - i8 : i8], f9)), this.x);
                        i7 = b;
                    } else {
                        float O4 = cn.O(3.0f) * cn.V1(f12, f10, f9);
                        if (z) {
                            b = (fArr6.length - 1) - b;
                        }
                        a(O4, cn.O(cn.V1(fArr6[b], fArr7[z ? (fArr7.length - 1) - i8 : i8], f9)), this.y);
                        f3 = f9;
                    }
                    i8++;
                    O2 = f11;
                }
                f = O2;
            }
            if (this.J || this.L > 0.0f) {
                canvas.save();
                f4 = 0.0f;
                canvas.clipRect(0.0f, 0.0f, bxb.B(this.K, this.L, 1.0f, cn.O(f2) * f), this.h);
            } else {
                f4 = 0.0f;
            }
            if (f3 > f4) {
                canvas.save();
                canvas.clipPath(this.y);
                d(canvas, f3 * this.s);
                canvas.restore();
            }
            canvas.save();
            canvas.clipPath(this.x);
            d(canvas, this.s);
            canvas.restore();
            if (this.J || this.L > 0.0f) {
                canvas.restore();
                if (this.M == null) {
                    this.M = new fga(new ov9(this, (byte) 28));
                }
                float f13 = this.K;
                if (f13 < 0.99f && (fArr = this.G) != null) {
                    int i9 = (int) ((1.0f - f13) * f);
                    if (z) {
                        i9 = (int) ((f - 1.0f) - i9);
                    }
                    if (i9 >= 0 && i9 < fArr.length) {
                        float O5 = cn.O(this.G[i9]) * igf.a((f7 * f) - i9, 0.0f, 1.0f);
                        rectF = cn.P;
                        float O6 = cn.O(f2) * (1.0f - this.K) * f;
                        float O7 = cn.O(2.0f);
                        int E = k09.E(14.0f, this.h, 2);
                        float f14 = O5 * this.w;
                        float f15 = O7 / 2.0f;
                        rectF.set((cn.O(1.0f) + O6) - f15, ((-f14) - f15) + cn.M(7.0f) + E, cn.O(1.0f) + O6 + f15, f14 + f15 + cn.M(7.0f) + E);
                        fgaVar = this.M;
                        fgaVar.d.setColor(this.q);
                        fgaVar.e = rectF;
                        float f16 = this.L;
                        Paint paint = fgaVar.d;
                        ArrayList arrayList2 = fgaVar.c;
                        arrayList = fgaVar.b;
                        long currentTimeMillis = System.currentTimeMillis();
                        long min2 = Math.min(20L, currentTimeMillis - fgaVar.f);
                        fgaVar.f = currentTimeMillis;
                        i2 = 0;
                        while (i2 < arrayList.size()) {
                            ega egaVar = (ega) arrayList.get(i2);
                            float f17 = min2;
                            float f18 = egaVar.f - (f17 / egaVar.g);
                            egaVar.f = f18;
                            if (f18 < 0.0f) {
                                arrayList2.add(egaVar);
                                arrayList.remove(i2);
                                i2--;
                            } else {
                                float f19 = egaVar.a;
                                float f20 = egaVar.d;
                                float f21 = egaVar.c;
                                egaVar.a = (((f20 * f21) * f17) / 500.0f) + f19;
                                float f22 = egaVar.b;
                                float f23 = egaVar.e;
                                egaVar.b = (((f21 * f23) * f17) / 500.0f) + f22;
                                egaVar.e = f23 - ((cn.M(0.33f) * min2) / 500.0f);
                            }
                            i2++;
                        }
                        if (fgaVar.e != null) {
                            int min3 = Math.min(4, 250 - arrayList.size());
                            for (int i10 = 0; i10 < min3; i10++) {
                                ega egaVar2 = arrayList2.isEmpty() ? new ega() : (ega) arrayList2.remove(0);
                                RectF rectF2 = fgaVar.e;
                                float f24 = rectF2.left;
                                float width = rectF2.width();
                                SecureRandom secureRandom = Utilities.b;
                                egaVar2.a = (secureRandom.nextFloat() * width) + f24;
                                RectF rectF3 = fgaVar.e;
                                egaVar2.b = (secureRandom.nextFloat() * rectF3.height()) + rectF3.top;
                                double nextInt = (secureRandom.nextInt(v28.d3) - 125) * 0.017453292519943295d;
                                egaVar2.d = ((float) (Math.cos(nextInt) - Math.sin(nextInt))) * 0.8f;
                                egaVar2.e = ((float) (Math.cos(nextInt) + Math.sin(nextInt))) - 0.2f;
                                egaVar2.f = 1.0f;
                                egaVar2.c = cn.M((secureRandom.nextFloat() * 7.0f) + 10.0f);
                                egaVar2.g = cn.Y1(secureRandom.nextFloat(), 420, 550);
                                arrayList.add(egaVar2);
                            }
                        }
                        for (i3 = 0; i3 < arrayList.size(); i3++) {
                            ega egaVar3 = (ega) arrayList.get(i3);
                            paint.setAlpha((int) (255.0f * f16 * egaVar3.f));
                            canvas.drawPoint(egaVar3.a, egaVar3.b, paint);
                        }
                        fgaVar.a.run();
                    }
                }
                rectF = null;
                fgaVar = this.M;
                fgaVar.d.setColor(this.q);
                fgaVar.e = rectF;
                float f162 = this.L;
                Paint paint2 = fgaVar.d;
                ArrayList arrayList22 = fgaVar.c;
                arrayList = fgaVar.b;
                long currentTimeMillis2 = System.currentTimeMillis();
                long min22 = Math.min(20L, currentTimeMillis2 - fgaVar.f);
                fgaVar.f = currentTimeMillis2;
                i2 = 0;
                while (i2 < arrayList.size()) {
                }
                if (fgaVar.e != null) {
                }
                while (i3 < arrayList.size()) {
                }
                fgaVar.a.run();
            }
        }
    }

    public final void d(Canvas canvas, float f) {
        io ioVar = this.B;
        float O2 = cn.O(2.0f);
        qh7 qh7Var = this.m;
        boolean z = qh7Var != null && qh7Var.k.media_unread && !qh7Var.Z3() && this.c <= 0.0f;
        this.u = z;
        N.setColor(z ? this.q : this.o ? this.r : this.p);
        O.setColor(this.q);
        ioVar.a = this.n;
        float f2 = ioVar.f(false, (!this.z || MediaController.x().H(this.m)) ? 0.0f : 1.0f);
        Paint paint = N;
        paint.setColor(mr2.f(f2, paint.getColor(), this.p));
        float f3 = 1.0f - f2;
        O.setAlpha((int) (r3.getAlpha() * f3 * f));
        N.setAlpha((int) (r3.getAlpha() * f));
        canvas.drawRect(0.0f, 0.0f, this.g + O2, this.h, N);
        if (f2 < 1.0f) {
            canvas.drawRect(0.0f, 0.0f, (this.g + O2) * this.c * f3, this.h, O);
        }
        if (f2 > 0.0f) {
            if (this.C == null || Math.abs(this.D - this.g) > cn.M(8.0f) || this.E != this.p || this.F != this.q) {
                Paint paint2 = this.C;
                if (paint2 == null) {
                    paint2 = new Paint(1);
                    this.C = paint2;
                }
                this.E = this.p;
                this.F = this.q;
                float f4 = this.g;
                this.D = f4;
                int i = this.E;
                paint2.setShader(new LinearGradient(0.0f, 0.0f, f4, 0.0f, new int[]{i, this.F, i}, new float[]{0.0f, 0.2f, 0.4f}, Shader.TileMode.CLAMP));
            }
            this.C.setAlpha((int) (f2 * 255.0f * f));
            canvas.save();
            float pow = ((((float) Math.pow((SystemClock.elapsedRealtime() - this.A) / 270.0f, 0.75d)) % 1.6f) - 0.6f) * this.D;
            canvas.translate(pow, 0.0f);
            canvas.drawRect(-pow, 0.0f, (this.g + 5) - pow, this.h, this.C);
            canvas.restore();
            dg2 dg2Var = this.n;
            if (dg2Var != null) {
                dg2Var.invalidate();
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        this.p = i;
        this.q = i2;
        this.r = i3;
    }

    public final void f() {
        g(false, 0.0f);
    }

    public final void g(boolean z, float f) {
        if (!this.k.X2()) {
            this.c = 1.0f;
            return;
        }
        boolean z2 = this.u;
        this.c = z2 ? 1.0f : f;
        int i = z2 ? this.g : this.a;
        if (z && i != 0 && f == 0.0f) {
            this.t = 0.0f;
        } else if (!z) {
            this.t = 1.0f;
        }
        int ceil = (int) Math.ceil(this.g * f);
        this.a = ceil;
        if (ceil < 0) {
            this.a = 0;
            return;
        }
        int i2 = this.g;
        if (ceil > i2) {
            this.a = i2;
        }
    }

    public final void h(int i, int i2, int i3, int i4) {
        this.g = i;
        this.h = i2;
        float[] fArr = this.G;
        if (fArr == null || fArr.length != ((int) (i / cn.O(3.0f)))) {
            this.G = b((int) (this.g / cn.O(3.0f)));
        }
        if (i3 == i4) {
            this.I = null;
            this.H = null;
        } else {
            if (this.i == i3 && this.j == i4) {
                return;
            }
            this.i = i3;
            this.j = i4;
            this.H = b((int) (i3 / cn.O(3.0f)));
            this.I = b((int) (this.j / cn.O(3.0f)));
        }
    }
}
