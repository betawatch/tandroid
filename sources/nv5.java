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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class nv5 {
    public static final r63 B = new r63(0.0d, 0.5d, 0.0d, 1.0d);
    public e21 A;
    public final ji9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public mo8 g;
    public mo8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final ska s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final mo8[] m = new mo8[3];
    public final float[] u = new float[2];
    public final kv5 y = new kv5(this, (byte) 1);

    /* JADX WARN: Type inference failed for: r3v6, types: [pka] */
    public nv5(ji9 ji9Var) {
        final byte b = 1;
        this.a = ji9Var;
        Context context = ji9Var.getContext();
        fm3 fm3Var = new fm3(this, (byte) 19);
        final ska skaVar = new ska();
        skaVar.b = new ArrayList();
        skaVar.c = new ArrayList();
        skaVar.i = null;
        final byte b2 = 0;
        skaVar.j = new AtomicBoolean(false);
        skaVar.k = new AtomicBoolean(false);
        skaVar.l = new Runnable() { // from class: pka
            /* JADX WARN: Removed duplicated region for block: B:135:0x042d  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                oka okaVar;
                int e;
                int i;
                long j;
                String string;
                String[] split;
                int i2;
                switch (b2) {
                    case 0:
                        ska skaVar2 = skaVar;
                        if (skaVar2.j.get()) {
                            return;
                        }
                        skaVar2.k.set(false);
                        skaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (skaVar2) {
                            if (skaVar2.b.size() < 8) {
                                skaVar2.j.set(false);
                            } else {
                                ArrayList f = ska.f(skaVar2.b);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add((qka) f.get(0));
                                double d = 0.0d;
                                for (int i3 = 1; i3 < f.size(); i3++) {
                                    qka qkaVar = (qka) f.get(i3 - 1);
                                    qka qkaVar2 = (qka) f.get(i3);
                                    qkaVar.getClass();
                                    d += qkaVar.a(qkaVar2.a, qkaVar2.b);
                                }
                                double d2 = d / 47.0d;
                                int i4 = 1;
                                double d3 = 0.0d;
                                while (i4 < f.size()) {
                                    int i5 = i4 - 1;
                                    qka qkaVar3 = (qka) f.get(i5);
                                    qka qkaVar4 = (qka) f.get(i4);
                                    qkaVar3.getClass();
                                    int i6 = i4;
                                    double a = qkaVar3.a(qkaVar4.a, qkaVar4.b);
                                    double d4 = d3 + a;
                                    if (d4 >= d2) {
                                        double d5 = (d2 - d3) / a;
                                        i = i6;
                                        j = currentTimeMillis;
                                        qka qkaVar5 = new qka(((((qka) f.get(i)).a - ((qka) f.get(i5)).a) * d5) + ((qka) f.get(i5)).a, ((((qka) f.get(i)).b - ((qka) f.get(i5)).b) * d5) + ((qka) f.get(i5)).b);
                                        arrayList.add(qkaVar5);
                                        f.add(i, qkaVar5);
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
                                    arrayList.add((qka) j10.g(1, f));
                                }
                                ArrayList f2 = ska.f(arrayList);
                                qka b3 = ska.b(f2);
                                double atan2 = Math.atan2(b3.b - ((qka) f2.get(0)).b, b3.a - ((qka) f2.get(0)).a);
                                qka b4 = ska.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i7 = 0;
                                while (i7 < f2.size()) {
                                    qka qkaVar6 = (qka) f2.get(i7);
                                    double d6 = qkaVar6.a;
                                    double d7 = b4.a;
                                    double d8 = d6 - d7;
                                    double d9 = sin;
                                    double d10 = qkaVar6.b;
                                    double d11 = b4.b;
                                    double d12 = d10 - d11;
                                    qkaVar6.b = (d12 * cos) + (d8 * d9) + d11;
                                    qkaVar6.a = ((d8 * cos) - (d12 * d9)) + d7;
                                    i7++;
                                    sin = d9;
                                }
                                qka b5 = ska.b(f2);
                                double d13 = -b5.a;
                                double d14 = -b5.b;
                                for (int i8 = 0; i8 < f2.size(); i8++) {
                                    qka qkaVar7 = (qka) f2.get(i8);
                                    qkaVar7.a += d13;
                                    qkaVar7.b += d14;
                                }
                                e56 a2 = ska.a(f2);
                                double d15 = a2.d - a2.b;
                                double d16 = a2.e - a2.c;
                                for (int i9 = 0; i9 < f2.size(); i9++) {
                                    qka qkaVar8 = (qka) f2.get(i9);
                                    qkaVar8.a = (250.0d / d15) * qkaVar8.a;
                                    qkaVar8.b = (250.0d / d16) * qkaVar8.b;
                                }
                                qka b6 = ska.b(f2);
                                double d17 = Double.MAX_VALUE;
                                int i10 = 0;
                                int i11 = -1;
                                int i12 = -1;
                                while (i10 < skaVar2.c.size()) {
                                    ArrayList arrayList2 = ((rka) skaVar2.c.get(i10)).b;
                                    double d18 = -1.5707963267948966d;
                                    double d19 = 1.5707963267948966d;
                                    int i13 = i10;
                                    double d20 = d17;
                                    double d21 = ska.d(f2, b6, arrayList2, -0.37081471193057003d);
                                    double d22 = ska.d(f2, b6, arrayList2, 0.37081471193057003d);
                                    double d23 = 0.37081471193057003d;
                                    double d24 = -0.37081471193057003d;
                                    while (Math.abs(d19 - d18) > 0.06981317007977318d) {
                                        if (d21 < d22) {
                                            double d25 = (0.3819660112501051d * d23) + (0.6180339887498949d * d18);
                                            double d26 = ska.d(f2, b6, arrayList2, d25);
                                            d19 = d23;
                                            d23 = d24;
                                            d24 = d25;
                                            d22 = d21;
                                            d21 = d26;
                                        } else {
                                            double d27 = (0.6180339887498949d * d19) + (0.3819660112501051d * d24);
                                            double d28 = ska.d(f2, b6, arrayList2, d27);
                                            d18 = d24;
                                            d24 = d23;
                                            d23 = d27;
                                            d21 = d22;
                                            d22 = d28;
                                        }
                                    }
                                    double min = Math.min(d21, d22);
                                    if (min < d20) {
                                        i11 = ((rka) skaVar2.c.get(i13)).a;
                                        d17 = min;
                                        i12 = i13;
                                    } else {
                                        d17 = d20;
                                    }
                                    i10 = i13 + 1;
                                }
                                int i14 = 1.0d - (d17 / ska.n) < 0.8d ? -1 : i11;
                                if (i14 >= 0 && i14 < d21.c.size() && arrayList.size() >= 1) {
                                    oka okaVar2 = new oka(d21.o(i14));
                                    if (i14 == 4) {
                                        int e2 = ska.e(0, arrayList);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            qka qkaVar9 = (qka) arrayList.get(e2);
                                            qka qkaVar10 = (qka) arrayList.get(e2 / 2);
                                            qka qkaVar11 = (qka) arrayList.get(0);
                                            okaVar2.b = (float) qkaVar9.a;
                                            okaVar2.c = (float) qkaVar9.b;
                                            okaVar2.i = (float) qkaVar10.a;
                                            okaVar2.j = (float) qkaVar10.b;
                                            okaVar2.d = (float) qkaVar11.a;
                                            okaVar2.e = (float) qkaVar11.b;
                                            okaVar2.k = 16.0f;
                                        }
                                    } else {
                                        qka b7 = ska.b(arrayList);
                                        okaVar2.b = (float) b7.a;
                                        okaVar2.c = (float) b7.b;
                                        e56 a3 = ska.a(arrayList);
                                        okaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        okaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i14 == 2 && (e = ska.e(1, arrayList)) > 0) {
                                            qka qkaVar12 = (qka) arrayList.get(e);
                                            okaVar2.h = (float) Math.atan2(qkaVar12.b - okaVar2.c, qkaVar12.a - okaVar2.b);
                                        }
                                    }
                                    okaVar = okaVar2;
                                    if (o21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(okaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(okaVar != null ? " (template#" + i12 + " shape#" + i14 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    am.f3(new cka((Object) skaVar2, (Object) okaVar, i12, (Object) f2, (byte) 1));
                                    skaVar2.j.set(false);
                                }
                                okaVar = null;
                                if (o21.a) {
                                }
                                am.f3(new cka((Object) skaVar2, (Object) okaVar, i12, (Object) f2, (byte) 1));
                                skaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        ska skaVar3 = skaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                rka rkaVar = new rka();
                                rkaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (skaVar3.h && (string = skaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size = skaVar3.c.size();
                                        for (i2 = 0; i2 < split.length; i2++) {
                                            rka rkaVar2 = new rka();
                                            String[] split2 = split[i2].split(",");
                                            if (split2.length > 1) {
                                                rkaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i15 = 1; i15 < split2.length; i15 += 2) {
                                                    rkaVar2.b.add(new qka(Double.parseDouble(split2[i15]), Double.parseDouble(split2[i15 + 1])));
                                                }
                                                rkaVar2.c = skaVar3.g.getInt("score" + (size + i2), 0);
                                                skaVar3.c.add(rkaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i16 = 0; i16 < read; i16++) {
                                    rkaVar.b.add(new qka((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                rkaVar.c = skaVar3.g.getInt("score" + skaVar3.c.size(), 0);
                                skaVar3.c.add(rkaVar);
                            }
                            if (skaVar3.h) {
                                split = string.split("\\|");
                                int size2 = skaVar3.c.size();
                                while (i2 < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            lf4.g(e3, true);
                            return;
                        }
                }
            }
        };
        skaVar.f = context;
        skaVar.e = fm3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        skaVar.g = sharedPreferences;
        skaVar.h = sharedPreferences.getBoolean("learning", false);
        skaVar.a = sharedPreferences.getInt("scoreall", 0);
        ska.m.postRunnable(new Runnable() { // from class: pka
            /* JADX WARN: Removed duplicated region for block: B:135:0x042d  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                oka okaVar;
                int e;
                int i;
                long j;
                String string;
                String[] split;
                int i2;
                switch (b) {
                    case 0:
                        ska skaVar2 = skaVar;
                        if (skaVar2.j.get()) {
                            return;
                        }
                        skaVar2.k.set(false);
                        skaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (skaVar2) {
                            if (skaVar2.b.size() < 8) {
                                skaVar2.j.set(false);
                            } else {
                                ArrayList f = ska.f(skaVar2.b);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add((qka) f.get(0));
                                double d = 0.0d;
                                for (int i3 = 1; i3 < f.size(); i3++) {
                                    qka qkaVar = (qka) f.get(i3 - 1);
                                    qka qkaVar2 = (qka) f.get(i3);
                                    qkaVar.getClass();
                                    d += qkaVar.a(qkaVar2.a, qkaVar2.b);
                                }
                                double d2 = d / 47.0d;
                                int i4 = 1;
                                double d3 = 0.0d;
                                while (i4 < f.size()) {
                                    int i5 = i4 - 1;
                                    qka qkaVar3 = (qka) f.get(i5);
                                    qka qkaVar4 = (qka) f.get(i4);
                                    qkaVar3.getClass();
                                    int i6 = i4;
                                    double a = qkaVar3.a(qkaVar4.a, qkaVar4.b);
                                    double d4 = d3 + a;
                                    if (d4 >= d2) {
                                        double d5 = (d2 - d3) / a;
                                        i = i6;
                                        j = currentTimeMillis;
                                        qka qkaVar5 = new qka(((((qka) f.get(i)).a - ((qka) f.get(i5)).a) * d5) + ((qka) f.get(i5)).a, ((((qka) f.get(i)).b - ((qka) f.get(i5)).b) * d5) + ((qka) f.get(i5)).b);
                                        arrayList.add(qkaVar5);
                                        f.add(i, qkaVar5);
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
                                    arrayList.add((qka) j10.g(1, f));
                                }
                                ArrayList f2 = ska.f(arrayList);
                                qka b3 = ska.b(f2);
                                double atan2 = Math.atan2(b3.b - ((qka) f2.get(0)).b, b3.a - ((qka) f2.get(0)).a);
                                qka b4 = ska.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i7 = 0;
                                while (i7 < f2.size()) {
                                    qka qkaVar6 = (qka) f2.get(i7);
                                    double d6 = qkaVar6.a;
                                    double d7 = b4.a;
                                    double d8 = d6 - d7;
                                    double d9 = sin;
                                    double d10 = qkaVar6.b;
                                    double d11 = b4.b;
                                    double d12 = d10 - d11;
                                    qkaVar6.b = (d12 * cos) + (d8 * d9) + d11;
                                    qkaVar6.a = ((d8 * cos) - (d12 * d9)) + d7;
                                    i7++;
                                    sin = d9;
                                }
                                qka b5 = ska.b(f2);
                                double d13 = -b5.a;
                                double d14 = -b5.b;
                                for (int i8 = 0; i8 < f2.size(); i8++) {
                                    qka qkaVar7 = (qka) f2.get(i8);
                                    qkaVar7.a += d13;
                                    qkaVar7.b += d14;
                                }
                                e56 a2 = ska.a(f2);
                                double d15 = a2.d - a2.b;
                                double d16 = a2.e - a2.c;
                                for (int i9 = 0; i9 < f2.size(); i9++) {
                                    qka qkaVar8 = (qka) f2.get(i9);
                                    qkaVar8.a = (250.0d / d15) * qkaVar8.a;
                                    qkaVar8.b = (250.0d / d16) * qkaVar8.b;
                                }
                                qka b6 = ska.b(f2);
                                double d17 = Double.MAX_VALUE;
                                int i10 = 0;
                                int i11 = -1;
                                int i12 = -1;
                                while (i10 < skaVar2.c.size()) {
                                    ArrayList arrayList2 = ((rka) skaVar2.c.get(i10)).b;
                                    double d18 = -1.5707963267948966d;
                                    double d19 = 1.5707963267948966d;
                                    int i13 = i10;
                                    double d20 = d17;
                                    double d21 = ska.d(f2, b6, arrayList2, -0.37081471193057003d);
                                    double d22 = ska.d(f2, b6, arrayList2, 0.37081471193057003d);
                                    double d23 = 0.37081471193057003d;
                                    double d24 = -0.37081471193057003d;
                                    while (Math.abs(d19 - d18) > 0.06981317007977318d) {
                                        if (d21 < d22) {
                                            double d25 = (0.3819660112501051d * d23) + (0.6180339887498949d * d18);
                                            double d26 = ska.d(f2, b6, arrayList2, d25);
                                            d19 = d23;
                                            d23 = d24;
                                            d24 = d25;
                                            d22 = d21;
                                            d21 = d26;
                                        } else {
                                            double d27 = (0.6180339887498949d * d19) + (0.3819660112501051d * d24);
                                            double d28 = ska.d(f2, b6, arrayList2, d27);
                                            d18 = d24;
                                            d24 = d23;
                                            d23 = d27;
                                            d21 = d22;
                                            d22 = d28;
                                        }
                                    }
                                    double min = Math.min(d21, d22);
                                    if (min < d20) {
                                        i11 = ((rka) skaVar2.c.get(i13)).a;
                                        d17 = min;
                                        i12 = i13;
                                    } else {
                                        d17 = d20;
                                    }
                                    i10 = i13 + 1;
                                }
                                int i14 = 1.0d - (d17 / ska.n) < 0.8d ? -1 : i11;
                                if (i14 >= 0 && i14 < d21.c.size() && arrayList.size() >= 1) {
                                    oka okaVar2 = new oka(d21.o(i14));
                                    if (i14 == 4) {
                                        int e2 = ska.e(0, arrayList);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            qka qkaVar9 = (qka) arrayList.get(e2);
                                            qka qkaVar10 = (qka) arrayList.get(e2 / 2);
                                            qka qkaVar11 = (qka) arrayList.get(0);
                                            okaVar2.b = (float) qkaVar9.a;
                                            okaVar2.c = (float) qkaVar9.b;
                                            okaVar2.i = (float) qkaVar10.a;
                                            okaVar2.j = (float) qkaVar10.b;
                                            okaVar2.d = (float) qkaVar11.a;
                                            okaVar2.e = (float) qkaVar11.b;
                                            okaVar2.k = 16.0f;
                                        }
                                    } else {
                                        qka b7 = ska.b(arrayList);
                                        okaVar2.b = (float) b7.a;
                                        okaVar2.c = (float) b7.b;
                                        e56 a3 = ska.a(arrayList);
                                        okaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        okaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i14 == 2 && (e = ska.e(1, arrayList)) > 0) {
                                            qka qkaVar12 = (qka) arrayList.get(e);
                                            okaVar2.h = (float) Math.atan2(qkaVar12.b - okaVar2.c, qkaVar12.a - okaVar2.b);
                                        }
                                    }
                                    okaVar = okaVar2;
                                    if (o21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(okaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(okaVar != null ? " (template#" + i12 + " shape#" + i14 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    am.f3(new cka((Object) skaVar2, (Object) okaVar, i12, (Object) f2, (byte) 1));
                                    skaVar2.j.set(false);
                                }
                                okaVar = null;
                                if (o21.a) {
                                }
                                am.f3(new cka((Object) skaVar2, (Object) okaVar, i12, (Object) f2, (byte) 1));
                                skaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        ska skaVar3 = skaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                rka rkaVar = new rka();
                                rkaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (skaVar3.h && (string = skaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size2 = skaVar3.c.size();
                                        for (i2 = 0; i2 < split.length; i2++) {
                                            rka rkaVar2 = new rka();
                                            String[] split2 = split[i2].split(",");
                                            if (split2.length > 1) {
                                                rkaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i15 = 1; i15 < split2.length; i15 += 2) {
                                                    rkaVar2.b.add(new qka(Double.parseDouble(split2[i15]), Double.parseDouble(split2[i15 + 1])));
                                                }
                                                rkaVar2.c = skaVar3.g.getInt("score" + (size2 + i2), 0);
                                                skaVar3.c.add(rkaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i16 = 0; i16 < read; i16++) {
                                    rkaVar.b.add(new qka((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                rkaVar.c = skaVar3.g.getInt("score" + skaVar3.c.size(), 0);
                                skaVar3.c.add(rkaVar);
                            }
                            if (skaVar3.h) {
                                split = string.split("\\|");
                                int size22 = skaVar3.c.size();
                                while (i2 < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            lf4.g(e3, true);
                            return;
                        }
                }
            }
        });
        this.s = skaVar;
    }

    public final void a(a21 a21Var, boolean z, di9 di9Var) {
        ii9 ii9Var;
        if (this.l) {
            ji9 ji9Var = this.a;
            if (ji9Var.getPainting().G || this.g == null) {
                return;
            }
            e21 currentBrush = a21Var == null ? ji9Var.getCurrentBrush() : a21Var;
            if ((currentBrush instanceof z11) || (currentBrush instanceof b21)) {
                currentBrush = new c21();
            }
            e21 e21Var = currentBrush;
            this.l = false;
            if (e21Var instanceof a21) {
                ji9Var.getPainting().E = false;
            }
            x48 painting = ji9Var.getPainting();
            painting.f.f(new t48(painting, (byte) 1));
            this.n = 0;
            this.o = 0;
            this.j = false;
            this.b = false;
            if (z && (ii9Var = ji9Var.a) != null) {
                ii9Var.L();
            }
            wua wuaVar = ji9Var.getPainting().g;
            mo8 mo8Var = this.g;
            float a = e2f.a((float) mo8Var.a, (float) mo8Var.b, 0.0f, 0.0f);
            mo8 mo8Var2 = this.g;
            float max = Math.max(a, e2f.a((float) mo8Var2.a, (float) mo8Var2.b, wuaVar.a, 0.0f));
            mo8 mo8Var3 = this.g;
            float a2 = e2f.a((float) mo8Var3.a, (float) mo8Var3.b, 0.0f, wuaVar.b);
            mo8 mo8Var4 = this.g;
            float max2 = Math.max(max, Math.max(a2, e2f.a((float) mo8Var4.a, (float) mo8Var4.b, wuaVar.a, wuaVar.b))) / 0.84f;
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
            mo8 mo8Var5 = this.g;
            mo8 mo8Var6 = new mo8(mo8Var5.a, mo8Var5.b, 1.0d);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(new zw1(this, mo8Var6, e21Var, max2));
            this.x.addListener(new mv5(this, mo8Var6, max2, e21Var, z, di9Var));
            this.x.setDuration(450L);
            this.x.setInterpolator(r63.h);
            this.x.start();
            if (z) {
                gy0.h.a();
            }
        }
    }

    public final void b(u88 u88Var) {
        ji9 ji9Var = this.a;
        int currentColor = ji9Var.getCurrentColor();
        float currentWeight = ji9Var.getCurrentWeight();
        e21 currentBrush = ji9Var.getCurrentBrush();
        u88Var.c = currentColor;
        u88Var.d = currentWeight;
        u88Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        u88Var.a = this.i;
        x48 painting = ji9Var.getPainting();
        boolean z = this.f;
        lv5 lv5Var = new lv5(this, u88Var, (byte) 0);
        boolean z2 = false;
        if (painting.L == null) {
            painting.f.f(new s37(painting, u88Var, z, z2, lv5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        mo8[] mo8VarArr = this.m;
        if (i <= 2) {
            mo8[] mo8VarArr2 = new mo8[i];
            System.arraycopy(mo8VarArr, 0, mo8VarArr2, 0, i);
            b(new u88(mo8VarArr2));
            return;
        }
        Vector vector = new Vector();
        mo8 mo8Var = mo8VarArr[0];
        mo8 mo8Var2 = mo8VarArr[1];
        mo8 mo8Var3 = mo8VarArr[2];
        if (mo8Var3 == null || mo8Var2 == null || mo8Var == null) {
            return;
        }
        mo8 b = mo8Var2.b(mo8Var);
        mo8 b2 = mo8Var3.b(mo8Var2);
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
            double d5 = (b2.a * d2) + (mo8Var2.a * 2.0d * d4 * d) + (b.a * d3);
            double d6 = (b2.b * d2) + (mo8Var2.b * 2.0d * d4 * d) + (b.b * d3);
            double U1 = ((((b2.c * d2) + ((mo8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * am.U1(f, 1.0f, i2f.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
            mo8 mo8Var4 = new mo8(d5, d6, U1);
            if (this.c) {
                mo8Var4.d = true;
                this.c = false;
            }
            vector.add(mo8Var4);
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
        mo8[] mo8VarArr3 = new mo8[vector.size()];
        vector.toArray(mo8VarArr3);
        b(new u88(mo8VarArr3));
        System.arraycopy(mo8VarArr, 1, mo8VarArr, 0, 2);
        if (z) {
            this.n = 0;
        } else {
            this.n = 2;
        }
    }
}
