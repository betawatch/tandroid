package org.telegram.utils.twidget;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.os.Build;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import org.json.JSONArray;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class y {
    public final RectF A;
    public final RectF B;
    public final Matrix C;
    public long D;
    public long E;
    public final Paint a = new Paint(1);
    public final Paint b;
    public final Paint c;
    public final Paint d;
    private final Path e;
    private final Path f;
    private final Path g;
    public final RectF h;
    public final RectF i;
    public final float[] j;
    public final float[] k;
    public final Matrix l;
    public final HashMap m;
    public final IdentityHashMap n;
    public final float[] o;
    public final RectF p;
    public final RectF q;
    public final float[] r;
    public boolean s;
    public boolean t;
    public float[] u;
    public int v;
    public int w;
    public int x;
    public long y;
    public long z;

    public y() {
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Paint(2);
        this.d = new Paint(1);
        this.e = new Path();
        this.f = new Path();
        this.g = new Path();
        this.h = new RectF();
        this.i = new RectF();
        this.j = new float[8];
        this.k = new float[8];
        this.l = new Matrix();
        this.m = new HashMap();
        this.n = new IdentityHashMap();
        this.o = new float[9];
        this.p = new RectF();
        this.q = new RectF();
        this.r = new float[8];
        this.u = new float[64];
        this.z = 67108864L;
        this.A = new RectF();
        this.B = new RectF();
        this.C = new Matrix();
        paint.setStyle(Paint.Style.STROKE);
    }

    public static void e(JSONArray jSONArray, float[] fArr, int i, float... fArr2) {
        int i2 = 0;
        while (i2 < i) {
            float f = i2 < fArr2.length ? fArr2[i2] : 0.0f;
            if (jSONArray != null && i2 < jSONArray.length()) {
                f = (float) jSONArray.optDouble(i2, f);
            }
            fArr[i2] = f;
            i2++;
        }
    }

    public static long i(float f, float f2, float f3) {
        double d = f3;
        double ceil = Math.ceil(f * d);
        double ceil2 = Math.ceil(f2 * d);
        if (ceil <= 0.0d || ceil2 <= 0.0d) {
            return 0L;
        }
        return (long) Math.min(ceil * ceil2, 1.0E15d);
    }

    public static float k(rq2 rq2Var, RectF rectF) {
        int[] iArr = (int[]) rq2Var.b;
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        for (int i = 0; i < iArr.length; i++) {
            float max = Math.max(0.0f, ((float[]) rq2Var.f)[i]);
            int i2 = iArr[i];
            if (i2 == 0) {
                float f5 = max * 3.0f;
                f += f5;
                f2 += f5;
                f3 += f5;
                f4 += f5;
            } else if (i2 == 9) {
                float f6 = ((float[]) rq2Var.d)[i];
                float f7 = ((float[]) rq2Var.e)[i];
                float f8 = max * 1.5f;
                f = Math.max(f, f8 - f6);
                f3 = Math.max(f3, f6 + f8);
                f2 = Math.max(f2, f8 - f7);
                f4 = Math.max(f4, f8 + f7);
            }
        }
        rectF.set(rectF.left - f, rectF.top - f2, rectF.right + f3, rectF.bottom + f4);
        return Math.max(Math.max(f, f3), Math.max(f2, f4));
    }

    public static rq2 l(re reVar) {
        int e0 = reVar.e0(64, 5);
        rq2 rq2Var = new rq2(e0);
        for (int i = 0; i < e0; i++) {
            ((int[]) rq2Var.b)[i] = reVar.q0();
            ((float[]) rq2Var.f)[i] = reVar.j0();
            ((float[]) rq2Var.d)[i] = reVar.j0();
            ((float[]) rq2Var.e)[i] = reVar.j0();
            ((int[]) rq2Var.c)[i] = reVar.q0();
        }
        return rq2Var;
    }

    public static void n(re reVar, int i, int[] iArr, float[] fArr) {
        for (int i2 = 0; i2 < i; i2++) {
            float max = Math.max(0.0f, Math.min(1.0f, reVar.j0()));
            iArr[i2] = reVar.q0();
            if (i > 1) {
                fArr[i2] = max;
            }
        }
        if (i == 1) {
            iArr[1] = iArr[0];
        }
    }

    public final void b(Path path, RectF rectF, float f) {
        if (!this.s) {
            path.addRect(rectF, Path.Direction.CW);
            return;
        }
        int i = 0;
        while (true) {
            float[] fArr = this.j;
            if (i >= 8) {
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                return;
            } else {
                fArr[i] = Math.max(this.r[i] + f, 0.0f);
                i++;
            }
        }
    }

    public final void c(int i, int i2) {
        this.v = 0;
        this.w = 0;
        this.y = 0L;
        this.x = 0;
        this.z = Math.max(67108864L, (Math.max(0, i) << 3) * Math.max(0, i2));
    }

    public final void d(Canvas canvas, Paint paint) {
        float f;
        if (this.s) {
            float[] fArr = this.r;
            f = fArr[0];
            int i = 1;
            while (true) {
                if (i >= 8) {
                    break;
                }
                if (fArr[i] != f) {
                    f = -1.0f;
                    break;
                }
                i++;
            }
        } else {
            f = 0.0f;
        }
        RectF rectF = this.p;
        if (f == 0.0f) {
            canvas.drawRect(rectF, paint);
        } else {
            if (f > 0.0f) {
                canvas.drawRoundRect(rectF, f, f, paint);
                return;
            }
            Path path = this.e;
            o(rectF, path);
            canvas.drawPath(path, paint);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x055e  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x05aa  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x05e6 A[LOOP:2: B:243:0x05e4->B:244:0x05e6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:248:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x05df  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x059c  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0587  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x04fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Canvas canvas, aod aodVar, int i, yod yodVar, float f, boolean z) {
        p7b p7bVar;
        int i2;
        Matrix matrix;
        ArrayList arrayList;
        p7b p7bVar2;
        Paint paint;
        p7b p7bVar3;
        int i3;
        Shader shader;
        int i4;
        int i5;
        int i6;
        float f2;
        int i7;
        int i8;
        float[] fArr;
        float f3;
        float f4;
        Shader shader2;
        int i9;
        float f5;
        Shader shader3;
        int i10;
        Paint.Cap cap;
        int i11;
        int i12;
        float f6;
        float[] fArr2;
        int i13;
        Matrix matrix2;
        boolean z2;
        RectF rectF;
        long i14;
        boolean z3;
        int i15;
        BlurMaskFilter blurMaskFilter;
        float f7;
        p7b p7bVar4;
        int[] iArr = aodVar.f;
        p7b p7bVar5 = new p7b(canvas);
        Matrix matrix3 = (Matrix) p7bVar5.f;
        ArrayList arrayList2 = (ArrayList) p7bVar5.h;
        re reVar = new re(aodVar);
        int i16 = 0;
        while (i16 < i) {
            Canvas canvas2 = (Canvas) p7bVar5.d;
            int q0 = reVar.q0();
            int i17 = q0 & j38.d4;
            int i18 = q0 >>> 8;
            int i19 = i18 & 1;
            RectF rectF2 = this.p;
            if (i19 != 0) {
                float j0 = reVar.j0();
                float j02 = reVar.j0();
                p7bVar = p7bVar5;
                rectF2.set(j0, j02, j0 + reVar.j0(), j02 + reVar.j0());
            } else {
                p7bVar = p7bVar5;
                rectF2.setEmpty();
            }
            boolean z4 = (i18 & 2) != 0;
            this.s = z4;
            float[] fArr3 = this.r;
            if (z4) {
                reVar.k0(8, fArr3);
            }
            boolean z5 = (i18 & 4) != 0;
            this.t = z5;
            RectF rectF3 = this.q;
            if (z5) {
                float j03 = reVar.j0();
                float j04 = reVar.j0();
                i2 = 1;
                rectF3.set(j03, j04, j03 + reVar.j0(), j04 + reVar.j0());
            } else {
                i2 = 1;
            }
            RectF rectF4 = this.i;
            float[] fArr4 = this.o;
            float[] fArr5 = this.k;
            Paint paint2 = this.b;
            int i20 = i16;
            Paint paint3 = this.a;
            RectF rectF5 = this.h;
            int[] iArr2 = iArr;
            switch (i17) {
                case 0:
                    matrix = matrix3;
                    arrayList = arrayList2;
                    p7bVar2 = p7bVar;
                    int q02 = reVar.q0();
                    if (this.t) {
                        canvas2.save();
                        canvas2.clipRect(rectF3);
                    }
                    paint3.setShader(null);
                    paint3.setColor(q02);
                    d(canvas2, paint3);
                    if (this.t) {
                        canvas2.restore();
                    }
                    i16 = i20 + 1;
                    p7bVar5 = p7bVar2;
                    iArr = iArr2;
                    arrayList2 = arrayList;
                    matrix3 = matrix;
                case 1:
                    matrix = matrix3;
                    arrayList = arrayList2;
                    p7bVar2 = p7bVar;
                    paint2.setColor(reVar.q0());
                    paint2.setStrokeWidth(reVar.j0());
                    paint2.setStrokeCap(Paint.Cap.BUTT);
                    paint2.setStrokeJoin(Paint.Join.MITER);
                    paint2.setPathEffect(null);
                    d(canvas2, paint2);
                    i16 = i20 + 1;
                    p7bVar5 = p7bVar2;
                    iArr = iArr2;
                    arrayList2 = arrayList;
                    matrix3 = matrix;
                case 2:
                    matrix = matrix3;
                    arrayList = arrayList2;
                    p7bVar2 = p7bVar;
                    int q03 = reVar.q0();
                    paint3.setShader(null);
                    paint3.setColor(q03);
                    canvas2.drawOval(rectF2, paint3);
                    i16 = i20 + 1;
                    p7bVar5 = p7bVar2;
                    iArr = iArr2;
                    arrayList2 = arrayList;
                    matrix3 = matrix;
                case 3:
                    matrix = matrix3;
                    arrayList = arrayList2;
                    p7bVar2 = p7bVar;
                    int q04 = reVar.q0();
                    float j05 = reVar.j0();
                    rectF5.set(rectF2);
                    float f8 = j05 / 2.0f;
                    rectF5.inset(f8, f8);
                    paint2.setColor(q04);
                    paint2.setStrokeWidth(j05);
                    paint2.setStrokeCap(Paint.Cap.BUTT);
                    paint2.setStrokeJoin(Paint.Join.MITER);
                    paint2.setPathEffect(null);
                    canvas2.drawOval(rectF5, paint2);
                    i16 = i20 + 1;
                    p7bVar5 = p7bVar2;
                    iArr = iArr2;
                    arrayList2 = arrayList;
                    matrix3 = matrix;
                case 4:
                    matrix = matrix3;
                    arrayList = arrayList2;
                    p7bVar2 = p7bVar;
                    int q05 = reVar.q0();
                    int q06 = reVar.q0();
                    float j06 = reVar.j0();
                    float j07 = reVar.j0();
                    int q07 = reVar.q0();
                    Paint deviceFont = yodVar.deviceFont(q06);
                    if (deviceFont == null) {
                        paint = null;
                    } else {
                        IdentityHashMap identityHashMap = this.n;
                        paint = (Paint) identityHashMap.get(deviceFont);
                        if (paint == null) {
                            if (identityHashMap.size() >= 64) {
                                identityHashMap.clear();
                            }
                            paint = new Paint(deviceFont);
                            identityHashMap.put(deviceFont, paint);
                        }
                    }
                    if (paint != null) {
                        if (q07 >= 0) {
                            String[] strArr = aodVar.g;
                            if (q07 < strArr.length) {
                                int i21 = iArr2[q07];
                                int i22 = this.x;
                                if (i21 <= TLObject.FLAG_20 - i22) {
                                    this.x = i22 + i21;
                                    if (q07 < 0 || q07 >= strArr.length) {
                                        throw aod.a();
                                    }
                                    String str = strArr[q07];
                                    if (str == null) {
                                        str = new String(aodVar.a.array(), aodVar.e[q07], iArr2[q07], StandardCharsets.UTF_8);
                                        strArr[q07] = str;
                                    }
                                    paint.setColor(q05);
                                    paint.setShader(null);
                                    canvas2.save();
                                    float f9 = 1.0f / f;
                                    canvas2.scale(f9, f9);
                                    canvas2.drawText(str, j06 * f, j07 * f, paint);
                                    canvas2.restore();
                                } else {
                                    continue;
                                }
                            }
                        }
                        throw aod.a();
                    }
                    continue;
                    i16 = i20 + 1;
                    p7bVar5 = p7bVar2;
                    iArr = iArr2;
                    arrayList2 = arrayList;
                    matrix3 = matrix;
                    break;
                case 5:
                    matrix = matrix3;
                    arrayList = arrayList2;
                    p7bVar2 = p7bVar;
                    if (reVar.q0() == 0) {
                        i2 = 0;
                    }
                    int q08 = reVar.q0();
                    Bitmap canvas3 = i2 != 0 ? yodVar.canvas(q08) : yodVar.image(q08);
                    if (canvas3 != null) {
                        canvas2.save();
                        if (this.t) {
                            canvas2.clipRect(rectF3);
                        }
                        if (this.s) {
                            if (!this.t) {
                                rectF3 = rectF2;
                            }
                            Path path = this.f;
                            o(rectF3, path);
                            canvas2.clipPath(path);
                        }
                        canvas2.drawBitmap(canvas3, (Rect) null, rectF2, this.c);
                        canvas2.restore();
                    }
                    i16 = i20 + 1;
                    p7bVar5 = p7bVar2;
                    iArr = iArr2;
                    arrayList2 = arrayList;
                    matrix3 = matrix;
                case 6:
                case 7:
                case 8:
                    matrix = matrix3;
                    arrayList = arrayList2;
                    p7b p7bVar6 = p7bVar;
                    reVar.k0(4, fArr5);
                    float f10 = fArr5[0];
                    float f11 = fArr5[1];
                    float f12 = fArr5[2];
                    float f13 = fArr5[3];
                    int e0 = reVar.e0(TLObject.FLAG_12, 2);
                    if (e0 == 0) {
                        p7bVar2 = p7bVar6;
                    } else {
                        int max = Math.max(2, e0);
                        p7bVar2 = p7bVar6;
                        int[] iArr3 = new int[max];
                        float[] fArr6 = e0 == 1 ? new float[]{0.0f, 1.0f} : new float[e0];
                        n(reVar, e0, iArr3, fArr6);
                        canvas2.save();
                        if (this.t) {
                            canvas2.clipRect(rectF3);
                        }
                        Path path2 = this.f;
                        o(rectF2, path2);
                        canvas2.clipPath(path2);
                        paint3.setColor(-16777216);
                        if (i17 != 6) {
                            float[] fArr7 = fArr6;
                            if (i17 == 7) {
                                float max2 = Math.max(f12, 0.01f);
                                float max3 = Math.max(f13, 0.01f);
                                paint3.setShader(new RadialGradient(f10, f11, max2, iArr3, fArr7, Shader.TileMode.CLAMP));
                                canvas2.translate(f10, f11);
                                canvas2.scale(1.0f, max3 / max2);
                                canvas2.translate(-f10, -f11);
                            } else {
                                paint3.setShader(new SweepGradient(f10, f11, iArr3, fArr7));
                                canvas2.rotate(f12 - 90.0f, f10, f11);
                            }
                        } else if (max > 16) {
                            double d = f12 - f10;
                            double d2 = f13 - f11;
                            float hypot = (float) Math.hypot(d, d2);
                            if (hypot > 0.0f) {
                                canvas2.translate(f10, f11);
                                canvas2.rotate((float) Math.toDegrees(Math.atan2(d2, d)));
                                int length = fArr6.length - 1;
                                int i23 = iArr3[0];
                                paint3.setShader(null);
                                paint3.setColor(i23);
                                canvas2.drawRect(-8000.0f, -8000.0f, fArr6[0] * hypot, 8000.0f, paint3);
                                int i24 = 0;
                                while (i24 < length) {
                                    float f14 = fArr6[i24] * hypot;
                                    int i25 = i24 + 1;
                                    float f15 = fArr6[i25] * hypot;
                                    if (f15 > f14) {
                                        int i26 = iArr3[i24];
                                        if (i26 == iArr3[i25]) {
                                            paint3.setShader(null);
                                            paint3.setColor(i26);
                                        } else {
                                            paint3.setColor(-16777216);
                                            paint3.setShader(new LinearGradient(f14, 0.0f, f15, 0.0f, iArr3[i24], iArr3[i25], Shader.TileMode.CLAMP));
                                        }
                                        canvas2.drawRect(f14, -8000.0f, f15, 8000.0f, paint3);
                                    }
                                    i24 = i25;
                                }
                                int i27 = iArr3[length];
                                paint3.setShader(null);
                                paint3.setColor(i27);
                                canvas2.drawRect(fArr6[length] * hypot, -8000.0f, 8000.0f, 8000.0f, paint3);
                                paint3.setShader(null);
                            }
                            canvas2.restore();
                        } else {
                            paint3.setShader(new LinearGradient(f10, f11, f12, f13, iArr3, fArr6, Shader.TileMode.CLAMP));
                        }
                        canvas2.drawRect(rectF2.left - 4000.0f, rectF2.top - 4000.0f, rectF2.right + 4000.0f, rectF2.bottom + 4000.0f, paint3);
                        paint3.setShader(null);
                        canvas2.restore();
                    }
                    i16 = i20 + 1;
                    p7bVar5 = p7bVar2;
                    iArr = iArr2;
                    arrayList2 = arrayList;
                    matrix3 = matrix;
                case 9:
                    matrix = matrix3;
                    arrayList = arrayList2;
                    p7bVar3 = p7bVar;
                    boolean z6 = reVar.q0() != 0;
                    canvas2.save();
                    p7bVar3.u(false);
                    Path path3 = this.f;
                    if (z6) {
                        m(reVar, path3);
                    } else {
                        o(rectF2, path3);
                    }
                    canvas2.clipPath(path3);
                    p7bVar2 = p7bVar3;
                    i16 = i20 + 1;
                    p7bVar5 = p7bVar2;
                    iArr = iArr2;
                    arrayList2 = arrayList;
                    matrix3 = matrix;
                case 10:
                case 13:
                    matrix = matrix3;
                    arrayList = arrayList2;
                    p7bVar3 = p7bVar;
                    if (p7bVar3.a > 0) {
                        p7bVar3.t();
                    }
                    p7bVar2 = p7bVar3;
                    i16 = i20 + 1;
                    p7bVar5 = p7bVar2;
                    iArr = iArr2;
                    arrayList2 = arrayList;
                    matrix3 = matrix;
                case 11:
                    arrayList = arrayList2;
                    p7bVar3 = p7bVar;
                    Matrix matrix4 = matrix3;
                    if (reVar.q0() != 0) {
                        Path path4 = this.e;
                        m(reVar, path4);
                        int q09 = reVar.q0();
                        int i28 = q09 & 1;
                        if (i28 != 0) {
                            int q010 = reVar.q0();
                            if (q010 == 0) {
                                i3 = reVar.q0();
                            } else {
                                shader = h(reVar, q010);
                                i3 = 0;
                                i4 = (q09 & 2) == 0 ? i2 : 0;
                                if (i4 == 0) {
                                    int q011 = reVar.q0();
                                    int q012 = reVar.q0();
                                    Shader h = q012 != 0 ? h(reVar, q012) : null;
                                    float j08 = reVar.j0();
                                    int q013 = reVar.q0();
                                    int q014 = reVar.q0();
                                    f2 = reVar.j0();
                                    i5 = i4;
                                    i6 = i28;
                                    int e02 = reVar.e0(1024, i2);
                                    if (e02 > 0) {
                                        fArr2 = new float[e02];
                                        reVar.k0(e02, fArr2);
                                    } else {
                                        fArr2 = null;
                                    }
                                    matrix = matrix4;
                                    f3 = j08;
                                    f4 = reVar.j0();
                                    shader2 = h;
                                    i7 = q013;
                                    i9 = q011;
                                    fArr = fArr2;
                                    i8 = q014;
                                } else {
                                    i5 = i4;
                                    i6 = i28;
                                    f2 = 4.0f;
                                    matrix = matrix4;
                                    i7 = 0;
                                    i8 = 0;
                                    fArr = null;
                                    f3 = 0.0f;
                                    f4 = 0.0f;
                                    shader2 = null;
                                    i9 = 0;
                                }
                                f5 = f2;
                                Shader shader4 = shader2;
                                if (shader == null) {
                                    paint3.setColor(-16777216);
                                    paint3.setShader(shader);
                                    canvas2.drawPath(path4, paint3);
                                    paint3.setShader(null);
                                } else if (i6 != 0 && (i3 >>> 24) != 0) {
                                    paint3.setShader(null);
                                    paint3.setColor(i3);
                                    canvas2.drawPath(path4, paint3);
                                }
                                shader3 = f3 > 0.0f ? null : shader4;
                                if (i5 != 0 && (((i9 >>> 24) != 0 || shader3 != null) && f3 > 0.0f)) {
                                    paint2.setColor(shader3 == null ? -16777216 : i9);
                                    paint2.setShader(shader3);
                                    paint2.setStrokeWidth(f3);
                                    if (i7 != 1) {
                                        cap = Paint.Cap.ROUND;
                                        i10 = 2;
                                    } else {
                                        i10 = 2;
                                        cap = i7 == 2 ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
                                    }
                                    paint2.setStrokeCap(cap);
                                    paint2.setStrokeJoin(i8 != 1 ? Paint.Join.ROUND : i8 == i10 ? Paint.Join.BEVEL : Paint.Join.MITER);
                                    paint2.setStrokeMiter(f5);
                                    paint2.setPathEffect(null);
                                    if (fArr != null && fArr.length != 0) {
                                        int length2 = fArr.length;
                                        i11 = length2 % 2 != 1 ? length2 << 1 : length2;
                                        float[] fArr8 = new float[i11];
                                        f6 = 0.0f;
                                        for (i12 = 0; i12 < i11; i12++) {
                                            float max4 = Math.max(0.0f, fArr[i12 % length2]);
                                            fArr8[i12] = max4;
                                            f6 += max4;
                                        }
                                        if (f6 > 0.0f) {
                                            paint2.setPathEffect(new DashPathEffect(fArr8, f4));
                                        }
                                    }
                                    canvas2.drawPath(path4, paint2);
                                    paint2.setPathEffect(null);
                                    paint2.setShader(null);
                                }
                            }
                        } else {
                            i3 = 0;
                        }
                        shader = null;
                        if ((q09 & 2) == 0) {
                        }
                        if (i4 == 0) {
                        }
                        f5 = f2;
                        Shader shader42 = shader2;
                        if (shader == null) {
                        }
                        if (f3 > 0.0f) {
                        }
                        if (i5 != 0) {
                            paint2.setColor(shader3 == null ? -16777216 : i9);
                            paint2.setShader(shader3);
                            paint2.setStrokeWidth(f3);
                            if (i7 != 1) {
                            }
                            paint2.setStrokeCap(cap);
                            paint2.setStrokeJoin(i8 != 1 ? Paint.Join.ROUND : i8 == i10 ? Paint.Join.BEVEL : Paint.Join.MITER);
                            paint2.setStrokeMiter(f5);
                            paint2.setPathEffect(null);
                            if (fArr != null) {
                                int length22 = fArr.length;
                                if (length22 % 2 != 1) {
                                }
                                float[] fArr82 = new float[i11];
                                f6 = 0.0f;
                                while (i12 < i11) {
                                }
                                if (f6 > 0.0f) {
                                }
                            }
                            canvas2.drawPath(path4, paint2);
                            paint2.setPathEffect(null);
                            paint2.setShader(null);
                        }
                    } else {
                        matrix = matrix4;
                    }
                    p7bVar2 = p7bVar3;
                    i16 = i20 + 1;
                    p7bVar5 = p7bVar2;
                    iArr = iArr2;
                    arrayList2 = arrayList;
                    matrix3 = matrix;
                    break;
                case 12:
                    Matrix matrix5 = matrix3;
                    arrayList = arrayList2;
                    p7b p7bVar7 = p7bVar;
                    reVar.k0(6, fArr5);
                    float j09 = reVar.j0();
                    int i29 = reVar.q0() != 0 ? i2 : 0;
                    fArr4[0] = fArr5[0];
                    fArr4[i2] = fArr5[2];
                    fArr4[2] = fArr5[4];
                    fArr4[3] = fArr5[i2];
                    fArr4[4] = fArr5[3];
                    fArr4[5] = fArr5[5];
                    fArr4[6] = 0.0f;
                    fArr4[7] = 0.0f;
                    fArr4[8] = 1.0f;
                    Matrix matrix6 = this.l;
                    matrix6.setValues(fArr4);
                    if (j09 >= 1.0f || i29 != 0) {
                        i13 = i29;
                        matrix2 = matrix5;
                        canvas2.save();
                        z2 = false;
                    } else {
                        int round = Math.round(Math.max(0.0f, Math.min(1.0f, j09)) * 255.0f);
                        boolean isEmpty = rectF2.isEmpty();
                        if (isEmpty) {
                            rectF = null;
                        } else {
                            matrix6.mapRect(rectF5, rectF2);
                            rectF5.inset(-1.0f, -1.0f);
                            rectF = rectF5;
                        }
                        if (p7bVar7.c >= 32) {
                            z3 = isEmpty;
                            i13 = i29;
                            matrix2 = matrix5;
                        } else {
                            RectF rectF6 = this.A;
                            if (rectF == null) {
                                i14 = i(rectF6.width(), rectF6.height(), f);
                                matrix2 = matrix5;
                                i13 = i29;
                                z3 = isEmpty;
                            } else {
                                RectF rectF7 = this.B;
                                matrix2 = matrix5;
                                matrix2.mapRect(rectF7, rectF);
                                i14 = rectF7.intersect(rectF6) ? i(rectF7.width(), rectF7.height(), f) : 0L;
                                z3 = isEmpty;
                                i13 = i29;
                            }
                            long j = this.E;
                            long j2 = this.D;
                            if (i14 <= j - j2) {
                                this.D = j2 + i14;
                                if (i2 != 0) {
                                    canvas2.save();
                                } else if (z3) {
                                    canvas2.saveLayerAlpha(null, round);
                                } else {
                                    canvas2.saveLayerAlpha(rectF5, round);
                                }
                                z2 = i2;
                            }
                        }
                        i2 = 0;
                        if (i2 != 0) {
                        }
                        z2 = i2;
                    }
                    p7bVar7.u(z2);
                    canvas2.concat(matrix6);
                    matrix2.preConcat(matrix6);
                    if (i13 != 0) {
                        canvas2.clipRect(0, 0, 0, 0);
                    }
                    p7bVar2 = p7bVar7;
                    matrix = matrix2;
                    i16 = i20 + 1;
                    p7bVar5 = p7bVar2;
                    iArr = iArr2;
                    arrayList2 = arrayList;
                    matrix3 = matrix;
                case 14:
                    p7bVar3 = p7bVar;
                    int q015 = reVar.q0();
                    reVar.k0(4, fArr5);
                    int i30 = reVar.q0() != 0 ? i2 : 0;
                    float f16 = fArr5[0];
                    float f17 = fArr5[i2];
                    int i31 = i30;
                    float max5 = Math.max(fArr5[2], 0.0f);
                    float f18 = fArr5[3];
                    rectF4.set(rectF2);
                    if (rectF4.isEmpty() || (q015 >>> 24) == 0 || ((i15 = Build.VERSION.SDK_INT) < 28 && (max5 / 2.0f) * f > 0.5f)) {
                        matrix = matrix3;
                        arrayList = arrayList2;
                    } else {
                        Paint paint4 = this.d;
                        paint4.setColor(q015);
                        float f19 = (max5 / 2.0f) * f;
                        if (f19 > 0.5f) {
                            float f20 = ((f19 - 0.5f) / 0.57735f) / f;
                            arrayList = arrayList2;
                            Float valueOf = Float.valueOf(f20);
                            matrix = matrix3;
                            HashMap hashMap = this.m;
                            blurMaskFilter = (BlurMaskFilter) hashMap.get(valueOf);
                            if (blurMaskFilter == null) {
                                if (hashMap.size() >= 32) {
                                    hashMap.clear();
                                }
                                BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(f20, BlurMaskFilter.Blur.NORMAL);
                                hashMap.put(Float.valueOf(f20), blurMaskFilter2);
                                blurMaskFilter = blurMaskFilter2;
                            }
                        } else {
                            matrix = matrix3;
                            arrayList = arrayList2;
                            blurMaskFilter = null;
                        }
                        paint4.setMaskFilter(blurMaskFilter);
                        if (this.s) {
                            f7 = fArr3[0];
                            int i32 = i2;
                            while (true) {
                                if (i32 < 8) {
                                    if (fArr3[i32] != f7) {
                                        f7 = -1.0f;
                                    } else {
                                        i32++;
                                    }
                                }
                            }
                        } else {
                            f7 = 0.0f;
                        }
                        if (i31 != 0 || f7 < 0.0f) {
                            this.g.rewind();
                            float f21 = rectF4.left;
                            float f22 = rectF4.top;
                            if (i31 != 0) {
                                float abs = Math.abs(f17) + Math.abs(f16) + Math.abs(f18) + (1.5f * max5) + 2.0f;
                                rectF5.set(f21 - abs, f22 - abs, rectF4.right + abs, rectF4.bottom + abs);
                                this.g.addRect(rectF5, Path.Direction.CW);
                                rectF5.set(rectF4.left + f18, rectF4.top + f18, rectF4.right - f18, rectF4.bottom - f18);
                                if (!rectF5.isEmpty()) {
                                    b(this.g, rectF5, -f18);
                                }
                                this.g.setFillType(Path.FillType.EVEN_ODD);
                            } else {
                                rectF5.set(f21 - f18, f22 - f18, rectF4.right + f18, rectF4.bottom + f18);
                                Path path5 = this.g;
                                if (!this.s) {
                                    f18 = 0.0f;
                                }
                                b(path5, rectF5, f18);
                            }
                            this.g.offset(f16, f17);
                            canvas2.save();
                            Path path6 = this.f;
                            o(rectF2, path6);
                            if (i31 != 0) {
                                canvas2.clipPath(path6);
                            } else if (i15 >= 26) {
                                canvas2.clipOutPath(path6);
                            } else {
                                canvas2.clipPath(path6, Region.Op.DIFFERENCE);
                            }
                            canvas2.drawPath(this.g, paint4);
                            canvas2.restore();
                            paint4.setMaskFilter(null);
                        } else {
                            float f23 = f7;
                            rectF5.set((rectF4.left - f18) + f16, (rectF4.top - f18) + f17, rectF4.right + f18 + f16, rectF4.bottom + f18 + f17);
                            float max6 = this.s ? Math.max(f23 + f18, 0.0f) : 0.0f;
                            canvas2.save();
                            if (f7 != 0.0f) {
                                Path path7 = this.f;
                                o(rectF2, path7);
                                if (i15 >= 26) {
                                    canvas2.clipOutPath(path7);
                                } else {
                                    canvas2.clipPath(path7, Region.Op.DIFFERENCE);
                                }
                            } else if (i15 >= 26) {
                                canvas2.clipOutRect(rectF4);
                            } else {
                                canvas2.clipRect(rectF4, Region.Op.DIFFERENCE);
                            }
                            if (max6 > 0.0f) {
                                canvas2.drawRoundRect(rectF5, max6, max6, paint4);
                            } else {
                                canvas2.drawRect(rectF5, paint4);
                            }
                            canvas2.restore();
                            paint4.setMaskFilter(null);
                        }
                    }
                    p7bVar2 = p7bVar3;
                    i16 = i20 + 1;
                    p7bVar5 = p7bVar2;
                    iArr = iArr2;
                    arrayList2 = arrayList;
                    matrix3 = matrix;
                    break;
                case 15:
                    p7bVar4 = p7bVar;
                    rq2 l = l(reVar);
                    xod xodVar = new xod();
                    xodVar.a = (Canvas) p7bVar4.d;
                    xodVar.b = p7bVar4.a;
                    arrayList2.add(xodVar);
                    if (((int[]) l.b).length != 0 && p7bVar4.b < 16 && this.v < 64) {
                        rectF4.set(rectF2);
                        if (!rectF4.isEmpty() && q(p7bVar4, rectF4, k(l, rectF4))) {
                            if (Build.VERSION.SDK_INT < 31 || !((Canvas) p7bVar4.d).isHardwareAccelerated()) {
                                matrix3.getValues(fArr4);
                                if (fArr4[i2] == 0.0f && fArr4[3] == 0.0f) {
                                    Matrix matrix7 = xodVar.g;
                                    matrix7.set(matrix3);
                                    matrix7.postScale(f, f);
                                    matrix7.mapRect(rectF5, rectF4);
                                    float abs2 = Math.abs(fArr4[0]) * f;
                                    double height = rectF5.height() * rectF5.width();
                                    if (height > 0.0d) {
                                        if (height > 4194304.0d) {
                                            float sqrt = (float) Math.sqrt(4194304.0d / height);
                                            matrix7.postScale(sqrt, sqrt);
                                            matrix7.mapRect(rectF5, rectF4);
                                            abs2 *= sqrt;
                                        }
                                        int floor = (int) Math.floor(rectF5.left);
                                        int floor2 = (int) Math.floor(rectF5.top);
                                        int ceil = ((int) Math.ceil(rectF5.right)) - floor;
                                        int ceil2 = ((int) Math.ceil(rectF5.bottom)) - floor2;
                                        if (ceil > 0 && ceil2 > 0) {
                                            long j3 = ceil2 * ceil;
                                            if (j3 <= 8388608 && p(j3)) {
                                                xodVar.f = Bitmap.createBitmap(ceil, ceil2, Bitmap.Config.ARGB_8888);
                                                p7bVar4.b++;
                                                this.v++;
                                                xodVar.d = floor;
                                                xodVar.e = floor2;
                                                xodVar.h = abs2;
                                                xodVar.i = l;
                                                Canvas canvas4 = new Canvas(xodVar.f);
                                                canvas4.translate(-floor, -floor2);
                                                canvas4.concat(matrix7);
                                                p7bVar4.d = canvas4;
                                                p7bVar4.a = 0;
                                            }
                                        }
                                    }
                                }
                            } else {
                                Canvas b = m00.b(this, xodVar, rectF4, l, f);
                                if (b != null) {
                                    p7bVar4.d = b;
                                    p7bVar4.a = 0;
                                    p7bVar4.b++;
                                    this.v++;
                                }
                            }
                        }
                    }
                    p7bVar2 = p7bVar4;
                    matrix = matrix3;
                    arrayList = arrayList2;
                    i16 = i20 + 1;
                    p7bVar5 = p7bVar2;
                    iArr = iArr2;
                    arrayList2 = arrayList;
                    matrix3 = matrix;
                    break;
                case 16:
                    p7bVar4 = p7bVar;
                    if (!arrayList2.isEmpty()) {
                        j(p7bVar4, f);
                    }
                    p7bVar2 = p7bVar4;
                    matrix = matrix3;
                    arrayList = arrayList2;
                    i16 = i20 + 1;
                    p7bVar5 = p7bVar2;
                    iArr = iArr2;
                    arrayList2 = arrayList;
                    matrix3 = matrix;
                case 17:
                    rq2 l2 = l(reVar);
                    if (!z || Build.VERSION.SDK_INT < 31 || !canvas2.isHardwareAccelerated() || this.w >= 8) {
                        matrix = matrix3;
                        arrayList = arrayList2;
                        p7bVar2 = p7bVar;
                        i16 = i20 + 1;
                        p7bVar5 = p7bVar2;
                        iArr = iArr2;
                        arrayList2 = arrayList;
                        matrix3 = matrix;
                    } else {
                        p7b p7bVar8 = p7bVar;
                        m00.a(this, p7bVar8, aodVar, i20, l2, new RectF(rectF2), this.s ? (float[]) fArr3.clone() : null, yodVar, f);
                        i20 = i20;
                        p7bVar2 = p7bVar8;
                        matrix = matrix3;
                        arrayList = arrayList2;
                        i16 = i20 + 1;
                        p7bVar5 = p7bVar2;
                        iArr = iArr2;
                        arrayList2 = arrayList;
                        matrix3 = matrix;
                    }
                    break;
                default:
                    throw aod.a();
            }
        }
        p7b p7bVar9 = p7bVar5;
        ArrayList arrayList3 = arrayList2;
        while (!arrayList3.isEmpty()) {
            j(p7bVar9, f);
        }
        while (p7bVar9.a > 0) {
            p7bVar9.t();
        }
    }

    public final void g(Canvas canvas, aod aodVar, yod yodVar, float f, float f2, float f3, float f4, float f5) {
        RectF rectF = this.A;
        rectF.set(f2, f3, f4, f5);
        this.D = 0L;
        this.E = i(rectF.width(), rectF.height(), f) << 6;
        boolean z = Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && aodVar.c;
        int saveLayer = z ? canvas.saveLayer(null, null) : -1;
        f(canvas, aodVar, aodVar.b, yodVar, f, true);
        if (z) {
            canvas.restoreToCount(saveLayer);
        }
    }

    public final Shader h(re reVar, int i) {
        float[] fArr = this.k;
        reVar.k0(7, fArr);
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        int e0 = reVar.e0(TLObject.FLAG_12, 2);
        int[] iArr = new int[Math.max(2, e0)];
        float[] fArr2 = e0 == 1 ? new float[]{0.0f, 1.0f} : new float[Math.max(e0, 2)];
        n(reVar, e0, iArr, fArr2);
        if (e0 < 2) {
            return null;
        }
        return i == 1 ? new LinearGradient(f, f2, f3, f4, iArr, fArr2, Shader.TileMode.CLAMP) : new RadialGradient(f, f2, Math.max(f5, 0.01f), iArr, fArr2, Shader.TileMode.CLAMP);
    }

    public final void j(p7b p7bVar, float f) {
        Object obj;
        xod xodVar = (xod) rl4.n(1, (ArrayList) p7bVar.h);
        if (xodVar.c != null || xodVar.f != null) {
            p7bVar.b--;
        }
        while (true) {
            int i = p7bVar.a;
            obj = xodVar.c;
            if (i <= ((obj == null && xodVar.f == null) ? xodVar.b : 0)) {
                break;
            } else {
                p7bVar.t();
            }
        }
        if (obj != null) {
            m00.l(xodVar, f);
            p7bVar.d = xodVar.a;
        } else {
            Bitmap bitmap = xodVar.f;
            if (bitmap != null) {
                rq2 rq2Var = xodVar.i;
                WidgetClientNative.filterPixels(bitmap, (int[]) rq2Var.b, (float[]) rq2Var.f, (float[]) rq2Var.d, (float[]) rq2Var.e, (int[]) rq2Var.c, xodVar.h);
                p7bVar.d = xodVar.a;
                Matrix matrix = new Matrix();
                if (xodVar.g.invert(matrix)) {
                    ((Canvas) p7bVar.d).save();
                    ((Canvas) p7bVar.d).concat(matrix);
                    ((Canvas) p7bVar.d).drawBitmap(xodVar.f, xodVar.d, xodVar.e, this.c);
                    ((Canvas) p7bVar.d).restore();
                }
            }
        }
        p7bVar.a = xodVar.b;
    }

    public final void m(re reVar, Path path) {
        int i;
        int i2;
        path.rewind();
        int e0 = reVar.e0(TLObject.FLAG_20, 0);
        int e02 = reVar.e0(6291456, 1);
        int i3 = reVar.b;
        long j = (e0 + 3) / 4;
        long j2 = j << 2;
        aod aodVar = (aod) reVar.c;
        if (j2 > aodVar.d - i3) {
            throw aod.a();
        }
        reVar.b = (((int) j) << 2) + i3;
        float[] fArr = this.u;
        if (fArr.length < e02) {
            fArr = new float[Math.max(e02, fArr.length << 1)];
            this.u = fArr;
        }
        reVar.k0(e02, fArr);
        int i4 = 0;
        int i5 = 0;
        while (i4 < e0) {
            int i6 = aodVar.a.get(i3 + i4) & 255;
            int i7 = (i6 == 3 ? 6 : i6 == 2 ? 4 : i6 == 4 ? 0 : 2) + i5;
            if (i7 > e02) {
                break;
            }
            if (i6 == 0) {
                i = i4;
                int i8 = i5;
                i2 = i7;
                float[] fArr2 = this.u;
                path.moveTo(fArr2[i8], fArr2[i8 + 1]);
            } else if (i6 == 1) {
                i = i4;
                int i9 = i5;
                i2 = i7;
                float[] fArr3 = this.u;
                path.lineTo(fArr3[i9], fArr3[i9 + 1]);
            } else if (i6 == 2) {
                i = i4;
                int i10 = i5;
                i2 = i7;
                float[] fArr4 = this.u;
                path.quadTo(fArr4[i10], fArr4[i10 + 1], fArr4[i10 + 2], fArr4[i10 + 3]);
            } else if (i6 != 3) {
                if (i6 == 4) {
                    path.close();
                }
                i = i4;
                i2 = i7;
            } else {
                float[] fArr5 = this.u;
                int i11 = i5;
                i2 = i7;
                i = i4;
                path.cubicTo(fArr5[i11], fArr5[i11 + 1], fArr5[i11 + 2], fArr5[i11 + 3], fArr5[i11 + 4], fArr5[i11 + 5]);
            }
            i4 = i + 1;
            i5 = i2;
        }
        path.setFillType(reVar.q0() != 0 ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
    }

    public final void o(RectF rectF, Path path) {
        float[] fArr = this.s ? this.r : null;
        path.rewind();
        if (fArr == null) {
            path.addRect(rectF, Path.Direction.CW);
        } else {
            path.addRoundRect(rectF, fArr, Path.Direction.CW);
        }
    }

    public final boolean p(long j) {
        if (j <= 0) {
            return false;
        }
        long j2 = j << 2;
        long j3 = this.z;
        long j4 = this.y;
        if (j2 > j3 - j4) {
            return false;
        }
        this.y = j4 + j2;
        return true;
    }

    public final boolean q(p7b p7bVar, RectF rectF, float f) {
        Matrix matrix = (Matrix) p7bVar.f;
        Matrix matrix2 = this.C;
        if (!matrix.invert(matrix2)) {
            return false;
        }
        RectF rectF2 = this.A;
        RectF rectF3 = this.B;
        matrix2.mapRect(rectF3, rectF2);
        float f2 = (-f) - 1.0f;
        rectF3.inset(f2, f2);
        return rectF.intersect(rectF3);
    }
}
