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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class j4c {
    public final bs6 a;
    public final hs6 b;
    public final float c;
    public final int d;
    public final LruCache e = new LruCache(12);
    public final LruCache f = new LruCache(96);
    public final HashMap g = new HashMap();
    public final long[] h = new long[4];

    public j4c(bs6 bs6Var, hs6 hs6Var, float f) {
        this.a = bs6Var;
        this.b = hs6Var;
        this.c = f;
        this.d = Math.round(f * 256.0f);
    }

    public static boolean e(gs6 gs6Var, grc grcVar, r15 r15Var) {
        r15Var.b = grcVar;
        mqb mqbVar = gs6Var.e;
        return mqbVar == null || mqb.h(mqbVar.c(r15Var));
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
        float z = ho4.z(fArr[i2], f6, f5, f6);
        float f7 = fArr[i2 - 1];
        return new float[]{z, ho4.z(fArr[i2 + 1], f7, f5, f7)};
    }

    public static int i(float f, int i) {
        if (f >= 1.0f) {
            return i;
        }
        return (i & 16777215) | (Math.round(Math.max(0.0f, f) * (i >>> 24)) << 24);
    }

    public final Path a(grc grcVar, float f, float f2, float f3, Path path) {
        ArrayList b = grcVar.b();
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

    public final void b(Canvas canvas, h4c h4cVar, long j, long j2, int[] iArr) {
        int i;
        int i2;
        ArrayList arrayList;
        r15 r15Var;
        hrc hrcVar;
        j4c j4cVar = this;
        canvas.drawColor(j4cVar.d());
        r15 r15Var2 = new r15();
        r15Var2.a = h4cVar.d;
        byte b = 3;
        byte b2 = 2;
        byte b3 = 1;
        if (h4cVar.j != null) {
            ArrayList arrayList2 = j4cVar.b.a;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                int i4 = i3 + 1;
                gs6 gs6Var = (gs6) arrayList2.get(i3);
                float f = h4cVar.d;
                if (gs6Var.f && f >= gs6Var.c && f < gs6Var.d) {
                    String str = gs6Var.b;
                    if (str == null || (hrcVar = (hrc) h4cVar.j.a.get(str)) == null) {
                        i3 = i4;
                    } else {
                        byte b4 = gs6Var.a;
                        if (b4 == b3) {
                            r15 r15Var3 = r15Var2;
                            arrayList = arrayList2;
                            i = size;
                            i2 = i4;
                            float c = h4cVar.c(hrcVar.b);
                            float a = h4cVar.a();
                            float b5 = h4cVar.b();
                            HashMap hashMap = new HashMap();
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = hrcVar.e;
                            int size2 = arrayList4.size();
                            int i5 = 0;
                            while (i5 < size2) {
                                int i6 = i5 + 1;
                                grc grcVar = (grc) arrayList4.get(i5);
                                if (grcVar.c == 3) {
                                    r15 r15Var4 = r15Var3;
                                    if (e(gs6Var, grcVar, r15Var4)) {
                                        int i7 = i(gs6Var.b("fill-opacity", r15Var4, 1.0f), gs6Var.a("fill-color", r15Var4, -16777216));
                                        if ((i7 >>> 24) != 0) {
                                            Path path = (Path) hashMap.get(Integer.valueOf(i7));
                                            boolean z = path == null;
                                            if (z) {
                                                path = new Path();
                                            }
                                            Path path2 = path;
                                            float f2 = c;
                                            if (a(grcVar, f2, a, b5, path2) != null && z) {
                                                hashMap.put(Integer.valueOf(i7), path2);
                                                arrayList3.add(Integer.valueOf(i7));
                                            }
                                            c = f2;
                                        }
                                    }
                                    i5 = i6;
                                    r15Var3 = r15Var4;
                                } else {
                                    c = c;
                                    i5 = i6;
                                }
                            }
                            j4cVar = this;
                            r15Var = r15Var3;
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
                            float c2 = h4cVar.c(hrcVar.b);
                            float a2 = h4cVar.a();
                            float f3 = c2;
                            float b7 = h4cVar.b();
                            r15Var2.b = null;
                            String c3 = gs6Var.c("line-cap", r15Var2, "butt");
                            String c4 = gs6Var.c("line-join", r15Var2, "miter");
                            mqb mqbVar = (mqb) gs6Var.g.get("line-dasharray");
                            Object c5 = mqbVar == null ? null : mqbVar.c(r15Var2);
                            HashMap hashMap2 = new HashMap();
                            arrayList = arrayList2;
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = hrcVar.e;
                            i = size;
                            int size4 = arrayList6.size();
                            float f4 = a2;
                            int i9 = 0;
                            while (i9 < size4) {
                                int i10 = i9 + 1;
                                grc grcVar2 = (grc) arrayList6.get(i9);
                                ArrayList arrayList7 = arrayList6;
                                float f5 = b7;
                                byte b8 = b6;
                                if (grcVar2.c != b8) {
                                    if (e(gs6Var, grcVar2, r15Var2)) {
                                        int i11 = i(gs6Var.b("line-opacity", r15Var2, 1.0f), gs6Var.a("line-color", r15Var2, -16777216));
                                        float b9 = gs6Var.b("line-width", r15Var2, 1.0f);
                                        if ((i11 >>> 24) == 0) {
                                            hashMap2 = hashMap2;
                                            i4 = i4;
                                        } else if (b9 > 0.0f) {
                                            gs6 gs6Var2 = gs6Var;
                                            long floatToIntBits = (i11 << 32) | (Float.floatToIntBits(b9) & 4294967295L);
                                            Path path3 = (Path) hashMap2.get(Long.valueOf(floatToIntBits));
                                            boolean z2 = path3 == null;
                                            if (z2) {
                                                path3 = new Path();
                                            }
                                            float f6 = f3;
                                            r15 r15Var5 = r15Var2;
                                            int i12 = size4;
                                            int i13 = i4;
                                            float f7 = f4;
                                            HashMap hashMap3 = hashMap2;
                                            Path path4 = path3;
                                            f4 = f7;
                                            if (a(grcVar2, f6, f7, f5, path4) != null && z2) {
                                                hashMap3.put(Long.valueOf(floatToIntBits), path4);
                                                arrayList5.add(Long.valueOf(floatToIntBits));
                                            }
                                            f3 = f6;
                                            gs6Var = gs6Var2;
                                            hashMap2 = hashMap3;
                                            i4 = i13;
                                            r15Var2 = r15Var5;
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
                                    r15Var2 = r15Var2;
                                    arrayList6 = arrayList7;
                                    i9 = i10;
                                    b7 = f5;
                                }
                            }
                            r15 r15Var6 = r15Var2;
                            i2 = i4;
                            float f8 = 1.0f;
                            HashMap hashMap4 = hashMap2;
                            j4c j4cVar2 = this;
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
                                float intBitsToFloat = Float.intBitsToFloat((int) l.longValue()) * j4cVar2.c;
                                paint2.setColor((int) (l.longValue() >>> 32));
                                paint2.setStrokeWidth(intBitsToFloat);
                                if (c5 instanceof List) {
                                    List list = (List) c5;
                                    if (list.size() >= 2) {
                                        int size6 = list.size() % 2 == 0 ? list.size() : list.size() << 1;
                                        float[] fArr = new float[size6];
                                        int i15 = 0;
                                        while (i15 < size6) {
                                            fArr[i15] = Math.max(0.5f, mqb.f(list.get(i15 % list.size()), f8) * intBitsToFloat);
                                            i15++;
                                            f8 = 1.0f;
                                        }
                                        paint2.setPathEffect(new DashPathEffect(fArr, 0.0f));
                                        canvas.drawPath((Path) hashMap4.get(l), paint2);
                                        f8 = 1.0f;
                                        j4cVar2 = this;
                                    }
                                }
                                paint2.setPathEffect(null);
                                canvas.drawPath((Path) hashMap4.get(l), paint2);
                                f8 = 1.0f;
                                j4cVar2 = this;
                            }
                            j4cVar = this;
                            r15Var = r15Var6;
                        } else if (b4 == b) {
                            float f9 = j4cVar.c;
                            float c6 = h4cVar.c(hrcVar.b);
                            float a3 = h4cVar.a();
                            float b10 = h4cVar.b();
                            Paint paint3 = new Paint(b3);
                            Paint paint4 = new Paint(b3);
                            paint4.setStyle(Paint.Style.STROKE);
                            ArrayList arrayList8 = hrcVar.e;
                            int size7 = arrayList8.size();
                            int i16 = 0;
                            while (i16 < size7) {
                                Object obj3 = arrayList8.get(i16);
                                i16++;
                                ArrayList arrayList9 = arrayList8;
                                grc grcVar3 = (grc) obj3;
                                float f10 = f9;
                                if (grcVar3.c == b3 && e(gs6Var, grcVar3, r15Var2)) {
                                    byte b11 = b3;
                                    float b12 = gs6Var.b("circle-radius", r15Var2, 5.0f) * f10;
                                    float b13 = gs6Var.b("circle-stroke-width", r15Var2, 0.0f) * f10;
                                    int i17 = size7;
                                    float f11 = c6;
                                    paint3.setColor(i(gs6Var.b("circle-opacity", r15Var2, 1.0f), gs6Var.a("circle-color", r15Var2, -16777216)));
                                    paint4.setColor(gs6Var.a("circle-stroke-color", r15Var2, -16777216));
                                    paint4.setStrokeWidth(b13);
                                    ArrayList b14 = grcVar3.b();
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
                                            float f15 = j4cVar.d + b12 + b13;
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
                        r15Var2 = r15Var;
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
                r15Var = r15Var2;
                r15Var2 = r15Var;
                arrayList2 = arrayList;
                i3 = i2;
                size = i;
                b = 3;
                b2 = 2;
                b3 = 1;
            }
        }
        long nanoTime = System.nanoTime();
        j4cVar.c(canvas, h4cVar, iArr);
        long nanoTime2 = System.nanoTime();
        synchronized (j4cVar.h) {
            long[] jArr = j4cVar.h;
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
    public final void c(Canvas canvas, h4c h4cVar, int[] iArr) {
        float f;
        Path path;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        RectF rectF;
        List<i4c> list;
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
        hrc hrcVar;
        Path path3;
        int i10;
        int i11;
        HashMap hashMap2;
        gs6 gs6Var;
        hrc hrcVar2;
        String str3;
        ArrayList arrayList2;
        RectF rectF4;
        r15 r15Var;
        RectF rectF5;
        h4c h4cVar2;
        char c;
        i4c i4cVar;
        float f2;
        String[] strArr;
        float f3;
        hrc hrcVar3;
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
        gs6 gs6Var2;
        int i14;
        int i15;
        r15 r15Var2;
        float f5;
        Paint paint;
        float[] fArr5;
        Canvas canvas2;
        Path path4;
        float f6;
        j4c j4cVar = this;
        h4c h4cVar3 = h4cVar;
        int i16 = 1;
        char c2 = 2;
        int max = Math.max(1, (1 << h4cVar3.a) / 2);
        int i17 = h4cVar3.b >> 1;
        int i18 = h4cVar3.c >> 1;
        float f7 = j4cVar.d;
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
                            j4cVar = this;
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
                    int i25 = h4cVar3.a;
                    i6 = max;
                    long j2 = (i25 << 58) | (i24 << 29) | i20;
                    synchronized (j4cVar.f) {
                        i5 = i19;
                        list = (List) j4cVar.f.get(Long.valueOf(j2));
                        if (list != null) {
                            path = path5;
                            i4 = i20;
                            i3 = i21;
                            i2 = i17;
                            i = i18;
                            rectF2 = rectF6;
                            rectF3 = rectF7;
                        } else {
                            h4c h4cVar4 = new h4c(j4cVar, i25, i24 << 1, i20 << 1);
                            h4cVar4.i = j4cVar.d * 2.0f;
                            irc h = j4cVar.h(h4cVar4.e, h4cVar4.f, h4cVar4.g);
                            h4cVar4.j = h;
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
                                float f9 = j4cVar.c;
                                r15 r15Var3 = new r15();
                                float f10 = 2.0f;
                                r15Var3.a = h4cVar4.d;
                                ArrayList arrayList4 = new ArrayList();
                                i4 = i20;
                                HashMap hashMap3 = new HashMap();
                                i3 = i21;
                                ArrayList arrayList5 = j4cVar.b.a;
                                j = j2;
                                int size = arrayList5.size();
                                int i26 = 0;
                                int i27 = 0;
                                while (i26 < size) {
                                    Object obj = arrayList5.get(i26);
                                    int i28 = i26 + 1;
                                    ArrayList arrayList6 = arrayList5;
                                    gs6 gs6Var3 = (gs6) obj;
                                    int i29 = size;
                                    int i30 = i27 + 1;
                                    float f11 = f9;
                                    if (gs6Var3.a == 4) {
                                        float f12 = h4cVar4.d;
                                        if (gs6Var3.f && f12 >= gs6Var3.c && f12 < gs6Var3.d && (str2 = gs6Var3.b) != null && (hrcVar = (hrc) h4cVar4.j.a.get(str2)) != null) {
                                            r15Var3.b = null;
                                            i8 = i17;
                                            i9 = i18;
                                            boolean equals = "line".equals(gs6Var3.c("symbol-placement", r15Var3, "point"));
                                            float c3 = h4cVar4.c(hrcVar.b);
                                            float a = h4cVar4.a();
                                            float b = h4cVar4.b();
                                            ArrayList arrayList7 = hrcVar.e;
                                            int size2 = arrayList7.size();
                                            int i31 = 0;
                                            while (i31 < size2) {
                                                Object obj2 = arrayList7.get(i31);
                                                int i32 = i31 + 1;
                                                ArrayList arrayList8 = arrayList7;
                                                grc grcVar = (grc) obj2;
                                                if (equals) {
                                                    i10 = size2;
                                                    i11 = i32;
                                                    if (grcVar.c != 2) {
                                                        size2 = i10;
                                                        arrayList7 = arrayList8;
                                                        i31 = i11;
                                                    } else {
                                                        ArrayList b2 = grcVar.b();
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
                                                                    float f15 = h4cVar4.i;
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
                                                    ArrayList b3 = grcVar.b();
                                                    if (!b3.isEmpty() && ((float[]) b3.get(0)).length >= 2) {
                                                        float f16 = (((float[]) b3.get(0))[0] * c3) + a;
                                                        float f17 = (((float[]) b3.get(0))[i22] * c3) + b;
                                                        if (f16 >= f && f17 >= f) {
                                                            float f18 = h4cVar4.i;
                                                            if (f16 < f18) {
                                                                if (f17 >= f18) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                    hashMap2 = hashMap3;
                                                    gs6Var = gs6Var3;
                                                    hrcVar2 = hrcVar;
                                                    str3 = str6;
                                                    arrayList2 = arrayList4;
                                                    rectF4 = rectF6;
                                                    r15Var = r15Var3;
                                                    rectF5 = rectF7;
                                                    h4cVar2 = h4cVar4;
                                                    r15Var3 = r15Var;
                                                    gs6Var3 = gs6Var;
                                                    h4cVar4 = h4cVar2;
                                                    size2 = i10;
                                                    arrayList7 = arrayList8;
                                                    i31 = i11;
                                                    path5 = path3;
                                                    str6 = str3;
                                                    rectF6 = rectF4;
                                                    rectF7 = rectF5;
                                                    hrcVar = hrcVar2;
                                                    i22 = 1;
                                                    f = 0.0f;
                                                    f10 = 2.0f;
                                                    arrayList4 = arrayList2;
                                                    hashMap3 = hashMap2;
                                                }
                                                if (e(gs6Var3, grcVar, r15Var3)) {
                                                    String c4 = gs6Var3.c("text-field", r15Var3, null);
                                                    if (!TextUtils.isEmpty(c4)) {
                                                        if ("uppercase".equals(gs6Var3.c(str6, r15Var3, null))) {
                                                            c4 = c4.toUpperCase(Locale.getDefault());
                                                        } else if ("lowercase".equals(gs6Var3.c(str6, r15Var3, null))) {
                                                            c4 = c4.toLowerCase(Locale.getDefault());
                                                        }
                                                        float b4 = gs6Var3.b("text-size", r15Var3, 16.0f);
                                                        str3 = str6;
                                                        rectF4 = rectF6;
                                                        rectF5 = rectF7;
                                                        int i37 = i(gs6Var3.b("text-opacity", r15Var3, 1.0f), gs6Var3.a("text-color", r15Var3, -16777216));
                                                        ArrayList arrayList10 = arrayList4;
                                                        float b5 = gs6Var3.b("text-halo-width", r15Var3, f);
                                                        h4c h4cVar5 = h4cVar4;
                                                        String str7 = c4;
                                                        int a2 = gs6Var3.a("text-halo-color", r15Var3, 0);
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
                                                            Paint paint2 = new Paint(xw7.M1);
                                                            paint2.setTextSize(gs6Var3.b("text-size", r15Var3, 16.0f) * f11);
                                                            mqb mqbVar = (mqb) gs6Var3.g.get("text-font");
                                                            Object c5 = mqbVar == null ? null : mqbVar.c(r15Var3);
                                                            paint2.setTypeface((c5 == null || !c5.toString().toLowerCase(Locale.ROOT).contains("bold")) ? Typeface.DEFAULT : Typeface.DEFAULT_BOLD);
                                                            paint2.setColor(i(gs6Var3.b("text-opacity", r15Var3, 1.0f), gs6Var3.a("text-color", r15Var3, -16777216)));
                                                            float b6 = gs6Var3.b("text-letter-spacing", r15Var3, 0.0f);
                                                            if (b6 != 0.0f) {
                                                                paint2.setLetterSpacing(b6);
                                                            }
                                                            float b7 = gs6Var3.b("text-halo-width", r15Var3, 0.0f);
                                                            if (b7 <= 0.0f) {
                                                                paint = null;
                                                                c = 0;
                                                            } else {
                                                                paint = new Paint(paint2);
                                                                paint.setStyle(Paint.Style.STROKE);
                                                                paint.setStrokeJoin(Paint.Join.ROUND);
                                                                paint.setStrokeWidth(b7 * f10 * f11);
                                                                c = 0;
                                                                paint.setColor(gs6Var3.a("text-halo-color", r15Var3, 0));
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
                                                        float b8 = gs6Var3.b("symbol-sort-key", r15Var3, 0.0f);
                                                        if (!equals) {
                                                            hashMap2 = hashMap3;
                                                            gs6 gs6Var4 = gs6Var3;
                                                            r15 r15Var4 = r15Var3;
                                                            arrayList2 = arrayList10;
                                                            h4cVar2 = h4cVar5;
                                                            int i39 = hrcVar.b;
                                                            ArrayList b9 = grcVar.b();
                                                            if (!b9.isEmpty() && ((float[]) b9.get(0)).length >= 2) {
                                                                float c6 = h4cVar2.c(i39);
                                                                float a3 = h4cVar2.a() + (((float[]) b9.get(0))[0] * c6);
                                                                float b10 = h4cVar2.b() + (((float[]) b9.get(0))[i22] * c6);
                                                                if (a3 >= 0.0f && b10 >= 0.0f) {
                                                                    float f19 = h4cVar2.i;
                                                                    if (a3 < f19 && b10 < f19) {
                                                                        float textSize = paint3.getTextSize();
                                                                        r15Var = r15Var4;
                                                                        gs6Var = gs6Var4;
                                                                        float b11 = gs6Var.b("text-max-width", r15Var, 10.0f) * textSize;
                                                                        if (paint3.measureText(str7) <= b11 || str7.indexOf(32) < 0) {
                                                                            f2 = b10;
                                                                            hrcVar2 = hrcVar;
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
                                                                                    hrcVar3 = hrcVar;
                                                                                    sb = sb4;
                                                                                    sb5.append((Object) sb);
                                                                                    sb5.append(" ");
                                                                                    sb5.append(str8);
                                                                                    if (paint3.measureText(sb5.toString()) > f3) {
                                                                                        arrayList11.add(sb.toString());
                                                                                        sb4 = new StringBuilder(str8);
                                                                                        i40 = i41 + 1;
                                                                                        b11 = f3;
                                                                                        hrcVar = hrcVar3;
                                                                                    }
                                                                                } else {
                                                                                    f3 = b11;
                                                                                    hrcVar3 = hrcVar;
                                                                                    sb = sb4;
                                                                                }
                                                                                if (sb.length() > 0) {
                                                                                    sb.append(' ');
                                                                                }
                                                                                sb.append(str8);
                                                                                sb4 = sb;
                                                                                i40 = i41 + 1;
                                                                                b11 = f3;
                                                                                hrcVar = hrcVar3;
                                                                            }
                                                                            hrcVar2 = hrcVar;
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
                                                                        String c7 = gs6Var.c("text-anchor", r15Var, "center");
                                                                        if (c7.startsWith("top")) {
                                                                            f23 = f2;
                                                                        } else if (c7.startsWith("bottom")) {
                                                                            f23 = f2 - length2;
                                                                        }
                                                                        if (!c7.endsWith("left")) {
                                                                            a3 = c7.endsWith("right") ? a3 - f20 : f22;
                                                                        }
                                                                        mqb mqbVar2 = (mqb) gs6Var.g.get("text-offset");
                                                                        Object c8 = mqbVar2 == null ? null : mqbVar2.c(r15Var);
                                                                        if (c8 instanceof List) {
                                                                            List list2 = (List) c8;
                                                                            if (list2.size() == 2) {
                                                                                a3 += mqb.f(list2.get(0), 0.0f) * textSize;
                                                                                f23 += mqb.f(list2.get(i22), 0.0f) * textSize;
                                                                            }
                                                                        }
                                                                        i4cVar = new i4c();
                                                                        i4cVar.c = strArr;
                                                                        i4cVar.d = a3;
                                                                        float f24 = f10;
                                                                        i4cVar.e = xr1.y(f21, textSize, f24, f23);
                                                                        i4cVar.g = f20;
                                                                        i4cVar.k = f21;
                                                                        i4cVar.i = paint3;
                                                                        i4cVar.j = paint4;
                                                                        float f25 = f11 * f24;
                                                                        i4cVar.h.set(a3 - f25, f23 - f25, a3 + f20 + f25, f23 + length2 + f25);
                                                                        i30 = i38;
                                                                        if (i4cVar != null) {
                                                                            i4cVar.a = -i30;
                                                                            i4cVar.b = b8;
                                                                            arrayList2.add(i4cVar);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            hrcVar2 = hrcVar;
                                                            r15Var = r15Var4;
                                                            gs6Var = gs6Var4;
                                                            i4cVar = null;
                                                            i30 = i38;
                                                            if (i4cVar != null) {
                                                            }
                                                        } else if (grcVar.c == 2) {
                                                            int i42 = hrcVar.b;
                                                            i30 = i38;
                                                            int i43 = -i30;
                                                            String str10 = str7;
                                                            float measureText = paint3.measureText(str10);
                                                            float max2 = Math.max(1.5f * measureText, gs6Var3.b("symbol-spacing", r15Var3, 250.0f) * f11);
                                                            h4cVar2 = h4cVar5;
                                                            float c9 = h4cVar2.c(i42);
                                                            float a4 = h4cVar2.a();
                                                            float b12 = h4cVar2.b();
                                                            ArrayList b13 = grcVar.b();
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
                                                                            gs6Var2 = gs6Var3;
                                                                            i14 = i30;
                                                                            double d = fArr8[i48] - fArr8[i48 - 2];
                                                                            float f29 = f27 - fArr8[i48 - 1];
                                                                            r15Var2 = r15Var3;
                                                                            f5 = a4;
                                                                            fArr9[i15] = f28 + ((float) Math.hypot(d, f29));
                                                                        } else {
                                                                            gs6Var2 = gs6Var3;
                                                                            i14 = i30;
                                                                            i15 = i47;
                                                                            r15Var2 = r15Var3;
                                                                            f5 = a4;
                                                                        }
                                                                        i47 = i15 + 1;
                                                                        r15Var3 = r15Var2;
                                                                        a4 = f5;
                                                                        gs6Var3 = gs6Var2;
                                                                        i30 = i14;
                                                                    }
                                                                    gs6 gs6Var5 = gs6Var3;
                                                                    int i50 = i30;
                                                                    r15 r15Var5 = r15Var3;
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
                                                                                        float f39 = h4cVar2.i;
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
                                                                                                i4c i4cVar2 = new i4c();
                                                                                                i4cVar2.c = new String[]{str11};
                                                                                                if (fArr3[0] <= fArr3[fArr3.length - 2]) {
                                                                                                    fArr4 = fArr3;
                                                                                                } else {
                                                                                                    fArr4 = new float[fArr3.length];
                                                                                                    for (int i55 = 0; i55 < fArr3.length; i55 += 2) {
                                                                                                        fArr4[(fArr3.length - 2) - i55] = fArr3[i55];
                                                                                                        fArr4[(fArr3.length - 1) - i55] = fArr3[i55 + 1];
                                                                                                    }
                                                                                                }
                                                                                                i4cVar2.f = fArr4;
                                                                                                i4cVar2.g = measureText;
                                                                                                i4cVar2.i = paint3;
                                                                                                i4cVar2.j = paint4;
                                                                                                i4cVar2.a = i43;
                                                                                                i4cVar2.b = b8;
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
                                                                                                i4cVar2.h.set(f46 - textSize2, f47 - textSize2, f45 + textSize2, f48 + textSize2);
                                                                                                arrayList3 = arrayList10;
                                                                                                arrayList3.add(i4cVar2);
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
                                                                    r15Var3 = r15Var5;
                                                                    a4 = f30;
                                                                    gs6Var3 = gs6Var5;
                                                                    i30 = i50;
                                                                }
                                                            }
                                                            arrayList2 = arrayList10;
                                                            gs6Var = gs6Var3;
                                                            hrcVar2 = hrcVar;
                                                            r15Var = r15Var3;
                                                        } else {
                                                            hashMap2 = hashMap3;
                                                            arrayList2 = arrayList10;
                                                            h4cVar2 = h4cVar5;
                                                            gs6Var = gs6Var3;
                                                            r15Var = r15Var3;
                                                            i30 = i38;
                                                            hrcVar2 = hrcVar;
                                                        }
                                                        r15Var3 = r15Var;
                                                        gs6Var3 = gs6Var;
                                                        h4cVar4 = h4cVar2;
                                                        size2 = i10;
                                                        arrayList7 = arrayList8;
                                                        i31 = i11;
                                                        path5 = path3;
                                                        str6 = str3;
                                                        rectF6 = rectF4;
                                                        rectF7 = rectF5;
                                                        hrcVar = hrcVar2;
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
                                            r15Var3 = r15Var3;
                                            h4cVar4 = h4cVar4;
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
                                    r15Var3 = r15Var3;
                                    h4cVar4 = h4cVar4;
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
                                Collections.sort(arrayList14, new jla((byte) 15));
                                ArrayList arrayList15 = new ArrayList();
                                ArrayList arrayList16 = new ArrayList();
                                int size6 = arrayList14.size();
                                int i58 = 0;
                                while (i58 < size6) {
                                    Object obj5 = arrayList14.get(i58);
                                    i58++;
                                    i4c i4cVar3 = (i4c) obj5;
                                    while (true) {
                                        if (i7 >= arrayList16.size()) {
                                            arrayList15.add(i4cVar3);
                                            arrayList16.add(i4cVar3.h);
                                            break;
                                        }
                                        i7 = RectF.intersects((RectF) arrayList16.get(i7), i4cVar3.h) ? 0 : i7 + 1;
                                    }
                                }
                                Collections.reverse(arrayList15);
                                Collections.sort(arrayList15, new jla((byte) 16));
                                list = arrayList15;
                                j4cVar = this;
                            }
                            synchronized (j4cVar.f) {
                                j4cVar.f.put(Long.valueOf(j), list);
                            }
                        }
                    }
                    if (list.isEmpty()) {
                        h4cVar3 = h4cVar;
                    } else {
                        h4cVar3 = h4cVar;
                        float f49 = (i3 << 1) - (h4cVar3.b & 1);
                        float f50 = j4cVar.d;
                        float f51 = f49 * f50;
                        float f52 = ((i5 << 1) - (h4cVar3.c & 1)) * f50;
                        for (i4c i4cVar4 : list) {
                            RectF rectF8 = rectF3;
                            rectF8.set(i4cVar4.h);
                            rectF8.offset(f51, f52);
                            RectF rectF9 = rectF2;
                            if (RectF.intersects(rectF8, rectF9)) {
                                canvas.save();
                                canvas.translate(f51, f52);
                                if (i4cVar4.f != null) {
                                    path.rewind();
                                    float[] fArr10 = i4cVar4.f;
                                    Path path6 = path;
                                    path6.moveTo(fArr10[0], fArr10[1]);
                                    int i59 = 2;
                                    float f53 = 0.0f;
                                    while (true) {
                                        float[] fArr11 = i4cVar4.f;
                                        if (i59 >= fArr11.length) {
                                            break;
                                        }
                                        path6.lineTo(fArr11[i59], fArr11[i59 + 1]);
                                        float[] fArr12 = i4cVar4.f;
                                        f53 += (float) Math.hypot(fArr12[i59] - fArr12[i59 - 2], fArr12[r6] - fArr12[i59 - 1]);
                                        i59 += 2;
                                    }
                                    float B = xu2.B(f53, i4cVar4.g, 2.0f, 0.0f);
                                    float textSize3 = i4cVar4.i.getTextSize() * 0.35f;
                                    String str12 = i4cVar4.c[0];
                                    Paint paint5 = i4cVar4.j;
                                    if (paint5 != null) {
                                        path4 = path6;
                                        f6 = B;
                                        canvas.drawTextOnPath(str12, path4, f6, textSize3, paint5);
                                    } else {
                                        path4 = path6;
                                        f6 = B;
                                    }
                                    canvas.drawTextOnPath(str12, path4, f6, textSize3, i4cVar4.i);
                                    canvas2 = canvas;
                                } else {
                                    canvas2 = canvas;
                                    path4 = path;
                                    float ascent = i4cVar4.e - i4cVar4.i.ascent();
                                    String[] strArr2 = i4cVar4.c;
                                    int length4 = strArr2.length;
                                    int i60 = 0;
                                    while (i60 < length4) {
                                        String str13 = strArr2[i60];
                                        String[] strArr3 = strArr2;
                                        Path path7 = path4;
                                        float y = xr1.y(i4cVar4.g, i4cVar4.i.measureText(str13), 2.0f, i4cVar4.d);
                                        Paint paint6 = i4cVar4.j;
                                        if (paint6 != null) {
                                            canvas2.drawText(str13, y, ascent, paint6);
                                        }
                                        canvas2.drawText(str13, y, ascent, i4cVar4.i);
                                        ascent += i4cVar4.k;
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
                    j4cVar = this;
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
            j4cVar = this;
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
        r15 r15Var = new r15();
        ArrayList arrayList = this.b.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            gs6 gs6Var = (gs6) obj;
            if (gs6Var.a == 0 && gs6Var.f) {
                return gs6Var.a("background-color", r15Var, -1);
            }
        }
        return -1;
    }

    public final Bitmap g(int i, int i2, int i3) {
        long nanoTime = System.nanoTime();
        h4c h4cVar = new h4c(this, i, i2, i3);
        h4cVar.j = h(h4cVar.e, h4cVar.f, h4cVar.g);
        long nanoTime2 = System.nanoTime();
        int i4 = this.d;
        Bitmap createBitmap = Bitmap.createBitmap(i4, i4, Bitmap.Config.ARGB_8888);
        b(new Canvas(createBitmap), h4cVar, nanoTime, nanoTime2, null);
        return createBitmap;
    }

    public final irc h(int i, int i2, int i3) {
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
                irc ircVar = (irc) this.e.get(Long.valueOf(j));
                if (ircVar != null) {
                    if (ircVar.a.isEmpty()) {
                        ircVar = null;
                    }
                    synchronized (this.g) {
                        this.g.remove(Long.valueOf(j));
                    }
                    return ircVar;
                }
                byte[] p = this.a.p(i, i2, i3);
                irc ircVar2 = p == null ? new irc() : irc.a(p);
                this.e.put(Long.valueOf(j), ircVar2);
                irc ircVar3 = ircVar2.a.isEmpty() ? null : ircVar2;
                synchronized (this.g) {
                    this.g.remove(Long.valueOf(j));
                }
                return ircVar3;
            }
        } catch (Throwable th) {
            synchronized (this.g) {
                this.g.remove(Long.valueOf(j));
                throw th;
            }
        }
    }
}
