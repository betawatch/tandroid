// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.LruCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class eac {
    public final sw6 a;
    public final zw6 b;
    public final float c;
    public final int d;
    public final LruCache e = new LruCache(12);
    public final LruCache f = new LruCache(96);
    public final HashMap g = new HashMap();
    public final long[] h = new long[4];

    public eac(sw6 sw6Var, zw6 zw6Var, float f) {
        this.a = sw6Var;
        this.b = zw6Var;
        this.c = f;
        this.d = Math.round(f * 256.0f);
    }

    public static boolean e(yw6 yw6Var, cxc cxcVar, l55 l55Var) {
        l55Var.b = cxcVar;
        fwb fwbVar = yw6Var.e;
        return fwbVar == null || fwb.h(fwbVar.c(l55Var));
    }

    public static float[] f(float[] fArr, float[] fArr2, float f) {
        int i = 1;
        while (i < fArr2.length - 1 && fArr2[i] < f) {
            i++;
        }
        float f2 = fArr2[i];
        float f3 = fArr2[i - 1];
        float f4 = f2 - f3;
        float f5 = f4 > 0.0f ? (f - f3) / f4 : 0.0f;
        int i2 = i << 1;
        float f6 = fArr[i2 - 2];
        float z = nk4.z(fArr[i2], f6, f5, f6);
        float f7 = fArr[i2 - 1];
        return new float[]{z, nk4.z(fArr[i2 + 1], f7, f5, f7)};
    }

    public static int i(float f, int i) {
        if (f >= 1.0f) {
            return i;
        }
        return (i & 16777215) | (Math.round(Math.max(0.0f, f) * (i >>> 24)) << 24);
    }

    public final Path a(cxc cxcVar, float f, float f2, float f3, Path path) {
        ArrayList b = cxcVar.b();
        int size = b.size();
        float f4 = Float.MAX_VALUE;
        float f5 = -3.4028235E38f;
        float f6 = -3.4028235E38f;
        int i = 0;
        float f7 = Float.MAX_VALUE;
        while (i < size) {
            Object obj = b.get(i);
            i++;
            float[] fArr = (float[]) obj;
            for (int i2 = 0; i2 < fArr.length; i2 += 2) {
                float f8 = (fArr[i2] * f) + f2;
                float f9 = (fArr[i2 + 1] * f) + f3;
                if (f8 < f4) {
                    f4 = f8;
                }
                if (f8 > f5) {
                    f5 = f8;
                }
                if (f9 < f7) {
                    f7 = f9;
                }
                if (f9 > f6) {
                    f6 = f9;
                }
            }
        }
        float f10 = this.c * 64.0f;
        float f11 = -f10;
        if (f5 < f11 || f6 < f11) {
            return null;
        }
        float f12 = this.d + f10;
        if (f4 > f12 || f7 > f12) {
            return null;
        }
        int size2 = b.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = b.get(i3);
            i3++;
            float[] fArr2 = (float[]) obj2;
            if (fArr2.length >= 4) {
                path.moveTo((fArr2[0] * f) + f2, (fArr2[1] * f) + f3);
                for (int i4 = 2; i4 < fArr2.length; i4 += 2) {
                    path.lineTo((fArr2[i4] * f) + f2, (fArr2[i4 + 1] * f) + f3);
                }
            }
        }
        return path;
    }

    public final void b(Canvas canvas, cac cacVar, long j, long j2, int[] iArr) {
        int i;
        int i2;
        ArrayList arrayList;
        l55 l55Var;
        dxc dxcVar;
        eac eacVar = this;
        canvas.drawColor(eacVar.d());
        l55 l55Var2 = new l55();
        l55Var2.a = cacVar.d;
        byte b = 3;
        byte b2 = 2;
        byte b3 = 1;
        if (cacVar.j != null) {
            ArrayList arrayList2 = eacVar.b.a;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                int i4 = i3 + 1;
                yw6 yw6Var = (yw6) arrayList2.get(i3);
                float f = cacVar.d;
                if (yw6Var.f && f >= yw6Var.c && f < yw6Var.d) {
                    String str = yw6Var.b;
                    if (str == null || (dxcVar = (dxc) cacVar.j.a.get(str)) == null) {
                        i3 = i4;
                    } else {
                        byte b4 = yw6Var.a;
                        if (b4 == b3) {
                            l55 l55Var3 = l55Var2;
                            arrayList = arrayList2;
                            i = size;
                            i2 = i4;
                            float c = cacVar.c(dxcVar.b);
                            float a = cacVar.a();
                            float b5 = cacVar.b();
                            HashMap hashMap = new HashMap();
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = dxcVar.e;
                            int size2 = arrayList4.size();
                            int i5 = 0;
                            while (i5 < size2) {
                                int i6 = i5 + 1;
                                cxc cxcVar = (cxc) arrayList4.get(i5);
                                if (cxcVar.c == 3) {
                                    l55 l55Var4 = l55Var3;
                                    if (e(yw6Var, cxcVar, l55Var4)) {
                                        int i7 = i(yw6Var.b("fill-opacity", l55Var4, 1.0f), yw6Var.a("fill-color", l55Var4, -16777216));
                                        if ((i7 >>> 24) != 0) {
                                            Path path = (Path) hashMap.get(Integer.valueOf(i7));
                                            boolean z = path == null;
                                            if (z) {
                                                path = new Path();
                                            }
                                            Path path2 = path;
                                            float f2 = c;
                                            if (a(cxcVar, f2, a, b5, path2) != null && z) {
                                                hashMap.put(Integer.valueOf(i7), path2);
                                                arrayList3.add(Integer.valueOf(i7));
                                            }
                                            c = f2;
                                        }
                                    }
                                    i5 = i6;
                                    l55Var3 = l55Var4;
                                } else {
                                    c = c;
                                    i5 = i6;
                                }
                            }
                            eacVar = this;
                            l55Var = l55Var3;
                            Paint paint = new Paint(1);
                            paint.setStyle(Paint.Style.FILL);
                            int size3 = arrayList3.size();
                            int i8 = 0;
                            while (i8 < size3) {
                                Object obj = arrayList3.get(i8);
                                i8++;
                                Integer num = (Integer) obj;
                                paint.setColor(num.intValue());
                                canvas.drawPath((Path) hashMap.get(num), paint);
                            }
                        } else if (b4 == b2) {
                            byte b6 = b3;
                            float c2 = cacVar.c(dxcVar.b);
                            float a2 = cacVar.a();
                            float f3 = c2;
                            float b7 = cacVar.b();
                            l55Var2.b = null;
                            String c3 = yw6Var.c("line-cap", l55Var2, "butt");
                            String c4 = yw6Var.c("line-join", l55Var2, "miter");
                            fwb fwbVar = (fwb) yw6Var.g.get("line-dasharray");
                            Object c5 = fwbVar == null ? null : fwbVar.c(l55Var2);
                            HashMap hashMap2 = new HashMap();
                            arrayList = arrayList2;
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = dxcVar.e;
                            i = size;
                            int size4 = arrayList6.size();
                            float f4 = a2;
                            int i9 = 0;
                            while (i9 < size4) {
                                int i10 = i9 + 1;
                                cxc cxcVar2 = (cxc) arrayList6.get(i9);
                                ArrayList arrayList7 = arrayList6;
                                float f5 = b7;
                                byte b8 = b6;
                                if (cxcVar2.c != b8) {
                                    if (e(yw6Var, cxcVar2, l55Var2)) {
                                        int i11 = i(yw6Var.b("line-opacity", l55Var2, 1.0f), yw6Var.a("line-color", l55Var2, -16777216));
                                        float b9 = yw6Var.b("line-width", l55Var2, 1.0f);
                                        if ((i11 >>> 24) == 0) {
                                            hashMap2 = hashMap2;
                                            i4 = i4;
                                        } else if (b9 > 0.0f) {
                                            yw6 yw6Var2 = yw6Var;
                                            long floatToIntBits = (i11 << 32) | (Float.floatToIntBits(b9) & 4294967295L);
                                            Path path3 = (Path) hashMap2.get(Long.valueOf(floatToIntBits));
                                            boolean z2 = path3 == null;
                                            if (z2) {
                                                path3 = new Path();
                                            }
                                            float f6 = f3;
                                            l55 l55Var5 = l55Var2;
                                            int i12 = size4;
                                            int i13 = i4;
                                            float f7 = f4;
                                            HashMap hashMap3 = hashMap2;
                                            Path path4 = path3;
                                            f4 = f7;
                                            if (a(cxcVar2, f6, f7, f5, path4) != null && z2) {
                                                hashMap3.put(Long.valueOf(floatToIntBits), path4);
                                                arrayList5.add(Long.valueOf(floatToIntBits));
                                            }
                                            f3 = f6;
                                            yw6Var = yw6Var2;
                                            hashMap2 = hashMap3;
                                            i4 = i13;
                                            l55Var2 = l55Var5;
                                            arrayList6 = arrayList7;
                                            i9 = i10;
                                            b7 = f5;
                                            size4 = i12;
                                            b6 = 1;
                                        }
                                    }
                                    arrayList6 = arrayList7;
                                    i9 = i10;
                                    b7 = f5;
                                    b6 = 1;
                                } else {
                                    b6 = b8;
                                    hashMap2 = hashMap2;
                                    i4 = i4;
                                    l55Var2 = l55Var2;
                                    arrayList6 = arrayList7;
                                    i9 = i10;
                                    b7 = f5;
                                }
                            }
                            l55 l55Var6 = l55Var2;
                            i2 = i4;
                            float f8 = 1.0f;
                            HashMap hashMap4 = hashMap2;
                            eac eacVar2 = this;
                            Paint paint2 = new Paint(1);
                            paint2.setStyle(Paint.Style.STROKE);
                            paint2.setStrokeCap("round".equals(c3) ? Paint.Cap.ROUND : "square".equals(c3) ? Paint.Cap.SQUARE : Paint.Cap.BUTT);
                            paint2.setStrokeJoin("round".equals(c4) ? Paint.Join.ROUND : "bevel".equals(c4) ? Paint.Join.BEVEL : Paint.Join.MITER);
                            int size5 = arrayList5.size();
                            int i14 = 0;
                            while (i14 < size5) {
                                Object obj2 = arrayList5.get(i14);
                                i14++;
                                Long l = (Long) obj2;
                                float intBitsToFloat = Float.intBitsToFloat((int) l.longValue()) * eacVar2.c;
                                paint2.setColor((int) (l.longValue() >>> 32));
                                paint2.setStrokeWidth(intBitsToFloat);
                                if (c5 instanceof List) {
                                    List list = (List) c5;
                                    if (list.size() >= 2) {
                                        int size6 = list.size() % 2 == 0 ? list.size() : list.size() << 1;
                                        float[] fArr = new float[size6];
                                        int i15 = 0;
                                        while (i15 < size6) {
                                            fArr[i15] = Math.max(0.5f, fwb.f(list.get(i15 % list.size()), f8) * intBitsToFloat);
                                            i15++;
                                            f8 = 1.0f;
                                        }
                                        paint2.setPathEffect(new DashPathEffect(fArr, 0.0f));
                                        canvas.drawPath((Path) hashMap4.get(l), paint2);
                                        f8 = 1.0f;
                                        eacVar2 = this;
                                    }
                                }
                                paint2.setPathEffect(null);
                                canvas.drawPath((Path) hashMap4.get(l), paint2);
                                f8 = 1.0f;
                                eacVar2 = this;
                            }
                            eacVar = this;
                            l55Var = l55Var6;
                        } else if (b4 == b) {
                            float f9 = eacVar.c;
                            float c6 = cacVar.c(dxcVar.b);
                            float a3 = cacVar.a();
                            float b10 = cacVar.b();
                            Paint paint3 = new Paint(b3);
                            Paint paint4 = new Paint(b3);
                            paint4.setStyle(Paint.Style.STROKE);
                            ArrayList arrayList8 = dxcVar.e;
                            int size7 = arrayList8.size();
                            int i16 = 0;
                            while (i16 < size7) {
                                Object obj3 = arrayList8.get(i16);
                                i16++;
                                ArrayList arrayList9 = arrayList8;
                                cxc cxcVar3 = (cxc) obj3;
                                float f10 = f9;
                                if (cxcVar3.c == b3 && e(yw6Var, cxcVar3, l55Var2)) {
                                    byte b11 = b3;
                                    float b12 = yw6Var.b("circle-radius", l55Var2, 5.0f) * f10;
                                    float b13 = yw6Var.b("circle-stroke-width", l55Var2, 0.0f) * f10;
                                    int i17 = size7;
                                    float f11 = c6;
                                    paint3.setColor(i(yw6Var.b("circle-opacity", l55Var2, 1.0f), yw6Var.a("circle-color", l55Var2, -16777216)));
                                    paint4.setColor(yw6Var.a("circle-stroke-color", l55Var2, -16777216));
                                    paint4.setStrokeWidth(b13);
                                    ArrayList b14 = cxcVar3.b();
                                    int size8 = b14.size();
                                    int i18 = 0;
                                    while (i18 < size8) {
                                        Object obj4 = b14.get(i18);
                                        int i19 = i18 + 1;
                                        float[] fArr2 = (float[]) obj4;
                                        ArrayList arrayList10 = b14;
                                        float f12 = (fArr2[0] * f11) + a3;
                                        int i20 = size8;
                                        float f13 = (fArr2[b11] * f11) + b10;
                                        float f14 = (-b12) - b13;
                                        if (f12 >= f14 && f13 >= f14) {
                                            float f15 = eacVar.d + b12 + b13;
                                            if (f12 <= f15 && f13 <= f15) {
                                                canvas.drawCircle(f12, f13, b12, paint3);
                                                if (b13 > 0.0f) {
                                                    canvas.drawCircle(f12, f13, (b13 / 2.0f) + b12, paint4);
                                                }
                                            }
                                        }
                                        i18 = i19;
                                        size8 = i20;
                                        b14 = arrayList10;
                                    }
                                    f9 = f10;
                                    arrayList8 = arrayList9;
                                    b3 = b11;
                                    size7 = i17;
                                    c6 = f11;
                                } else {
                                    f9 = f10;
                                    arrayList8 = arrayList9;
                                }
                            }
                        }
                        l55Var2 = l55Var;
                        arrayList2 = arrayList;
                        i3 = i2;
                        size = i;
                        b = 3;
                        b2 = 2;
                        b3 = 1;
                    }
                }
                arrayList = arrayList2;
                i = size;
                i2 = i4;
                l55Var = l55Var2;
                l55Var2 = l55Var;
                arrayList2 = arrayList;
                i3 = i2;
                size = i;
                b = 3;
                b2 = 2;
                b3 = 1;
            }
        }
        long nanoTime = System.nanoTime();
        eacVar.c(canvas, cacVar, iArr);
        long nanoTime2 = System.nanoTime();
        synchronized (eacVar.h) {
            long[] jArr = eacVar.h;
            jArr[0] = jArr[0] + 1;
            jArr[1] = (j2 - j) + jArr[1];
            jArr[2] = (nanoTime - j2) + jArr[2];
            jArr[3] = (nanoTime2 - nanoTime) + jArr[3];
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:308:0x0816  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Canvas canvas, cac cacVar, int[] iArr) {
        float f;
        Path path;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        RectF rectF;
        List<dac> list;
        long j;
        RectF rectF2;
        RectF rectF3;
        int i7;
        Path path2;
        HashMap hashMap;
        String str;
        ArrayList arrayList;
        int i8;
        int i9;
        String str2;
        dxc dxcVar;
        Path path3;
        int i10;
        int i11;
        HashMap hashMap2;
        yw6 yw6Var;
        dxc dxcVar2;
        String str3;
        ArrayList arrayList2;
        RectF rectF4;
        l55 l55Var;
        RectF rectF5;
        cac cacVar2;
        char c;
        dac dacVar;
        float f2;
        String[] strArr;
        float f3;
        dxc dxcVar3;
        StringBuilder sb;
        float[] fArr;
        float[] fArr2;
        float f4;
        int i12;
        String str4;
        ArrayList arrayList3;
        float[] fArr3;
        float[] fArr4;
        String str5;
        double atan2;
        int i13;
        yw6 yw6Var2;
        int i14;
        int i15;
        l55 l55Var2;
        float f5;
        Paint paint;
        float[] fArr5;
        Canvas canvas2;
        Path path4;
        float f6;
        eac eacVar = this;
        cac cacVar3 = cacVar;
        int i16 = 1;
        char c2 = 2;
        int max = Math.max(1, (1 << cacVar3.a) / 2);
        int i17 = cacVar3.b >> 1;
        int i18 = cacVar3.c >> 1;
        float f7 = eacVar.d;
        float f8 = 0.0f;
        RectF rectF6 = new RectF(0.0f, 0.0f, f7, f7);
        RectF rectF7 = new RectF();
        Path path5 = new Path();
        int i19 = -1;
        while (i19 <= i16) {
            int i20 = i18 + i19;
            if (i20 >= 0 && i20 < max) {
                int i21 = -1;
                while (i21 <= i16) {
                    int i22 = i16;
                    if (iArr != null) {
                        int i23 = i17 + i21;
                        f = f8;
                        if (i23 < iArr[0] || i23 > iArr[c2] || i20 < iArr[i22] || i20 > iArr[3]) {
                            i5 = i19;
                            path = path5;
                            i4 = i20;
                            i3 = i21;
                            i6 = max;
                            i2 = i17;
                            i = i18;
                            rectF = rectF7;
                            i21 = i3 + 1;
                            eacVar = this;
                            rectF7 = rectF;
                            i16 = i22;
                            max = i6;
                            i19 = i5;
                            i20 = i4;
                            i17 = i2;
                            i18 = i;
                            path5 = path;
                            c2 = 2;
                            f8 = 0.0f;
                        }
                    } else {
                        f = f8;
                    }
                    int i24 = (((i17 + i21) % max) + max) % max;
                    int i25 = cacVar3.a;
                    i6 = max;
                    long j2 = (i25 << 58) | (i24 << 29) | i20;
                    synchronized (eacVar.f) {
                        i5 = i19;
                        list = (List) eacVar.f.get(Long.valueOf(j2));
                        if (list != null) {
                            path = path5;
                            i4 = i20;
                            i3 = i21;
                            i2 = i17;
                            i = i18;
                            rectF2 = rectF6;
                            rectF3 = rectF7;
                        } else {
                            cac cacVar4 = new cac(eacVar, i25, i24 << 1, i20 << 1);
                            cacVar4.i = eacVar.d * 2.0f;
                            exc h = eacVar.h(cacVar4.e, cacVar4.f, cacVar4.g);
                            cacVar4.j = h;
                            if (h == null) {
                                list = Collections.EMPTY_LIST;
                                path = path5;
                                i4 = i20;
                                i3 = i21;
                                j = j2;
                                i2 = i17;
                                i = i18;
                                rectF2 = rectF6;
                                rectF3 = rectF7;
                            } else {
                                String str6 = "text-transform";
                                float f9 = eacVar.c;
                                l55 l55Var3 = new l55();
                                float f10 = 2.0f;
                                l55Var3.a = cacVar4.d;
                                ArrayList arrayList4 = new ArrayList();
                                i4 = i20;
                                HashMap hashMap3 = new HashMap();
                                i3 = i21;
                                ArrayList arrayList5 = eacVar.b.a;
                                j = j2;
                                int size = arrayList5.size();
                                int i26 = 0;
                                int i27 = 0;
                                while (i26 < size) {
                                    Object obj = arrayList5.get(i26);
                                    int i28 = i26 + 1;
                                    ArrayList arrayList6 = arrayList5;
                                    yw6 yw6Var3 = (yw6) obj;
                                    int i29 = size;
                                    int i30 = i27 + 1;
                                    float f11 = f9;
                                    if (yw6Var3.a == 4) {
                                        float f12 = cacVar4.d;
                                        if (yw6Var3.f && f12 >= yw6Var3.c && f12 < yw6Var3.d && (str2 = yw6Var3.b) != null && (dxcVar = (dxc) cacVar4.j.a.get(str2)) != null) {
                                            l55Var3.b = null;
                                            i8 = i17;
                                            i9 = i18;
                                            boolean equals = "line".equals(yw6Var3.c("symbol-placement", l55Var3, "point"));
                                            float c3 = cacVar4.c(dxcVar.b);
                                            float a = cacVar4.a();
                                            float b = cacVar4.b();
                                            ArrayList arrayList7 = dxcVar.e;
                                            int size2 = arrayList7.size();
                                            int i31 = 0;
                                            while (i31 < size2) {
                                                Object obj2 = arrayList7.get(i31);
                                                int i32 = i31 + 1;
                                                ArrayList arrayList8 = arrayList7;
                                                cxc cxcVar = (cxc) obj2;
                                                if (equals) {
                                                    i10 = size2;
                                                    i11 = i32;
                                                    if (cxcVar.c != 2) {
                                                        size2 = i10;
                                                        arrayList7 = arrayList8;
                                                        i31 = i11;
                                                    } else {
                                                        ArrayList b2 = cxcVar.b();
                                                        int size3 = b2.size();
                                                        path3 = path5;
                                                        int i33 = 0;
                                                        while (i33 < size3) {
                                                            Object obj3 = b2.get(i33);
                                                            int i34 = i33 + 1;
                                                            float[] fArr6 = (float[]) obj3;
                                                            ArrayList arrayList9 = b2;
                                                            int i35 = size3;
                                                            int i36 = 0;
                                                            while (i36 < fArr6.length) {
                                                                float f13 = (fArr6[i36] * c3) + a;
                                                                float f14 = (fArr6[i36 + 1] * c3) + b;
                                                                if (f13 < f || f14 < f) {
                                                                    fArr5 = fArr6;
                                                                } else {
                                                                    fArr5 = fArr6;
                                                                    float f15 = cacVar4.i;
                                                                    if (f13 < f15 && f14 < f15) {
                                                                    }
                                                                }
                                                                i36 += 2;
                                                                fArr6 = fArr5;
                                                            }
                                                            b2 = arrayList9;
                                                            i33 = i34;
                                                            size3 = i35;
                                                        }
                                                        size2 = i10;
                                                        arrayList7 = arrayList8;
                                                        i31 = i11;
                                                        path5 = path3;
                                                    }
                                                } else {
                                                    path3 = path5;
                                                    i10 = size2;
                                                    i11 = i32;
                                                    ArrayList b3 = cxcVar.b();
                                                    if (!b3.isEmpty() && ((float[]) b3.get(0)).length >= 2) {
                                                        float f16 = (((float[]) b3.get(0))[0] * c3) + a;
                                                        float f17 = (((float[]) b3.get(0))[i22] * c3) + b;
                                                        if (f16 >= f && f17 >= f) {
                                                            float f18 = cacVar4.i;
                                                            if (f16 < f18) {
                                                                if (f17 >= f18) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                    hashMap2 = hashMap3;
                                                    yw6Var = yw6Var3;
                                                    dxcVar2 = dxcVar;
                                                    str3 = str6;
                                                    arrayList2 = arrayList4;
                                                    rectF4 = rectF6;
                                                    l55Var = l55Var3;
                                                    rectF5 = rectF7;
                                                    cacVar2 = cacVar4;
                                                    l55Var3 = l55Var;
                                                    yw6Var3 = yw6Var;
                                                    cacVar4 = cacVar2;
                                                    size2 = i10;
                                                    arrayList7 = arrayList8;
                                                    i31 = i11;
                                                    path5 = path3;
                                                    str6 = str3;
                                                    rectF6 = rectF4;
                                                    rectF7 = rectF5;
                                                    dxcVar = dxcVar2;
                                                    i22 = 1;
                                                    f = 0.0f;
                                                    f10 = 2.0f;
                                                    arrayList4 = arrayList2;
                                                    hashMap3 = hashMap2;
                                                }
                                                if (e(yw6Var3, cxcVar, l55Var3)) {
                                                    String c4 = yw6Var3.c("text-field", l55Var3, null);
                                                    if (!TextUtils.isEmpty(c4)) {
                                                        if ("uppercase".equals(yw6Var3.c(str6, l55Var3, null))) {
                                                            c4 = c4.toUpperCase(Locale.getDefault());
                                                        } else if ("lowercase".equals(yw6Var3.c(str6, l55Var3, null))) {
                                                            c4 = c4.toLowerCase(Locale.getDefault());
                                                        }
                                                        float b4 = yw6Var3.b("text-size", l55Var3, 16.0f);
                                                        str3 = str6;
                                                        rectF4 = rectF6;
                                                        rectF5 = rectF7;
                                                        int i37 = i(yw6Var3.b("text-opacity", l55Var3, 1.0f), yw6Var3.a("text-color", l55Var3, -16777216));
                                                        ArrayList arrayList10 = arrayList4;
                                                        float b5 = yw6Var3.b("text-halo-width", l55Var3, f);
                                                        cac cacVar5 = cacVar4;
                                                        String str7 = c4;
                                                        int a2 = yw6Var3.a("text-halo-color", l55Var3, 0);
                                                        StringBuilder sb2 = new StringBuilder();
                                                        sb2.append(i30);
                                                        int i38 = i30;
                                                        sb2.append(":");
                                                        sb2.append(b4);
                                                        sb2.append(":");
                                                        sb2.append(i37);
                                                        sb2.append(":");
                                                        sb2.append(b5);
                                                        sb2.append(":");
                                                        sb2.append(a2);
                                                        String sb3 = sb2.toString();
                                                        Paint[] paintArr = (Paint[]) hashMap3.get(sb3);
                                                        if (paintArr == null) {
                                                            Paint paint2 = new Paint(v18.M1);
                                                            paint2.setTextSize(yw6Var3.b("text-size", l55Var3, 16.0f) * f11);
                                                            fwb fwbVar = (fwb) yw6Var3.g.get("text-font");
                                                            Object c5 = fwbVar == null ? null : fwbVar.c(l55Var3);
                                                            paint2.setTypeface((c5 == null || !c5.toString().toLowerCase(Locale.ROOT).contains("bold")) ? Typeface.DEFAULT : Typeface.DEFAULT_BOLD);
                                                            paint2.setColor(i(yw6Var3.b("text-opacity", l55Var3, 1.0f), yw6Var3.a("text-color", l55Var3, -16777216)));
                                                            float b6 = yw6Var3.b("text-letter-spacing", l55Var3, 0.0f);
                                                            if (b6 != 0.0f) {
                                                                paint2.setLetterSpacing(b6);
                                                            }
                                                            float b7 = yw6Var3.b("text-halo-width", l55Var3, 0.0f);
                                                            if (b7 <= 0.0f) {
                                                                paint = null;
                                                                c = 0;
                                                            } else {
                                                                paint = new Paint(paint2);
                                                                paint.setStyle(Paint.Style.STROKE);
                                                                paint.setStrokeJoin(Paint.Join.ROUND);
                                                                paint.setStrokeWidth(b7 * f10 * f11);
                                                                c = 0;
                                                                paint.setColor(yw6Var3.a("text-halo-color", l55Var3, 0));
                                                                if ((paint.getColor() >>> 24) == 0) {
                                                                    paint = null;
                                                                }
                                                            }
                                                            Paint[] paintArr2 = new Paint[2];
                                                            paintArr2[c] = paint2;
                                                            paintArr2[i22] = paint;
                                                            hashMap3.put(sb3, paintArr2);
                                                            paintArr = paintArr2;
                                                        } else {
                                                            c = 0;
                                                        }
                                                        Paint paint3 = paintArr[c];
                                                        Paint paint4 = paintArr[i22];
                                                        float b8 = yw6Var3.b("symbol-sort-key", l55Var3, 0.0f);
                                                        if (!equals) {
                                                            hashMap2 = hashMap3;
                                                            yw6 yw6Var4 = yw6Var3;
                                                            l55 l55Var4 = l55Var3;
                                                            arrayList2 = arrayList10;
                                                            cacVar2 = cacVar5;
                                                            int i39 = dxcVar.b;
                                                            ArrayList b9 = cxcVar.b();
                                                            if (!b9.isEmpty() && ((float[]) b9.get(0)).length >= 2) {
                                                                float c6 = cacVar2.c(i39);
                                                                float a3 = cacVar2.a() + (((float[]) b9.get(0))[0] * c6);
                                                                float b10 = cacVar2.b() + (((float[]) b9.get(0))[i22] * c6);
                                                                if (a3 >= 0.0f && b10 >= 0.0f) {
                                                                    float f19 = cacVar2.i;
                                                                    if (a3 < f19 && b10 < f19) {
                                                                        float textSize = paint3.getTextSize();
                                                                        l55Var = l55Var4;
                                                                        yw6Var = yw6Var4;
                                                                        float b11 = yw6Var.b("text-max-width", l55Var, 10.0f) * textSize;
                                                                        if (paint3.measureText(str7) <= b11 || str7.indexOf(32) < 0) {
                                                                            f2 = b10;
                                                                            dxcVar2 = dxcVar;
                                                                            strArr = new String[]{str7};
                                                                        } else {
                                                                            ArrayList arrayList11 = new ArrayList();
                                                                            String[] split = str7.split(" ");
                                                                            StringBuilder sb4 = new StringBuilder();
                                                                            int length = split.length;
                                                                            f2 = b10;
                                                                            int i40 = 0;
                                                                            while (i40 < length) {
                                                                                int i41 = i40;
                                                                                String str8 = split[i41];
                                                                                if (sb4.length() > 0) {
                                                                                    f3 = b11;
                                                                                    StringBuilder sb5 = new StringBuilder();
                                                                                    dxcVar3 = dxcVar;
                                                                                    sb = sb4;
                                                                                    sb5.append((Object) sb);
                                                                                    sb5.append(" ");
                                                                                    sb5.append(str8);
                                                                                    if (paint3.measureText(sb5.toString()) > f3) {
                                                                                        arrayList11.add(sb.toString());
                                                                                        sb4 = new StringBuilder(str8);
                                                                                        i40 = i41 + 1;
                                                                                        b11 = f3;
                                                                                        dxcVar = dxcVar3;
                                                                                    }
                                                                                } else {
                                                                                    f3 = b11;
                                                                                    dxcVar3 = dxcVar;
                                                                                    sb = sb4;
                                                                                }
                                                                                if (sb.length() > 0) {
                                                                                    sb.append(' ');
                                                                                }
                                                                                sb.append(str8);
                                                                                sb4 = sb;
                                                                                i40 = i41 + 1;
                                                                                b11 = f3;
                                                                                dxcVar = dxcVar3;
                                                                            }
                                                                            dxcVar2 = dxcVar;
                                                                            StringBuilder sb6 = sb4;
                                                                            if (sb6.length() > 0) {
                                                                                arrayList11.add(sb6.toString());
                                                                            }
                                                                            strArr = (String[]) arrayList11.toArray(new String[0]);
                                                                        }
                                                                        float f20 = 0.0f;
                                                                        for (String str9 : strArr) {
                                                                            f20 = Math.max(f20, paint3.measureText(str9));
                                                                        }
                                                                        float f21 = 1.2f * textSize;
                                                                        float length2 = strArr.length * f21;
                                                                        float f22 = a3 - (f20 / f10);
                                                                        float f23 = f2 - (length2 / f10);
                                                                        String c7 = yw6Var.c("text-anchor", l55Var, "center");
                                                                        if (c7.startsWith("top")) {
                                                                            f23 = f2;
                                                                        } else if (c7.startsWith("bottom")) {
                                                                            f23 = f2 - length2;
                                                                        }
                                                                        if (!c7.endsWith("left")) {
                                                                            a3 = c7.endsWith("right") ? a3 - f20 : f22;
                                                                        }
                                                                        fwb fwbVar2 = (fwb) yw6Var.g.get("text-offset");
                                                                        Object c8 = fwbVar2 == null ? null : fwbVar2.c(l55Var);
                                                                        if (c8 instanceof List) {
                                                                            List list2 = (List) c8;
                                                                            if (list2.size() == 2) {
                                                                                a3 += fwb.f(list2.get(0), 0.0f) * textSize;
                                                                                f23 += fwb.f(list2.get(i22), 0.0f) * textSize;
                                                                            }
                                                                        }
                                                                        dacVar = new dac();
                                                                        dacVar.c = strArr;
                                                                        dacVar.d = a3;
                                                                        float f24 = f10;
                                                                        dacVar.e = fr1.x(f21, textSize, f24, f23);
                                                                        dacVar.g = f20;
                                                                        dacVar.k = f21;
                                                                        dacVar.i = paint3;
                                                                        dacVar.j = paint4;
                                                                        float f25 = f11 * f24;
                                                                        dacVar.h.set(a3 - f25, f23 - f25, a3 + f20 + f25, f23 + length2 + f25);
                                                                        i30 = i38;
                                                                        if (dacVar != null) {
                                                                            dacVar.a = -i30;
                                                                            dacVar.b = b8;
                                                                            arrayList2.add(dacVar);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            dxcVar2 = dxcVar;
                                                            l55Var = l55Var4;
                                                            yw6Var = yw6Var4;
                                                            dacVar = null;
                                                            i30 = i38;
                                                            if (dacVar != null) {
                                                            }
                                                        } else if (cxcVar.c == 2) {
                                                            int i42 = dxcVar.b;
                                                            i30 = i38;
                                                            int i43 = -i30;
                                                            String str10 = str7;
                                                            float measureText = paint3.measureText(str10);
                                                            float max2 = Math.max(1.5f * measureText, yw6Var3.b("symbol-spacing", l55Var3, 250.0f) * f11);
                                                            cacVar2 = cacVar5;
                                                            float c9 = cacVar2.c(i42);
                                                            float a4 = cacVar2.a();
                                                            float b12 = cacVar2.b();
                                                            ArrayList b13 = cxcVar.b();
                                                            int size4 = b13.size();
                                                            hashMap2 = hashMap3;
                                                            int i44 = 0;
                                                            while (i44 < size4) {
                                                                Object obj4 = b13.get(i44);
                                                                int i45 = i44 + 1;
                                                                int i46 = size4;
                                                                float[] fArr7 = (float[]) obj4;
                                                                ArrayList arrayList12 = b13;
                                                                int length3 = fArr7.length / 2;
                                                                if (length3 < 2) {
                                                                    i44 = i45;
                                                                    size4 = i46;
                                                                    b13 = arrayList12;
                                                                } else {
                                                                    float[] fArr8 = new float[fArr7.length];
                                                                    float[] fArr9 = new float[length3];
                                                                    float f26 = max2;
                                                                    int i47 = 0;
                                                                    while (i47 < length3) {
                                                                        int i48 = i47 << 1;
                                                                        fArr8[i48] = (fArr7[i48] * c9) + a4;
                                                                        int i49 = i48 + 1;
                                                                        float f27 = (fArr7[i49] * c9) + b12;
                                                                        fArr8[i49] = f27;
                                                                        if (i47 > 0) {
                                                                            float f28 = fArr9[i47 - 1];
                                                                            i15 = i47;
                                                                            yw6Var2 = yw6Var3;
                                                                            i14 = i30;
                                                                            double d = fArr8[i48] - fArr8[i48 - 2];
                                                                            float f29 = f27 - fArr8[i48 - 1];
                                                                            l55Var2 = l55Var3;
                                                                            f5 = a4;
                                                                            fArr9[i15] = f28 + ((float) Math.hypot(d, f29));
                                                                        } else {
                                                                            yw6Var2 = yw6Var3;
                                                                            i14 = i30;
                                                                            i15 = i47;
                                                                            l55Var2 = l55Var3;
                                                                            f5 = a4;
                                                                        }
                                                                        i47 = i15 + 1;
                                                                        l55Var3 = l55Var2;
                                                                        a4 = f5;
                                                                        yw6Var3 = yw6Var2;
                                                                        i30 = i14;
                                                                    }
                                                                    yw6 yw6Var5 = yw6Var3;
                                                                    int i50 = i30;
                                                                    l55 l55Var5 = l55Var3;
                                                                    float f30 = a4;
                                                                    float f31 = fArr9[length3 - 1];
                                                                    if (f31 >= 1.1f * measureText) {
                                                                        float f32 = f26 / f10;
                                                                        while (true) {
                                                                            float f33 = measureText / f10;
                                                                            float f34 = f32 + f33;
                                                                            if (f34 > f31) {
                                                                                break;
                                                                            }
                                                                            float f35 = f32 - f33;
                                                                            if (f35 >= 0.0f) {
                                                                                float[] f36 = f(fArr8, fArr9, f32);
                                                                                float f37 = f36[0];
                                                                                if (f37 >= 0.0f) {
                                                                                    float f38 = f36[i22];
                                                                                    if (f38 >= 0.0f) {
                                                                                        f4 = f31;
                                                                                        float f39 = cacVar2.i;
                                                                                        if (f37 < f39 && f38 < f39) {
                                                                                            ArrayList arrayList13 = new ArrayList();
                                                                                            float[] f40 = f(fArr8, fArr9, f35);
                                                                                            arrayList13.add(Float.valueOf(f40[0]));
                                                                                            arrayList13.add(Float.valueOf(f40[i22]));
                                                                                            int i51 = 0;
                                                                                            while (i51 < length3) {
                                                                                                float f41 = fArr9[i51];
                                                                                                if (f41 <= f35 || f41 >= f34) {
                                                                                                    i13 = i51;
                                                                                                } else {
                                                                                                    int i52 = i51 << 1;
                                                                                                    i13 = i51;
                                                                                                    arrayList13.add(Float.valueOf(fArr8[i52]));
                                                                                                    arrayList13.add(Float.valueOf(fArr8[i52 + 1]));
                                                                                                }
                                                                                                i51 = i13 + 1;
                                                                                            }
                                                                                            float[] f42 = f(fArr8, fArr9, f34);
                                                                                            arrayList13.add(Float.valueOf(f42[0]));
                                                                                            arrayList13.add(Float.valueOf(f42[i22]));
                                                                                            if (arrayList13.size() < 4) {
                                                                                                fArr3 = null;
                                                                                            } else {
                                                                                                int size5 = arrayList13.size();
                                                                                                fArr3 = new float[size5];
                                                                                                for (int i53 = 0; i53 < size5; i53++) {
                                                                                                    fArr3[i53] = ((Float) arrayList13.get(i53)).floatValue();
                                                                                                }
                                                                                            }
                                                                                            if (fArr3 != null) {
                                                                                                double d2 = Double.NaN;
                                                                                                fArr = fArr9;
                                                                                                int i54 = 2;
                                                                                                while (i54 < fArr3.length) {
                                                                                                    float f43 = fArr3[i54] - fArr3[i54 - 2];
                                                                                                    fArr2 = fArr8;
                                                                                                    float f44 = fArr3[i54 + 1] - fArr3[i54 - 1];
                                                                                                    if ((f44 * f44) + (f43 * f43) >= 0.001f) {
                                                                                                        double d3 = d2;
                                                                                                        i12 = length3;
                                                                                                        str5 = str10;
                                                                                                        atan2 = Math.atan2(f44, f43);
                                                                                                        if (!Double.isNaN(d3)) {
                                                                                                            double abs = Math.abs(atan2 - d3);
                                                                                                            if (abs > 3.141592653589793d) {
                                                                                                                abs = 6.283185307179586d - abs;
                                                                                                            }
                                                                                                            if (abs > 0.6981316804885864d) {
                                                                                                                str4 = str5;
                                                                                                                arrayList3 = arrayList10;
                                                                                                                break;
                                                                                                            }
                                                                                                        } else {
                                                                                                            continue;
                                                                                                        }
                                                                                                    } else {
                                                                                                        atan2 = d2;
                                                                                                        i12 = length3;
                                                                                                        str5 = str10;
                                                                                                    }
                                                                                                    i54 += 2;
                                                                                                    str10 = str5;
                                                                                                    length3 = i12;
                                                                                                    d2 = atan2;
                                                                                                    fArr8 = fArr2;
                                                                                                }
                                                                                                fArr2 = fArr8;
                                                                                                i12 = length3;
                                                                                                String str11 = str10;
                                                                                                dac dacVar2 = new dac();
                                                                                                dacVar2.c = new String[]{str11};
                                                                                                if (fArr3[0] <= fArr3[fArr3.length - 2]) {
                                                                                                    fArr4 = fArr3;
                                                                                                } else {
                                                                                                    fArr4 = new float[fArr3.length];
                                                                                                    for (int i55 = 0; i55 < fArr3.length; i55 += 2) {
                                                                                                        fArr4[(fArr3.length - 2) - i55] = fArr3[i55];
                                                                                                        fArr4[(fArr3.length - 1) - i55] = fArr3[i55 + 1];
                                                                                                    }
                                                                                                }
                                                                                                dacVar2.f = fArr4;
                                                                                                dacVar2.g = measureText;
                                                                                                dacVar2.i = paint3;
                                                                                                dacVar2.j = paint4;
                                                                                                dacVar2.a = i43;
                                                                                                dacVar2.b = b8;
                                                                                                float f45 = -3.4028235E38f;
                                                                                                float f46 = Float.MAX_VALUE;
                                                                                                float f47 = Float.MAX_VALUE;
                                                                                                str4 = str11;
                                                                                                int i56 = 0;
                                                                                                float f48 = -3.4028235E38f;
                                                                                                while (i56 < fArr3.length) {
                                                                                                    f46 = Math.min(f46, fArr3[i56]);
                                                                                                    float max3 = Math.max(f45, fArr3[i56]);
                                                                                                    int i57 = i56 + 1;
                                                                                                    f47 = Math.min(f47, fArr3[i57]);
                                                                                                    f48 = Math.max(f48, fArr3[i57]);
                                                                                                    i56 += 2;
                                                                                                    f45 = max3;
                                                                                                }
                                                                                                float textSize2 = paint3.getTextSize() * 0.6f;
                                                                                                dacVar2.h.set(f46 - textSize2, f47 - textSize2, f45 + textSize2, f48 + textSize2);
                                                                                                arrayList3 = arrayList10;
                                                                                                arrayList3.add(dacVar2);
                                                                                                f32 += f26;
                                                                                                arrayList10 = arrayList3;
                                                                                                fArr9 = fArr;
                                                                                                f31 = f4;
                                                                                                str10 = str4;
                                                                                                fArr8 = fArr2;
                                                                                                length3 = i12;
                                                                                            }
                                                                                        }
                                                                                        fArr = fArr9;
                                                                                        fArr2 = fArr8;
                                                                                        i12 = length3;
                                                                                        str4 = str10;
                                                                                        arrayList3 = arrayList10;
                                                                                        break;
                                                                                        f32 += f26;
                                                                                        arrayList10 = arrayList3;
                                                                                        fArr9 = fArr;
                                                                                        f31 = f4;
                                                                                        str10 = str4;
                                                                                        fArr8 = fArr2;
                                                                                        length3 = i12;
                                                                                    }
                                                                                }
                                                                            }
                                                                            fArr = fArr9;
                                                                            fArr2 = fArr8;
                                                                            f4 = f31;
                                                                            i12 = length3;
                                                                            str4 = str10;
                                                                            arrayList3 = arrayList10;
                                                                            break;
                                                                            f32 += f26;
                                                                            arrayList10 = arrayList3;
                                                                            fArr9 = fArr;
                                                                            f31 = f4;
                                                                            str10 = str4;
                                                                            fArr8 = fArr2;
                                                                            length3 = i12;
                                                                        }
                                                                    }
                                                                    i44 = i45;
                                                                    size4 = i46;
                                                                    b13 = arrayList12;
                                                                    max2 = f26;
                                                                    l55Var3 = l55Var5;
                                                                    a4 = f30;
                                                                    yw6Var3 = yw6Var5;
                                                                    i30 = i50;
                                                                }
                                                            }
                                                            arrayList2 = arrayList10;
                                                            yw6Var = yw6Var3;
                                                            dxcVar2 = dxcVar;
                                                            l55Var = l55Var3;
                                                        } else {
                                                            hashMap2 = hashMap3;
                                                            arrayList2 = arrayList10;
                                                            cacVar2 = cacVar5;
                                                            yw6Var = yw6Var3;
                                                            l55Var = l55Var3;
                                                            i30 = i38;
                                                            dxcVar2 = dxcVar;
                                                        }
                                                        l55Var3 = l55Var;
                                                        yw6Var3 = yw6Var;
                                                        cacVar4 = cacVar2;
                                                        size2 = i10;
                                                        arrayList7 = arrayList8;
                                                        i31 = i11;
                                                        path5 = path3;
                                                        str6 = str3;
                                                        rectF6 = rectF4;
                                                        rectF7 = rectF5;
                                                        dxcVar = dxcVar2;
                                                        i22 = 1;
                                                        f = 0.0f;
                                                        f10 = 2.0f;
                                                        arrayList4 = arrayList2;
                                                        hashMap3 = hashMap2;
                                                    }
                                                }
                                                size2 = i10;
                                                arrayList7 = arrayList8;
                                                i31 = i11;
                                                path5 = path3;
                                            }
                                            path2 = path5;
                                            hashMap = hashMap3;
                                            str = str6;
                                            arrayList = arrayList4;
                                            l55Var3 = l55Var3;
                                            cacVar4 = cacVar4;
                                            i26 = i28;
                                            arrayList5 = arrayList6;
                                            f9 = f11;
                                            i17 = i8;
                                            i18 = i9;
                                            path5 = path2;
                                            str6 = str;
                                            rectF6 = rectF6;
                                            rectF7 = rectF7;
                                            i22 = 1;
                                            f = 0.0f;
                                            f10 = 2.0f;
                                            arrayList4 = arrayList;
                                            i27 = i30;
                                            size = i29;
                                            hashMap3 = hashMap;
                                        }
                                    }
                                    path2 = path5;
                                    hashMap = hashMap3;
                                    str = str6;
                                    arrayList = arrayList4;
                                    i8 = i17;
                                    i9 = i18;
                                    l55Var3 = l55Var3;
                                    cacVar4 = cacVar4;
                                    i26 = i28;
                                    arrayList5 = arrayList6;
                                    f9 = f11;
                                    i17 = i8;
                                    i18 = i9;
                                    path5 = path2;
                                    str6 = str;
                                    rectF6 = rectF6;
                                    rectF7 = rectF7;
                                    i22 = 1;
                                    f = 0.0f;
                                    f10 = 2.0f;
                                    arrayList4 = arrayList;
                                    i27 = i30;
                                    size = i29;
                                    hashMap3 = hashMap;
                                }
                                path = path5;
                                ArrayList arrayList14 = arrayList4;
                                i2 = i17;
                                i = i18;
                                rectF2 = rectF6;
                                rectF3 = rectF7;
                                Collections.sort(arrayList14, new lfa((byte) 17));
                                ArrayList arrayList15 = new ArrayList();
                                ArrayList arrayList16 = new ArrayList();
                                int size6 = arrayList14.size();
                                int i58 = 0;
                                while (i58 < size6) {
                                    Object obj5 = arrayList14.get(i58);
                                    i58++;
                                    dac dacVar3 = (dac) obj5;
                                    while (true) {
                                        if (i7 >= arrayList16.size()) {
                                            arrayList15.add(dacVar3);
                                            arrayList16.add(dacVar3.h);
                                            break;
                                        }
                                        i7 = RectF.intersects((RectF) arrayList16.get(i7), dacVar3.h) ? 0 : i7 + 1;
                                    }
                                }
                                Collections.reverse(arrayList15);
                                Collections.sort(arrayList15, new lfa((byte) 18));
                                list = arrayList15;
                                eacVar = this;
                            }
                            synchronized (eacVar.f) {
                                eacVar.f.put(Long.valueOf(j), list);
                            }
                        }
                    }
                    if (list.isEmpty()) {
                        cacVar3 = cacVar;
                    } else {
                        cacVar3 = cacVar;
                        float f49 = (i3 << 1) - (cacVar3.b & 1);
                        float f50 = eacVar.d;
                        float f51 = f49 * f50;
                        float f52 = ((i5 << 1) - (cacVar3.c & 1)) * f50;
                        for (dac dacVar4 : list) {
                            RectF rectF8 = rectF3;
                            rectF8.set(dacVar4.h);
                            rectF8.offset(f51, f52);
                            RectF rectF9 = rectF2;
                            if (RectF.intersects(rectF8, rectF9)) {
                                canvas.save();
                                canvas.translate(f51, f52);
                                if (dacVar4.f != null) {
                                    path.rewind();
                                    float[] fArr10 = dacVar4.f;
                                    Path path6 = path;
                                    path6.moveTo(fArr10[0], fArr10[1]);
                                    int i59 = 2;
                                    float f53 = 0.0f;
                                    while (true) {
                                        float[] fArr11 = dacVar4.f;
                                        if (i59 >= fArr11.length) {
                                            break;
                                        }
                                        path6.lineTo(fArr11[i59], fArr11[i59 + 1]);
                                        float[] fArr12 = dacVar4.f;
                                        f53 += (float) Math.hypot(fArr12[i59] - fArr12[i59 - 2], fArr12[r6] - fArr12[i59 - 1]);
                                        i59 += 2;
                                    }
                                    float C = xv2.C(f53, dacVar4.g, 2.0f, 0.0f);
                                    float textSize3 = dacVar4.i.getTextSize() * 0.35f;
                                    String str12 = dacVar4.c[0];
                                    Paint paint5 = dacVar4.j;
                                    if (paint5 != null) {
                                        path4 = path6;
                                        f6 = C;
                                        canvas.drawTextOnPath(str12, path4, f6, textSize3, paint5);
                                    } else {
                                        path4 = path6;
                                        f6 = C;
                                    }
                                    canvas.drawTextOnPath(str12, path4, f6, textSize3, dacVar4.i);
                                    canvas2 = canvas;
                                } else {
                                    canvas2 = canvas;
                                    path4 = path;
                                    float ascent = dacVar4.e - dacVar4.i.ascent();
                                    String[] strArr2 = dacVar4.c;
                                    int length4 = strArr2.length;
                                    int i60 = 0;
                                    while (i60 < length4) {
                                        String str13 = strArr2[i60];
                                        String[] strArr3 = strArr2;
                                        Path path7 = path4;
                                        float x = fr1.x(dacVar4.g, dacVar4.i.measureText(str13), 2.0f, dacVar4.d);
                                        Paint paint6 = dacVar4.j;
                                        if (paint6 != null) {
                                            canvas2.drawText(str13, x, ascent, paint6);
                                        }
                                        canvas2.drawText(str13, x, ascent, dacVar4.i);
                                        ascent += dacVar4.k;
                                        i60++;
                                        strArr2 = strArr3;
                                        path4 = path7;
                                    }
                                }
                                path = path4;
                                canvas2.restore();
                            }
                            rectF3 = rectF8;
                            rectF2 = rectF9;
                        }
                    }
                    rectF6 = rectF2;
                    rectF = rectF3;
                    i22 = 1;
                    i21 = i3 + 1;
                    eacVar = this;
                    rectF7 = rectF;
                    i16 = i22;
                    max = i6;
                    i19 = i5;
                    i20 = i4;
                    i17 = i2;
                    i18 = i;
                    path5 = path;
                    c2 = 2;
                    f8 = 0.0f;
                }
            }
            i19++;
            eacVar = this;
            rectF7 = rectF7;
            i16 = i16;
            max = max;
            i17 = i17;
            i18 = i18;
            path5 = path5;
            c2 = 2;
            f8 = 0.0f;
        }
    }

    public final int d() {
        l55 l55Var = new l55();
        ArrayList arrayList = this.b.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            yw6 yw6Var = (yw6) obj;
            if (yw6Var.a == 0 && yw6Var.f) {
                return yw6Var.a("background-color", l55Var, -1);
            }
        }
        return -1;
    }

    public final Bitmap g(int i, int i2, int i3) {
        long nanoTime = System.nanoTime();
        cac cacVar = new cac(this, i, i2, i3);
        cacVar.j = h(cacVar.e, cacVar.f, cacVar.g);
        long nanoTime2 = System.nanoTime();
        int i4 = this.d;
        Bitmap createBitmap = Bitmap.createBitmap(i4, i4, Bitmap.Config.ARGB_8888);
        b(new Canvas(createBitmap), cacVar, nanoTime, nanoTime2, null);
        return createBitmap;
    }

    public final exc h(int i, int i2, int i3) {
        Object obj;
        long j = (i << 58) | (i2 << 29) | i3;
        synchronized (this.g) {
            obj = this.g.get(Long.valueOf(j));
            if (obj == null) {
                HashMap hashMap = this.g;
                Long valueOf = Long.valueOf(j);
                Object obj2 = new Object();
                hashMap.put(valueOf, obj2);
                obj = obj2;
            }
        }
        try {
            synchronized (obj) {
                exc excVar = (exc) this.e.get(Long.valueOf(j));
                if (excVar != null) {
                    if (excVar.a.isEmpty()) {
                        excVar = null;
                    }
                    synchronized (this.g) {
                        this.g.remove(Long.valueOf(j));
                    }
                    return excVar;
                }
                byte[] p = this.a.p(i, i2, i3);
                exc excVar2 = p == null ? new exc() : exc.a(p);
                this.e.put(Long.valueOf(j), excVar2);
                exc excVar3 = excVar2.a.isEmpty() ? null : excVar2;
                synchronized (this.g) {
                    this.g.remove(Long.valueOf(j));
                }
                return excVar3;
            }
        } catch (Throwable th) {
            synchronized (this.g) {
                this.g.remove(Long.valueOf(j));
                throw th;
            }
        }
    }
}
