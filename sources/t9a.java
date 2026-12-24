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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class t9a {
    public static Paint N;
    public static Paint O;
    public long A;
    public gn B;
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
    public s9a M;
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
    public yd2 k;
    public byte[] l;
    public fc7 m;
    public yd2 n;
    public boolean o;
    public int p;
    public int q;
    public int r;
    public float s;
    public float t;
    public boolean u;
    public gn v;
    public float w;
    private Path x;
    private Path y;
    public boolean z;

    public final void a(float f, float f2, Path path) {
        float O2 = bm.O(2.0f);
        int E = vu8.E(14.0f, this.h, 2);
        float f3 = f2 * this.w;
        RectF rectF = bm.P;
        float f4 = O2 / 2.0f;
        rectF.set((bm.O(1.0f) + f) - f4, ((-f3) - f4) + bm.M(7.0f) + E, bm.O(1.0f) + f + f4, f3 + f4 + bm.M(7.0f) + E);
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
    public final void c(Canvas canvas, yd2 yd2Var) {
        int i;
        float f;
        float f2;
        float f3;
        float f4;
        RectF rectF;
        s9a s9aVar;
        ArrayList arrayList;
        int i2;
        int i3;
        float[] fArr;
        float[] fArr2;
        fc7 fc7Var;
        if (this.l == null || (i = this.g) == 0 || this.s <= 0.0f) {
            return;
        }
        float O2 = i / bm.O(3.0f);
        if (O2 > 0.1f) {
            float f5 = this.t;
            if (f5 != 1.0f) {
                float f6 = f5 + 0.10666667f;
                this.t = f6;
                if (f6 > 1.0f) {
                    this.t = 1.0f;
                } else {
                    yd2Var.invalidate();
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
            yd2 yd2Var2 = this.k;
            boolean z = (yd2Var2 == null || (fc7Var = yd2Var2.T5) == null || !fc7Var.c5()) ? false : true;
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
                        float O3 = bm.O(3.0f) * f8;
                        float a = t7f.a((f7 * f) - f8, 0.0f, 1.0f);
                        a(O3, j47.z(1.0f, a, bm.O(1.0f), bm.O(this.G[z ? (r3.length - 1) - i4 : i4]) * a), this.x);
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
                    int b = t7f.b((int) Math.floor((f10 / max) * min), 0, min - 1);
                    float f12 = b;
                    if (i7 < b) {
                        a(bm.O(3.0f) * bm.V1(f12, f10, f9), bm.O(bm.V1(fArr6[z ? (fArr6.length - 1) - b : b], fArr7[z ? (fArr7.length - 1) - i8 : i8], f9)), this.x);
                        i7 = b;
                    } else {
                        float O4 = bm.O(3.0f) * bm.V1(f12, f10, f9);
                        if (z) {
                            b = (fArr6.length - 1) - b;
                        }
                        a(O4, bm.O(bm.V1(fArr6[b], fArr7[z ? (fArr7.length - 1) - i8 : i8], f9)), this.y);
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
                canvas.clipRect(0.0f, 0.0f, m0c.B(this.K, this.L, 1.0f, bm.O(f2) * f), this.h);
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
                    this.M = new s9a(new gx9(this, (byte) 19));
                }
                float f13 = this.K;
                if (f13 < 0.99f && (fArr = this.G) != null) {
                    int i9 = (int) ((1.0f - f13) * f);
                    if (z) {
                        i9 = (int) ((f - 1.0f) - i9);
                    }
                    if (i9 >= 0 && i9 < fArr.length) {
                        float O5 = bm.O(this.G[i9]) * t7f.a((f7 * f) - i9, 0.0f, 1.0f);
                        rectF = bm.P;
                        float O6 = bm.O(f2) * (1.0f - this.K) * f;
                        float O7 = bm.O(2.0f);
                        int E = vu8.E(14.0f, this.h, 2);
                        float f14 = O5 * this.w;
                        float f15 = O7 / 2.0f;
                        rectF.set((bm.O(1.0f) + O6) - f15, ((-f14) - f15) + bm.M(7.0f) + E, bm.O(1.0f) + O6 + f15, f14 + f15 + bm.M(7.0f) + E);
                        s9aVar = this.M;
                        s9aVar.d.setColor(this.q);
                        s9aVar.e = rectF;
                        float f16 = this.L;
                        Paint paint = s9aVar.d;
                        ArrayList arrayList2 = s9aVar.c;
                        arrayList = s9aVar.b;
                        long currentTimeMillis = System.currentTimeMillis();
                        long min2 = Math.min(20L, currentTimeMillis - s9aVar.f);
                        s9aVar.f = currentTimeMillis;
                        i2 = 0;
                        while (i2 < arrayList.size()) {
                            r9a r9aVar = (r9a) arrayList.get(i2);
                            float f17 = min2;
                            float f18 = r9aVar.f - (f17 / r9aVar.g);
                            r9aVar.f = f18;
                            if (f18 < 0.0f) {
                                arrayList2.add(r9aVar);
                                arrayList.remove(i2);
                                i2--;
                            } else {
                                float f19 = r9aVar.a;
                                float f20 = r9aVar.d;
                                float f21 = r9aVar.c;
                                r9aVar.a = (((f20 * f21) * f17) / 500.0f) + f19;
                                float f22 = r9aVar.b;
                                float f23 = r9aVar.e;
                                r9aVar.b = (((f21 * f23) * f17) / 500.0f) + f22;
                                r9aVar.e = f23 - ((bm.M(0.33f) * min2) / 500.0f);
                            }
                            i2++;
                        }
                        if (s9aVar.e != null) {
                            int min3 = Math.min(4, 250 - arrayList.size());
                            for (int i10 = 0; i10 < min3; i10++) {
                                r9a r9aVar2 = arrayList2.isEmpty() ? new r9a() : (r9a) arrayList2.remove(0);
                                RectF rectF2 = s9aVar.e;
                                float f24 = rectF2.left;
                                float width = rectF2.width();
                                SecureRandom secureRandom = Utilities.b;
                                r9aVar2.a = (secureRandom.nextFloat() * width) + f24;
                                RectF rectF3 = s9aVar.e;
                                r9aVar2.b = (secureRandom.nextFloat() * rectF3.height()) + rectF3.top;
                                double nextInt = (secureRandom.nextInt(xw7.d3) - 125) * 0.017453292519943295d;
                                r9aVar2.d = ((float) (Math.cos(nextInt) - Math.sin(nextInt))) * 0.8f;
                                r9aVar2.e = ((float) (Math.cos(nextInt) + Math.sin(nextInt))) - 0.2f;
                                r9aVar2.f = 1.0f;
                                r9aVar2.c = bm.M((secureRandom.nextFloat() * 7.0f) + 10.0f);
                                r9aVar2.g = bm.Y1(secureRandom.nextFloat(), 420, 550);
                                arrayList.add(r9aVar2);
                            }
                        }
                        for (i3 = 0; i3 < arrayList.size(); i3++) {
                            r9a r9aVar3 = (r9a) arrayList.get(i3);
                            paint.setAlpha((int) (255.0f * f16 * r9aVar3.f));
                            canvas.drawPoint(r9aVar3.a, r9aVar3.b, paint);
                        }
                        s9aVar.a.run();
                    }
                }
                rectF = null;
                s9aVar = this.M;
                s9aVar.d.setColor(this.q);
                s9aVar.e = rectF;
                float f162 = this.L;
                Paint paint2 = s9aVar.d;
                ArrayList arrayList22 = s9aVar.c;
                arrayList = s9aVar.b;
                long currentTimeMillis2 = System.currentTimeMillis();
                long min22 = Math.min(20L, currentTimeMillis2 - s9aVar.f);
                s9aVar.f = currentTimeMillis2;
                i2 = 0;
                while (i2 < arrayList.size()) {
                }
                if (s9aVar.e != null) {
                }
                while (i3 < arrayList.size()) {
                }
                s9aVar.a.run();
            }
        }
    }

    public final void d(Canvas canvas, float f) {
        gn gnVar = this.B;
        float O2 = bm.O(2.0f);
        fc7 fc7Var = this.m;
        boolean z = fc7Var != null && fc7Var.k.media_unread && !fc7Var.X3() && this.c <= 0.0f;
        this.u = z;
        N.setColor(z ? this.q : this.o ? this.r : this.p);
        O.setColor(this.q);
        gnVar.a = this.n;
        float f2 = gnVar.f(false, (!this.z || MediaController.y().H(this.m)) ? 0.0f : 1.0f);
        Paint paint = N;
        paint.setColor(fp2.f(f2, paint.getColor(), this.p));
        float f3 = 1.0f - f2;
        O.setAlpha((int) (r3.getAlpha() * f3 * f));
        N.setAlpha((int) (r3.getAlpha() * f));
        canvas.drawRect(0.0f, 0.0f, this.g + O2, this.h, N);
        if (f2 < 1.0f) {
            canvas.drawRect(0.0f, 0.0f, (this.g + O2) * this.c * f3, this.h, O);
        }
        if (f2 > 0.0f) {
            if (this.C == null || Math.abs(this.D - this.g) > bm.M(8.0f) || this.E != this.p || this.F != this.q) {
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
            yd2 yd2Var = this.n;
            if (yd2Var != null) {
                yd2Var.invalidate();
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
        if (fArr == null || fArr.length != ((int) (i / bm.O(3.0f)))) {
            this.G = b((int) (this.g / bm.O(3.0f)));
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
            this.H = b((int) (i3 / bm.O(3.0f)));
            this.I = b((int) (this.j / bm.O(3.0f)));
        }
    }
}
