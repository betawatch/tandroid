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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ut5 {
    public static final j63 B = new j63(0.0d, 0.5d, 0.0d, 1.0d);
    public t11 A;
    public final yf9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public am8 g;
    public am8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final kia s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final am8[] m = new am8[3];
    public final float[] u = new float[2];
    public final rt5 y = new rt5(this, (byte) 1);

    /* JADX WARN: Type inference failed for: r3v6, types: [hia] */
    public ut5(yf9 yf9Var) {
        final byte b = 1;
        this.a = yf9Var;
        Context context = yf9Var.getContext();
        wl3 wl3Var = new wl3(this, (byte) 19);
        final kia kiaVar = new kia();
        kiaVar.b = new ArrayList();
        kiaVar.c = new ArrayList();
        kiaVar.i = null;
        final byte b2 = 0;
        kiaVar.j = new AtomicBoolean(false);
        kiaVar.k = new AtomicBoolean(false);
        kiaVar.l = new Runnable() { // from class: hia
            /* JADX WARN: Removed duplicated region for block: B:133:0x042c  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                gia giaVar;
                int e;
                double d;
                long j;
                ArrayList arrayList;
                String string;
                String[] split;
                int i;
                switch (b2) {
                    case 0:
                        kia kiaVar2 = kiaVar;
                        if (kiaVar2.j.get()) {
                            return;
                        }
                        kiaVar2.k.set(false);
                        kiaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (kiaVar2) {
                            if (kiaVar2.b.size() < 8) {
                                kiaVar2.j.set(false);
                            } else {
                                ArrayList f = kia.f(kiaVar2.b);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add((iia) f.get(0));
                                double d2 = 0.0d;
                                for (int i2 = 1; i2 < f.size(); i2++) {
                                    iia iiaVar = (iia) f.get(i2 - 1);
                                    iia iiaVar2 = (iia) f.get(i2);
                                    iiaVar.getClass();
                                    d2 += iiaVar.a(iiaVar2.a, iiaVar2.b);
                                }
                                double d3 = d2 / 47.0d;
                                int i3 = 1;
                                double d4 = 0.0d;
                                while (i3 < f.size()) {
                                    int i4 = i3 - 1;
                                    iia iiaVar3 = (iia) f.get(i4);
                                    iia iiaVar4 = (iia) f.get(i3);
                                    iiaVar3.getClass();
                                    ArrayList arrayList3 = arrayList2;
                                    double a = iiaVar3.a(iiaVar4.a, iiaVar4.b);
                                    double d5 = d4 + a;
                                    if (d5 >= d3) {
                                        double d6 = (d3 - d4) / a;
                                        j = currentTimeMillis;
                                        iia iiaVar5 = new iia(((((iia) f.get(i3)).a - ((iia) f.get(i4)).a) * d6) + ((iia) f.get(i4)).a, ((((iia) f.get(i3)).b - ((iia) f.get(i4)).b) * d6) + ((iia) f.get(i4)).b);
                                        arrayList = arrayList3;
                                        arrayList.add(iiaVar5);
                                        f.add(i3, iiaVar5);
                                        d4 = 0.0d;
                                    } else {
                                        j = currentTimeMillis;
                                        arrayList = arrayList3;
                                        d4 = d5;
                                    }
                                    i3++;
                                    arrayList2 = arrayList;
                                    currentTimeMillis = j;
                                }
                                long j2 = currentTimeMillis;
                                ArrayList arrayList4 = arrayList2;
                                if (arrayList4.size() == 47) {
                                    arrayList4.add((iia) z00.g(1, f));
                                }
                                ArrayList f2 = kia.f(arrayList4);
                                iia b3 = kia.b(f2);
                                double atan2 = Math.atan2(b3.b - ((iia) f2.get(0)).b, b3.a - ((iia) f2.get(0)).a);
                                iia b4 = kia.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i5 = 0;
                                while (i5 < f2.size()) {
                                    iia iiaVar6 = (iia) f2.get(i5);
                                    double d7 = iiaVar6.a;
                                    double d8 = b4.a;
                                    double d9 = d7 - d8;
                                    double d10 = sin;
                                    double d11 = iiaVar6.b;
                                    double d12 = b4.b;
                                    double d13 = d11 - d12;
                                    iiaVar6.b = (d13 * cos) + (d9 * d10) + d12;
                                    iiaVar6.a = ((d9 * cos) - (d13 * d10)) + d8;
                                    i5++;
                                    sin = d10;
                                }
                                iia b5 = kia.b(f2);
                                double d14 = -b5.a;
                                double d15 = -b5.b;
                                for (int i6 = 0; i6 < f2.size(); i6++) {
                                    iia iiaVar7 = (iia) f2.get(i6);
                                    iiaVar7.a += d14;
                                    iiaVar7.b += d15;
                                }
                                l36 a2 = kia.a(f2);
                                double d16 = a2.d - a2.b;
                                double d17 = a2.e - a2.c;
                                for (int i7 = 0; i7 < f2.size(); i7++) {
                                    iia iiaVar8 = (iia) f2.get(i7);
                                    iiaVar8.a = (250.0d / d16) * iiaVar8.a;
                                    iiaVar8.b = (250.0d / d17) * iiaVar8.b;
                                }
                                iia b6 = kia.b(f2);
                                double d18 = Double.MAX_VALUE;
                                int i8 = -1;
                                int i9 = -1;
                                for (int i10 = 0; i10 < kiaVar2.c.size(); i10++) {
                                    ArrayList arrayList5 = ((jia) kiaVar2.c.get(i10)).b;
                                    double d19 = -0.37081471193057003d;
                                    double d20 = kia.d(f2, b6, arrayList5, -0.37081471193057003d);
                                    double d21 = d18;
                                    double d22 = -1.5707963267948966d;
                                    double d23 = 1.5707963267948966d;
                                    double d24 = 0.37081471193057003d;
                                    double d25 = kia.d(f2, b6, arrayList5, 0.37081471193057003d);
                                    while (Math.abs(d23 - d22) > 0.06981317007977318d) {
                                        if (d20 < d25) {
                                            double d26 = (0.3819660112501051d * d24) + (0.6180339887498949d * d22);
                                            double d27 = kia.d(f2, b6, arrayList5, d26);
                                            d = d19;
                                            d19 = d26;
                                            d25 = d20;
                                            d20 = d27;
                                            d23 = d24;
                                        } else {
                                            double d28 = (0.6180339887498949d * d23) + (0.3819660112501051d * d19);
                                            double d29 = kia.d(f2, b6, arrayList5, d28);
                                            d = d28;
                                            d20 = d25;
                                            d25 = d29;
                                            d22 = d19;
                                            d19 = d24;
                                        }
                                        d24 = d;
                                    }
                                    double min = Math.min(d20, d25);
                                    if (min < d21) {
                                        i8 = ((jia) kiaVar2.c.get(i10)).a;
                                        d18 = min;
                                        i9 = i10;
                                    } else {
                                        d18 = d21;
                                    }
                                }
                                int i11 = 1.0d - (d18 / kia.n) < 0.8d ? -1 : i8;
                                if (i11 >= 0 && i11 < s11.c.size() && arrayList4.size() >= 1) {
                                    gia giaVar2 = new gia(s11.o(i11));
                                    if (i11 == 4) {
                                        int e2 = kia.e(0, arrayList4);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            iia iiaVar9 = (iia) arrayList4.get(e2);
                                            iia iiaVar10 = (iia) arrayList4.get(e2 / 2);
                                            iia iiaVar11 = (iia) arrayList4.get(0);
                                            giaVar2.b = (float) iiaVar9.a;
                                            giaVar2.c = (float) iiaVar9.b;
                                            giaVar2.i = (float) iiaVar10.a;
                                            giaVar2.j = (float) iiaVar10.b;
                                            giaVar2.d = (float) iiaVar11.a;
                                            giaVar2.e = (float) iiaVar11.b;
                                            giaVar2.k = 16.0f;
                                        }
                                    } else {
                                        iia b7 = kia.b(arrayList4);
                                        giaVar2.b = (float) b7.a;
                                        giaVar2.c = (float) b7.b;
                                        l36 a3 = kia.a(arrayList4);
                                        giaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        giaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i11 == 2 && (e = kia.e(1, arrayList4)) > 0) {
                                            iia iiaVar12 = (iia) arrayList4.get(e);
                                            giaVar2.h = (float) Math.atan2(iiaVar12.b - giaVar2.c, iiaVar12.a - giaVar2.b);
                                        }
                                    }
                                    giaVar = giaVar2;
                                    if (d21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(giaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(giaVar != null ? " (template#" + i9 + " shape#" + i11 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    ol.d3(new u76(kiaVar2, giaVar, i9, f2));
                                    kiaVar2.j.set(false);
                                }
                                giaVar = null;
                                if (d21.a) {
                                }
                                ol.d3(new u76(kiaVar2, giaVar, i9, f2));
                                kiaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        kia kiaVar3 = kiaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                jia jiaVar = new jia();
                                jiaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (kiaVar3.h && (string = kiaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size = kiaVar3.c.size();
                                        for (i = 0; i < split.length; i++) {
                                            jia jiaVar2 = new jia();
                                            String[] split2 = split[i].split(",");
                                            if (split2.length > 1) {
                                                jiaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i12 = 1; i12 < split2.length; i12 += 2) {
                                                    jiaVar2.b.add(new iia(Double.parseDouble(split2[i12]), Double.parseDouble(split2[i12 + 1])));
                                                }
                                                jiaVar2.c = kiaVar3.g.getInt("score" + (size + i), 0);
                                                kiaVar3.c.add(jiaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i13 = 0; i13 < read; i13++) {
                                    jiaVar.b.add(new iia((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                jiaVar.c = kiaVar3.g.getInt("score" + kiaVar3.c.size(), 0);
                                kiaVar3.c.add(jiaVar);
                            }
                            if (kiaVar3.h) {
                                split = string.split("\\|");
                                int size2 = kiaVar3.c.size();
                                while (i < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            ue4.g(e3, true);
                            return;
                        }
                }
            }
        };
        kiaVar.f = context;
        kiaVar.e = wl3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        kiaVar.g = sharedPreferences;
        kiaVar.h = sharedPreferences.getBoolean("learning", false);
        kiaVar.a = sharedPreferences.getInt("scoreall", 0);
        kia.m.postRunnable(new Runnable() { // from class: hia
            /* JADX WARN: Removed duplicated region for block: B:133:0x042c  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                gia giaVar;
                int e;
                double d;
                long j;
                ArrayList arrayList;
                String string;
                String[] split;
                int i;
                switch (b) {
                    case 0:
                        kia kiaVar2 = kiaVar;
                        if (kiaVar2.j.get()) {
                            return;
                        }
                        kiaVar2.k.set(false);
                        kiaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (kiaVar2) {
                            if (kiaVar2.b.size() < 8) {
                                kiaVar2.j.set(false);
                            } else {
                                ArrayList f = kia.f(kiaVar2.b);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add((iia) f.get(0));
                                double d2 = 0.0d;
                                for (int i2 = 1; i2 < f.size(); i2++) {
                                    iia iiaVar = (iia) f.get(i2 - 1);
                                    iia iiaVar2 = (iia) f.get(i2);
                                    iiaVar.getClass();
                                    d2 += iiaVar.a(iiaVar2.a, iiaVar2.b);
                                }
                                double d3 = d2 / 47.0d;
                                int i3 = 1;
                                double d4 = 0.0d;
                                while (i3 < f.size()) {
                                    int i4 = i3 - 1;
                                    iia iiaVar3 = (iia) f.get(i4);
                                    iia iiaVar4 = (iia) f.get(i3);
                                    iiaVar3.getClass();
                                    ArrayList arrayList3 = arrayList2;
                                    double a = iiaVar3.a(iiaVar4.a, iiaVar4.b);
                                    double d5 = d4 + a;
                                    if (d5 >= d3) {
                                        double d6 = (d3 - d4) / a;
                                        j = currentTimeMillis;
                                        iia iiaVar5 = new iia(((((iia) f.get(i3)).a - ((iia) f.get(i4)).a) * d6) + ((iia) f.get(i4)).a, ((((iia) f.get(i3)).b - ((iia) f.get(i4)).b) * d6) + ((iia) f.get(i4)).b);
                                        arrayList = arrayList3;
                                        arrayList.add(iiaVar5);
                                        f.add(i3, iiaVar5);
                                        d4 = 0.0d;
                                    } else {
                                        j = currentTimeMillis;
                                        arrayList = arrayList3;
                                        d4 = d5;
                                    }
                                    i3++;
                                    arrayList2 = arrayList;
                                    currentTimeMillis = j;
                                }
                                long j2 = currentTimeMillis;
                                ArrayList arrayList4 = arrayList2;
                                if (arrayList4.size() == 47) {
                                    arrayList4.add((iia) z00.g(1, f));
                                }
                                ArrayList f2 = kia.f(arrayList4);
                                iia b3 = kia.b(f2);
                                double atan2 = Math.atan2(b3.b - ((iia) f2.get(0)).b, b3.a - ((iia) f2.get(0)).a);
                                iia b4 = kia.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i5 = 0;
                                while (i5 < f2.size()) {
                                    iia iiaVar6 = (iia) f2.get(i5);
                                    double d7 = iiaVar6.a;
                                    double d8 = b4.a;
                                    double d9 = d7 - d8;
                                    double d10 = sin;
                                    double d11 = iiaVar6.b;
                                    double d12 = b4.b;
                                    double d13 = d11 - d12;
                                    iiaVar6.b = (d13 * cos) + (d9 * d10) + d12;
                                    iiaVar6.a = ((d9 * cos) - (d13 * d10)) + d8;
                                    i5++;
                                    sin = d10;
                                }
                                iia b5 = kia.b(f2);
                                double d14 = -b5.a;
                                double d15 = -b5.b;
                                for (int i6 = 0; i6 < f2.size(); i6++) {
                                    iia iiaVar7 = (iia) f2.get(i6);
                                    iiaVar7.a += d14;
                                    iiaVar7.b += d15;
                                }
                                l36 a2 = kia.a(f2);
                                double d16 = a2.d - a2.b;
                                double d17 = a2.e - a2.c;
                                for (int i7 = 0; i7 < f2.size(); i7++) {
                                    iia iiaVar8 = (iia) f2.get(i7);
                                    iiaVar8.a = (250.0d / d16) * iiaVar8.a;
                                    iiaVar8.b = (250.0d / d17) * iiaVar8.b;
                                }
                                iia b6 = kia.b(f2);
                                double d18 = Double.MAX_VALUE;
                                int i8 = -1;
                                int i9 = -1;
                                for (int i10 = 0; i10 < kiaVar2.c.size(); i10++) {
                                    ArrayList arrayList5 = ((jia) kiaVar2.c.get(i10)).b;
                                    double d19 = -0.37081471193057003d;
                                    double d20 = kia.d(f2, b6, arrayList5, -0.37081471193057003d);
                                    double d21 = d18;
                                    double d22 = -1.5707963267948966d;
                                    double d23 = 1.5707963267948966d;
                                    double d24 = 0.37081471193057003d;
                                    double d25 = kia.d(f2, b6, arrayList5, 0.37081471193057003d);
                                    while (Math.abs(d23 - d22) > 0.06981317007977318d) {
                                        if (d20 < d25) {
                                            double d26 = (0.3819660112501051d * d24) + (0.6180339887498949d * d22);
                                            double d27 = kia.d(f2, b6, arrayList5, d26);
                                            d = d19;
                                            d19 = d26;
                                            d25 = d20;
                                            d20 = d27;
                                            d23 = d24;
                                        } else {
                                            double d28 = (0.6180339887498949d * d23) + (0.3819660112501051d * d19);
                                            double d29 = kia.d(f2, b6, arrayList5, d28);
                                            d = d28;
                                            d20 = d25;
                                            d25 = d29;
                                            d22 = d19;
                                            d19 = d24;
                                        }
                                        d24 = d;
                                    }
                                    double min = Math.min(d20, d25);
                                    if (min < d21) {
                                        i8 = ((jia) kiaVar2.c.get(i10)).a;
                                        d18 = min;
                                        i9 = i10;
                                    } else {
                                        d18 = d21;
                                    }
                                }
                                int i11 = 1.0d - (d18 / kia.n) < 0.8d ? -1 : i8;
                                if (i11 >= 0 && i11 < s11.c.size() && arrayList4.size() >= 1) {
                                    gia giaVar2 = new gia(s11.o(i11));
                                    if (i11 == 4) {
                                        int e2 = kia.e(0, arrayList4);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            iia iiaVar9 = (iia) arrayList4.get(e2);
                                            iia iiaVar10 = (iia) arrayList4.get(e2 / 2);
                                            iia iiaVar11 = (iia) arrayList4.get(0);
                                            giaVar2.b = (float) iiaVar9.a;
                                            giaVar2.c = (float) iiaVar9.b;
                                            giaVar2.i = (float) iiaVar10.a;
                                            giaVar2.j = (float) iiaVar10.b;
                                            giaVar2.d = (float) iiaVar11.a;
                                            giaVar2.e = (float) iiaVar11.b;
                                            giaVar2.k = 16.0f;
                                        }
                                    } else {
                                        iia b7 = kia.b(arrayList4);
                                        giaVar2.b = (float) b7.a;
                                        giaVar2.c = (float) b7.b;
                                        l36 a3 = kia.a(arrayList4);
                                        giaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        giaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i11 == 2 && (e = kia.e(1, arrayList4)) > 0) {
                                            iia iiaVar12 = (iia) arrayList4.get(e);
                                            giaVar2.h = (float) Math.atan2(iiaVar12.b - giaVar2.c, iiaVar12.a - giaVar2.b);
                                        }
                                    }
                                    giaVar = giaVar2;
                                    if (d21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(giaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(giaVar != null ? " (template#" + i9 + " shape#" + i11 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    ol.d3(new u76(kiaVar2, giaVar, i9, f2));
                                    kiaVar2.j.set(false);
                                }
                                giaVar = null;
                                if (d21.a) {
                                }
                                ol.d3(new u76(kiaVar2, giaVar, i9, f2));
                                kiaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        kia kiaVar3 = kiaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                jia jiaVar = new jia();
                                jiaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (kiaVar3.h && (string = kiaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size2 = kiaVar3.c.size();
                                        for (i = 0; i < split.length; i++) {
                                            jia jiaVar2 = new jia();
                                            String[] split2 = split[i].split(",");
                                            if (split2.length > 1) {
                                                jiaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i12 = 1; i12 < split2.length; i12 += 2) {
                                                    jiaVar2.b.add(new iia(Double.parseDouble(split2[i12]), Double.parseDouble(split2[i12 + 1])));
                                                }
                                                jiaVar2.c = kiaVar3.g.getInt("score" + (size2 + i), 0);
                                                kiaVar3.c.add(jiaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i13 = 0; i13 < read; i13++) {
                                    jiaVar.b.add(new iia((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                jiaVar.c = kiaVar3.g.getInt("score" + kiaVar3.c.size(), 0);
                                kiaVar3.c.add(jiaVar);
                            }
                            if (kiaVar3.h) {
                                split = string.split("\\|");
                                int size22 = kiaVar3.c.size();
                                while (i < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            ue4.g(e3, true);
                            return;
                        }
                }
            }
        });
        this.s = kiaVar;
    }

    public final void a(p11 p11Var, boolean z, sf9 sf9Var) {
        xf9 xf9Var;
        if (this.l) {
            yf9 yf9Var = this.a;
            if (yf9Var.getPainting().G || this.g == null) {
                return;
            }
            t11 currentBrush = p11Var == null ? yf9Var.getCurrentBrush() : p11Var;
            if ((currentBrush instanceof o11) || (currentBrush instanceof q11)) {
                currentBrush = new r11();
            }
            t11 t11Var = currentBrush;
            this.l = false;
            if (t11Var instanceof p11) {
                yf9Var.getPainting().E = false;
            }
            l28 painting = yf9Var.getPainting();
            painting.f.f(new i28(painting, (byte) 1));
            this.n = 0;
            this.o = 0;
            this.j = false;
            this.b = false;
            if (z && (xf9Var = yf9Var.a) != null) {
                xf9Var.E();
            }
            fsa fsaVar = yf9Var.getPainting().g;
            am8 am8Var = this.g;
            float a = xze.a((float) am8Var.a, (float) am8Var.b, 0.0f, 0.0f);
            am8 am8Var2 = this.g;
            float max = Math.max(a, xze.a((float) am8Var2.a, (float) am8Var2.b, fsaVar.a, 0.0f));
            am8 am8Var3 = this.g;
            float a2 = xze.a((float) am8Var3.a, (float) am8Var3.b, 0.0f, fsaVar.b);
            am8 am8Var4 = this.g;
            float max2 = Math.max(max, Math.max(a2, xze.a((float) am8Var4.a, (float) am8Var4.b, fsaVar.a, fsaVar.b))) / 0.84f;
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
            am8 am8Var5 = this.g;
            am8 am8Var6 = new am8(am8Var5.a, am8Var5.b, 1.0d);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(new tw1(this, am8Var6, t11Var, max2));
            this.x.addListener(new tt5(this, am8Var6, max2, t11Var, z, sf9Var));
            this.x.setDuration(450L);
            this.x.setInterpolator(j63.h);
            this.x.start();
            if (z) {
                vx0.h.a();
            }
        }
    }

    public final void b(i68 i68Var) {
        yf9 yf9Var = this.a;
        int currentColor = yf9Var.getCurrentColor();
        float currentWeight = yf9Var.getCurrentWeight();
        t11 currentBrush = yf9Var.getCurrentBrush();
        i68Var.c = currentColor;
        i68Var.d = currentWeight;
        i68Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        i68Var.a = this.i;
        l28 painting = yf9Var.getPainting();
        boolean z = this.f;
        st5 st5Var = new st5(this, i68Var, (byte) 0);
        boolean z2 = false;
        if (painting.L == null) {
            painting.f.f(new i27(painting, i68Var, z, z2, st5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        am8[] am8VarArr = this.m;
        if (i <= 2) {
            am8[] am8VarArr2 = new am8[i];
            System.arraycopy(am8VarArr, 0, am8VarArr2, 0, i);
            b(new i68(am8VarArr2));
            return;
        }
        Vector vector = new Vector();
        am8 am8Var = am8VarArr[0];
        am8 am8Var2 = am8VarArr[1];
        am8 am8Var3 = am8VarArr[2];
        if (am8Var3 == null || am8Var2 == null || am8Var == null) {
            return;
        }
        am8 b = am8Var2.b(am8Var);
        am8 b2 = am8Var3.b(am8Var2);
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
            double d5 = (b2.a * d2) + (am8Var2.a * 2.0d * d4 * d) + (b.a * d3);
            double d6 = (b2.b * d2) + (am8Var2.b * 2.0d * d4 * d) + (b.b * d3);
            double S1 = ((((b2.c * d2) + ((am8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * ol.S1(f, 1.0f, yze.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
            am8 am8Var4 = new am8(d5, d6, S1);
            if (this.c) {
                am8Var4.d = true;
                this.c = false;
            }
            vector.add(am8Var4);
            this.p += S1;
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
        am8[] am8VarArr3 = new am8[vector.size()];
        vector.toArray(am8VarArr3);
        b(new i68(am8VarArr3));
        System.arraycopy(am8VarArr, 1, am8VarArr, 0, 2);
        if (z) {
            this.n = 0;
        } else {
            this.n = 2;
        }
    }
}
