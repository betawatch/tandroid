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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class iw5 {
    public static final f73 B = new f73(0.0d, 0.5d, 0.0d, 1.0d);
    public e21 A;
    public final lj9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public mp8 g;
    public mp8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final cma s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final mp8[] m = new mp8[3];
    public final float[] u = new float[2];
    public final fw5 y = new fw5(this, (byte) 1);

    /* JADX WARN: Type inference failed for: r3v6, types: [zla] */
    public iw5(lj9 lj9Var) {
        final byte b = 1;
        this.a = lj9Var;
        Context context = lj9Var.getContext();
        sm3 sm3Var = new sm3(this, (byte) 20);
        final cma cmaVar = new cma();
        cmaVar.b = new ArrayList();
        cmaVar.c = new ArrayList();
        cmaVar.i = null;
        final byte b2 = 0;
        cmaVar.j = new AtomicBoolean(false);
        cmaVar.k = new AtomicBoolean(false);
        cmaVar.l = new Runnable() { // from class: zla
            /* JADX WARN: Removed duplicated region for block: B:135:0x042d  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                yla ylaVar;
                int e;
                int i;
                long j;
                String string;
                String[] split;
                int i2;
                switch (b2) {
                    case 0:
                        cma cmaVar2 = cmaVar;
                        if (cmaVar2.j.get()) {
                            return;
                        }
                        cmaVar2.k.set(false);
                        cmaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (cmaVar2) {
                            if (cmaVar2.b.size() < 8) {
                                cmaVar2.j.set(false);
                            } else {
                                ArrayList f = cma.f(cmaVar2.b);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add((ama) f.get(0));
                                double d = 0.0d;
                                for (int i3 = 1; i3 < f.size(); i3++) {
                                    ama amaVar = (ama) f.get(i3 - 1);
                                    ama amaVar2 = (ama) f.get(i3);
                                    amaVar.getClass();
                                    d += amaVar.a(amaVar2.a, amaVar2.b);
                                }
                                double d2 = d / 47.0d;
                                int i4 = 1;
                                double d3 = 0.0d;
                                while (i4 < f.size()) {
                                    int i5 = i4 - 1;
                                    ama amaVar3 = (ama) f.get(i5);
                                    ama amaVar4 = (ama) f.get(i4);
                                    amaVar3.getClass();
                                    int i6 = i4;
                                    double a = amaVar3.a(amaVar4.a, amaVar4.b);
                                    double d4 = d3 + a;
                                    if (d4 >= d2) {
                                        double d5 = (d2 - d3) / a;
                                        i = i6;
                                        j = currentTimeMillis;
                                        ama amaVar5 = new ama(((((ama) f.get(i)).a - ((ama) f.get(i5)).a) * d5) + ((ama) f.get(i5)).a, ((((ama) f.get(i)).b - ((ama) f.get(i5)).b) * d5) + ((ama) f.get(i5)).b);
                                        arrayList.add(amaVar5);
                                        f.add(i, amaVar5);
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
                                    arrayList.add((ama) o40.h(1, f));
                                }
                                ArrayList f2 = cma.f(arrayList);
                                ama b3 = cma.b(f2);
                                double atan2 = Math.atan2(b3.b - ((ama) f2.get(0)).b, b3.a - ((ama) f2.get(0)).a);
                                ama b4 = cma.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i7 = 0;
                                while (i7 < f2.size()) {
                                    ama amaVar6 = (ama) f2.get(i7);
                                    double d6 = amaVar6.a;
                                    double d7 = b4.a;
                                    double d8 = d6 - d7;
                                    double d9 = sin;
                                    double d10 = amaVar6.b;
                                    double d11 = b4.b;
                                    double d12 = d10 - d11;
                                    amaVar6.b = (d12 * cos) + (d8 * d9) + d11;
                                    amaVar6.a = ((d8 * cos) - (d12 * d9)) + d7;
                                    i7++;
                                    sin = d9;
                                }
                                ama b5 = cma.b(f2);
                                double d13 = -b5.a;
                                double d14 = -b5.b;
                                for (int i8 = 0; i8 < f2.size(); i8++) {
                                    ama amaVar7 = (ama) f2.get(i8);
                                    amaVar7.a += d13;
                                    amaVar7.b += d14;
                                }
                                a66 a2 = cma.a(f2);
                                double d15 = a2.d - a2.b;
                                double d16 = a2.e - a2.c;
                                for (int i9 = 0; i9 < f2.size(); i9++) {
                                    ama amaVar8 = (ama) f2.get(i9);
                                    amaVar8.a = (250.0d / d15) * amaVar8.a;
                                    amaVar8.b = (250.0d / d16) * amaVar8.b;
                                }
                                ama b6 = cma.b(f2);
                                double d17 = Double.MAX_VALUE;
                                int i10 = 0;
                                int i11 = -1;
                                int i12 = -1;
                                while (i10 < cmaVar2.c.size()) {
                                    ArrayList arrayList2 = ((bma) cmaVar2.c.get(i10)).b;
                                    double d18 = -1.5707963267948966d;
                                    double d19 = 1.5707963267948966d;
                                    int i13 = i10;
                                    double d20 = d17;
                                    double d21 = cma.d(f2, b6, arrayList2, -0.37081471193057003d);
                                    double d22 = cma.d(f2, b6, arrayList2, 0.37081471193057003d);
                                    double d23 = 0.37081471193057003d;
                                    double d24 = -0.37081471193057003d;
                                    while (Math.abs(d19 - d18) > 0.06981317007977318d) {
                                        if (d21 < d22) {
                                            double d25 = (0.3819660112501051d * d23) + (0.6180339887498949d * d18);
                                            double d26 = cma.d(f2, b6, arrayList2, d25);
                                            d19 = d23;
                                            d23 = d24;
                                            d24 = d25;
                                            d22 = d21;
                                            d21 = d26;
                                        } else {
                                            double d27 = (0.6180339887498949d * d19) + (0.3819660112501051d * d24);
                                            double d28 = cma.d(f2, b6, arrayList2, d27);
                                            d18 = d24;
                                            d24 = d23;
                                            d23 = d27;
                                            d21 = d22;
                                            d22 = d28;
                                        }
                                    }
                                    double min = Math.min(d21, d22);
                                    if (min < d20) {
                                        i11 = ((bma) cmaVar2.c.get(i13)).a;
                                        d17 = min;
                                        i12 = i13;
                                    } else {
                                        d17 = d20;
                                    }
                                    i10 = i13 + 1;
                                }
                                int i14 = 1.0d - (d17 / cma.n) < 0.8d ? -1 : i11;
                                if (i14 >= 0 && i14 < d21.c.size() && arrayList.size() >= 1) {
                                    yla ylaVar2 = new yla(d21.o(i14));
                                    if (i14 == 4) {
                                        int e2 = cma.e(0, arrayList);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            ama amaVar9 = (ama) arrayList.get(e2);
                                            ama amaVar10 = (ama) arrayList.get(e2 / 2);
                                            ama amaVar11 = (ama) arrayList.get(0);
                                            ylaVar2.b = (float) amaVar9.a;
                                            ylaVar2.c = (float) amaVar9.b;
                                            ylaVar2.i = (float) amaVar10.a;
                                            ylaVar2.j = (float) amaVar10.b;
                                            ylaVar2.d = (float) amaVar11.a;
                                            ylaVar2.e = (float) amaVar11.b;
                                            ylaVar2.k = 16.0f;
                                        }
                                    } else {
                                        ama b7 = cma.b(arrayList);
                                        ylaVar2.b = (float) b7.a;
                                        ylaVar2.c = (float) b7.b;
                                        a66 a3 = cma.a(arrayList);
                                        ylaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        ylaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i14 == 2 && (e = cma.e(1, arrayList)) > 0) {
                                            ama amaVar12 = (ama) arrayList.get(e);
                                            ylaVar2.h = (float) Math.atan2(amaVar12.b - ylaVar2.c, amaVar12.a - ylaVar2.b);
                                        }
                                    }
                                    ylaVar = ylaVar2;
                                    if (o21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(ylaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(ylaVar != null ? " (template#" + i12 + " shape#" + i14 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    bm.f3(new mla((Object) cmaVar2, (Object) ylaVar, i12, (Object) f2, (byte) 1));
                                    cmaVar2.j.set(false);
                                }
                                ylaVar = null;
                                if (o21.a) {
                                }
                                bm.f3(new mla((Object) cmaVar2, (Object) ylaVar, i12, (Object) f2, (byte) 1));
                                cmaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        cma cmaVar3 = cmaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                bma bmaVar = new bma();
                                bmaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (cmaVar3.h && (string = cmaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size = cmaVar3.c.size();
                                        for (i2 = 0; i2 < split.length; i2++) {
                                            bma bmaVar2 = new bma();
                                            String[] split2 = split[i2].split(",");
                                            if (split2.length > 1) {
                                                bmaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i15 = 1; i15 < split2.length; i15 += 2) {
                                                    bmaVar2.b.add(new ama(Double.parseDouble(split2[i15]), Double.parseDouble(split2[i15 + 1])));
                                                }
                                                bmaVar2.c = cmaVar3.g.getInt("score" + (size + i2), 0);
                                                cmaVar3.c.add(bmaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i16 = 0; i16 < read; i16++) {
                                    bmaVar.b.add(new ama((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                bmaVar.c = cmaVar3.g.getInt("score" + cmaVar3.c.size(), 0);
                                cmaVar3.c.add(bmaVar);
                            }
                            if (cmaVar3.h) {
                                split = string.split("\\|");
                                int size2 = cmaVar3.c.size();
                                while (i2 < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            zf4.g(e3, true);
                            return;
                        }
                }
            }
        };
        cmaVar.f = context;
        cmaVar.e = sm3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        cmaVar.g = sharedPreferences;
        cmaVar.h = sharedPreferences.getBoolean("learning", false);
        cmaVar.a = sharedPreferences.getInt("scoreall", 0);
        cma.m.postRunnable(new Runnable() { // from class: zla
            /* JADX WARN: Removed duplicated region for block: B:135:0x042d  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                yla ylaVar;
                int e;
                int i;
                long j;
                String string;
                String[] split;
                int i2;
                switch (b) {
                    case 0:
                        cma cmaVar2 = cmaVar;
                        if (cmaVar2.j.get()) {
                            return;
                        }
                        cmaVar2.k.set(false);
                        cmaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (cmaVar2) {
                            if (cmaVar2.b.size() < 8) {
                                cmaVar2.j.set(false);
                            } else {
                                ArrayList f = cma.f(cmaVar2.b);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add((ama) f.get(0));
                                double d = 0.0d;
                                for (int i3 = 1; i3 < f.size(); i3++) {
                                    ama amaVar = (ama) f.get(i3 - 1);
                                    ama amaVar2 = (ama) f.get(i3);
                                    amaVar.getClass();
                                    d += amaVar.a(amaVar2.a, amaVar2.b);
                                }
                                double d2 = d / 47.0d;
                                int i4 = 1;
                                double d3 = 0.0d;
                                while (i4 < f.size()) {
                                    int i5 = i4 - 1;
                                    ama amaVar3 = (ama) f.get(i5);
                                    ama amaVar4 = (ama) f.get(i4);
                                    amaVar3.getClass();
                                    int i6 = i4;
                                    double a = amaVar3.a(amaVar4.a, amaVar4.b);
                                    double d4 = d3 + a;
                                    if (d4 >= d2) {
                                        double d5 = (d2 - d3) / a;
                                        i = i6;
                                        j = currentTimeMillis;
                                        ama amaVar5 = new ama(((((ama) f.get(i)).a - ((ama) f.get(i5)).a) * d5) + ((ama) f.get(i5)).a, ((((ama) f.get(i)).b - ((ama) f.get(i5)).b) * d5) + ((ama) f.get(i5)).b);
                                        arrayList.add(amaVar5);
                                        f.add(i, amaVar5);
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
                                    arrayList.add((ama) o40.h(1, f));
                                }
                                ArrayList f2 = cma.f(arrayList);
                                ama b3 = cma.b(f2);
                                double atan2 = Math.atan2(b3.b - ((ama) f2.get(0)).b, b3.a - ((ama) f2.get(0)).a);
                                ama b4 = cma.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i7 = 0;
                                while (i7 < f2.size()) {
                                    ama amaVar6 = (ama) f2.get(i7);
                                    double d6 = amaVar6.a;
                                    double d7 = b4.a;
                                    double d8 = d6 - d7;
                                    double d9 = sin;
                                    double d10 = amaVar6.b;
                                    double d11 = b4.b;
                                    double d12 = d10 - d11;
                                    amaVar6.b = (d12 * cos) + (d8 * d9) + d11;
                                    amaVar6.a = ((d8 * cos) - (d12 * d9)) + d7;
                                    i7++;
                                    sin = d9;
                                }
                                ama b5 = cma.b(f2);
                                double d13 = -b5.a;
                                double d14 = -b5.b;
                                for (int i8 = 0; i8 < f2.size(); i8++) {
                                    ama amaVar7 = (ama) f2.get(i8);
                                    amaVar7.a += d13;
                                    amaVar7.b += d14;
                                }
                                a66 a2 = cma.a(f2);
                                double d15 = a2.d - a2.b;
                                double d16 = a2.e - a2.c;
                                for (int i9 = 0; i9 < f2.size(); i9++) {
                                    ama amaVar8 = (ama) f2.get(i9);
                                    amaVar8.a = (250.0d / d15) * amaVar8.a;
                                    amaVar8.b = (250.0d / d16) * amaVar8.b;
                                }
                                ama b6 = cma.b(f2);
                                double d17 = Double.MAX_VALUE;
                                int i10 = 0;
                                int i11 = -1;
                                int i12 = -1;
                                while (i10 < cmaVar2.c.size()) {
                                    ArrayList arrayList2 = ((bma) cmaVar2.c.get(i10)).b;
                                    double d18 = -1.5707963267948966d;
                                    double d19 = 1.5707963267948966d;
                                    int i13 = i10;
                                    double d20 = d17;
                                    double d21 = cma.d(f2, b6, arrayList2, -0.37081471193057003d);
                                    double d22 = cma.d(f2, b6, arrayList2, 0.37081471193057003d);
                                    double d23 = 0.37081471193057003d;
                                    double d24 = -0.37081471193057003d;
                                    while (Math.abs(d19 - d18) > 0.06981317007977318d) {
                                        if (d21 < d22) {
                                            double d25 = (0.3819660112501051d * d23) + (0.6180339887498949d * d18);
                                            double d26 = cma.d(f2, b6, arrayList2, d25);
                                            d19 = d23;
                                            d23 = d24;
                                            d24 = d25;
                                            d22 = d21;
                                            d21 = d26;
                                        } else {
                                            double d27 = (0.6180339887498949d * d19) + (0.3819660112501051d * d24);
                                            double d28 = cma.d(f2, b6, arrayList2, d27);
                                            d18 = d24;
                                            d24 = d23;
                                            d23 = d27;
                                            d21 = d22;
                                            d22 = d28;
                                        }
                                    }
                                    double min = Math.min(d21, d22);
                                    if (min < d20) {
                                        i11 = ((bma) cmaVar2.c.get(i13)).a;
                                        d17 = min;
                                        i12 = i13;
                                    } else {
                                        d17 = d20;
                                    }
                                    i10 = i13 + 1;
                                }
                                int i14 = 1.0d - (d17 / cma.n) < 0.8d ? -1 : i11;
                                if (i14 >= 0 && i14 < d21.c.size() && arrayList.size() >= 1) {
                                    yla ylaVar2 = new yla(d21.o(i14));
                                    if (i14 == 4) {
                                        int e2 = cma.e(0, arrayList);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            ama amaVar9 = (ama) arrayList.get(e2);
                                            ama amaVar10 = (ama) arrayList.get(e2 / 2);
                                            ama amaVar11 = (ama) arrayList.get(0);
                                            ylaVar2.b = (float) amaVar9.a;
                                            ylaVar2.c = (float) amaVar9.b;
                                            ylaVar2.i = (float) amaVar10.a;
                                            ylaVar2.j = (float) amaVar10.b;
                                            ylaVar2.d = (float) amaVar11.a;
                                            ylaVar2.e = (float) amaVar11.b;
                                            ylaVar2.k = 16.0f;
                                        }
                                    } else {
                                        ama b7 = cma.b(arrayList);
                                        ylaVar2.b = (float) b7.a;
                                        ylaVar2.c = (float) b7.b;
                                        a66 a3 = cma.a(arrayList);
                                        ylaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        ylaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i14 == 2 && (e = cma.e(1, arrayList)) > 0) {
                                            ama amaVar12 = (ama) arrayList.get(e);
                                            ylaVar2.h = (float) Math.atan2(amaVar12.b - ylaVar2.c, amaVar12.a - ylaVar2.b);
                                        }
                                    }
                                    ylaVar = ylaVar2;
                                    if (o21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(ylaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(ylaVar != null ? " (template#" + i12 + " shape#" + i14 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    bm.f3(new mla((Object) cmaVar2, (Object) ylaVar, i12, (Object) f2, (byte) 1));
                                    cmaVar2.j.set(false);
                                }
                                ylaVar = null;
                                if (o21.a) {
                                }
                                bm.f3(new mla((Object) cmaVar2, (Object) ylaVar, i12, (Object) f2, (byte) 1));
                                cmaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        cma cmaVar3 = cmaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                bma bmaVar = new bma();
                                bmaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (cmaVar3.h && (string = cmaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size2 = cmaVar3.c.size();
                                        for (i2 = 0; i2 < split.length; i2++) {
                                            bma bmaVar2 = new bma();
                                            String[] split2 = split[i2].split(",");
                                            if (split2.length > 1) {
                                                bmaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i15 = 1; i15 < split2.length; i15 += 2) {
                                                    bmaVar2.b.add(new ama(Double.parseDouble(split2[i15]), Double.parseDouble(split2[i15 + 1])));
                                                }
                                                bmaVar2.c = cmaVar3.g.getInt("score" + (size2 + i2), 0);
                                                cmaVar3.c.add(bmaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i16 = 0; i16 < read; i16++) {
                                    bmaVar.b.add(new ama((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                bmaVar.c = cmaVar3.g.getInt("score" + cmaVar3.c.size(), 0);
                                cmaVar3.c.add(bmaVar);
                            }
                            if (cmaVar3.h) {
                                split = string.split("\\|");
                                int size22 = cmaVar3.c.size();
                                while (i2 < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            zf4.g(e3, true);
                            return;
                        }
                }
            }
        });
        this.s = cmaVar;
    }

    public final void a(a21 a21Var, boolean z, fj9 fj9Var) {
        kj9 kj9Var;
        if (this.l) {
            lj9 lj9Var = this.a;
            if (lj9Var.getPainting().G || this.g == null) {
                return;
            }
            e21 currentBrush = a21Var == null ? lj9Var.getCurrentBrush() : a21Var;
            if ((currentBrush instanceof z11) || (currentBrush instanceof b21)) {
                currentBrush = new c21();
            }
            e21 e21Var = currentBrush;
            this.l = false;
            if (e21Var instanceof a21) {
                lj9Var.getPainting().E = false;
            }
            y58 painting = lj9Var.getPainting();
            painting.f.f(new v58(painting, (byte) 1));
            this.n = 0;
            this.o = 0;
            this.j = false;
            this.b = false;
            if (z && (kj9Var = lj9Var.a) != null) {
                kj9Var.h0();
            }
            ewa ewaVar = lj9Var.getPainting().g;
            mp8 mp8Var = this.g;
            float a = b4f.a((float) mp8Var.a, (float) mp8Var.b, 0.0f, 0.0f);
            mp8 mp8Var2 = this.g;
            float max = Math.max(a, b4f.a((float) mp8Var2.a, (float) mp8Var2.b, ewaVar.a, 0.0f));
            mp8 mp8Var3 = this.g;
            float a2 = b4f.a((float) mp8Var3.a, (float) mp8Var3.b, 0.0f, ewaVar.b);
            mp8 mp8Var4 = this.g;
            float max2 = Math.max(max, Math.max(a2, b4f.a((float) mp8Var4.a, (float) mp8Var4.b, ewaVar.a, ewaVar.b))) / 0.84f;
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
            mp8 mp8Var5 = this.g;
            mp8 mp8Var6 = new mp8(mp8Var5.a, mp8Var5.b, 1.0d);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(new zw1(this, mp8Var6, e21Var, max2));
            this.x.addListener(new hw5(this, mp8Var6, max2, e21Var, z, fj9Var));
            this.x.setDuration(450L);
            this.x.setInterpolator(f73.h);
            this.x.start();
            if (z) {
                gy0.h.a();
            }
        }
    }

    public final void b(w98 w98Var) {
        lj9 lj9Var = this.a;
        int currentColor = lj9Var.getCurrentColor();
        float currentWeight = lj9Var.getCurrentWeight();
        e21 currentBrush = lj9Var.getCurrentBrush();
        w98Var.c = currentColor;
        w98Var.d = currentWeight;
        w98Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        w98Var.a = this.i;
        y58 painting = lj9Var.getPainting();
        boolean z = this.f;
        gw5 gw5Var = new gw5(this, w98Var, (byte) 0);
        boolean z2 = false;
        if (painting.L == null) {
            painting.f.f(new o47(painting, w98Var, z, z2, gw5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        mp8[] mp8VarArr = this.m;
        if (i <= 2) {
            mp8[] mp8VarArr2 = new mp8[i];
            System.arraycopy(mp8VarArr, 0, mp8VarArr2, 0, i);
            b(new w98(mp8VarArr2));
            return;
        }
        Vector vector = new Vector();
        mp8 mp8Var = mp8VarArr[0];
        mp8 mp8Var2 = mp8VarArr[1];
        mp8 mp8Var3 = mp8VarArr[2];
        if (mp8Var3 == null || mp8Var2 == null || mp8Var == null) {
            return;
        }
        mp8 b = mp8Var2.b(mp8Var);
        mp8 b2 = mp8Var3.b(mp8Var2);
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
            double d5 = (b2.a * d2) + (mp8Var2.a * 2.0d * d4 * d) + (b.a * d3);
            double d6 = (b2.b * d2) + (mp8Var2.b * 2.0d * d4 * d) + (b.b * d3);
            double U1 = ((((b2.c * d2) + ((mp8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * bm.U1(f, 1.0f, c4f.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
            mp8 mp8Var4 = new mp8(d5, d6, U1);
            if (this.c) {
                mp8Var4.d = true;
                this.c = false;
            }
            vector.add(mp8Var4);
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
        mp8[] mp8VarArr3 = new mp8[vector.size()];
        vector.toArray(mp8VarArr3);
        b(new w98(mp8VarArr3));
        System.arraycopy(mp8VarArr, 1, mp8VarArr, 0, 2);
        if (z) {
            this.n = 0;
        } else {
            this.n = 2;
        }
    }
}
