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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jt5 {
    public static final t43 B = new t43(0.0d, 0.5d, 0.0d, 1.0d);
    public c21 A;
    public final cf9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public fm8 g;
    public fm8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final pga s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final fm8[] m = new fm8[3];
    public final float[] u = new float[2];
    public final gt5 y = new gt5(this, (byte) 1);

    /* JADX WARN: Type inference failed for: r3v6, types: [lga] */
    public jt5(cf9 cf9Var) {
        final byte b = 1;
        this.a = cf9Var;
        Context context = cf9Var.getContext();
        ol3 ol3Var = new ol3(this, (byte) 20);
        final pga pgaVar = new pga();
        pgaVar.b = new ArrayList();
        pgaVar.c = new ArrayList();
        pgaVar.i = null;
        final byte b2 = 0;
        pgaVar.j = new AtomicBoolean(false);
        pgaVar.k = new AtomicBoolean(false);
        pgaVar.l = new Runnable() { // from class: lga
            /* JADX WARN: Removed duplicated region for block: B:135:0x042d  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                kga kgaVar;
                int e;
                int i;
                long j;
                String string;
                String[] split;
                int i2;
                switch (b2) {
                    case 0:
                        pga pgaVar2 = pgaVar;
                        if (pgaVar2.j.get()) {
                            return;
                        }
                        pgaVar2.k.set(false);
                        pgaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (pgaVar2) {
                            if (pgaVar2.b.size() < 8) {
                                pgaVar2.j.set(false);
                            } else {
                                ArrayList f = pga.f(pgaVar2.b);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add((nga) f.get(0));
                                double d = 0.0d;
                                for (int i3 = 1; i3 < f.size(); i3++) {
                                    nga ngaVar = (nga) f.get(i3 - 1);
                                    nga ngaVar2 = (nga) f.get(i3);
                                    ngaVar.getClass();
                                    d += ngaVar.a(ngaVar2.a, ngaVar2.b);
                                }
                                double d2 = d / 47.0d;
                                int i4 = 1;
                                double d3 = 0.0d;
                                while (i4 < f.size()) {
                                    int i5 = i4 - 1;
                                    nga ngaVar3 = (nga) f.get(i5);
                                    nga ngaVar4 = (nga) f.get(i4);
                                    ngaVar3.getClass();
                                    int i6 = i4;
                                    double a = ngaVar3.a(ngaVar4.a, ngaVar4.b);
                                    double d4 = d3 + a;
                                    if (d4 >= d2) {
                                        double d5 = (d2 - d3) / a;
                                        i = i6;
                                        j = currentTimeMillis;
                                        nga ngaVar5 = new nga(((((nga) f.get(i)).a - ((nga) f.get(i5)).a) * d5) + ((nga) f.get(i5)).a, ((((nga) f.get(i)).b - ((nga) f.get(i5)).b) * d5) + ((nga) f.get(i5)).b);
                                        arrayList.add(ngaVar5);
                                        f.add(i, ngaVar5);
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
                                    arrayList.add((nga) c50.g(1, f));
                                }
                                ArrayList f2 = pga.f(arrayList);
                                nga b3 = pga.b(f2);
                                double atan2 = Math.atan2(b3.b - ((nga) f2.get(0)).b, b3.a - ((nga) f2.get(0)).a);
                                nga b4 = pga.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i7 = 0;
                                while (i7 < f2.size()) {
                                    nga ngaVar6 = (nga) f2.get(i7);
                                    double d6 = ngaVar6.a;
                                    double d7 = b4.a;
                                    double d8 = d6 - d7;
                                    double d9 = sin;
                                    double d10 = ngaVar6.b;
                                    double d11 = b4.b;
                                    double d12 = d10 - d11;
                                    ngaVar6.b = (d12 * cos) + (d8 * d9) + d11;
                                    ngaVar6.a = ((d8 * cos) - (d12 * d9)) + d7;
                                    i7++;
                                    sin = d9;
                                }
                                nga b5 = pga.b(f2);
                                double d13 = -b5.a;
                                double d14 = -b5.b;
                                for (int i8 = 0; i8 < f2.size(); i8++) {
                                    nga ngaVar7 = (nga) f2.get(i8);
                                    ngaVar7.a += d13;
                                    ngaVar7.b += d14;
                                }
                                f36 a2 = pga.a(f2);
                                double d15 = a2.d - a2.b;
                                double d16 = a2.e - a2.c;
                                for (int i9 = 0; i9 < f2.size(); i9++) {
                                    nga ngaVar8 = (nga) f2.get(i9);
                                    ngaVar8.a = (250.0d / d15) * ngaVar8.a;
                                    ngaVar8.b = (250.0d / d16) * ngaVar8.b;
                                }
                                nga b6 = pga.b(f2);
                                double d17 = Double.MAX_VALUE;
                                int i10 = 0;
                                int i11 = -1;
                                int i12 = -1;
                                while (i10 < pgaVar2.c.size()) {
                                    ArrayList arrayList2 = ((oga) pgaVar2.c.get(i10)).b;
                                    double d18 = -1.5707963267948966d;
                                    double d19 = 1.5707963267948966d;
                                    int i13 = i10;
                                    double d20 = d17;
                                    double d21 = pga.d(f2, b6, arrayList2, -0.37081471193057003d);
                                    double d22 = pga.d(f2, b6, arrayList2, 0.37081471193057003d);
                                    double d23 = 0.37081471193057003d;
                                    double d24 = -0.37081471193057003d;
                                    while (Math.abs(d19 - d18) > 0.06981317007977318d) {
                                        if (d21 < d22) {
                                            double d25 = (0.3819660112501051d * d23) + (0.6180339887498949d * d18);
                                            double d26 = pga.d(f2, b6, arrayList2, d25);
                                            d19 = d23;
                                            d23 = d24;
                                            d24 = d25;
                                            d22 = d21;
                                            d21 = d26;
                                        } else {
                                            double d27 = (0.6180339887498949d * d19) + (0.3819660112501051d * d24);
                                            double d28 = pga.d(f2, b6, arrayList2, d27);
                                            d18 = d24;
                                            d24 = d23;
                                            d23 = d27;
                                            d21 = d22;
                                            d22 = d28;
                                        }
                                    }
                                    double min = Math.min(d21, d22);
                                    if (min < d20) {
                                        i11 = ((oga) pgaVar2.c.get(i13)).a;
                                        d17 = min;
                                        i12 = i13;
                                    } else {
                                        d17 = d20;
                                    }
                                    i10 = i13 + 1;
                                }
                                int i14 = 1.0d - (d17 / pga.n) < 0.8d ? -1 : i11;
                                if (i14 >= 0 && i14 < b21.c.size() && arrayList.size() >= 1) {
                                    kga kgaVar2 = new kga(b21.o(i14));
                                    if (i14 == 4) {
                                        int e2 = pga.e(0, arrayList);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            nga ngaVar9 = (nga) arrayList.get(e2);
                                            nga ngaVar10 = (nga) arrayList.get(e2 / 2);
                                            nga ngaVar11 = (nga) arrayList.get(0);
                                            kgaVar2.b = (float) ngaVar9.a;
                                            kgaVar2.c = (float) ngaVar9.b;
                                            kgaVar2.i = (float) ngaVar10.a;
                                            kgaVar2.j = (float) ngaVar10.b;
                                            kgaVar2.d = (float) ngaVar11.a;
                                            kgaVar2.e = (float) ngaVar11.b;
                                            kgaVar2.k = 16.0f;
                                        }
                                    } else {
                                        nga b7 = pga.b(arrayList);
                                        kgaVar2.b = (float) b7.a;
                                        kgaVar2.c = (float) b7.b;
                                        f36 a3 = pga.a(arrayList);
                                        kgaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        kgaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i14 == 2 && (e = pga.e(1, arrayList)) > 0) {
                                            nga ngaVar12 = (nga) arrayList.get(e);
                                            kgaVar2.h = (float) Math.atan2(ngaVar12.b - kgaVar2.c, ngaVar12.a - kgaVar2.b);
                                        }
                                    }
                                    kgaVar = kgaVar2;
                                    if (n21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(kgaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(kgaVar != null ? " (template#" + i12 + " shape#" + i14 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    pm.h3(new mga((Object) pgaVar2, (Object) kgaVar, i12, (Object) f2, (byte) 0));
                                    pgaVar2.j.set(false);
                                }
                                kgaVar = null;
                                if (n21.a) {
                                }
                                pm.h3(new mga((Object) pgaVar2, (Object) kgaVar, i12, (Object) f2, (byte) 0));
                                pgaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        pga pgaVar3 = pgaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                oga ogaVar = new oga();
                                ogaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (pgaVar3.h && (string = pgaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size = pgaVar3.c.size();
                                        for (i2 = 0; i2 < split.length; i2++) {
                                            oga ogaVar2 = new oga();
                                            String[] split2 = split[i2].split(",");
                                            if (split2.length > 1) {
                                                ogaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i15 = 1; i15 < split2.length; i15 += 2) {
                                                    ogaVar2.b.add(new nga(Double.parseDouble(split2[i15]), Double.parseDouble(split2[i15 + 1])));
                                                }
                                                ogaVar2.c = pgaVar3.g.getInt("score" + (size + i2), 0);
                                                pgaVar3.c.add(ogaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i16 = 0; i16 < read; i16++) {
                                    ogaVar.b.add(new nga((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                ogaVar.c = pgaVar3.g.getInt("score" + pgaVar3.c.size(), 0);
                                pgaVar3.c.add(ogaVar);
                            }
                            if (pgaVar3.h) {
                                split = string.split("\\|");
                                int size2 = pgaVar3.c.size();
                                while (i2 < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            qe4.g(e3, true);
                            return;
                        }
                }
            }
        };
        pgaVar.f = context;
        pgaVar.e = ol3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        pgaVar.g = sharedPreferences;
        pgaVar.h = sharedPreferences.getBoolean("learning", false);
        pgaVar.a = sharedPreferences.getInt("scoreall", 0);
        pga.m.postRunnable(new Runnable() { // from class: lga
            /* JADX WARN: Removed duplicated region for block: B:135:0x042d  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                kga kgaVar;
                int e;
                int i;
                long j;
                String string;
                String[] split;
                int i2;
                switch (b) {
                    case 0:
                        pga pgaVar2 = pgaVar;
                        if (pgaVar2.j.get()) {
                            return;
                        }
                        pgaVar2.k.set(false);
                        pgaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (pgaVar2) {
                            if (pgaVar2.b.size() < 8) {
                                pgaVar2.j.set(false);
                            } else {
                                ArrayList f = pga.f(pgaVar2.b);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add((nga) f.get(0));
                                double d = 0.0d;
                                for (int i3 = 1; i3 < f.size(); i3++) {
                                    nga ngaVar = (nga) f.get(i3 - 1);
                                    nga ngaVar2 = (nga) f.get(i3);
                                    ngaVar.getClass();
                                    d += ngaVar.a(ngaVar2.a, ngaVar2.b);
                                }
                                double d2 = d / 47.0d;
                                int i4 = 1;
                                double d3 = 0.0d;
                                while (i4 < f.size()) {
                                    int i5 = i4 - 1;
                                    nga ngaVar3 = (nga) f.get(i5);
                                    nga ngaVar4 = (nga) f.get(i4);
                                    ngaVar3.getClass();
                                    int i6 = i4;
                                    double a = ngaVar3.a(ngaVar4.a, ngaVar4.b);
                                    double d4 = d3 + a;
                                    if (d4 >= d2) {
                                        double d5 = (d2 - d3) / a;
                                        i = i6;
                                        j = currentTimeMillis;
                                        nga ngaVar5 = new nga(((((nga) f.get(i)).a - ((nga) f.get(i5)).a) * d5) + ((nga) f.get(i5)).a, ((((nga) f.get(i)).b - ((nga) f.get(i5)).b) * d5) + ((nga) f.get(i5)).b);
                                        arrayList.add(ngaVar5);
                                        f.add(i, ngaVar5);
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
                                    arrayList.add((nga) c50.g(1, f));
                                }
                                ArrayList f2 = pga.f(arrayList);
                                nga b3 = pga.b(f2);
                                double atan2 = Math.atan2(b3.b - ((nga) f2.get(0)).b, b3.a - ((nga) f2.get(0)).a);
                                nga b4 = pga.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i7 = 0;
                                while (i7 < f2.size()) {
                                    nga ngaVar6 = (nga) f2.get(i7);
                                    double d6 = ngaVar6.a;
                                    double d7 = b4.a;
                                    double d8 = d6 - d7;
                                    double d9 = sin;
                                    double d10 = ngaVar6.b;
                                    double d11 = b4.b;
                                    double d12 = d10 - d11;
                                    ngaVar6.b = (d12 * cos) + (d8 * d9) + d11;
                                    ngaVar6.a = ((d8 * cos) - (d12 * d9)) + d7;
                                    i7++;
                                    sin = d9;
                                }
                                nga b5 = pga.b(f2);
                                double d13 = -b5.a;
                                double d14 = -b5.b;
                                for (int i8 = 0; i8 < f2.size(); i8++) {
                                    nga ngaVar7 = (nga) f2.get(i8);
                                    ngaVar7.a += d13;
                                    ngaVar7.b += d14;
                                }
                                f36 a2 = pga.a(f2);
                                double d15 = a2.d - a2.b;
                                double d16 = a2.e - a2.c;
                                for (int i9 = 0; i9 < f2.size(); i9++) {
                                    nga ngaVar8 = (nga) f2.get(i9);
                                    ngaVar8.a = (250.0d / d15) * ngaVar8.a;
                                    ngaVar8.b = (250.0d / d16) * ngaVar8.b;
                                }
                                nga b6 = pga.b(f2);
                                double d17 = Double.MAX_VALUE;
                                int i10 = 0;
                                int i11 = -1;
                                int i12 = -1;
                                while (i10 < pgaVar2.c.size()) {
                                    ArrayList arrayList2 = ((oga) pgaVar2.c.get(i10)).b;
                                    double d18 = -1.5707963267948966d;
                                    double d19 = 1.5707963267948966d;
                                    int i13 = i10;
                                    double d20 = d17;
                                    double d21 = pga.d(f2, b6, arrayList2, -0.37081471193057003d);
                                    double d22 = pga.d(f2, b6, arrayList2, 0.37081471193057003d);
                                    double d23 = 0.37081471193057003d;
                                    double d24 = -0.37081471193057003d;
                                    while (Math.abs(d19 - d18) > 0.06981317007977318d) {
                                        if (d21 < d22) {
                                            double d25 = (0.3819660112501051d * d23) + (0.6180339887498949d * d18);
                                            double d26 = pga.d(f2, b6, arrayList2, d25);
                                            d19 = d23;
                                            d23 = d24;
                                            d24 = d25;
                                            d22 = d21;
                                            d21 = d26;
                                        } else {
                                            double d27 = (0.6180339887498949d * d19) + (0.3819660112501051d * d24);
                                            double d28 = pga.d(f2, b6, arrayList2, d27);
                                            d18 = d24;
                                            d24 = d23;
                                            d23 = d27;
                                            d21 = d22;
                                            d22 = d28;
                                        }
                                    }
                                    double min = Math.min(d21, d22);
                                    if (min < d20) {
                                        i11 = ((oga) pgaVar2.c.get(i13)).a;
                                        d17 = min;
                                        i12 = i13;
                                    } else {
                                        d17 = d20;
                                    }
                                    i10 = i13 + 1;
                                }
                                int i14 = 1.0d - (d17 / pga.n) < 0.8d ? -1 : i11;
                                if (i14 >= 0 && i14 < b21.c.size() && arrayList.size() >= 1) {
                                    kga kgaVar2 = new kga(b21.o(i14));
                                    if (i14 == 4) {
                                        int e2 = pga.e(0, arrayList);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            nga ngaVar9 = (nga) arrayList.get(e2);
                                            nga ngaVar10 = (nga) arrayList.get(e2 / 2);
                                            nga ngaVar11 = (nga) arrayList.get(0);
                                            kgaVar2.b = (float) ngaVar9.a;
                                            kgaVar2.c = (float) ngaVar9.b;
                                            kgaVar2.i = (float) ngaVar10.a;
                                            kgaVar2.j = (float) ngaVar10.b;
                                            kgaVar2.d = (float) ngaVar11.a;
                                            kgaVar2.e = (float) ngaVar11.b;
                                            kgaVar2.k = 16.0f;
                                        }
                                    } else {
                                        nga b7 = pga.b(arrayList);
                                        kgaVar2.b = (float) b7.a;
                                        kgaVar2.c = (float) b7.b;
                                        f36 a3 = pga.a(arrayList);
                                        kgaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        kgaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i14 == 2 && (e = pga.e(1, arrayList)) > 0) {
                                            nga ngaVar12 = (nga) arrayList.get(e);
                                            kgaVar2.h = (float) Math.atan2(ngaVar12.b - kgaVar2.c, ngaVar12.a - kgaVar2.b);
                                        }
                                    }
                                    kgaVar = kgaVar2;
                                    if (n21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(kgaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(kgaVar != null ? " (template#" + i12 + " shape#" + i14 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    pm.h3(new mga((Object) pgaVar2, (Object) kgaVar, i12, (Object) f2, (byte) 0));
                                    pgaVar2.j.set(false);
                                }
                                kgaVar = null;
                                if (n21.a) {
                                }
                                pm.h3(new mga((Object) pgaVar2, (Object) kgaVar, i12, (Object) f2, (byte) 0));
                                pgaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        pga pgaVar3 = pgaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                oga ogaVar = new oga();
                                ogaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (pgaVar3.h && (string = pgaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size2 = pgaVar3.c.size();
                                        for (i2 = 0; i2 < split.length; i2++) {
                                            oga ogaVar2 = new oga();
                                            String[] split2 = split[i2].split(",");
                                            if (split2.length > 1) {
                                                ogaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i15 = 1; i15 < split2.length; i15 += 2) {
                                                    ogaVar2.b.add(new nga(Double.parseDouble(split2[i15]), Double.parseDouble(split2[i15 + 1])));
                                                }
                                                ogaVar2.c = pgaVar3.g.getInt("score" + (size2 + i2), 0);
                                                pgaVar3.c.add(ogaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i16 = 0; i16 < read; i16++) {
                                    ogaVar.b.add(new nga((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                ogaVar.c = pgaVar3.g.getInt("score" + pgaVar3.c.size(), 0);
                                pgaVar3.c.add(ogaVar);
                            }
                            if (pgaVar3.h) {
                                split = string.split("\\|");
                                int size22 = pgaVar3.c.size();
                                while (i2 < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            qe4.g(e3, true);
                            return;
                        }
                }
            }
        });
        this.s = pgaVar;
    }

    public final void a(y11 y11Var, boolean z, we9 we9Var) {
        bf9 bf9Var;
        if (this.l) {
            cf9 cf9Var = this.a;
            if (cf9Var.getPainting().G || this.g == null) {
                return;
            }
            c21 currentBrush = y11Var == null ? cf9Var.getCurrentBrush() : y11Var;
            if ((currentBrush instanceof x11) || (currentBrush instanceof z11)) {
                currentBrush = new a21();
            }
            c21 c21Var = currentBrush;
            this.l = false;
            if (c21Var instanceof y11) {
                cf9Var.getPainting().E = false;
            }
            q38 painting = cf9Var.getPainting();
            painting.f.f(new n38(painting, (byte) 1));
            this.n = 0;
            this.o = 0;
            this.j = false;
            this.b = false;
            if (z && (bf9Var = cf9Var.a) != null) {
                bf9Var.C1();
            }
            xpa xpaVar = cf9Var.getPainting().g;
            fm8 fm8Var = this.g;
            float a = n3i.a((float) fm8Var.a, (float) fm8Var.b, 0.0f, 0.0f);
            fm8 fm8Var2 = this.g;
            float max = Math.max(a, n3i.a((float) fm8Var2.a, (float) fm8Var2.b, xpaVar.a, 0.0f));
            fm8 fm8Var3 = this.g;
            float a2 = n3i.a((float) fm8Var3.a, (float) fm8Var3.b, 0.0f, xpaVar.b);
            fm8 fm8Var4 = this.g;
            float max2 = Math.max(max, Math.max(a2, n3i.a((float) fm8Var4.a, (float) fm8Var4.b, xpaVar.a, xpaVar.b))) / 0.84f;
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
            fm8 fm8Var5 = this.g;
            fm8 fm8Var6 = new fm8(fm8Var5.a, fm8Var5.b, 1.0d);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(new sv1(this, fm8Var6, c21Var, max2));
            this.x.addListener(new it5(this, fm8Var6, max2, c21Var, z, we9Var));
            this.x.setDuration(450L);
            this.x.setInterpolator(t43.h);
            this.x.start();
            if (z) {
                dy0.h.a();
            }
        }
    }

    public final void b(e78 e78Var) {
        cf9 cf9Var = this.a;
        int currentColor = cf9Var.getCurrentColor();
        float currentWeight = cf9Var.getCurrentWeight();
        c21 currentBrush = cf9Var.getCurrentBrush();
        e78Var.c = currentColor;
        e78Var.d = currentWeight;
        e78Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        e78Var.a = this.i;
        q38 painting = cf9Var.getPainting();
        boolean z = this.f;
        ht5 ht5Var = new ht5(this, e78Var, (byte) 0);
        boolean z2 = false;
        if (painting.L == null) {
            painting.f.f(new d27(painting, e78Var, z, z2, ht5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        fm8[] fm8VarArr = this.m;
        if (i <= 2) {
            fm8[] fm8VarArr2 = new fm8[i];
            System.arraycopy(fm8VarArr, 0, fm8VarArr2, 0, i);
            b(new e78(fm8VarArr2));
            return;
        }
        Vector vector = new Vector();
        fm8 fm8Var = fm8VarArr[0];
        fm8 fm8Var2 = fm8VarArr[1];
        fm8 fm8Var3 = fm8VarArr[2];
        if (fm8Var3 == null || fm8Var2 == null || fm8Var == null) {
            return;
        }
        fm8 b = fm8Var2.b(fm8Var);
        fm8 b2 = fm8Var3.b(fm8Var2);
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
            double d5 = (b2.a * d2) + (fm8Var2.a * 2.0d * d4 * d) + (b.a * d3);
            double d6 = (b2.b * d2) + (fm8Var2.b * 2.0d * d4 * d) + (b.b * d3);
            double V1 = ((((b2.c * d2) + ((fm8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * pm.V1(f, 1.0f, o3i.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
            fm8 fm8Var4 = new fm8(d5, d6, V1);
            if (this.c) {
                fm8Var4.d = true;
                this.c = false;
            }
            vector.add(fm8Var4);
            this.p += V1;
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
        fm8[] fm8VarArr3 = new fm8[vector.size()];
        vector.toArray(fm8VarArr3);
        b(new e78(fm8VarArr3));
        System.arraycopy(fm8VarArr, 1, fm8VarArr, 0, 2);
        if (z) {
            this.n = 0;
        } else {
            this.n = 2;
        }
    }
}
