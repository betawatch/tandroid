// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class h5a {
    public static final float[] u = new float[3];
    public static final float[] v = {0.0f, 0.55f, 0.65f, 0.75f, 0.85f, 0.95f, 1.0f};
    public boolean c;
    public float d;
    public float e;
    public float f;
    public final Paint p;
    public final Matrix q;
    public RadialGradient r;
    public Bitmap s;
    public BitmapShader t;
    public final d6a a = new d6a();
    public final d6a b = new d6a();
    private final Path[] g = {new Path(), new Path()};
    private final Path h = new Path();
    public final float[] i = new float[1024];
    public final g5a j = new g5a();
    public final g5a k = new g5a();
    public final Matrix l = new Matrix();
    public final Matrix m = new Matrix();
    public final Paint n = new Paint(3);
    public final Paint o = new Paint(1);

    public h5a() {
        Paint paint = new Paint(1);
        this.p = paint;
        this.q = new Matrix();
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
    }

    public static void g(float[] fArr, Path path) {
        path.rewind();
        path.moveTo(fArr[0], fArr[1]);
        for (int i = 1; i < 512; i++) {
            int i2 = i << 1;
            path.lineTo(fArr[i2], fArr[i2 + 1]);
        }
        path.close();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0217 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x021f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, Bitmap bitmap, BitmapShader bitmapShader, float f, float f2, float f3, float f4, int i, int i2) {
        BitmapShader bitmapShader2;
        int i3;
        int i4;
        char c;
        float f5;
        boolean isIdentity;
        int i5;
        d6a d6aVar;
        char c2;
        boolean z;
        int i6;
        int i7;
        int i8;
        float[] fArr;
        if (bitmap == null || bitmap.isRecycled() || f3 <= 0.0f || f4 <= 0.0f) {
            return;
        }
        c(f, f2, f3);
        if (bitmapShader != null) {
            bitmapShader2 = bitmapShader;
        } else if (this.s != bitmap || (bitmapShader2 = this.t) == null) {
            this.s = bitmap;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            bitmapShader2 = new BitmapShader(bitmap, tileMode, tileMode);
            this.t = bitmapShader2;
        }
        Paint paint = this.n;
        paint.setShader(bitmapShader2);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = this.m;
        matrix.reset();
        int i9 = ((i % 360) + 360) % 360;
        if (i9 == 90) {
            matrix.setRotate(90.0f);
            matrix.postTranslate(height, 0.0f);
        } else {
            if (i9 == 180) {
                matrix.setRotate(180.0f);
                matrix.postTranslate(width, height);
            } else if (i9 == 270) {
                matrix.setRotate(270.0f);
                matrix.postTranslate(0.0f, width);
            }
            i3 = height;
            i4 = width;
            float f6 = 0.0f;
            c = 2;
            if (i2 == 1) {
                if (i2 == 2) {
                    f5 = 1.0f;
                }
                isIdentity = matrix.isIdentity();
                if (i9 != 90 && i9 != 270) {
                    width = height;
                    height = width;
                }
                i5 = 0;
                int i10 = 0;
                while (true) {
                    d6aVar = this.a;
                    c2 = c;
                    if (i5 >= d6aVar.e) {
                        paint.setShader(null);
                        return;
                    }
                    int i11 = d6aVar.c[i5];
                    c6a c6aVar = d6aVar.b[i11];
                    float f7 = d6aVar.d[i5] * f4;
                    int i12 = 1 << i11;
                    if ((i10 & i12) == 0 && c6aVar.i > f6) {
                        float f8 = (c6aVar.g * f3) / 2.0f;
                        if (f8 > f6) {
                            if (this.r == null) {
                                int i13 = 7;
                                z = isIdentity;
                                int[] iArr = new int[7];
                                int i14 = 0;
                                while (true) {
                                    fArr = v;
                                    if (i14 >= i13) {
                                        break;
                                    }
                                    int i15 = i14;
                                    float j = rw2.j(fArr[i14], 0.55f, 0.45f, 1.0f, f6);
                                    float f9 = 1.0f - ((3.0f - (j * 2.0f)) * (j * j));
                                    iArr[i15] = ((int) ((f9 * 255.0f) * f9)) << 24;
                                    i14 = i15 + 1;
                                    i10 = i10;
                                    i11 = i11;
                                    i5 = i5;
                                    i13 = 7;
                                    f6 = 0.0f;
                                }
                                i6 = i11;
                                i7 = i5;
                                i8 = i10;
                                this.r = new RadialGradient(0.0f, 0.0f, 1.0f, iArr, fArr, Shader.TileMode.CLAMP);
                            } else {
                                z = isIdentity;
                                i6 = i11;
                                i7 = i5;
                                i8 = i10;
                            }
                            float f10 = 1.1f * f8;
                            Matrix matrix2 = this.q;
                            matrix2.setScale(f10, f10);
                            float f11 = f8 * 0.06f;
                            matrix2.postTranslate((c6aVar.e * f3) + f, (c6aVar.f * f3) + f2 + f11);
                            this.r.setLocalMatrix(matrix2);
                            RadialGradient radialGradient = this.r;
                            Paint paint2 = this.o;
                            paint2.setShader(radialGradient);
                            paint2.setAlpha((int) (c6aVar.i * 61.199997f * f7));
                            canvas.drawCircle((c6aVar.e * f3) + f, rw2.i(c6aVar.f, f3, f2, f11), f10, paint2);
                            i10 = i8 | i12;
                            float[] fArr2 = u;
                            c6aVar.a(height, width, fArr2);
                            float f12 = c6aVar.g * f3;
                            float f13 = fArr2[c2];
                            float f14 = f12 / f13;
                            float f15 = f13 / 2.0f;
                            float f16 = -(fArr2[0] + f15);
                            float f17 = -(f15 + fArr2[1]);
                            Matrix matrix3 = this.l;
                            matrix3.setTranslate(f16, f17);
                            matrix3.postScale(f14, f14);
                            matrix3.postTranslate((c6aVar.e * f3) + f, (c6aVar.f * f3) + f2);
                            if (!z) {
                                matrix3.preConcat(matrix);
                            }
                            bitmapShader2.setLocalMatrix(matrix3);
                            paint.setAlpha((int) (f7 * 255.0f));
                            canvas.drawPath(this.g[i6], paint);
                            f6 = 0.0f;
                            if (c6aVar.i <= 0.0f) {
                                float f18 = (c6aVar.g * f3) / 2.0f;
                                float min = Math.min(0.1f * f18, 2.5f);
                                if (f18 > min) {
                                    Paint paint3 = this.p;
                                    paint3.setStrokeWidth(min);
                                    paint3.setAlpha((int) (c6aVar.i * 21.675001f * f7));
                                    canvas.drawCircle((c6aVar.e * f3) + f, (c6aVar.f * f3) + f2, f18 - min, paint3);
                                }
                            }
                            i5 = i7 + 1;
                            c = c2;
                            isIdentity = z;
                        }
                    }
                    z = isIdentity;
                    i6 = i11;
                    i7 = i5;
                    i8 = i10;
                    i10 = i8 | i12;
                    float[] fArr22 = u;
                    c6aVar.a(height, width, fArr22);
                    float f122 = c6aVar.g * f3;
                    float f132 = fArr22[c2];
                    float f142 = f122 / f132;
                    float f152 = f132 / 2.0f;
                    float f162 = -(fArr22[0] + f152);
                    float f172 = -(f152 + fArr22[1]);
                    Matrix matrix32 = this.l;
                    matrix32.setTranslate(f162, f172);
                    matrix32.postScale(f142, f142);
                    matrix32.postTranslate((c6aVar.e * f3) + f, (c6aVar.f * f3) + f2);
                    if (!z) {
                    }
                    bitmapShader2.setLocalMatrix(matrix32);
                    paint.setAlpha((int) (f7 * 255.0f));
                    canvas.drawPath(this.g[i6], paint);
                    f6 = 0.0f;
                    if (c6aVar.i <= 0.0f) {
                    }
                    i5 = i7 + 1;
                    c = c2;
                    isIdentity = z;
                }
            } else {
                f5 = -1.0f;
            }
            matrix.postScale(f5, i2 != 2 ? -1.0f : 1.0f, i4 / 2.0f, i3 / 2.0f);
            isIdentity = matrix.isIdentity();
            if (i9 != 90) {
                width = height;
                height = width;
            }
            i5 = 0;
            int i102 = 0;
            while (true) {
                d6aVar = this.a;
                c2 = c;
                if (i5 >= d6aVar.e) {
                }
                i5 = i7 + 1;
                c = c2;
                isIdentity = z;
            }
        }
        i4 = height;
        i3 = width;
        float f62 = 0.0f;
        c = 2;
        if (i2 == 1) {
        }
        matrix.postScale(f5, i2 != 2 ? -1.0f : 1.0f, i4 / 2.0f, i3 / 2.0f);
        isIdentity = matrix.isIdentity();
        if (i9 != 90) {
        }
        i5 = 0;
        int i1022 = 0;
        while (true) {
            d6aVar = this.a;
            c2 = c;
            if (i5 >= d6aVar.e) {
            }
            i5 = i7 + 1;
            c = c2;
            isIdentity = z;
        }
    }

    public final void b(Canvas canvas, float f, float f2, float f3, Paint paint) {
        c(f, f2, f3);
        canvas.drawPath(this.h, paint);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    public final void c(float f, float f2, float f3) {
        c6a[] c6aVarArr;
        boolean z;
        d6a d6aVar = this.b;
        float[] fArr = d6aVar.d;
        int[] iArr = d6aVar.c;
        float[] fArr2 = d6aVar.a;
        c6a[] c6aVarArr2 = d6aVar.b;
        d6a d6aVar2 = this.a;
        float[] fArr3 = d6aVar2.d;
        int[] iArr2 = d6aVar2.c;
        c6a[] c6aVarArr3 = d6aVar2.b;
        float[] fArr4 = d6aVar2.a;
        if (this.c && this.d == f && this.e == f2 && this.f == f3) {
            int i = 0;
            z = 1;
            z = 1;
            z = 1;
            z = 1;
            z = 1;
            while (true) {
                if (i < fArr2.length) {
                    if (fArr2[i] != fArr4[i]) {
                        break;
                    } else {
                        i++;
                    }
                } else if (d6aVar.e == d6aVar2.e) {
                    int i2 = 0;
                    while (true) {
                        if (i2 < d6aVar.e) {
                            c6aVarArr = c6aVarArr2;
                            if (iArr[i2] != iArr2[i2] || fArr[i2] != fArr3[i2]) {
                                break;
                            }
                            i2++;
                            c6aVarArr2 = c6aVarArr;
                        } else {
                            c6aVarArr = c6aVarArr2;
                            if (c6aVarArr[0].b(c6aVarArr3[0]) && c6aVarArr[1].b(c6aVarArr3[1])) {
                                return;
                            }
                        }
                    }
                }
            }
            c6aVarArr = c6aVarArr2;
        } else {
            c6aVarArr = c6aVarArr2;
            z = 1;
        }
        int i3 = 0;
        while (true) {
            float[] fArr5 = this.i;
            if (i3 >= 2) {
                c6a[] c6aVarArr4 = c6aVarArr3;
                float f4 = f3 / 2.0f;
                b6a.a(f + f4, f2 + f4, f3, fArr4, fArr5);
                g(fArr5, this.h);
                System.arraycopy(fArr4, 0, fArr2, 0, fArr2.length);
                c6aVarArr[0].c(c6aVarArr4[0]);
                c6aVarArr[z].c(c6aVarArr4[z]);
                System.arraycopy(iArr2, 0, iArr, 0, 3);
                System.arraycopy(fArr3, 0, fArr, 0, 3);
                d6aVar.e = d6aVar2.e;
                this.d = f;
                this.e = f2;
                this.f = f3;
                this.c = z;
                return;
            }
            c6a c6aVar = c6aVarArr3[i3];
            int i4 = i3;
            Path path = this.g[i4];
            b6a.a((c6aVar.e * f3) + f, (c6aVar.f * f3) + f2, c6aVar.g * f3, c6aVar.h, fArr5);
            g(fArr5, path);
            i3 = i4 + 1;
            c6aVarArr3 = c6aVarArr3;
        }
    }

    public final Path d(float f, float f2, float f3, float f4) {
        float[] fArr = this.a.a;
        g5a g5aVar = this.j;
        g5aVar.a(fArr, f, f2, f3, f4);
        return g5aVar.a;
    }

    public final Path e(float f, float f2, float f3) {
        c(f, f2, f3);
        return this.h;
    }

    public final void f(h6a h6aVar, long j) {
        d6a d6aVar = this.a;
        if (h6aVar != null) {
            h6aVar.e(Math.max(0L, j), d6aVar);
            return;
        }
        c6a[] c6aVarArr = d6aVar.b;
        float[] fArr = d6aVar.a;
        int i = 0;
        while (true) {
            float f = 0.0f;
            if (i >= fArr.length) {
                c6a c6aVar = c6aVarArr[0];
                c6aVar.b = 0.0f;
                c6aVar.a = 0.0f;
                c6aVar.d = 1.0f;
                c6aVar.c = 1.0f;
                c6aVar.f = 0.5f;
                c6aVar.e = 0.5f;
                c6aVar.g = 1.0f;
                c6aVar.i = 0.0f;
                System.arraycopy(fArr, 0, c6aVar.h, 0, fArr.length);
                c6a c6aVar2 = c6aVarArr[1];
                c6aVar2.d = 0.0f;
                c6aVar2.c = 0.0f;
                c6aVar2.b = 0.0f;
                c6aVar2.a = 0.0f;
                c6aVar2.g = 0.0f;
                c6aVar2.i = 0.0f;
                d6aVar.e = 0;
                d6aVar.a(1.0f, 0);
                return;
            }
            if (i == 0) {
                f = 1.0f;
            }
            fArr[i] = f;
            i++;
        }
    }

    public final void h(float f, float f2, float f3, float f4, float f5, Path path) {
        float[] fArr = this.a.a;
        g5a g5aVar = this.k;
        g5aVar.a(fArr, f, f2, f3, f4);
        float[] fArr2 = g5aVar.b;
        float max = Math.max(0.0f, Math.min(1.0f, f5)) * 512.0f;
        int i = (int) max;
        path.rewind();
        path.moveTo(fArr2[768], fArr2[769]);
        for (int i2 = 1; i2 <= i; i2++) {
            int i3 = ((i2 + 384) % 512) << 1;
            path.lineTo(fArr2[i3], fArr2[i3 + 1]);
        }
        float f6 = max - i;
        if (f6 <= 0.0f || i >= 512) {
            return;
        }
        int i4 = (i + 384) % 512;
        int i5 = (i4 + 1) % 512;
        int i6 = i4 << 1;
        float f7 = fArr2[i6];
        int i7 = i5 << 1;
        float z = jl4.z(fArr2[i7], f7, f6, f7);
        float f8 = fArr2[i6 + 1];
        path.lineTo(z, jl4.z(fArr2[i7 + 1], f8, f6, f8));
    }
}
