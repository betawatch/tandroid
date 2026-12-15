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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lw5 {
    public static final f73 B = new f73(0.0d, 0.5d, 0.0d, 1.0d);
    public e21 A;
    public final pj9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public qp8 g;
    public qp8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final gma s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final qp8[] m = new qp8[3];
    public final float[] u = new float[2];
    public final iw5 y = new iw5(this, (byte) 1);

    /* JADX WARN: Type inference failed for: r3v6, types: [dma] */
    public lw5(pj9 pj9Var) {
        final byte b = 1;
        this.a = pj9Var;
        Context context = pj9Var.getContext();
        bi3 bi3Var = new bi3(this, (byte) 21);
        final gma gmaVar = new gma();
        gmaVar.b = new ArrayList();
        gmaVar.c = new ArrayList();
        gmaVar.i = null;
        final byte b2 = 0;
        gmaVar.j = new AtomicBoolean(false);
        gmaVar.k = new AtomicBoolean(false);
        gmaVar.l = new Runnable() { // from class: dma
            /* JADX WARN: Removed duplicated region for block: B:135:0x042d  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                cma cmaVar;
                int e;
                int i;
                long j;
                String string;
                String[] split;
                int i2;
                switch (b2) {
                    case 0:
                        gma gmaVar2 = gmaVar;
                        if (gmaVar2.j.get()) {
                            return;
                        }
                        gmaVar2.k.set(false);
                        gmaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (gmaVar2) {
                            if (gmaVar2.b.size() < 8) {
                                gmaVar2.j.set(false);
                            } else {
                                ArrayList f = gma.f(gmaVar2.b);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add((ema) f.get(0));
                                double d = 0.0d;
                                for (int i3 = 1; i3 < f.size(); i3++) {
                                    ema emaVar = (ema) f.get(i3 - 1);
                                    ema emaVar2 = (ema) f.get(i3);
                                    emaVar.getClass();
                                    d += emaVar.a(emaVar2.a, emaVar2.b);
                                }
                                double d2 = d / 47.0d;
                                int i4 = 1;
                                double d3 = 0.0d;
                                while (i4 < f.size()) {
                                    int i5 = i4 - 1;
                                    ema emaVar3 = (ema) f.get(i5);
                                    ema emaVar4 = (ema) f.get(i4);
                                    emaVar3.getClass();
                                    int i6 = i4;
                                    double a = emaVar3.a(emaVar4.a, emaVar4.b);
                                    double d4 = d3 + a;
                                    if (d4 >= d2) {
                                        double d5 = (d2 - d3) / a;
                                        i = i6;
                                        j = currentTimeMillis;
                                        ema emaVar5 = new ema(((((ema) f.get(i)).a - ((ema) f.get(i5)).a) * d5) + ((ema) f.get(i5)).a, ((((ema) f.get(i)).b - ((ema) f.get(i5)).b) * d5) + ((ema) f.get(i5)).b);
                                        arrayList.add(emaVar5);
                                        f.add(i, emaVar5);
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
                                    arrayList.add((ema) o40.h(1, f));
                                }
                                ArrayList f2 = gma.f(arrayList);
                                ema b3 = gma.b(f2);
                                double atan2 = Math.atan2(b3.b - ((ema) f2.get(0)).b, b3.a - ((ema) f2.get(0)).a);
                                ema b4 = gma.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i7 = 0;
                                while (i7 < f2.size()) {
                                    ema emaVar6 = (ema) f2.get(i7);
                                    double d6 = emaVar6.a;
                                    double d7 = b4.a;
                                    double d8 = d6 - d7;
                                    double d9 = sin;
                                    double d10 = emaVar6.b;
                                    double d11 = b4.b;
                                    double d12 = d10 - d11;
                                    emaVar6.b = (d12 * cos) + (d8 * d9) + d11;
                                    emaVar6.a = ((d8 * cos) - (d12 * d9)) + d7;
                                    i7++;
                                    sin = d9;
                                }
                                ema b5 = gma.b(f2);
                                double d13 = -b5.a;
                                double d14 = -b5.b;
                                for (int i8 = 0; i8 < f2.size(); i8++) {
                                    ema emaVar7 = (ema) f2.get(i8);
                                    emaVar7.a += d13;
                                    emaVar7.b += d14;
                                }
                                d66 a2 = gma.a(f2);
                                double d15 = a2.d - a2.b;
                                double d16 = a2.e - a2.c;
                                for (int i9 = 0; i9 < f2.size(); i9++) {
                                    ema emaVar8 = (ema) f2.get(i9);
                                    emaVar8.a = (250.0d / d15) * emaVar8.a;
                                    emaVar8.b = (250.0d / d16) * emaVar8.b;
                                }
                                ema b6 = gma.b(f2);
                                double d17 = Double.MAX_VALUE;
                                int i10 = 0;
                                int i11 = -1;
                                int i12 = -1;
                                while (i10 < gmaVar2.c.size()) {
                                    ArrayList arrayList2 = ((fma) gmaVar2.c.get(i10)).b;
                                    double d18 = -1.5707963267948966d;
                                    double d19 = 1.5707963267948966d;
                                    int i13 = i10;
                                    double d20 = d17;
                                    double d21 = gma.d(f2, b6, arrayList2, -0.37081471193057003d);
                                    double d22 = gma.d(f2, b6, arrayList2, 0.37081471193057003d);
                                    double d23 = 0.37081471193057003d;
                                    double d24 = -0.37081471193057003d;
                                    while (Math.abs(d19 - d18) > 0.06981317007977318d) {
                                        if (d21 < d22) {
                                            double d25 = (0.3819660112501051d * d23) + (0.6180339887498949d * d18);
                                            double d26 = gma.d(f2, b6, arrayList2, d25);
                                            d19 = d23;
                                            d23 = d24;
                                            d24 = d25;
                                            d22 = d21;
                                            d21 = d26;
                                        } else {
                                            double d27 = (0.6180339887498949d * d19) + (0.3819660112501051d * d24);
                                            double d28 = gma.d(f2, b6, arrayList2, d27);
                                            d18 = d24;
                                            d24 = d23;
                                            d23 = d27;
                                            d21 = d22;
                                            d22 = d28;
                                        }
                                    }
                                    double min = Math.min(d21, d22);
                                    if (min < d20) {
                                        i11 = ((fma) gmaVar2.c.get(i13)).a;
                                        d17 = min;
                                        i12 = i13;
                                    } else {
                                        d17 = d20;
                                    }
                                    i10 = i13 + 1;
                                }
                                int i14 = 1.0d - (d17 / gma.n) < 0.8d ? -1 : i11;
                                if (i14 >= 0 && i14 < d21.c.size() && arrayList.size() >= 1) {
                                    cma cmaVar2 = new cma(d21.o(i14));
                                    if (i14 == 4) {
                                        int e2 = gma.e(0, arrayList);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            ema emaVar9 = (ema) arrayList.get(e2);
                                            ema emaVar10 = (ema) arrayList.get(e2 / 2);
                                            ema emaVar11 = (ema) arrayList.get(0);
                                            cmaVar2.b = (float) emaVar9.a;
                                            cmaVar2.c = (float) emaVar9.b;
                                            cmaVar2.i = (float) emaVar10.a;
                                            cmaVar2.j = (float) emaVar10.b;
                                            cmaVar2.d = (float) emaVar11.a;
                                            cmaVar2.e = (float) emaVar11.b;
                                            cmaVar2.k = 16.0f;
                                        }
                                    } else {
                                        ema b7 = gma.b(arrayList);
                                        cmaVar2.b = (float) b7.a;
                                        cmaVar2.c = (float) b7.b;
                                        d66 a3 = gma.a(arrayList);
                                        cmaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        cmaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i14 == 2 && (e = gma.e(1, arrayList)) > 0) {
                                            ema emaVar12 = (ema) arrayList.get(e);
                                            cmaVar2.h = (float) Math.atan2(emaVar12.b - cmaVar2.c, emaVar12.a - cmaVar2.b);
                                        }
                                    }
                                    cmaVar = cmaVar2;
                                    if (o21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(cmaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(cmaVar != null ? " (template#" + i12 + " shape#" + i14 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    bm.f3(new qla((Object) gmaVar2, (Object) cmaVar, i12, (Object) f2, (byte) 1));
                                    gmaVar2.j.set(false);
                                }
                                cmaVar = null;
                                if (o21.a) {
                                }
                                bm.f3(new qla((Object) gmaVar2, (Object) cmaVar, i12, (Object) f2, (byte) 1));
                                gmaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        gma gmaVar3 = gmaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                fma fmaVar = new fma();
                                fmaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (gmaVar3.h && (string = gmaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size = gmaVar3.c.size();
                                        for (i2 = 0; i2 < split.length; i2++) {
                                            fma fmaVar2 = new fma();
                                            String[] split2 = split[i2].split(",");
                                            if (split2.length > 1) {
                                                fmaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i15 = 1; i15 < split2.length; i15 += 2) {
                                                    fmaVar2.b.add(new ema(Double.parseDouble(split2[i15]), Double.parseDouble(split2[i15 + 1])));
                                                }
                                                fmaVar2.c = gmaVar3.g.getInt("score" + (size + i2), 0);
                                                gmaVar3.c.add(fmaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i16 = 0; i16 < read; i16++) {
                                    fmaVar.b.add(new ema((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                fmaVar.c = gmaVar3.g.getInt("score" + gmaVar3.c.size(), 0);
                                gmaVar3.c.add(fmaVar);
                            }
                            if (gmaVar3.h) {
                                split = string.split("\\|");
                                int size2 = gmaVar3.c.size();
                                while (i2 < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            cg4.g(e3, true);
                            return;
                        }
                }
            }
        };
        gmaVar.f = context;
        gmaVar.e = bi3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        gmaVar.g = sharedPreferences;
        gmaVar.h = sharedPreferences.getBoolean("learning", false);
        gmaVar.a = sharedPreferences.getInt("scoreall", 0);
        gma.m.postRunnable(new Runnable() { // from class: dma
            /* JADX WARN: Removed duplicated region for block: B:135:0x042d  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                cma cmaVar;
                int e;
                int i;
                long j;
                String string;
                String[] split;
                int i2;
                switch (b) {
                    case 0:
                        gma gmaVar2 = gmaVar;
                        if (gmaVar2.j.get()) {
                            return;
                        }
                        gmaVar2.k.set(false);
                        gmaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (gmaVar2) {
                            if (gmaVar2.b.size() < 8) {
                                gmaVar2.j.set(false);
                            } else {
                                ArrayList f = gma.f(gmaVar2.b);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add((ema) f.get(0));
                                double d = 0.0d;
                                for (int i3 = 1; i3 < f.size(); i3++) {
                                    ema emaVar = (ema) f.get(i3 - 1);
                                    ema emaVar2 = (ema) f.get(i3);
                                    emaVar.getClass();
                                    d += emaVar.a(emaVar2.a, emaVar2.b);
                                }
                                double d2 = d / 47.0d;
                                int i4 = 1;
                                double d3 = 0.0d;
                                while (i4 < f.size()) {
                                    int i5 = i4 - 1;
                                    ema emaVar3 = (ema) f.get(i5);
                                    ema emaVar4 = (ema) f.get(i4);
                                    emaVar3.getClass();
                                    int i6 = i4;
                                    double a = emaVar3.a(emaVar4.a, emaVar4.b);
                                    double d4 = d3 + a;
                                    if (d4 >= d2) {
                                        double d5 = (d2 - d3) / a;
                                        i = i6;
                                        j = currentTimeMillis;
                                        ema emaVar5 = new ema(((((ema) f.get(i)).a - ((ema) f.get(i5)).a) * d5) + ((ema) f.get(i5)).a, ((((ema) f.get(i)).b - ((ema) f.get(i5)).b) * d5) + ((ema) f.get(i5)).b);
                                        arrayList.add(emaVar5);
                                        f.add(i, emaVar5);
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
                                    arrayList.add((ema) o40.h(1, f));
                                }
                                ArrayList f2 = gma.f(arrayList);
                                ema b3 = gma.b(f2);
                                double atan2 = Math.atan2(b3.b - ((ema) f2.get(0)).b, b3.a - ((ema) f2.get(0)).a);
                                ema b4 = gma.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i7 = 0;
                                while (i7 < f2.size()) {
                                    ema emaVar6 = (ema) f2.get(i7);
                                    double d6 = emaVar6.a;
                                    double d7 = b4.a;
                                    double d8 = d6 - d7;
                                    double d9 = sin;
                                    double d10 = emaVar6.b;
                                    double d11 = b4.b;
                                    double d12 = d10 - d11;
                                    emaVar6.b = (d12 * cos) + (d8 * d9) + d11;
                                    emaVar6.a = ((d8 * cos) - (d12 * d9)) + d7;
                                    i7++;
                                    sin = d9;
                                }
                                ema b5 = gma.b(f2);
                                double d13 = -b5.a;
                                double d14 = -b5.b;
                                for (int i8 = 0; i8 < f2.size(); i8++) {
                                    ema emaVar7 = (ema) f2.get(i8);
                                    emaVar7.a += d13;
                                    emaVar7.b += d14;
                                }
                                d66 a2 = gma.a(f2);
                                double d15 = a2.d - a2.b;
                                double d16 = a2.e - a2.c;
                                for (int i9 = 0; i9 < f2.size(); i9++) {
                                    ema emaVar8 = (ema) f2.get(i9);
                                    emaVar8.a = (250.0d / d15) * emaVar8.a;
                                    emaVar8.b = (250.0d / d16) * emaVar8.b;
                                }
                                ema b6 = gma.b(f2);
                                double d17 = Double.MAX_VALUE;
                                int i10 = 0;
                                int i11 = -1;
                                int i12 = -1;
                                while (i10 < gmaVar2.c.size()) {
                                    ArrayList arrayList2 = ((fma) gmaVar2.c.get(i10)).b;
                                    double d18 = -1.5707963267948966d;
                                    double d19 = 1.5707963267948966d;
                                    int i13 = i10;
                                    double d20 = d17;
                                    double d21 = gma.d(f2, b6, arrayList2, -0.37081471193057003d);
                                    double d22 = gma.d(f2, b6, arrayList2, 0.37081471193057003d);
                                    double d23 = 0.37081471193057003d;
                                    double d24 = -0.37081471193057003d;
                                    while (Math.abs(d19 - d18) > 0.06981317007977318d) {
                                        if (d21 < d22) {
                                            double d25 = (0.3819660112501051d * d23) + (0.6180339887498949d * d18);
                                            double d26 = gma.d(f2, b6, arrayList2, d25);
                                            d19 = d23;
                                            d23 = d24;
                                            d24 = d25;
                                            d22 = d21;
                                            d21 = d26;
                                        } else {
                                            double d27 = (0.6180339887498949d * d19) + (0.3819660112501051d * d24);
                                            double d28 = gma.d(f2, b6, arrayList2, d27);
                                            d18 = d24;
                                            d24 = d23;
                                            d23 = d27;
                                            d21 = d22;
                                            d22 = d28;
                                        }
                                    }
                                    double min = Math.min(d21, d22);
                                    if (min < d20) {
                                        i11 = ((fma) gmaVar2.c.get(i13)).a;
                                        d17 = min;
                                        i12 = i13;
                                    } else {
                                        d17 = d20;
                                    }
                                    i10 = i13 + 1;
                                }
                                int i14 = 1.0d - (d17 / gma.n) < 0.8d ? -1 : i11;
                                if (i14 >= 0 && i14 < d21.c.size() && arrayList.size() >= 1) {
                                    cma cmaVar2 = new cma(d21.o(i14));
                                    if (i14 == 4) {
                                        int e2 = gma.e(0, arrayList);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            ema emaVar9 = (ema) arrayList.get(e2);
                                            ema emaVar10 = (ema) arrayList.get(e2 / 2);
                                            ema emaVar11 = (ema) arrayList.get(0);
                                            cmaVar2.b = (float) emaVar9.a;
                                            cmaVar2.c = (float) emaVar9.b;
                                            cmaVar2.i = (float) emaVar10.a;
                                            cmaVar2.j = (float) emaVar10.b;
                                            cmaVar2.d = (float) emaVar11.a;
                                            cmaVar2.e = (float) emaVar11.b;
                                            cmaVar2.k = 16.0f;
                                        }
                                    } else {
                                        ema b7 = gma.b(arrayList);
                                        cmaVar2.b = (float) b7.a;
                                        cmaVar2.c = (float) b7.b;
                                        d66 a3 = gma.a(arrayList);
                                        cmaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        cmaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i14 == 2 && (e = gma.e(1, arrayList)) > 0) {
                                            ema emaVar12 = (ema) arrayList.get(e);
                                            cmaVar2.h = (float) Math.atan2(emaVar12.b - cmaVar2.c, emaVar12.a - cmaVar2.b);
                                        }
                                    }
                                    cmaVar = cmaVar2;
                                    if (o21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(cmaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(cmaVar != null ? " (template#" + i12 + " shape#" + i14 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    bm.f3(new qla((Object) gmaVar2, (Object) cmaVar, i12, (Object) f2, (byte) 1));
                                    gmaVar2.j.set(false);
                                }
                                cmaVar = null;
                                if (o21.a) {
                                }
                                bm.f3(new qla((Object) gmaVar2, (Object) cmaVar, i12, (Object) f2, (byte) 1));
                                gmaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        gma gmaVar3 = gmaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                fma fmaVar = new fma();
                                fmaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (gmaVar3.h && (string = gmaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size2 = gmaVar3.c.size();
                                        for (i2 = 0; i2 < split.length; i2++) {
                                            fma fmaVar2 = new fma();
                                            String[] split2 = split[i2].split(",");
                                            if (split2.length > 1) {
                                                fmaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i15 = 1; i15 < split2.length; i15 += 2) {
                                                    fmaVar2.b.add(new ema(Double.parseDouble(split2[i15]), Double.parseDouble(split2[i15 + 1])));
                                                }
                                                fmaVar2.c = gmaVar3.g.getInt("score" + (size2 + i2), 0);
                                                gmaVar3.c.add(fmaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i16 = 0; i16 < read; i16++) {
                                    fmaVar.b.add(new ema((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                fmaVar.c = gmaVar3.g.getInt("score" + gmaVar3.c.size(), 0);
                                gmaVar3.c.add(fmaVar);
                            }
                            if (gmaVar3.h) {
                                split = string.split("\\|");
                                int size22 = gmaVar3.c.size();
                                while (i2 < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            cg4.g(e3, true);
                            return;
                        }
                }
            }
        });
        this.s = gmaVar;
    }

    public final void a(a21 a21Var, boolean z, jj9 jj9Var) {
        oj9 oj9Var;
        if (this.l) {
            pj9 pj9Var = this.a;
            if (pj9Var.getPainting().G || this.g == null) {
                return;
            }
            e21 currentBrush = a21Var == null ? pj9Var.getCurrentBrush() : a21Var;
            if ((currentBrush instanceof z11) || (currentBrush instanceof b21)) {
                currentBrush = new c21();
            }
            e21 e21Var = currentBrush;
            this.l = false;
            if (e21Var instanceof a21) {
                pj9Var.getPainting().E = false;
            }
            c68 painting = pj9Var.getPainting();
            painting.f.f(new z58(painting, (byte) 1));
            this.n = 0;
            this.o = 0;
            this.j = false;
            this.b = false;
            if (z && (oj9Var = pj9Var.a) != null) {
                oj9Var.h0();
            }
            iwa iwaVar = pj9Var.getPainting().g;
            qp8 qp8Var = this.g;
            float a = n4f.a((float) qp8Var.a, (float) qp8Var.b, 0.0f, 0.0f);
            qp8 qp8Var2 = this.g;
            float max = Math.max(a, n4f.a((float) qp8Var2.a, (float) qp8Var2.b, iwaVar.a, 0.0f));
            qp8 qp8Var3 = this.g;
            float a2 = n4f.a((float) qp8Var3.a, (float) qp8Var3.b, 0.0f, iwaVar.b);
            qp8 qp8Var4 = this.g;
            float max2 = Math.max(max, Math.max(a2, n4f.a((float) qp8Var4.a, (float) qp8Var4.b, iwaVar.a, iwaVar.b))) / 0.84f;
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
            qp8 qp8Var5 = this.g;
            qp8 qp8Var6 = new qp8(qp8Var5.a, qp8Var5.b, 1.0d);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(new ax1(this, qp8Var6, e21Var, max2));
            this.x.addListener(new kw5(this, qp8Var6, max2, e21Var, z, jj9Var));
            this.x.setDuration(450L);
            this.x.setInterpolator(f73.h);
            this.x.start();
            if (z) {
                gy0.h.a();
            }
        }
    }

    public final void b(aa8 aa8Var) {
        pj9 pj9Var = this.a;
        int currentColor = pj9Var.getCurrentColor();
        float currentWeight = pj9Var.getCurrentWeight();
        e21 currentBrush = pj9Var.getCurrentBrush();
        aa8Var.c = currentColor;
        aa8Var.d = currentWeight;
        aa8Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        aa8Var.a = this.i;
        c68 painting = pj9Var.getPainting();
        boolean z = this.f;
        jw5 jw5Var = new jw5(this, aa8Var, (byte) 0);
        boolean z2 = false;
        if (painting.L == null) {
            painting.f.f(new s47(painting, aa8Var, z, z2, jw5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        qp8[] qp8VarArr = this.m;
        if (i <= 2) {
            qp8[] qp8VarArr2 = new qp8[i];
            System.arraycopy(qp8VarArr, 0, qp8VarArr2, 0, i);
            b(new aa8(qp8VarArr2));
            return;
        }
        Vector vector = new Vector();
        qp8 qp8Var = qp8VarArr[0];
        qp8 qp8Var2 = qp8VarArr[1];
        qp8 qp8Var3 = qp8VarArr[2];
        if (qp8Var3 == null || qp8Var2 == null || qp8Var == null) {
            return;
        }
        qp8 b = qp8Var2.b(qp8Var);
        qp8 b2 = qp8Var3.b(qp8Var2);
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
            double d5 = (b2.a * d2) + (qp8Var2.a * 2.0d * d4 * d) + (b.a * d3);
            double d6 = (b2.b * d2) + (qp8Var2.b * 2.0d * d4 * d) + (b.b * d3);
            double U1 = ((((b2.c * d2) + ((qp8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * bm.U1(f, 1.0f, o4f.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
            qp8 qp8Var4 = new qp8(d5, d6, U1);
            if (this.c) {
                qp8Var4.d = true;
                this.c = false;
            }
            vector.add(qp8Var4);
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
        qp8[] qp8VarArr3 = new qp8[vector.size()];
        vector.toArray(qp8VarArr3);
        b(new aa8(qp8VarArr3));
        System.arraycopy(qp8VarArr, 1, qp8VarArr, 0, 2);
        if (z) {
            this.n = 0;
        } else {
            this.n = 2;
        }
    }
}
