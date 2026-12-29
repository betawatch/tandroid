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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class npe {
    public final fs6 a;
    public final ls6 b;
    public final float c;
    public final int d;
    public final LruCache e = new LruCache(12);
    public final LruCache f = new LruCache(96);
    public final HashMap g = new HashMap();
    public final long[] h = new long[4];

    public npe(fs6 fs6Var, ls6 ls6Var, float f) {
        this.a = fs6Var;
        this.b = ls6Var;
        this.c = f;
        this.d = Math.round(f * 256.0f);
    }

    public static boolean e(ks6 ks6Var, ycf ycfVar, m25 m25Var) {
        m25Var.b = ycfVar;
        lob lobVar = ks6Var.e;
        return lobVar == null || lob.h(lobVar.c(m25Var));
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
        float z = sh4.z(fArr[i2], f6, f5, f6);
        float f7 = fArr[i2 - 1];
        return new float[]{z, sh4.z(fArr[i2 + 1], f7, f5, f7)};
    }

    public static int i(float f, int i) {
        if (f >= 1.0f) {
            return i;
        }
        return (i & 16777215) | (Math.round(Math.max(0.0f, f) * (i >>> 24)) << 24);
    }

    public final Path a(ycf ycfVar, float f, float f2, float f3, Path path) {
        ArrayList b = ycfVar.b();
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

    public final void b(Canvas canvas, lpe lpeVar, long j, long j2, int[] iArr) {
        int i;
        int i2;
        ArrayList arrayList;
        m25 m25Var;
        zcf zcfVar;
        npe npeVar = this;
        canvas.drawColor(npeVar.d());
        m25 m25Var2 = new m25();
        m25Var2.a = lpeVar.d;
        byte b = 3;
        byte b2 = 2;
        byte b3 = 1;
        if (lpeVar.j != null) {
            ArrayList arrayList2 = npeVar.b.a;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                int i4 = i3 + 1;
                ks6 ks6Var = (ks6) arrayList2.get(i3);
                float f = lpeVar.d;
                if (ks6Var.f && f >= ks6Var.c && f < ks6Var.d) {
                    String str = ks6Var.b;
                    if (str == null || (zcfVar = (zcf) lpeVar.j.a.get(str)) == null) {
                        i3 = i4;
                    } else {
                        byte b4 = ks6Var.a;
                        if (b4 == b3) {
                            m25 m25Var3 = m25Var2;
                            arrayList = arrayList2;
                            i = size;
                            i2 = i4;
                            float c = lpeVar.c(zcfVar.b);
                            float a = lpeVar.a();
                            float b5 = lpeVar.b();
                            HashMap hashMap = new HashMap();
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = zcfVar.e;
                            int size2 = arrayList4.size();
                            int i5 = 0;
                            while (i5 < size2) {
                                int i6 = i5 + 1;
                                ycf ycfVar = (ycf) arrayList4.get(i5);
                                if (ycfVar.c == 3) {
                                    m25 m25Var4 = m25Var3;
                                    if (e(ks6Var, ycfVar, m25Var4)) {
                                        int i7 = i(ks6Var.b("fill-opacity", m25Var4, 1.0f), ks6Var.a("fill-color", m25Var4, -16777216));
                                        if ((i7 >>> 24) != 0) {
                                            Path path = (Path) hashMap.get(Integer.valueOf(i7));
                                            boolean z = path == null;
                                            if (z) {
                                                path = new Path();
                                            }
                                            Path path2 = path;
                                            float f2 = c;
                                            if (a(ycfVar, f2, a, b5, path2) != null && z) {
                                                hashMap.put(Integer.valueOf(i7), path2);
                                                arrayList3.add(Integer.valueOf(i7));
                                            }
                                            c = f2;
                                        }
                                    }
                                    i5 = i6;
                                    m25Var3 = m25Var4;
                                } else {
                                    c = c;
                                    i5 = i6;
                                }
                            }
                            npeVar = this;
                            m25Var = m25Var3;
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
                            float c2 = lpeVar.c(zcfVar.b);
                            float a2 = lpeVar.a();
                            float f3 = c2;
                            float b7 = lpeVar.b();
                            m25Var2.b = null;
                            String c3 = ks6Var.c("line-cap", m25Var2, "butt");
                            String c4 = ks6Var.c("line-join", m25Var2, "miter");
                            lob lobVar = (lob) ks6Var.g.get("line-dasharray");
                            Object c5 = lobVar == null ? null : lobVar.c(m25Var2);
                            HashMap hashMap2 = new HashMap();
                            arrayList = arrayList2;
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = zcfVar.e;
                            i = size;
                            int size4 = arrayList6.size();
                            float f4 = a2;
                            int i9 = 0;
                            while (i9 < size4) {
                                int i10 = i9 + 1;
                                ycf ycfVar2 = (ycf) arrayList6.get(i9);
                                ArrayList arrayList7 = arrayList6;
                                float f5 = b7;
                                byte b8 = b6;
                                if (ycfVar2.c != b8) {
                                    if (e(ks6Var, ycfVar2, m25Var2)) {
                                        int i11 = i(ks6Var.b("line-opacity", m25Var2, 1.0f), ks6Var.a("line-color", m25Var2, -16777216));
                                        float b9 = ks6Var.b("line-width", m25Var2, 1.0f);
                                        if ((i11 >>> 24) == 0) {
                                            hashMap2 = hashMap2;
                                            i4 = i4;
                                        } else if (b9 > 0.0f) {
                                            ks6 ks6Var2 = ks6Var;
                                            long floatToIntBits = (i11 << 32) | (Float.floatToIntBits(b9) & 4294967295L);
                                            Path path3 = (Path) hashMap2.get(Long.valueOf(floatToIntBits));
                                            boolean z2 = path3 == null;
                                            if (z2) {
                                                path3 = new Path();
                                            }
                                            float f6 = f3;
                                            m25 m25Var5 = m25Var2;
                                            int i12 = size4;
                                            int i13 = i4;
                                            float f7 = f4;
                                            HashMap hashMap3 = hashMap2;
                                            Path path4 = path3;
                                            f4 = f7;
                                            if (a(ycfVar2, f6, f7, f5, path4) != null && z2) {
                                                hashMap3.put(Long.valueOf(floatToIntBits), path4);
                                                arrayList5.add(Long.valueOf(floatToIntBits));
                                            }
                                            f3 = f6;
                                            ks6Var = ks6Var2;
                                            hashMap2 = hashMap3;
                                            i4 = i13;
                                            m25Var2 = m25Var5;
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
                                    m25Var2 = m25Var2;
                                    arrayList6 = arrayList7;
                                    i9 = i10;
                                    b7 = f5;
                                }
                            }
                            m25 m25Var6 = m25Var2;
                            i2 = i4;
                            float f8 = 1.0f;
                            HashMap hashMap4 = hashMap2;
                            npe npeVar2 = this;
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
                                float intBitsToFloat = Float.intBitsToFloat((int) l.longValue()) * npeVar2.c;
                                paint2.setColor((int) (l.longValue() >>> 32));
                                paint2.setStrokeWidth(intBitsToFloat);
                                if (c5 instanceof List) {
                                    List list = (List) c5;
                                    if (list.size() >= 2) {
                                        int size6 = list.size() % 2 == 0 ? list.size() : list.size() << 1;
                                        float[] fArr = new float[size6];
                                        int i15 = 0;
                                        while (i15 < size6) {
                                            fArr[i15] = Math.max(0.5f, lob.f(list.get(i15 % list.size()), f8) * intBitsToFloat);
                                            i15++;
                                            f8 = 1.0f;
                                        }
                                        paint2.setPathEffect(new DashPathEffect(fArr, 0.0f));
                                        canvas.drawPath((Path) hashMap4.get(l), paint2);
                                        f8 = 1.0f;
                                        npeVar2 = this;
                                    }
                                }
                                paint2.setPathEffect(null);
                                canvas.drawPath((Path) hashMap4.get(l), paint2);
                                f8 = 1.0f;
                                npeVar2 = this;
                            }
                            npeVar = this;
                            m25Var = m25Var6;
                        } else if (b4 == b) {
                            float f9 = npeVar.c;
                            float c6 = lpeVar.c(zcfVar.b);
                            float a3 = lpeVar.a();
                            float b10 = lpeVar.b();
                            Paint paint3 = new Paint(b3);
                            Paint paint4 = new Paint(b3);
                            paint4.setStyle(Paint.Style.STROKE);
                            ArrayList arrayList8 = zcfVar.e;
                            int size7 = arrayList8.size();
                            int i16 = 0;
                            while (i16 < size7) {
                                Object obj3 = arrayList8.get(i16);
                                i16++;
                                ArrayList arrayList9 = arrayList8;
                                ycf ycfVar3 = (ycf) obj3;
                                float f10 = f9;
                                if (ycfVar3.c == b3 && e(ks6Var, ycfVar3, m25Var2)) {
                                    byte b11 = b3;
                                    float b12 = ks6Var.b("circle-radius", m25Var2, 5.0f) * f10;
                                    float b13 = ks6Var.b("circle-stroke-width", m25Var2, 0.0f) * f10;
                                    int i17 = size7;
                                    float f11 = c6;
                                    paint3.setColor(i(ks6Var.b("circle-opacity", m25Var2, 1.0f), ks6Var.a("circle-color", m25Var2, -16777216)));
                                    paint4.setColor(ks6Var.a("circle-stroke-color", m25Var2, -16777216));
                                    paint4.setStrokeWidth(b13);
                                    ArrayList b14 = ycfVar3.b();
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
                                            float f15 = npeVar.d + b12 + b13;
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
                        m25Var2 = m25Var;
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
                m25Var = m25Var2;
                m25Var2 = m25Var;
                arrayList2 = arrayList;
                i3 = i2;
                size = i;
                b = 3;
                b2 = 2;
                b3 = 1;
            }
        }
        long nanoTime = System.nanoTime();
        npeVar.c(canvas, lpeVar, iArr);
        long nanoTime2 = System.nanoTime();
        synchronized (npeVar.h) {
            long[] jArr = npeVar.h;
            jArr[0] = jArr[0] + 1;
            jArr[1] = (j2 - j) + jArr[1];
            jArr[2] = (nanoTime - j2) + jArr[2];
            jArr[3] = (nanoTime2 - nanoTime) + jArr[3];
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:308:0x082e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Canvas canvas, lpe lpeVar, int[] iArr) {
        float f;
        Path path;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        RectF rectF;
        List<mpe> list;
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
        zcf zcfVar;
        Path path3;
        int i10;
        int i11;
        HashMap hashMap2;
        zcf zcfVar2;
        String str3;
        ks6 ks6Var;
        ArrayList arrayList2;
        RectF rectF4;
        m25 m25Var;
        RectF rectF5;
        lpe lpeVar2;
        char c;
        mpe mpeVar;
        float f2;
        String[] strArr;
        float f3;
        int i12;
        float f4;
        StringBuilder sb;
        float[] fArr;
        float[] fArr2;
        int i13;
        int i14;
        float f5;
        float f6;
        ArrayList arrayList3;
        float[] fArr3;
        float[] fArr4;
        int i15;
        ks6 ks6Var2;
        String str4;
        int i16;
        m25 m25Var2;
        float f7;
        Paint paint;
        float[] fArr5;
        Canvas canvas2;
        Path path4;
        float f8;
        npe npeVar = this;
        lpe lpeVar3 = lpeVar;
        int i17 = 1;
        char c2 = 2;
        int max = Math.max(1, (1 << lpeVar3.a) / 2);
        int i18 = lpeVar3.b >> 1;
        int i19 = lpeVar3.c >> 1;
        float f9 = npeVar.d;
        float f10 = 0.0f;
        RectF rectF6 = new RectF(0.0f, 0.0f, f9, f9);
        RectF rectF7 = new RectF();
        Path path5 = new Path();
        int i20 = -1;
        while (i20 <= i17) {
            int i21 = i19 + i20;
            if (i21 >= 0 && i21 < max) {
                int i22 = -1;
                while (i22 <= i17) {
                    int i23 = i17;
                    if (iArr != null) {
                        int i24 = i18 + i22;
                        f = f10;
                        if (i24 < iArr[0] || i24 > iArr[c2] || i21 < iArr[i23] || i21 > iArr[3]) {
                            i5 = i20;
                            path = path5;
                            i4 = i21;
                            i3 = i22;
                            i6 = max;
                            i2 = i18;
                            i = i19;
                            rectF = rectF7;
                            i22 = i3 + 1;
                            npeVar = this;
                            rectF7 = rectF;
                            i17 = i23;
                            max = i6;
                            i20 = i5;
                            i21 = i4;
                            i18 = i2;
                            i19 = i;
                            path5 = path;
                            c2 = 2;
                            f10 = 0.0f;
                        }
                    } else {
                        f = f10;
                    }
                    int i25 = (((i18 + i22) % max) + max) % max;
                    int i26 = lpeVar3.a;
                    i6 = max;
                    long j2 = (i26 << 58) | (i25 << 29) | i21;
                    synchronized (npeVar.f) {
                        try {
                            i5 = i20;
                            list = (List) npeVar.f.get(Long.valueOf(j2));
                            if (list != null) {
                                path = path5;
                                i4 = i21;
                                i3 = i22;
                                i2 = i18;
                                i = i19;
                                rectF2 = rectF6;
                                rectF3 = rectF7;
                            } else {
                                lpe lpeVar4 = new lpe(npeVar, i26, i25 << 1, i21 << 1);
                                lpeVar4.i = npeVar.d * 2.0f;
                                adf h = npeVar.h(lpeVar4.e, lpeVar4.f, lpeVar4.g);
                                lpeVar4.j = h;
                                if (h == null) {
                                    list = Collections.EMPTY_LIST;
                                    path = path5;
                                    i4 = i21;
                                    i3 = i22;
                                    j = j2;
                                    i2 = i18;
                                    i = i19;
                                    rectF2 = rectF6;
                                    rectF3 = rectF7;
                                } else {
                                    String str5 = "text-transform";
                                    float f11 = npeVar.c;
                                    m25 m25Var3 = new m25();
                                    float f12 = 2.0f;
                                    m25Var3.a = lpeVar4.d;
                                    ArrayList arrayList4 = new ArrayList();
                                    i4 = i21;
                                    HashMap hashMap3 = new HashMap();
                                    i3 = i22;
                                    ArrayList arrayList5 = npeVar.b.a;
                                    j = j2;
                                    int size = arrayList5.size();
                                    int i27 = 0;
                                    int i28 = 0;
                                    while (i27 < size) {
                                        Object obj = arrayList5.get(i27);
                                        int i29 = i27 + 1;
                                        ks6 ks6Var3 = (ks6) obj;
                                        ArrayList arrayList6 = arrayList5;
                                        int i30 = i28 + 1;
                                        int i31 = size;
                                        if (ks6Var3.a == 4) {
                                            float f13 = lpeVar4.d;
                                            if (ks6Var3.f && f13 >= ks6Var3.c && f13 < ks6Var3.d && (str2 = ks6Var3.b) != null && (zcfVar = (zcf) lpeVar4.j.a.get(str2)) != null) {
                                                m25Var3.b = null;
                                                i8 = i18;
                                                i9 = i19;
                                                boolean equals = "line".equals(ks6Var3.c("symbol-placement", m25Var3, "point"));
                                                float c3 = lpeVar4.c(zcfVar.b);
                                                float a = lpeVar4.a();
                                                float b = lpeVar4.b();
                                                ArrayList arrayList7 = zcfVar.e;
                                                int size2 = arrayList7.size();
                                                int i32 = 0;
                                                while (i32 < size2) {
                                                    Object obj2 = arrayList7.get(i32);
                                                    int i33 = i32 + 1;
                                                    ArrayList arrayList8 = arrayList7;
                                                    ycf ycfVar = (ycf) obj2;
                                                    if (equals) {
                                                        i10 = size2;
                                                        i11 = i33;
                                                        if (ycfVar.c != 2) {
                                                            size2 = i10;
                                                            arrayList7 = arrayList8;
                                                            i32 = i11;
                                                        } else {
                                                            ArrayList b2 = ycfVar.b();
                                                            int size3 = b2.size();
                                                            path3 = path5;
                                                            int i34 = 0;
                                                            while (i34 < size3) {
                                                                Object obj3 = b2.get(i34);
                                                                int i35 = i34 + 1;
                                                                float[] fArr6 = (float[]) obj3;
                                                                ArrayList arrayList9 = b2;
                                                                int i36 = size3;
                                                                int i37 = 0;
                                                                while (i37 < fArr6.length) {
                                                                    float f14 = (fArr6[i37] * c3) + a;
                                                                    float f15 = (fArr6[i37 + 1] * c3) + b;
                                                                    if (f14 < f || f15 < f) {
                                                                        fArr5 = fArr6;
                                                                    } else {
                                                                        fArr5 = fArr6;
                                                                        float f16 = lpeVar4.i;
                                                                        if (f14 < f16 && f15 < f16) {
                                                                        }
                                                                    }
                                                                    i37 += 2;
                                                                    fArr6 = fArr5;
                                                                }
                                                                b2 = arrayList9;
                                                                i34 = i35;
                                                                size3 = i36;
                                                            }
                                                            size2 = i10;
                                                            arrayList7 = arrayList8;
                                                            i32 = i11;
                                                            path5 = path3;
                                                        }
                                                    } else {
                                                        path3 = path5;
                                                        i10 = size2;
                                                        i11 = i33;
                                                        ArrayList b3 = ycfVar.b();
                                                        if (!b3.isEmpty() && ((float[]) b3.get(0)).length >= 2) {
                                                            float f17 = (((float[]) b3.get(0))[0] * c3) + a;
                                                            float f18 = (((float[]) b3.get(0))[i23] * c3) + b;
                                                            if (f17 >= f && f18 >= f) {
                                                                float f19 = lpeVar4.i;
                                                                if (f17 < f19) {
                                                                    if (f18 >= f19) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        hashMap2 = hashMap3;
                                                        zcfVar2 = zcfVar;
                                                        str3 = str5;
                                                        ks6Var = ks6Var3;
                                                        arrayList2 = arrayList4;
                                                        rectF4 = rectF6;
                                                        m25Var = m25Var3;
                                                        rectF5 = rectF7;
                                                        lpeVar2 = lpeVar4;
                                                        arrayList4 = arrayList2;
                                                        m25Var3 = m25Var;
                                                        ks6Var3 = ks6Var;
                                                        lpeVar4 = lpeVar2;
                                                        size2 = i10;
                                                        arrayList7 = arrayList8;
                                                        i32 = i11;
                                                        path5 = path3;
                                                        str5 = str3;
                                                        rectF6 = rectF4;
                                                        rectF7 = rectF5;
                                                        hashMap3 = hashMap2;
                                                        zcfVar = zcfVar2;
                                                        i23 = 1;
                                                        f = 0.0f;
                                                        f12 = 2.0f;
                                                    }
                                                    if (e(ks6Var3, ycfVar, m25Var3)) {
                                                        String c4 = ks6Var3.c("text-field", m25Var3, null);
                                                        if (!TextUtils.isEmpty(c4)) {
                                                            if ("uppercase".equals(ks6Var3.c(str5, m25Var3, null))) {
                                                                c4 = c4.toUpperCase(Locale.getDefault());
                                                            } else if ("lowercase".equals(ks6Var3.c(str5, m25Var3, null))) {
                                                                c4 = c4.toLowerCase(Locale.getDefault());
                                                            }
                                                            float b4 = ks6Var3.b("text-size", m25Var3, 16.0f);
                                                            str3 = str5;
                                                            rectF4 = rectF6;
                                                            rectF5 = rectF7;
                                                            int i38 = i(ks6Var3.b("text-opacity", m25Var3, 1.0f), ks6Var3.a("text-color", m25Var3, -16777216));
                                                            ArrayList arrayList10 = arrayList4;
                                                            float b5 = ks6Var3.b("text-halo-width", m25Var3, f);
                                                            lpe lpeVar5 = lpeVar4;
                                                            String str6 = c4;
                                                            int a2 = ks6Var3.a("text-halo-color", m25Var3, 0);
                                                            StringBuilder sb2 = new StringBuilder();
                                                            sb2.append(i30);
                                                            int i39 = i30;
                                                            sb2.append(":");
                                                            sb2.append(b4);
                                                            sb2.append(":");
                                                            sb2.append(i38);
                                                            sb2.append(":");
                                                            sb2.append(b5);
                                                            sb2.append(":");
                                                            sb2.append(a2);
                                                            String sb3 = sb2.toString();
                                                            Paint[] paintArr = (Paint[]) hashMap3.get(sb3);
                                                            if (paintArr == null) {
                                                                Paint paint2 = new Paint(ex7.M1);
                                                                paint2.setTextSize(ks6Var3.b("text-size", m25Var3, 16.0f) * f11);
                                                                lob lobVar = (lob) ks6Var3.g.get("text-font");
                                                                Object c5 = lobVar == null ? null : lobVar.c(m25Var3);
                                                                paint2.setTypeface((c5 == null || !c5.toString().toLowerCase(Locale.ROOT).contains("bold")) ? Typeface.DEFAULT : Typeface.DEFAULT_BOLD);
                                                                paint2.setColor(i(ks6Var3.b("text-opacity", m25Var3, 1.0f), ks6Var3.a("text-color", m25Var3, -16777216)));
                                                                float b6 = ks6Var3.b("text-letter-spacing", m25Var3, 0.0f);
                                                                if (b6 != 0.0f) {
                                                                    paint2.setLetterSpacing(b6);
                                                                }
                                                                float b7 = ks6Var3.b("text-halo-width", m25Var3, 0.0f);
                                                                if (b7 <= 0.0f) {
                                                                    paint = null;
                                                                    c = 0;
                                                                } else {
                                                                    paint = new Paint(paint2);
                                                                    paint.setStyle(Paint.Style.STROKE);
                                                                    paint.setStrokeJoin(Paint.Join.ROUND);
                                                                    paint.setStrokeWidth(b7 * f12 * f11);
                                                                    c = 0;
                                                                    paint.setColor(ks6Var3.a("text-halo-color", m25Var3, 0));
                                                                    if ((paint.getColor() >>> 24) == 0) {
                                                                        paint = null;
                                                                    }
                                                                }
                                                                Paint[] paintArr2 = new Paint[2];
                                                                paintArr2[c] = paint2;
                                                                paintArr2[i23] = paint;
                                                                hashMap3.put(sb3, paintArr2);
                                                                paintArr = paintArr2;
                                                            } else {
                                                                c = 0;
                                                            }
                                                            Paint paint3 = paintArr[c];
                                                            Paint paint4 = paintArr[i23];
                                                            float b8 = ks6Var3.b("symbol-sort-key", m25Var3, 0.0f);
                                                            if (equals) {
                                                                if (ycfVar.c == 2) {
                                                                    int i40 = zcfVar.b;
                                                                    i30 = i39;
                                                                    int i41 = -i30;
                                                                    String str7 = str6;
                                                                    float measureText = paint3.measureText(str7);
                                                                    float max2 = Math.max(1.5f * measureText, ks6Var3.b("symbol-spacing", m25Var3, 250.0f) * f11);
                                                                    lpeVar2 = lpeVar5;
                                                                    float c6 = lpeVar2.c(i40);
                                                                    float a3 = lpeVar2.a();
                                                                    float b9 = lpeVar2.b();
                                                                    ArrayList b10 = ycfVar.b();
                                                                    int size4 = b10.size();
                                                                    hashMap2 = hashMap3;
                                                                    int i42 = 0;
                                                                    while (i42 < size4) {
                                                                        Object obj4 = b10.get(i42);
                                                                        int i43 = i42 + 1;
                                                                        int i44 = size4;
                                                                        float[] fArr7 = (float[]) obj4;
                                                                        ArrayList arrayList11 = b10;
                                                                        int length = fArr7.length / 2;
                                                                        if (length < 2) {
                                                                            i42 = i43;
                                                                            size4 = i44;
                                                                            b10 = arrayList11;
                                                                        } else {
                                                                            float[] fArr8 = new float[fArr7.length];
                                                                            float[] fArr9 = new float[length];
                                                                            float f20 = max2;
                                                                            int i45 = 0;
                                                                            while (i45 < length) {
                                                                                int i46 = i45 << 1;
                                                                                fArr8[i46] = (fArr7[i46] * c6) + a3;
                                                                                int i47 = i46 + 1;
                                                                                float f21 = (fArr7[i47] * c6) + b9;
                                                                                fArr8[i47] = f21;
                                                                                if (i45 > 0) {
                                                                                    float f22 = fArr9[i45 - 1];
                                                                                    i16 = i45;
                                                                                    ks6Var2 = ks6Var3;
                                                                                    str4 = str7;
                                                                                    double d = fArr8[i46] - fArr8[i46 - 2];
                                                                                    float f23 = f21 - fArr8[i46 - 1];
                                                                                    m25Var2 = m25Var3;
                                                                                    f7 = a3;
                                                                                    fArr9[i16] = f22 + ((float) Math.hypot(d, f23));
                                                                                } else {
                                                                                    ks6Var2 = ks6Var3;
                                                                                    str4 = str7;
                                                                                    i16 = i45;
                                                                                    m25Var2 = m25Var3;
                                                                                    f7 = a3;
                                                                                }
                                                                                i45 = i16 + 1;
                                                                                m25Var3 = m25Var2;
                                                                                a3 = f7;
                                                                                ks6Var3 = ks6Var2;
                                                                                str7 = str4;
                                                                            }
                                                                            ks6 ks6Var4 = ks6Var3;
                                                                            String str8 = str7;
                                                                            m25 m25Var4 = m25Var3;
                                                                            float f24 = a3;
                                                                            float f25 = fArr9[length - 1];
                                                                            if (f25 >= 1.1f * measureText) {
                                                                                float f26 = f20 / f12;
                                                                                while (true) {
                                                                                    float f27 = measureText / f12;
                                                                                    float f28 = f26 + f27;
                                                                                    if (f28 > f25) {
                                                                                        break;
                                                                                    }
                                                                                    float f29 = f26 - f27;
                                                                                    if (f29 >= 0.0f) {
                                                                                        float[] f30 = f(fArr8, fArr9, f26);
                                                                                        float f31 = f30[0];
                                                                                        if (f31 >= 0.0f) {
                                                                                            float f32 = f30[i23];
                                                                                            if (f32 >= 0.0f) {
                                                                                                f5 = f25;
                                                                                                float f33 = lpeVar2.i;
                                                                                                if (f31 >= f33 || f32 >= f33) {
                                                                                                    fArr = fArr9;
                                                                                                    fArr2 = fArr8;
                                                                                                    i13 = length;
                                                                                                } else {
                                                                                                    ArrayList arrayList12 = new ArrayList();
                                                                                                    float[] f34 = f(fArr8, fArr9, f29);
                                                                                                    arrayList12.add(Float.valueOf(f34[0]));
                                                                                                    arrayList12.add(Float.valueOf(f34[i23]));
                                                                                                    int i48 = 0;
                                                                                                    while (i48 < length) {
                                                                                                        float f35 = fArr9[i48];
                                                                                                        if (f35 <= f29 || f35 >= f28) {
                                                                                                            i15 = length;
                                                                                                        } else {
                                                                                                            int i49 = i48 << 1;
                                                                                                            i15 = length;
                                                                                                            arrayList12.add(Float.valueOf(fArr8[i49]));
                                                                                                            arrayList12.add(Float.valueOf(fArr8[i49 + 1]));
                                                                                                        }
                                                                                                        i48++;
                                                                                                        length = i15;
                                                                                                    }
                                                                                                    i13 = length;
                                                                                                    float[] f36 = f(fArr8, fArr9, f28);
                                                                                                    arrayList12.add(Float.valueOf(f36[0]));
                                                                                                    arrayList12.add(Float.valueOf(f36[i23]));
                                                                                                    if (arrayList12.size() < 4) {
                                                                                                        fArr3 = null;
                                                                                                    } else {
                                                                                                        int size5 = arrayList12.size();
                                                                                                        fArr3 = new float[size5];
                                                                                                        for (int i50 = 0; i50 < size5; i50++) {
                                                                                                            fArr3[i50] = ((Float) arrayList12.get(i50)).floatValue();
                                                                                                        }
                                                                                                    }
                                                                                                    if (fArr3 != null) {
                                                                                                        double d2 = Double.NaN;
                                                                                                        int i51 = 2;
                                                                                                        while (i51 < fArr3.length) {
                                                                                                            float f37 = fArr3[i51] - fArr3[i51 - 2];
                                                                                                            float f38 = fArr3[i51 + 1] - fArr3[i51 - 1];
                                                                                                            if ((f38 * f38) + (f37 * f37) < 0.001f) {
                                                                                                                fArr = fArr9;
                                                                                                                fArr2 = fArr8;
                                                                                                                f6 = measureText;
                                                                                                            } else {
                                                                                                                f6 = measureText;
                                                                                                                double d3 = f38;
                                                                                                                fArr = fArr9;
                                                                                                                fArr2 = fArr8;
                                                                                                                double atan2 = Math.atan2(d3, f37);
                                                                                                                if (!Double.isNaN(d2)) {
                                                                                                                    double abs = Math.abs(atan2 - d2);
                                                                                                                    if (abs > 3.141592653589793d) {
                                                                                                                        abs = 6.283185307179586d - abs;
                                                                                                                    }
                                                                                                                    if (abs > 0.6981316804885864d) {
                                                                                                                        i14 = i41;
                                                                                                                        arrayList3 = arrayList10;
                                                                                                                        break;
                                                                                                                    }
                                                                                                                }
                                                                                                                d2 = atan2;
                                                                                                            }
                                                                                                            i51 += 2;
                                                                                                            fArr8 = fArr2;
                                                                                                            measureText = f6;
                                                                                                            fArr9 = fArr;
                                                                                                        }
                                                                                                        fArr = fArr9;
                                                                                                        fArr2 = fArr8;
                                                                                                        f6 = measureText;
                                                                                                        mpe mpeVar2 = new mpe();
                                                                                                        mpeVar2.c = new String[]{str8};
                                                                                                        if (fArr3[0] <= fArr3[fArr3.length - 2]) {
                                                                                                            fArr4 = fArr3;
                                                                                                        } else {
                                                                                                            fArr4 = new float[fArr3.length];
                                                                                                            for (int i52 = 0; i52 < fArr3.length; i52 += 2) {
                                                                                                                fArr4[(fArr3.length - 2) - i52] = fArr3[i52];
                                                                                                                fArr4[(fArr3.length - 1) - i52] = fArr3[i52 + 1];
                                                                                                            }
                                                                                                        }
                                                                                                        mpeVar2.f = fArr4;
                                                                                                        mpeVar2.g = f6;
                                                                                                        mpeVar2.i = paint3;
                                                                                                        mpeVar2.j = paint4;
                                                                                                        mpeVar2.a = i41;
                                                                                                        mpeVar2.b = b8;
                                                                                                        float f39 = -3.4028235E38f;
                                                                                                        i14 = i41;
                                                                                                        float f40 = Float.MAX_VALUE;
                                                                                                        float f41 = Float.MAX_VALUE;
                                                                                                        float f42 = -3.4028235E38f;
                                                                                                        for (int i53 = 0; i53 < fArr3.length; i53 += 2) {
                                                                                                            f40 = Math.min(f40, fArr3[i53]);
                                                                                                            f39 = Math.max(f39, fArr3[i53]);
                                                                                                            int i54 = i53 + 1;
                                                                                                            f41 = Math.min(f41, fArr3[i54]);
                                                                                                            f42 = Math.max(f42, fArr3[i54]);
                                                                                                        }
                                                                                                        float textSize = paint3.getTextSize() * 0.6f;
                                                                                                        mpeVar2.h.set(f40 - textSize, f41 - textSize, f39 + textSize, f42 + textSize);
                                                                                                        arrayList3 = arrayList10;
                                                                                                        arrayList3.add(mpeVar2);
                                                                                                        f26 += f20;
                                                                                                        arrayList10 = arrayList3;
                                                                                                        fArr8 = fArr2;
                                                                                                        measureText = f6;
                                                                                                        f25 = f5;
                                                                                                        fArr9 = fArr;
                                                                                                        length = i13;
                                                                                                        i41 = i14;
                                                                                                    } else {
                                                                                                        fArr = fArr9;
                                                                                                        fArr2 = fArr8;
                                                                                                    }
                                                                                                }
                                                                                                i14 = i41;
                                                                                                f6 = measureText;
                                                                                                arrayList3 = arrayList10;
                                                                                                break;
                                                                                                f26 += f20;
                                                                                                arrayList10 = arrayList3;
                                                                                                fArr8 = fArr2;
                                                                                                measureText = f6;
                                                                                                f25 = f5;
                                                                                                fArr9 = fArr;
                                                                                                length = i13;
                                                                                                i41 = i14;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    fArr = fArr9;
                                                                                    fArr2 = fArr8;
                                                                                    i13 = length;
                                                                                    i14 = i41;
                                                                                    f5 = f25;
                                                                                    f6 = measureText;
                                                                                    arrayList3 = arrayList10;
                                                                                    break;
                                                                                    f26 += f20;
                                                                                    arrayList10 = arrayList3;
                                                                                    fArr8 = fArr2;
                                                                                    measureText = f6;
                                                                                    f25 = f5;
                                                                                    fArr9 = fArr;
                                                                                    length = i13;
                                                                                    i41 = i14;
                                                                                }
                                                                            }
                                                                            i42 = i43;
                                                                            size4 = i44;
                                                                            b10 = arrayList11;
                                                                            max2 = f20;
                                                                            m25Var3 = m25Var4;
                                                                            a3 = f24;
                                                                            ks6Var3 = ks6Var4;
                                                                            str7 = str8;
                                                                        }
                                                                    }
                                                                    arrayList2 = arrayList10;
                                                                } else {
                                                                    hashMap2 = hashMap3;
                                                                    arrayList2 = arrayList10;
                                                                    lpeVar2 = lpeVar5;
                                                                    i30 = i39;
                                                                }
                                                                zcfVar2 = zcfVar;
                                                                ks6Var = ks6Var3;
                                                                m25Var = m25Var3;
                                                            } else {
                                                                hashMap2 = hashMap3;
                                                                ks6 ks6Var5 = ks6Var3;
                                                                m25 m25Var5 = m25Var3;
                                                                arrayList2 = arrayList10;
                                                                lpeVar2 = lpeVar5;
                                                                i30 = i39;
                                                                int i55 = zcfVar.b;
                                                                ArrayList b11 = ycfVar.b();
                                                                if (!b11.isEmpty() && ((float[]) b11.get(0)).length >= 2) {
                                                                    float c7 = lpeVar2.c(i55);
                                                                    float a4 = lpeVar2.a() + (((float[]) b11.get(0))[0] * c7);
                                                                    float b12 = lpeVar2.b() + (((float[]) b11.get(0))[i23] * c7);
                                                                    if (a4 >= 0.0f && b12 >= 0.0f) {
                                                                        float f43 = lpeVar2.i;
                                                                        if (a4 < f43 && b12 < f43) {
                                                                            float textSize2 = paint3.getTextSize();
                                                                            m25Var = m25Var5;
                                                                            ks6Var = ks6Var5;
                                                                            float b13 = ks6Var.b("text-max-width", m25Var, 10.0f) * textSize2;
                                                                            if (paint3.measureText(str6) <= b13 || str6.indexOf(32) < 0) {
                                                                                f2 = b12;
                                                                                zcfVar2 = zcfVar;
                                                                                strArr = new String[]{str6};
                                                                            } else {
                                                                                ArrayList arrayList13 = new ArrayList();
                                                                                String[] split = str6.split(" ");
                                                                                StringBuilder sb4 = new StringBuilder();
                                                                                f2 = b12;
                                                                                int length2 = split.length;
                                                                                zcfVar2 = zcfVar;
                                                                                int i56 = 0;
                                                                                while (i56 < length2) {
                                                                                    int i57 = length2;
                                                                                    String str9 = split[i56];
                                                                                    if (sb4.length() > 0) {
                                                                                        i12 = i56;
                                                                                        StringBuilder sb5 = new StringBuilder();
                                                                                        f4 = b13;
                                                                                        sb = sb4;
                                                                                        sb5.append((Object) sb);
                                                                                        sb5.append(" ");
                                                                                        sb5.append(str9);
                                                                                        if (paint3.measureText(sb5.toString()) > f4) {
                                                                                            arrayList13.add(sb.toString());
                                                                                            sb4 = new StringBuilder(str9);
                                                                                            i56 = i12 + 1;
                                                                                            length2 = i57;
                                                                                            b13 = f4;
                                                                                        }
                                                                                    } else {
                                                                                        i12 = i56;
                                                                                        f4 = b13;
                                                                                        sb = sb4;
                                                                                    }
                                                                                    if (sb.length() > 0) {
                                                                                        sb.append(' ');
                                                                                    }
                                                                                    sb.append(str9);
                                                                                    sb4 = sb;
                                                                                    i56 = i12 + 1;
                                                                                    length2 = i57;
                                                                                    b13 = f4;
                                                                                }
                                                                                StringBuilder sb6 = sb4;
                                                                                if (sb6.length() > 0) {
                                                                                    arrayList13.add(sb6.toString());
                                                                                }
                                                                                strArr = (String[]) arrayList13.toArray(new String[0]);
                                                                            }
                                                                            float f44 = 0.0f;
                                                                            for (String str10 : strArr) {
                                                                                f44 = Math.max(f44, paint3.measureText(str10));
                                                                            }
                                                                            float f45 = 1.2f * textSize2;
                                                                            float length3 = strArr.length * f45;
                                                                            float f46 = a4 - (f44 / f12);
                                                                            float f47 = f2 - (length3 / f12);
                                                                            String c8 = ks6Var.c("text-anchor", m25Var, "center");
                                                                            if (c8.startsWith("top")) {
                                                                                f47 = f2;
                                                                            } else if (c8.startsWith("bottom")) {
                                                                                f47 = f2 - length3;
                                                                            }
                                                                            float f48 = c8.endsWith("left") ? a4 : c8.endsWith("right") ? a4 - f44 : f46;
                                                                            lob lobVar2 = (lob) ks6Var.g.get("text-offset");
                                                                            Object c9 = lobVar2 == null ? null : lobVar2.c(m25Var);
                                                                            if (c9 instanceof List) {
                                                                                List list2 = (List) c9;
                                                                                f3 = f48;
                                                                                if (list2.size() == 2) {
                                                                                    f3 = (lob.f(list2.get(0), 0.0f) * textSize2) + f3;
                                                                                    f47 += lob.f(list2.get(i23), 0.0f) * textSize2;
                                                                                }
                                                                            } else {
                                                                                f3 = f48;
                                                                            }
                                                                            float f49 = f3;
                                                                            mpeVar = new mpe();
                                                                            mpeVar.c = strArr;
                                                                            mpeVar.d = f49;
                                                                            float f50 = f12;
                                                                            mpeVar.e = oq1.x(f45, textSize2, f50, f47);
                                                                            mpeVar.g = f44;
                                                                            mpeVar.k = f45;
                                                                            mpeVar.i = paint3;
                                                                            mpeVar.j = paint4;
                                                                            float f51 = f11 * f50;
                                                                            mpeVar.h.set(f49 - f51, f47 - f51, f49 + f44 + f51, f47 + length3 + f51);
                                                                            if (mpeVar != null) {
                                                                                mpeVar.a = -i30;
                                                                                mpeVar.b = b8;
                                                                                arrayList2.add(mpeVar);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                zcfVar2 = zcfVar;
                                                                m25Var = m25Var5;
                                                                ks6Var = ks6Var5;
                                                                mpeVar = null;
                                                                if (mpeVar != null) {
                                                                }
                                                            }
                                                            arrayList4 = arrayList2;
                                                            m25Var3 = m25Var;
                                                            ks6Var3 = ks6Var;
                                                            lpeVar4 = lpeVar2;
                                                            size2 = i10;
                                                            arrayList7 = arrayList8;
                                                            i32 = i11;
                                                            path5 = path3;
                                                            str5 = str3;
                                                            rectF6 = rectF4;
                                                            rectF7 = rectF5;
                                                            hashMap3 = hashMap2;
                                                            zcfVar = zcfVar2;
                                                            i23 = 1;
                                                            f = 0.0f;
                                                            f12 = 2.0f;
                                                        }
                                                    }
                                                    size2 = i10;
                                                    arrayList7 = arrayList8;
                                                    i32 = i11;
                                                    path5 = path3;
                                                }
                                                path2 = path5;
                                                hashMap = hashMap3;
                                                str = str5;
                                                arrayList = arrayList4;
                                                arrayList4 = arrayList;
                                                m25Var3 = m25Var3;
                                                lpeVar4 = lpeVar4;
                                                size = i31;
                                                i27 = i29;
                                                i18 = i8;
                                                i19 = i9;
                                                path5 = path2;
                                                str5 = str;
                                                rectF6 = rectF6;
                                                rectF7 = rectF7;
                                                hashMap3 = hashMap;
                                                i23 = 1;
                                                f = 0.0f;
                                                f12 = 2.0f;
                                                i28 = i30;
                                                arrayList5 = arrayList6;
                                            }
                                        }
                                        path2 = path5;
                                        hashMap = hashMap3;
                                        str = str5;
                                        arrayList = arrayList4;
                                        i8 = i18;
                                        i9 = i19;
                                        arrayList4 = arrayList;
                                        m25Var3 = m25Var3;
                                        lpeVar4 = lpeVar4;
                                        size = i31;
                                        i27 = i29;
                                        i18 = i8;
                                        i19 = i9;
                                        path5 = path2;
                                        str5 = str;
                                        rectF6 = rectF6;
                                        rectF7 = rectF7;
                                        hashMap3 = hashMap;
                                        i23 = 1;
                                        f = 0.0f;
                                        f12 = 2.0f;
                                        i28 = i30;
                                        arrayList5 = arrayList6;
                                    }
                                    path = path5;
                                    ArrayList arrayList14 = arrayList4;
                                    i2 = i18;
                                    i = i19;
                                    rectF2 = rectF6;
                                    rectF3 = rectF7;
                                    byte b14 = 24;
                                    Collections.sort(arrayList14, new k3a((byte) 23));
                                    ArrayList arrayList15 = new ArrayList();
                                    ArrayList arrayList16 = new ArrayList();
                                    int size6 = arrayList14.size();
                                    int i58 = 0;
                                    while (i58 < size6) {
                                        Object obj5 = arrayList14.get(i58);
                                        i58++;
                                        mpe mpeVar3 = (mpe) obj5;
                                        while (true) {
                                            if (i7 >= arrayList16.size()) {
                                                arrayList15.add(mpeVar3);
                                                arrayList16.add(mpeVar3.h);
                                                break;
                                            }
                                            i7 = RectF.intersects((RectF) arrayList16.get(i7), mpeVar3.h) ? 0 : i7 + 1;
                                        }
                                    }
                                    Collections.reverse(arrayList15);
                                    Collections.sort(arrayList15, new k3a(b14));
                                    list = arrayList15;
                                    npeVar = this;
                                }
                                synchronized (npeVar.f) {
                                    npeVar.f.put(Long.valueOf(j), list);
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            while (true) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                        }
                    }
                    if (list.isEmpty()) {
                        lpeVar3 = lpeVar;
                    } else {
                        lpeVar3 = lpeVar;
                        float f52 = (i3 << 1) - (lpeVar3.b & 1);
                        float f53 = npeVar.d;
                        float f54 = f52 * f53;
                        float f55 = ((i5 << 1) - (lpeVar3.c & 1)) * f53;
                        for (mpe mpeVar4 : list) {
                            RectF rectF8 = rectF3;
                            rectF8.set(mpeVar4.h);
                            rectF8.offset(f54, f55);
                            RectF rectF9 = rectF2;
                            if (RectF.intersects(rectF8, rectF9)) {
                                canvas.save();
                                canvas.translate(f54, f55);
                                if (mpeVar4.f != null) {
                                    path.rewind();
                                    float[] fArr10 = mpeVar4.f;
                                    Path path6 = path;
                                    path6.moveTo(fArr10[0], fArr10[1]);
                                    int i59 = 2;
                                    float f56 = 0.0f;
                                    while (true) {
                                        float[] fArr11 = mpeVar4.f;
                                        if (i59 >= fArr11.length) {
                                            break;
                                        }
                                        path6.lineTo(fArr11[i59], fArr11[i59 + 1]);
                                        float[] fArr12 = mpeVar4.f;
                                        f56 += (float) Math.hypot(fArr12[i59] - fArr12[i59 - 2], fArr12[r6] - fArr12[i59 - 1]);
                                        i59 += 2;
                                    }
                                    float C = eu2.C(f56, mpeVar4.g, 2.0f, 0.0f);
                                    float textSize3 = mpeVar4.i.getTextSize() * 0.35f;
                                    String str11 = mpeVar4.c[0];
                                    Paint paint5 = mpeVar4.j;
                                    if (paint5 != null) {
                                        path4 = path6;
                                        f8 = C;
                                        canvas.drawTextOnPath(str11, path4, f8, textSize3, paint5);
                                    } else {
                                        path4 = path6;
                                        f8 = C;
                                    }
                                    canvas.drawTextOnPath(str11, path4, f8, textSize3, mpeVar4.i);
                                    canvas2 = canvas;
                                } else {
                                    canvas2 = canvas;
                                    path4 = path;
                                    float ascent = mpeVar4.e - mpeVar4.i.ascent();
                                    String[] strArr2 = mpeVar4.c;
                                    int length4 = strArr2.length;
                                    int i60 = 0;
                                    while (i60 < length4) {
                                        String str12 = strArr2[i60];
                                        String[] strArr3 = strArr2;
                                        Path path7 = path4;
                                        float x = oq1.x(mpeVar4.g, mpeVar4.i.measureText(str12), 2.0f, mpeVar4.d);
                                        Paint paint6 = mpeVar4.j;
                                        if (paint6 != null) {
                                            canvas2.drawText(str12, x, ascent, paint6);
                                        }
                                        canvas2.drawText(str12, x, ascent, mpeVar4.i);
                                        ascent += mpeVar4.k;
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
                    i23 = 1;
                    i22 = i3 + 1;
                    npeVar = this;
                    rectF7 = rectF;
                    i17 = i23;
                    max = i6;
                    i20 = i5;
                    i21 = i4;
                    i18 = i2;
                    i19 = i;
                    path5 = path;
                    c2 = 2;
                    f10 = 0.0f;
                }
            }
            i20++;
            npeVar = this;
            rectF7 = rectF7;
            i17 = i17;
            max = max;
            i18 = i18;
            i19 = i19;
            path5 = path5;
            c2 = 2;
            f10 = 0.0f;
        }
    }

    public final int d() {
        m25 m25Var = new m25();
        ArrayList arrayList = this.b.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ks6 ks6Var = (ks6) obj;
            if (ks6Var.a == 0 && ks6Var.f) {
                return ks6Var.a("background-color", m25Var, -1);
            }
        }
        return -1;
    }

    public final Bitmap g(int i, int i2, int i3) {
        long nanoTime = System.nanoTime();
        lpe lpeVar = new lpe(this, i, i2, i3);
        lpeVar.j = h(lpeVar.e, lpeVar.f, lpeVar.g);
        long nanoTime2 = System.nanoTime();
        int i4 = this.d;
        Bitmap createBitmap = Bitmap.createBitmap(i4, i4, Bitmap.Config.ARGB_8888);
        b(new Canvas(createBitmap), lpeVar, nanoTime, nanoTime2, null);
        return createBitmap;
    }

    public final adf h(int i, int i2, int i3) {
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
                adf adfVar = (adf) this.e.get(Long.valueOf(j));
                if (adfVar != null) {
                    if (adfVar.a.isEmpty()) {
                        adfVar = null;
                    }
                    synchronized (this.g) {
                        this.g.remove(Long.valueOf(j));
                    }
                    return adfVar;
                }
                byte[] q = this.a.q(i, i2, i3);
                adf adfVar2 = q == null ? new adf() : adf.a(q);
                this.e.put(Long.valueOf(j), adfVar2);
                adf adfVar3 = adfVar2.a.isEmpty() ? null : adfVar2;
                synchronized (this.g) {
                    this.g.remove(Long.valueOf(j));
                }
                return adfVar3;
            }
        } catch (Throwable th) {
            synchronized (this.g) {
                this.g.remove(Long.valueOf(j));
                throw th;
            }
        }
    }
}
