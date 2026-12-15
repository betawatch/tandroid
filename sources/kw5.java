// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Matrix;
import android.util.Log;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class kw5 {
    public static final f73 B = new f73(0.0d, 0.5d, 0.0d, 1.0d);
    public e21 A;
    public final oj9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public pp8 g;
    public pp8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final fma s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final pp8[] m = new pp8[3];
    public final float[] u = new float[2];
    public final hw5 y = new hw5(this, (byte) 1);

    /* JADX WARN: Type inference failed for: r3v6, types: [cma] */
    public kw5(oj9 oj9Var) {
        final byte b = 1;
        this.a = oj9Var;
        Context context = oj9Var.getContext();
        bi3 bi3Var = new bi3(this, (byte) 21);
        final fma fmaVar = new fma();
        fmaVar.b = new ArrayList();
        fmaVar.c = new ArrayList();
        fmaVar.i = null;
        final byte b2 = 0;
        fmaVar.j = new AtomicBoolean(false);
        fmaVar.k = new AtomicBoolean(false);
        fmaVar.l = new Runnable() { // from class: cma
            /* JADX WARN: Removed duplicated region for block: B:135:0x042d  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                bma bmaVar;
                int e;
                int i;
                long j;
                String string;
                String[] split;
                int i2;
                switch (b2) {
                    case 0:
                        fma fmaVar2 = fmaVar;
                        if (fmaVar2.j.get()) {
                            return;
                        }
                        fmaVar2.k.set(false);
                        fmaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (fmaVar2) {
                            if (fmaVar2.b.size() < 8) {
                                fmaVar2.j.set(false);
                            } else {
                                ArrayList f = fma.f(fmaVar2.b);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add((dma) f.get(0));
                                double d = 0.0d;
                                for (int i3 = 1; i3 < f.size(); i3++) {
                                    dma dmaVar = (dma) f.get(i3 - 1);
                                    dma dmaVar2 = (dma) f.get(i3);
                                    dmaVar.getClass();
                                    d += dmaVar.a(dmaVar2.a, dmaVar2.b);
                                }
                                double d2 = d / 47.0d;
                                int i4 = 1;
                                double d3 = 0.0d;
                                while (i4 < f.size()) {
                                    int i5 = i4 - 1;
                                    dma dmaVar3 = (dma) f.get(i5);
                                    dma dmaVar4 = (dma) f.get(i4);
                                    dmaVar3.getClass();
                                    int i6 = i4;
                                    double a = dmaVar3.a(dmaVar4.a, dmaVar4.b);
                                    double d4 = d3 + a;
                                    if (d4 >= d2) {
                                        double d5 = (d2 - d3) / a;
                                        i = i6;
                                        j = currentTimeMillis;
                                        dma dmaVar5 = new dma(((((dma) f.get(i)).a - ((dma) f.get(i5)).a) * d5) + ((dma) f.get(i5)).a, ((((dma) f.get(i)).b - ((dma) f.get(i5)).b) * d5) + ((dma) f.get(i5)).b);
                                        arrayList.add(dmaVar5);
                                        f.add(i, dmaVar5);
                                        d3 = 0.0d;
                                    } else {
                                        i = i6;
                                        j = currentTimeMillis;
                                        d3 = d4;
                                    }
                                    i4 = i + 1;
                                    currentTimeMillis = j;
                                }
                                long j2 = currentTimeMillis;
                                if (arrayList.size() == 47) {
                                    arrayList.add((dma) o40.h(1, f));
                                }
                                ArrayList f2 = fma.f(arrayList);
                                dma b3 = fma.b(f2);
                                double atan2 = Math.atan2(b3.b - ((dma) f2.get(0)).b, b3.a - ((dma) f2.get(0)).a);
                                dma b4 = fma.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i7 = 0;
                                while (i7 < f2.size()) {
                                    dma dmaVar6 = (dma) f2.get(i7);
                                    double d6 = dmaVar6.a;
                                    double d7 = b4.a;
                                    double d8 = d6 - d7;
                                    double d9 = sin;
                                    double d10 = dmaVar6.b;
                                    double d11 = b4.b;
                                    double d12 = d10 - d11;
                                    dmaVar6.b = (d12 * cos) + (d8 * d9) + d11;
                                    dmaVar6.a = ((d8 * cos) - (d12 * d9)) + d7;
                                    i7++;
                                    sin = d9;
                                }
                                dma b5 = fma.b(f2);
                                double d13 = -b5.a;
                                double d14 = -b5.b;
                                for (int i8 = 0; i8 < f2.size(); i8++) {
                                    dma dmaVar7 = (dma) f2.get(i8);
                                    dmaVar7.a += d13;
                                    dmaVar7.b += d14;
                                }
                                c66 a2 = fma.a(f2);
                                double d15 = a2.d - a2.b;
                                double d16 = a2.e - a2.c;
                                for (int i9 = 0; i9 < f2.size(); i9++) {
                                    dma dmaVar8 = (dma) f2.get(i9);
                                    dmaVar8.a = (250.0d / d15) * dmaVar8.a;
                                    dmaVar8.b = (250.0d / d16) * dmaVar8.b;
                                }
                                dma b6 = fma.b(f2);
                                double d17 = Double.MAX_VALUE;
                                int i10 = 0;
                                int i11 = -1;
                                int i12 = -1;
                                while (i10 < fmaVar2.c.size()) {
                                    ArrayList arrayList2 = ((ema) fmaVar2.c.get(i10)).b;
                                    double d18 = -1.5707963267948966d;
                                    double d19 = 1.5707963267948966d;
                                    int i13 = i10;
                                    double d20 = d17;
                                    double d21 = fma.d(f2, b6, arrayList2, -0.37081471193057003d);
                                    double d22 = fma.d(f2, b6, arrayList2, 0.37081471193057003d);
                                    double d23 = 0.37081471193057003d;
                                    double d24 = -0.37081471193057003d;
                                    while (Math.abs(d19 - d18) > 0.06981317007977318d) {
                                        if (d21 < d22) {
                                            double d25 = (0.3819660112501051d * d23) + (0.6180339887498949d * d18);
                                            double d26 = fma.d(f2, b6, arrayList2, d25);
                                            d19 = d23;
                                            d23 = d24;
                                            d24 = d25;
                                            d22 = d21;
                                            d21 = d26;
                                        } else {
                                            double d27 = (0.6180339887498949d * d19) + (0.3819660112501051d * d24);
                                            double d28 = fma.d(f2, b6, arrayList2, d27);
                                            d18 = d24;
                                            d24 = d23;
                                            d23 = d27;
                                            d21 = d22;
                                            d22 = d28;
                                        }
                                    }
                                    double min = Math.min(d21, d22);
                                    if (min < d20) {
                                        i11 = ((ema) fmaVar2.c.get(i13)).a;
                                        d17 = min;
                                        i12 = i13;
                                    } else {
                                        d17 = d20;
                                    }
                                    i10 = i13 + 1;
                                }
                                int i14 = 1.0d - (d17 / fma.n) < 0.8d ? -1 : i11;
                                if (i14 >= 0 && i14 < d21.c.size() && arrayList.size() >= 1) {
                                    bma bmaVar2 = new bma(d21.o(i14));
                                    if (i14 == 4) {
                                        int e2 = fma.e(0, arrayList);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            dma dmaVar9 = (dma) arrayList.get(e2);
                                            dma dmaVar10 = (dma) arrayList.get(e2 / 2);
                                            dma dmaVar11 = (dma) arrayList.get(0);
                                            bmaVar2.b = (float) dmaVar9.a;
                                            bmaVar2.c = (float) dmaVar9.b;
                                            bmaVar2.i = (float) dmaVar10.a;
                                            bmaVar2.j = (float) dmaVar10.b;
                                            bmaVar2.d = (float) dmaVar11.a;
                                            bmaVar2.e = (float) dmaVar11.b;
                                            bmaVar2.k = 16.0f;
                                        }
                                    } else {
                                        dma b7 = fma.b(arrayList);
                                        bmaVar2.b = (float) b7.a;
                                        bmaVar2.c = (float) b7.b;
                                        c66 a3 = fma.a(arrayList);
                                        bmaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        bmaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i14 == 2 && (e = fma.e(1, arrayList)) > 0) {
                                            dma dmaVar12 = (dma) arrayList.get(e);
                                            bmaVar2.h = (float) Math.atan2(dmaVar12.b - bmaVar2.c, dmaVar12.a - bmaVar2.b);
                                        }
                                    }
                                    bmaVar = bmaVar2;
                                    if (o21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(bmaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(bmaVar != null ? " (template#" + i12 + " shape#" + i14 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    bm.f3(new pla((Object) fmaVar2, (Object) bmaVar, i12, (Object) f2, (byte) 1));
                                    fmaVar2.j.set(false);
                                }
                                bmaVar = null;
                                if (o21.a) {
                                }
                                bm.f3(new pla((Object) fmaVar2, (Object) bmaVar, i12, (Object) f2, (byte) 1));
                                fmaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        fma fmaVar3 = fmaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                ema emaVar = new ema();
                                emaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (fmaVar3.h && (string = fmaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size = fmaVar3.c.size();
                                        for (i2 = 0; i2 < split.length; i2++) {
                                            ema emaVar2 = new ema();
                                            String[] split2 = split[i2].split(",");
                                            if (split2.length > 1) {
                                                emaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i15 = 1; i15 < split2.length; i15 += 2) {
                                                    emaVar2.b.add(new dma(Double.parseDouble(split2[i15]), Double.parseDouble(split2[i15 + 1])));
                                                }
                                                emaVar2.c = fmaVar3.g.getInt("score" + (size + i2), 0);
                                                fmaVar3.c.add(emaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i16 = 0; i16 < read; i16++) {
                                    emaVar.b.add(new dma((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                emaVar.c = fmaVar3.g.getInt("score" + fmaVar3.c.size(), 0);
                                fmaVar3.c.add(emaVar);
                            }
                            if (fmaVar3.h) {
                                split = string.split("\\|");
                                int size2 = fmaVar3.c.size();
                                while (i2 < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            bg4.g(e3, true);
                            return;
                        }
                }
            }
        };
        fmaVar.f = context;
        fmaVar.e = bi3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        fmaVar.g = sharedPreferences;
        fmaVar.h = sharedPreferences.getBoolean("learning", false);
        fmaVar.a = sharedPreferences.getInt("scoreall", 0);
        fma.m.postRunnable(new Runnable() { // from class: cma
            /* JADX WARN: Removed duplicated region for block: B:135:0x042d  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                bma bmaVar;
                int e;
                int i;
                long j;
                String string;
                String[] split;
                int i2;
                switch (b) {
                    case 0:
                        fma fmaVar2 = fmaVar;
                        if (fmaVar2.j.get()) {
                            return;
                        }
                        fmaVar2.k.set(false);
                        fmaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (fmaVar2) {
                            if (fmaVar2.b.size() < 8) {
                                fmaVar2.j.set(false);
                            } else {
                                ArrayList f = fma.f(fmaVar2.b);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add((dma) f.get(0));
                                double d = 0.0d;
                                for (int i3 = 1; i3 < f.size(); i3++) {
                                    dma dmaVar = (dma) f.get(i3 - 1);
                                    dma dmaVar2 = (dma) f.get(i3);
                                    dmaVar.getClass();
                                    d += dmaVar.a(dmaVar2.a, dmaVar2.b);
                                }
                                double d2 = d / 47.0d;
                                int i4 = 1;
                                double d3 = 0.0d;
                                while (i4 < f.size()) {
                                    int i5 = i4 - 1;
                                    dma dmaVar3 = (dma) f.get(i5);
                                    dma dmaVar4 = (dma) f.get(i4);
                                    dmaVar3.getClass();
                                    int i6 = i4;
                                    double a = dmaVar3.a(dmaVar4.a, dmaVar4.b);
                                    double d4 = d3 + a;
                                    if (d4 >= d2) {
                                        double d5 = (d2 - d3) / a;
                                        i = i6;
                                        j = currentTimeMillis;
                                        dma dmaVar5 = new dma(((((dma) f.get(i)).a - ((dma) f.get(i5)).a) * d5) + ((dma) f.get(i5)).a, ((((dma) f.get(i)).b - ((dma) f.get(i5)).b) * d5) + ((dma) f.get(i5)).b);
                                        arrayList.add(dmaVar5);
                                        f.add(i, dmaVar5);
                                        d3 = 0.0d;
                                    } else {
                                        i = i6;
                                        j = currentTimeMillis;
                                        d3 = d4;
                                    }
                                    i4 = i + 1;
                                    currentTimeMillis = j;
                                }
                                long j2 = currentTimeMillis;
                                if (arrayList.size() == 47) {
                                    arrayList.add((dma) o40.h(1, f));
                                }
                                ArrayList f2 = fma.f(arrayList);
                                dma b3 = fma.b(f2);
                                double atan2 = Math.atan2(b3.b - ((dma) f2.get(0)).b, b3.a - ((dma) f2.get(0)).a);
                                dma b4 = fma.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i7 = 0;
                                while (i7 < f2.size()) {
                                    dma dmaVar6 = (dma) f2.get(i7);
                                    double d6 = dmaVar6.a;
                                    double d7 = b4.a;
                                    double d8 = d6 - d7;
                                    double d9 = sin;
                                    double d10 = dmaVar6.b;
                                    double d11 = b4.b;
                                    double d12 = d10 - d11;
                                    dmaVar6.b = (d12 * cos) + (d8 * d9) + d11;
                                    dmaVar6.a = ((d8 * cos) - (d12 * d9)) + d7;
                                    i7++;
                                    sin = d9;
                                }
                                dma b5 = fma.b(f2);
                                double d13 = -b5.a;
                                double d14 = -b5.b;
                                for (int i8 = 0; i8 < f2.size(); i8++) {
                                    dma dmaVar7 = (dma) f2.get(i8);
                                    dmaVar7.a += d13;
                                    dmaVar7.b += d14;
                                }
                                c66 a2 = fma.a(f2);
                                double d15 = a2.d - a2.b;
                                double d16 = a2.e - a2.c;
                                for (int i9 = 0; i9 < f2.size(); i9++) {
                                    dma dmaVar8 = (dma) f2.get(i9);
                                    dmaVar8.a = (250.0d / d15) * dmaVar8.a;
                                    dmaVar8.b = (250.0d / d16) * dmaVar8.b;
                                }
                                dma b6 = fma.b(f2);
                                double d17 = Double.MAX_VALUE;
                                int i10 = 0;
                                int i11 = -1;
                                int i12 = -1;
                                while (i10 < fmaVar2.c.size()) {
                                    ArrayList arrayList2 = ((ema) fmaVar2.c.get(i10)).b;
                                    double d18 = -1.5707963267948966d;
                                    double d19 = 1.5707963267948966d;
                                    int i13 = i10;
                                    double d20 = d17;
                                    double d21 = fma.d(f2, b6, arrayList2, -0.37081471193057003d);
                                    double d22 = fma.d(f2, b6, arrayList2, 0.37081471193057003d);
                                    double d23 = 0.37081471193057003d;
                                    double d24 = -0.37081471193057003d;
                                    while (Math.abs(d19 - d18) > 0.06981317007977318d) {
                                        if (d21 < d22) {
                                            double d25 = (0.3819660112501051d * d23) + (0.6180339887498949d * d18);
                                            double d26 = fma.d(f2, b6, arrayList2, d25);
                                            d19 = d23;
                                            d23 = d24;
                                            d24 = d25;
                                            d22 = d21;
                                            d21 = d26;
                                        } else {
                                            double d27 = (0.6180339887498949d * d19) + (0.3819660112501051d * d24);
                                            double d28 = fma.d(f2, b6, arrayList2, d27);
                                            d18 = d24;
                                            d24 = d23;
                                            d23 = d27;
                                            d21 = d22;
                                            d22 = d28;
                                        }
                                    }
                                    double min = Math.min(d21, d22);
                                    if (min < d20) {
                                        i11 = ((ema) fmaVar2.c.get(i13)).a;
                                        d17 = min;
                                        i12 = i13;
                                    } else {
                                        d17 = d20;
                                    }
                                    i10 = i13 + 1;
                                }
                                int i14 = 1.0d - (d17 / fma.n) < 0.8d ? -1 : i11;
                                if (i14 >= 0 && i14 < d21.c.size() && arrayList.size() >= 1) {
                                    bma bmaVar2 = new bma(d21.o(i14));
                                    if (i14 == 4) {
                                        int e2 = fma.e(0, arrayList);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            dma dmaVar9 = (dma) arrayList.get(e2);
                                            dma dmaVar10 = (dma) arrayList.get(e2 / 2);
                                            dma dmaVar11 = (dma) arrayList.get(0);
                                            bmaVar2.b = (float) dmaVar9.a;
                                            bmaVar2.c = (float) dmaVar9.b;
                                            bmaVar2.i = (float) dmaVar10.a;
                                            bmaVar2.j = (float) dmaVar10.b;
                                            bmaVar2.d = (float) dmaVar11.a;
                                            bmaVar2.e = (float) dmaVar11.b;
                                            bmaVar2.k = 16.0f;
                                        }
                                    } else {
                                        dma b7 = fma.b(arrayList);
                                        bmaVar2.b = (float) b7.a;
                                        bmaVar2.c = (float) b7.b;
                                        c66 a3 = fma.a(arrayList);
                                        bmaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        bmaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i14 == 2 && (e = fma.e(1, arrayList)) > 0) {
                                            dma dmaVar12 = (dma) arrayList.get(e);
                                            bmaVar2.h = (float) Math.atan2(dmaVar12.b - bmaVar2.c, dmaVar12.a - bmaVar2.b);
                                        }
                                    }
                                    bmaVar = bmaVar2;
                                    if (o21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(bmaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(bmaVar != null ? " (template#" + i12 + " shape#" + i14 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    bm.f3(new pla((Object) fmaVar2, (Object) bmaVar, i12, (Object) f2, (byte) 1));
                                    fmaVar2.j.set(false);
                                }
                                bmaVar = null;
                                if (o21.a) {
                                }
                                bm.f3(new pla((Object) fmaVar2, (Object) bmaVar, i12, (Object) f2, (byte) 1));
                                fmaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        fma fmaVar3 = fmaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                ema emaVar = new ema();
                                emaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (fmaVar3.h && (string = fmaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size2 = fmaVar3.c.size();
                                        for (i2 = 0; i2 < split.length; i2++) {
                                            ema emaVar2 = new ema();
                                            String[] split2 = split[i2].split(",");
                                            if (split2.length > 1) {
                                                emaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i15 = 1; i15 < split2.length; i15 += 2) {
                                                    emaVar2.b.add(new dma(Double.parseDouble(split2[i15]), Double.parseDouble(split2[i15 + 1])));
                                                }
                                                emaVar2.c = fmaVar3.g.getInt("score" + (size2 + i2), 0);
                                                fmaVar3.c.add(emaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i16 = 0; i16 < read; i16++) {
                                    emaVar.b.add(new dma((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                emaVar.c = fmaVar3.g.getInt("score" + fmaVar3.c.size(), 0);
                                fmaVar3.c.add(emaVar);
                            }
                            if (fmaVar3.h) {
                                split = string.split("\\|");
                                int size22 = fmaVar3.c.size();
                                while (i2 < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            bg4.g(e3, true);
                            return;
                        }
                }
            }
        });
        this.s = fmaVar;
    }

    public final void a(a21 a21Var, boolean z, ij9 ij9Var) {
        nj9 nj9Var;
        if (this.l) {
            oj9 oj9Var = this.a;
            if (oj9Var.getPainting().G || this.g == null) {
                return;
            }
            e21 currentBrush = a21Var == null ? oj9Var.getCurrentBrush() : a21Var;
            if ((currentBrush instanceof z11) || (currentBrush instanceof b21)) {
                currentBrush = new c21();
            }
            e21 e21Var = currentBrush;
            this.l = false;
            if (e21Var instanceof a21) {
                oj9Var.getPainting().E = false;
            }
            b68 painting = oj9Var.getPainting();
            painting.f.f(new y58(painting, (byte) 1));
            this.n = 0;
            this.o = 0;
            this.j = false;
            this.b = false;
            if (z && (nj9Var = oj9Var.a) != null) {
                nj9Var.h0();
            }
            hwa hwaVar = oj9Var.getPainting().g;
            pp8 pp8Var = this.g;
            float a = l4f.a((float) pp8Var.a, (float) pp8Var.b, 0.0f, 0.0f);
            pp8 pp8Var2 = this.g;
            float max = Math.max(a, l4f.a((float) pp8Var2.a, (float) pp8Var2.b, hwaVar.a, 0.0f));
            pp8 pp8Var3 = this.g;
            float a2 = l4f.a((float) pp8Var3.a, (float) pp8Var3.b, 0.0f, hwaVar.b);
            pp8 pp8Var4 = this.g;
            float max2 = Math.max(max, Math.max(a2, l4f.a((float) pp8Var4.a, (float) pp8Var4.b, hwaVar.a, hwaVar.b))) / 0.84f;
            ValueAnimator valueAnimator = this.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.r = null;
            }
            ValueAnimator valueAnimator2 = this.x;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.x = null;
            }
            pp8 pp8Var5 = this.g;
            pp8 pp8Var6 = new pp8(pp8Var5.a, pp8Var5.b, 1.0d);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(new ax1(this, pp8Var6, e21Var, max2));
            this.x.addListener(new jw5(this, pp8Var6, max2, e21Var, z, ij9Var));
            this.x.setDuration(450L);
            this.x.setInterpolator(f73.h);
            this.x.start();
            if (z) {
                gy0.h.a();
            }
        }
    }

    public final void b(z98 z98Var) {
        oj9 oj9Var = this.a;
        int currentColor = oj9Var.getCurrentColor();
        float currentWeight = oj9Var.getCurrentWeight();
        e21 currentBrush = oj9Var.getCurrentBrush();
        z98Var.c = currentColor;
        z98Var.d = currentWeight;
        z98Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        z98Var.a = this.i;
        b68 painting = oj9Var.getPainting();
        boolean z = this.f;
        iw5 iw5Var = new iw5(this, z98Var, (byte) 0);
        boolean z2 = false;
        if (painting.L == null) {
            painting.f.f(new r47(painting, z98Var, z, z2, iw5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        pp8[] pp8VarArr = this.m;
        if (i <= 2) {
            pp8[] pp8VarArr2 = new pp8[i];
            System.arraycopy(pp8VarArr, 0, pp8VarArr2, 0, i);
            b(new z98(pp8VarArr2));
            return;
        }
        Vector vector = new Vector();
        pp8 pp8Var = pp8VarArr[0];
        pp8 pp8Var2 = pp8VarArr[1];
        pp8 pp8Var3 = pp8VarArr[2];
        if (pp8Var3 == null || pp8Var2 == null || pp8Var == null) {
            return;
        }
        pp8 b = pp8Var2.b(pp8Var);
        pp8 b2 = pp8Var3.b(pp8Var2);
        float f2 = 1.0f;
        int min = (int) Math.min(48.0d, Math.max(Math.floor(b.a(b2) / 1.0f), 24.0d));
        float f3 = 1.0f / min;
        int i2 = 0;
        float f4 = 0.0f;
        while (i2 < min) {
            float f5 = f2 - f4;
            double d = f5;
            float f6 = f3;
            double pow = Math.pow(d, 2.0d);
            int i3 = i2;
            double d2 = f4 * f4;
            double d3 = f5 * f5;
            double d4 = f4;
            double d5 = (b2.a * d2) + (pp8Var2.a * 2.0d * d4 * d) + (b.a * d3);
            double d6 = (b2.b * d2) + (pp8Var2.b * 2.0d * d4 * d) + (b.b * d3);
            double U1 = ((((b2.c * d2) + ((pp8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * bm.U1(f, 1.0f, m4f.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
            pp8 pp8Var4 = new pp8(d5, d6, U1);
            if (this.c) {
                pp8Var4.d = true;
                this.c = false;
            }
            vector.add(pp8Var4);
            this.p += U1;
            this.q += 1.0d;
            f4 += f6;
            f2 = 1.0f;
            f3 = f6;
            i2 = i3 + 1;
        }
        if (z) {
            b2.d = true;
        }
        vector.add(b2);
        pp8[] pp8VarArr3 = new pp8[vector.size()];
        vector.toArray(pp8VarArr3);
        b(new z98(pp8VarArr3));
        System.arraycopy(pp8VarArr, 1, pp8VarArr, 0, 2);
        if (z) {
            this.n = 0;
        } else {
            this.n = 2;
        }
    }
}
