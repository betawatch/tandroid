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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ku5 {
    public static final n63 B = new n63(0.0d, 0.5d, 0.0d, 1.0d);
    public z11 A;
    public final ph9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public pn8 g;
    public pn8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final dka s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final pn8[] m = new pn8[3];
    public final float[] u = new float[2];
    public final hu5 y = new hu5(this, (byte) 1);

    /* JADX WARN: Type inference failed for: r3v6, types: [aka] */
    public ku5(ph9 ph9Var) {
        final byte b = 1;
        this.a = ph9Var;
        Context context = ph9Var.getContext();
        cm3 cm3Var = new cm3(this, (byte) 19);
        final dka dkaVar = new dka();
        dkaVar.b = new ArrayList();
        dkaVar.c = new ArrayList();
        dkaVar.i = null;
        final byte b2 = 0;
        dkaVar.j = new AtomicBoolean(false);
        dkaVar.k = new AtomicBoolean(false);
        dkaVar.l = new Runnable() { // from class: aka
            /* JADX WARN: Removed duplicated region for block: B:133:0x042c  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                zja zjaVar;
                int e;
                double d;
                long j;
                ArrayList arrayList;
                String string;
                String[] split;
                int i;
                switch (b2) {
                    case 0:
                        dka dkaVar2 = dkaVar;
                        if (dkaVar2.j.get()) {
                            return;
                        }
                        dkaVar2.k.set(false);
                        dkaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (dkaVar2) {
                            if (dkaVar2.b.size() < 8) {
                                dkaVar2.j.set(false);
                            } else {
                                ArrayList f = dka.f(dkaVar2.b);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add((bka) f.get(0));
                                double d2 = 0.0d;
                                for (int i2 = 1; i2 < f.size(); i2++) {
                                    bka bkaVar = (bka) f.get(i2 - 1);
                                    bka bkaVar2 = (bka) f.get(i2);
                                    bkaVar.getClass();
                                    d2 += bkaVar.a(bkaVar2.a, bkaVar2.b);
                                }
                                double d3 = d2 / 47.0d;
                                int i3 = 1;
                                double d4 = 0.0d;
                                while (i3 < f.size()) {
                                    int i4 = i3 - 1;
                                    bka bkaVar3 = (bka) f.get(i4);
                                    bka bkaVar4 = (bka) f.get(i3);
                                    bkaVar3.getClass();
                                    ArrayList arrayList3 = arrayList2;
                                    double a = bkaVar3.a(bkaVar4.a, bkaVar4.b);
                                    double d5 = d4 + a;
                                    if (d5 >= d3) {
                                        double d6 = (d3 - d4) / a;
                                        j = currentTimeMillis;
                                        bka bkaVar5 = new bka(((((bka) f.get(i3)).a - ((bka) f.get(i4)).a) * d6) + ((bka) f.get(i4)).a, ((((bka) f.get(i3)).b - ((bka) f.get(i4)).b) * d6) + ((bka) f.get(i4)).b);
                                        arrayList = arrayList3;
                                        arrayList.add(bkaVar5);
                                        f.add(i3, bkaVar5);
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
                                    arrayList4.add((bka) f10.g(1, f));
                                }
                                ArrayList f2 = dka.f(arrayList4);
                                bka b3 = dka.b(f2);
                                double atan2 = Math.atan2(b3.b - ((bka) f2.get(0)).b, b3.a - ((bka) f2.get(0)).a);
                                bka b4 = dka.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i5 = 0;
                                while (i5 < f2.size()) {
                                    bka bkaVar6 = (bka) f2.get(i5);
                                    double d7 = bkaVar6.a;
                                    double d8 = b4.a;
                                    double d9 = d7 - d8;
                                    double d10 = sin;
                                    double d11 = bkaVar6.b;
                                    double d12 = b4.b;
                                    double d13 = d11 - d12;
                                    bkaVar6.b = (d13 * cos) + (d9 * d10) + d12;
                                    bkaVar6.a = ((d9 * cos) - (d13 * d10)) + d8;
                                    i5++;
                                    sin = d10;
                                }
                                bka b5 = dka.b(f2);
                                double d14 = -b5.a;
                                double d15 = -b5.b;
                                for (int i6 = 0; i6 < f2.size(); i6++) {
                                    bka bkaVar7 = (bka) f2.get(i6);
                                    bkaVar7.a += d14;
                                    bkaVar7.b += d15;
                                }
                                b46 a2 = dka.a(f2);
                                double d16 = a2.d - a2.b;
                                double d17 = a2.e - a2.c;
                                for (int i7 = 0; i7 < f2.size(); i7++) {
                                    bka bkaVar8 = (bka) f2.get(i7);
                                    bkaVar8.a = (250.0d / d16) * bkaVar8.a;
                                    bkaVar8.b = (250.0d / d17) * bkaVar8.b;
                                }
                                bka b6 = dka.b(f2);
                                double d18 = Double.MAX_VALUE;
                                int i8 = -1;
                                int i9 = -1;
                                for (int i10 = 0; i10 < dkaVar2.c.size(); i10++) {
                                    ArrayList arrayList5 = ((cka) dkaVar2.c.get(i10)).b;
                                    double d19 = -0.37081471193057003d;
                                    double d20 = dka.d(f2, b6, arrayList5, -0.37081471193057003d);
                                    double d21 = d18;
                                    double d22 = -1.5707963267948966d;
                                    double d23 = 1.5707963267948966d;
                                    double d24 = 0.37081471193057003d;
                                    double d25 = dka.d(f2, b6, arrayList5, 0.37081471193057003d);
                                    while (Math.abs(d23 - d22) > 0.06981317007977318d) {
                                        if (d20 < d25) {
                                            double d26 = (0.3819660112501051d * d24) + (0.6180339887498949d * d22);
                                            double d27 = dka.d(f2, b6, arrayList5, d26);
                                            d = d19;
                                            d19 = d26;
                                            d25 = d20;
                                            d20 = d27;
                                            d23 = d24;
                                        } else {
                                            double d28 = (0.6180339887498949d * d23) + (0.3819660112501051d * d19);
                                            double d29 = dka.d(f2, b6, arrayList5, d28);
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
                                        i8 = ((cka) dkaVar2.c.get(i10)).a;
                                        d18 = min;
                                        i9 = i10;
                                    } else {
                                        d18 = d21;
                                    }
                                }
                                int i11 = 1.0d - (d18 / dka.n) < 0.8d ? -1 : i8;
                                if (i11 >= 0 && i11 < y11.c.size() && arrayList4.size() >= 1) {
                                    zja zjaVar2 = new zja(y11.o(i11));
                                    if (i11 == 4) {
                                        int e2 = dka.e(0, arrayList4);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            bka bkaVar9 = (bka) arrayList4.get(e2);
                                            bka bkaVar10 = (bka) arrayList4.get(e2 / 2);
                                            bka bkaVar11 = (bka) arrayList4.get(0);
                                            zjaVar2.b = (float) bkaVar9.a;
                                            zjaVar2.c = (float) bkaVar9.b;
                                            zjaVar2.i = (float) bkaVar10.a;
                                            zjaVar2.j = (float) bkaVar10.b;
                                            zjaVar2.d = (float) bkaVar11.a;
                                            zjaVar2.e = (float) bkaVar11.b;
                                            zjaVar2.k = 16.0f;
                                        }
                                    } else {
                                        bka b7 = dka.b(arrayList4);
                                        zjaVar2.b = (float) b7.a;
                                        zjaVar2.c = (float) b7.b;
                                        b46 a3 = dka.a(arrayList4);
                                        zjaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        zjaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i11 == 2 && (e = dka.e(1, arrayList4)) > 0) {
                                            bka bkaVar12 = (bka) arrayList4.get(e);
                                            zjaVar2.h = (float) Math.atan2(bkaVar12.b - zjaVar2.c, bkaVar12.a - zjaVar2.b);
                                        }
                                    }
                                    zjaVar = zjaVar2;
                                    if (j21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(zjaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(zjaVar != null ? " (template#" + i9 + " shape#" + i11 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    ul.e3(new l86(dkaVar2, zjaVar, i9, f2));
                                    dkaVar2.j.set(false);
                                }
                                zjaVar = null;
                                if (j21.a) {
                                }
                                ul.e3(new l86(dkaVar2, zjaVar, i9, f2));
                                dkaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        dka dkaVar3 = dkaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                cka ckaVar = new cka();
                                ckaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (dkaVar3.h && (string = dkaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size = dkaVar3.c.size();
                                        for (i = 0; i < split.length; i++) {
                                            cka ckaVar2 = new cka();
                                            String[] split2 = split[i].split(",");
                                            if (split2.length > 1) {
                                                ckaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i12 = 1; i12 < split2.length; i12 += 2) {
                                                    ckaVar2.b.add(new bka(Double.parseDouble(split2[i12]), Double.parseDouble(split2[i12 + 1])));
                                                }
                                                ckaVar2.c = dkaVar3.g.getInt("score" + (size + i), 0);
                                                dkaVar3.c.add(ckaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i13 = 0; i13 < read; i13++) {
                                    ckaVar.b.add(new bka((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                ckaVar.c = dkaVar3.g.getInt("score" + dkaVar3.c.size(), 0);
                                dkaVar3.c.add(ckaVar);
                            }
                            if (dkaVar3.h) {
                                split = string.split("\\|");
                                int size2 = dkaVar3.c.size();
                                while (i < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            if4.g(e3, true);
                            return;
                        }
                }
            }
        };
        dkaVar.f = context;
        dkaVar.e = cm3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        dkaVar.g = sharedPreferences;
        dkaVar.h = sharedPreferences.getBoolean("learning", false);
        dkaVar.a = sharedPreferences.getInt("scoreall", 0);
        dka.m.postRunnable(new Runnable() { // from class: aka
            /* JADX WARN: Removed duplicated region for block: B:133:0x042c  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                zja zjaVar;
                int e;
                double d;
                long j;
                ArrayList arrayList;
                String string;
                String[] split;
                int i;
                switch (b) {
                    case 0:
                        dka dkaVar2 = dkaVar;
                        if (dkaVar2.j.get()) {
                            return;
                        }
                        dkaVar2.k.set(false);
                        dkaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (dkaVar2) {
                            if (dkaVar2.b.size() < 8) {
                                dkaVar2.j.set(false);
                            } else {
                                ArrayList f = dka.f(dkaVar2.b);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add((bka) f.get(0));
                                double d2 = 0.0d;
                                for (int i2 = 1; i2 < f.size(); i2++) {
                                    bka bkaVar = (bka) f.get(i2 - 1);
                                    bka bkaVar2 = (bka) f.get(i2);
                                    bkaVar.getClass();
                                    d2 += bkaVar.a(bkaVar2.a, bkaVar2.b);
                                }
                                double d3 = d2 / 47.0d;
                                int i3 = 1;
                                double d4 = 0.0d;
                                while (i3 < f.size()) {
                                    int i4 = i3 - 1;
                                    bka bkaVar3 = (bka) f.get(i4);
                                    bka bkaVar4 = (bka) f.get(i3);
                                    bkaVar3.getClass();
                                    ArrayList arrayList3 = arrayList2;
                                    double a = bkaVar3.a(bkaVar4.a, bkaVar4.b);
                                    double d5 = d4 + a;
                                    if (d5 >= d3) {
                                        double d6 = (d3 - d4) / a;
                                        j = currentTimeMillis;
                                        bka bkaVar5 = new bka(((((bka) f.get(i3)).a - ((bka) f.get(i4)).a) * d6) + ((bka) f.get(i4)).a, ((((bka) f.get(i3)).b - ((bka) f.get(i4)).b) * d6) + ((bka) f.get(i4)).b);
                                        arrayList = arrayList3;
                                        arrayList.add(bkaVar5);
                                        f.add(i3, bkaVar5);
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
                                    arrayList4.add((bka) f10.g(1, f));
                                }
                                ArrayList f2 = dka.f(arrayList4);
                                bka b3 = dka.b(f2);
                                double atan2 = Math.atan2(b3.b - ((bka) f2.get(0)).b, b3.a - ((bka) f2.get(0)).a);
                                bka b4 = dka.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i5 = 0;
                                while (i5 < f2.size()) {
                                    bka bkaVar6 = (bka) f2.get(i5);
                                    double d7 = bkaVar6.a;
                                    double d8 = b4.a;
                                    double d9 = d7 - d8;
                                    double d10 = sin;
                                    double d11 = bkaVar6.b;
                                    double d12 = b4.b;
                                    double d13 = d11 - d12;
                                    bkaVar6.b = (d13 * cos) + (d9 * d10) + d12;
                                    bkaVar6.a = ((d9 * cos) - (d13 * d10)) + d8;
                                    i5++;
                                    sin = d10;
                                }
                                bka b5 = dka.b(f2);
                                double d14 = -b5.a;
                                double d15 = -b5.b;
                                for (int i6 = 0; i6 < f2.size(); i6++) {
                                    bka bkaVar7 = (bka) f2.get(i6);
                                    bkaVar7.a += d14;
                                    bkaVar7.b += d15;
                                }
                                b46 a2 = dka.a(f2);
                                double d16 = a2.d - a2.b;
                                double d17 = a2.e - a2.c;
                                for (int i7 = 0; i7 < f2.size(); i7++) {
                                    bka bkaVar8 = (bka) f2.get(i7);
                                    bkaVar8.a = (250.0d / d16) * bkaVar8.a;
                                    bkaVar8.b = (250.0d / d17) * bkaVar8.b;
                                }
                                bka b6 = dka.b(f2);
                                double d18 = Double.MAX_VALUE;
                                int i8 = -1;
                                int i9 = -1;
                                for (int i10 = 0; i10 < dkaVar2.c.size(); i10++) {
                                    ArrayList arrayList5 = ((cka) dkaVar2.c.get(i10)).b;
                                    double d19 = -0.37081471193057003d;
                                    double d20 = dka.d(f2, b6, arrayList5, -0.37081471193057003d);
                                    double d21 = d18;
                                    double d22 = -1.5707963267948966d;
                                    double d23 = 1.5707963267948966d;
                                    double d24 = 0.37081471193057003d;
                                    double d25 = dka.d(f2, b6, arrayList5, 0.37081471193057003d);
                                    while (Math.abs(d23 - d22) > 0.06981317007977318d) {
                                        if (d20 < d25) {
                                            double d26 = (0.3819660112501051d * d24) + (0.6180339887498949d * d22);
                                            double d27 = dka.d(f2, b6, arrayList5, d26);
                                            d = d19;
                                            d19 = d26;
                                            d25 = d20;
                                            d20 = d27;
                                            d23 = d24;
                                        } else {
                                            double d28 = (0.6180339887498949d * d23) + (0.3819660112501051d * d19);
                                            double d29 = dka.d(f2, b6, arrayList5, d28);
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
                                        i8 = ((cka) dkaVar2.c.get(i10)).a;
                                        d18 = min;
                                        i9 = i10;
                                    } else {
                                        d18 = d21;
                                    }
                                }
                                int i11 = 1.0d - (d18 / dka.n) < 0.8d ? -1 : i8;
                                if (i11 >= 0 && i11 < y11.c.size() && arrayList4.size() >= 1) {
                                    zja zjaVar2 = new zja(y11.o(i11));
                                    if (i11 == 4) {
                                        int e2 = dka.e(0, arrayList4);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            bka bkaVar9 = (bka) arrayList4.get(e2);
                                            bka bkaVar10 = (bka) arrayList4.get(e2 / 2);
                                            bka bkaVar11 = (bka) arrayList4.get(0);
                                            zjaVar2.b = (float) bkaVar9.a;
                                            zjaVar2.c = (float) bkaVar9.b;
                                            zjaVar2.i = (float) bkaVar10.a;
                                            zjaVar2.j = (float) bkaVar10.b;
                                            zjaVar2.d = (float) bkaVar11.a;
                                            zjaVar2.e = (float) bkaVar11.b;
                                            zjaVar2.k = 16.0f;
                                        }
                                    } else {
                                        bka b7 = dka.b(arrayList4);
                                        zjaVar2.b = (float) b7.a;
                                        zjaVar2.c = (float) b7.b;
                                        b46 a3 = dka.a(arrayList4);
                                        zjaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        zjaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i11 == 2 && (e = dka.e(1, arrayList4)) > 0) {
                                            bka bkaVar12 = (bka) arrayList4.get(e);
                                            zjaVar2.h = (float) Math.atan2(bkaVar12.b - zjaVar2.c, bkaVar12.a - zjaVar2.b);
                                        }
                                    }
                                    zjaVar = zjaVar2;
                                    if (j21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(zjaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(zjaVar != null ? " (template#" + i9 + " shape#" + i11 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    ul.e3(new l86(dkaVar2, zjaVar, i9, f2));
                                    dkaVar2.j.set(false);
                                }
                                zjaVar = null;
                                if (j21.a) {
                                }
                                ul.e3(new l86(dkaVar2, zjaVar, i9, f2));
                                dkaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        dka dkaVar3 = dkaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                cka ckaVar = new cka();
                                ckaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (dkaVar3.h && (string = dkaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size2 = dkaVar3.c.size();
                                        for (i = 0; i < split.length; i++) {
                                            cka ckaVar2 = new cka();
                                            String[] split2 = split[i].split(",");
                                            if (split2.length > 1) {
                                                ckaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i12 = 1; i12 < split2.length; i12 += 2) {
                                                    ckaVar2.b.add(new bka(Double.parseDouble(split2[i12]), Double.parseDouble(split2[i12 + 1])));
                                                }
                                                ckaVar2.c = dkaVar3.g.getInt("score" + (size2 + i), 0);
                                                dkaVar3.c.add(ckaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i13 = 0; i13 < read; i13++) {
                                    ckaVar.b.add(new bka((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                ckaVar.c = dkaVar3.g.getInt("score" + dkaVar3.c.size(), 0);
                                dkaVar3.c.add(ckaVar);
                            }
                            if (dkaVar3.h) {
                                split = string.split("\\|");
                                int size22 = dkaVar3.c.size();
                                while (i < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            if4.g(e3, true);
                            return;
                        }
                }
            }
        });
        this.s = dkaVar;
    }

    public final void a(v11 v11Var, boolean z, jh9 jh9Var) {
        oh9 oh9Var;
        if (this.l) {
            ph9 ph9Var = this.a;
            if (ph9Var.getPainting().G || this.g == null) {
                return;
            }
            z11 currentBrush = v11Var == null ? ph9Var.getCurrentBrush() : v11Var;
            if ((currentBrush instanceof u11) || (currentBrush instanceof w11)) {
                currentBrush = new x11();
            }
            z11 z11Var = currentBrush;
            this.l = false;
            if (z11Var instanceof v11) {
                ph9Var.getPainting().E = false;
            }
            a48 painting = ph9Var.getPainting();
            painting.f.f(new x38(painting, (byte) 1));
            this.n = 0;
            this.o = 0;
            this.j = false;
            this.b = false;
            if (z && (oh9Var = ph9Var.a) != null) {
                oh9Var.K();
            }
            fua fuaVar = ph9Var.getPainting().g;
            pn8 pn8Var = this.g;
            float a = s1f.a((float) pn8Var.a, (float) pn8Var.b, 0.0f, 0.0f);
            pn8 pn8Var2 = this.g;
            float max = Math.max(a, s1f.a((float) pn8Var2.a, (float) pn8Var2.b, fuaVar.a, 0.0f));
            pn8 pn8Var3 = this.g;
            float a2 = s1f.a((float) pn8Var3.a, (float) pn8Var3.b, 0.0f, fuaVar.b);
            pn8 pn8Var4 = this.g;
            float max2 = Math.max(max, Math.max(a2, s1f.a((float) pn8Var4.a, (float) pn8Var4.b, fuaVar.a, fuaVar.b))) / 0.84f;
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
            pn8 pn8Var5 = this.g;
            pn8 pn8Var6 = new pn8(pn8Var5.a, pn8Var5.b, 1.0d);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(new yw1(this, pn8Var6, z11Var, max2));
            this.x.addListener(new ju5(this, pn8Var6, max2, z11Var, z, jh9Var));
            this.x.setDuration(450L);
            this.x.setInterpolator(n63.h);
            this.x.start();
            if (z) {
                by0.h.a();
            }
        }
    }

    public final void b(z78 z78Var) {
        ph9 ph9Var = this.a;
        int currentColor = ph9Var.getCurrentColor();
        float currentWeight = ph9Var.getCurrentWeight();
        z11 currentBrush = ph9Var.getCurrentBrush();
        z78Var.c = currentColor;
        z78Var.d = currentWeight;
        z78Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        z78Var.a = this.i;
        a48 painting = ph9Var.getPainting();
        boolean z = this.f;
        iu5 iu5Var = new iu5(this, z78Var, (byte) 0);
        boolean z2 = false;
        if (painting.L == null) {
            painting.f.f(new a37(painting, z78Var, z, z2, iu5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        pn8[] pn8VarArr = this.m;
        if (i <= 2) {
            pn8[] pn8VarArr2 = new pn8[i];
            System.arraycopy(pn8VarArr, 0, pn8VarArr2, 0, i);
            b(new z78(pn8VarArr2));
            return;
        }
        Vector vector = new Vector();
        pn8 pn8Var = pn8VarArr[0];
        pn8 pn8Var2 = pn8VarArr[1];
        pn8 pn8Var3 = pn8VarArr[2];
        if (pn8Var3 == null || pn8Var2 == null || pn8Var == null) {
            return;
        }
        pn8 b = pn8Var2.b(pn8Var);
        pn8 b2 = pn8Var3.b(pn8Var2);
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
            double d5 = (b2.a * d2) + (pn8Var2.a * 2.0d * d4 * d) + (b.a * d3);
            double d6 = (b2.b * d2) + (pn8Var2.b * 2.0d * d4 * d) + (b.b * d3);
            double T1 = ((((b2.c * d2) + ((pn8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * ul.T1(f, 1.0f, t1f.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
            pn8 pn8Var4 = new pn8(d5, d6, T1);
            if (this.c) {
                pn8Var4.d = true;
                this.c = false;
            }
            vector.add(pn8Var4);
            this.p += T1;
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
        pn8[] pn8VarArr3 = new pn8[vector.size()];
        vector.toArray(pn8VarArr3);
        b(new z78(pn8VarArr3));
        System.arraycopy(pn8VarArr, 1, pn8VarArr, 0, 2);
        if (z) {
            this.n = 0;
        } else {
            this.n = 2;
        }
    }
}
