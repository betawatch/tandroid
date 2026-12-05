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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class du5 {
    public static final j63 B = new j63(0.0d, 0.5d, 0.0d, 1.0d);
    public u11 A;
    public final eh9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public in8 g;
    public in8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final sja s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final in8[] m = new in8[3];
    public final float[] u = new float[2];
    public final au5 y = new au5(this, (byte) 1);

    /* JADX WARN: Type inference failed for: r3v6, types: [pja] */
    public du5(eh9 eh9Var) {
        final byte b = 1;
        this.a = eh9Var;
        Context context = eh9Var.getContext();
        wl3 wl3Var = new wl3(this, (byte) 19);
        final sja sjaVar = new sja();
        sjaVar.b = new ArrayList();
        sjaVar.c = new ArrayList();
        sjaVar.i = null;
        final byte b2 = 0;
        sjaVar.j = new AtomicBoolean(false);
        sjaVar.k = new AtomicBoolean(false);
        sjaVar.l = new Runnable() { // from class: pja
            /* JADX WARN: Removed duplicated region for block: B:133:0x042c  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                oja ojaVar;
                int e;
                double d;
                long j;
                ArrayList arrayList;
                String string;
                String[] split;
                int i;
                switch (b2) {
                    case 0:
                        sja sjaVar2 = sjaVar;
                        if (sjaVar2.j.get()) {
                            return;
                        }
                        sjaVar2.k.set(false);
                        sjaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (sjaVar2) {
                            if (sjaVar2.b.size() < 8) {
                                sjaVar2.j.set(false);
                            } else {
                                ArrayList f = sja.f(sjaVar2.b);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add((qja) f.get(0));
                                double d2 = 0.0d;
                                for (int i2 = 1; i2 < f.size(); i2++) {
                                    qja qjaVar = (qja) f.get(i2 - 1);
                                    qja qjaVar2 = (qja) f.get(i2);
                                    qjaVar.getClass();
                                    d2 += qjaVar.a(qjaVar2.a, qjaVar2.b);
                                }
                                double d3 = d2 / 47.0d;
                                int i3 = 1;
                                double d4 = 0.0d;
                                while (i3 < f.size()) {
                                    int i4 = i3 - 1;
                                    qja qjaVar3 = (qja) f.get(i4);
                                    qja qjaVar4 = (qja) f.get(i3);
                                    qjaVar3.getClass();
                                    ArrayList arrayList3 = arrayList2;
                                    double a = qjaVar3.a(qjaVar4.a, qjaVar4.b);
                                    double d5 = d4 + a;
                                    if (d5 >= d3) {
                                        double d6 = (d3 - d4) / a;
                                        j = currentTimeMillis;
                                        qja qjaVar5 = new qja(((((qja) f.get(i3)).a - ((qja) f.get(i4)).a) * d6) + ((qja) f.get(i4)).a, ((((qja) f.get(i3)).b - ((qja) f.get(i4)).b) * d6) + ((qja) f.get(i4)).b);
                                        arrayList = arrayList3;
                                        arrayList.add(qjaVar5);
                                        f.add(i3, qjaVar5);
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
                                    arrayList4.add((qja) a10.g(1, f));
                                }
                                ArrayList f2 = sja.f(arrayList4);
                                qja b3 = sja.b(f2);
                                double atan2 = Math.atan2(b3.b - ((qja) f2.get(0)).b, b3.a - ((qja) f2.get(0)).a);
                                qja b4 = sja.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i5 = 0;
                                while (i5 < f2.size()) {
                                    qja qjaVar6 = (qja) f2.get(i5);
                                    double d7 = qjaVar6.a;
                                    double d8 = b4.a;
                                    double d9 = d7 - d8;
                                    double d10 = sin;
                                    double d11 = qjaVar6.b;
                                    double d12 = b4.b;
                                    double d13 = d11 - d12;
                                    qjaVar6.b = (d13 * cos) + (d9 * d10) + d12;
                                    qjaVar6.a = ((d9 * cos) - (d13 * d10)) + d8;
                                    i5++;
                                    sin = d10;
                                }
                                qja b5 = sja.b(f2);
                                double d14 = -b5.a;
                                double d15 = -b5.b;
                                for (int i6 = 0; i6 < f2.size(); i6++) {
                                    qja qjaVar7 = (qja) f2.get(i6);
                                    qjaVar7.a += d14;
                                    qjaVar7.b += d15;
                                }
                                w36 a2 = sja.a(f2);
                                double d16 = a2.d - a2.b;
                                double d17 = a2.e - a2.c;
                                for (int i7 = 0; i7 < f2.size(); i7++) {
                                    qja qjaVar8 = (qja) f2.get(i7);
                                    qjaVar8.a = (250.0d / d16) * qjaVar8.a;
                                    qjaVar8.b = (250.0d / d17) * qjaVar8.b;
                                }
                                qja b6 = sja.b(f2);
                                double d18 = Double.MAX_VALUE;
                                int i8 = -1;
                                int i9 = -1;
                                for (int i10 = 0; i10 < sjaVar2.c.size(); i10++) {
                                    ArrayList arrayList5 = ((rja) sjaVar2.c.get(i10)).b;
                                    double d19 = -0.37081471193057003d;
                                    double d20 = sja.d(f2, b6, arrayList5, -0.37081471193057003d);
                                    double d21 = d18;
                                    double d22 = -1.5707963267948966d;
                                    double d23 = 1.5707963267948966d;
                                    double d24 = 0.37081471193057003d;
                                    double d25 = sja.d(f2, b6, arrayList5, 0.37081471193057003d);
                                    while (Math.abs(d23 - d22) > 0.06981317007977318d) {
                                        if (d20 < d25) {
                                            double d26 = (0.3819660112501051d * d24) + (0.6180339887498949d * d22);
                                            double d27 = sja.d(f2, b6, arrayList5, d26);
                                            d = d19;
                                            d19 = d26;
                                            d25 = d20;
                                            d20 = d27;
                                            d23 = d24;
                                        } else {
                                            double d28 = (0.6180339887498949d * d23) + (0.3819660112501051d * d19);
                                            double d29 = sja.d(f2, b6, arrayList5, d28);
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
                                        i8 = ((rja) sjaVar2.c.get(i10)).a;
                                        d18 = min;
                                        i9 = i10;
                                    } else {
                                        d18 = d21;
                                    }
                                }
                                int i11 = 1.0d - (d18 / sja.n) < 0.8d ? -1 : i8;
                                if (i11 >= 0 && i11 < t11.c.size() && arrayList4.size() >= 1) {
                                    oja ojaVar2 = new oja(t11.o(i11));
                                    if (i11 == 4) {
                                        int e2 = sja.e(0, arrayList4);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            qja qjaVar9 = (qja) arrayList4.get(e2);
                                            qja qjaVar10 = (qja) arrayList4.get(e2 / 2);
                                            qja qjaVar11 = (qja) arrayList4.get(0);
                                            ojaVar2.b = (float) qjaVar9.a;
                                            ojaVar2.c = (float) qjaVar9.b;
                                            ojaVar2.i = (float) qjaVar10.a;
                                            ojaVar2.j = (float) qjaVar10.b;
                                            ojaVar2.d = (float) qjaVar11.a;
                                            ojaVar2.e = (float) qjaVar11.b;
                                            ojaVar2.k = 16.0f;
                                        }
                                    } else {
                                        qja b7 = sja.b(arrayList4);
                                        ojaVar2.b = (float) b7.a;
                                        ojaVar2.c = (float) b7.b;
                                        w36 a3 = sja.a(arrayList4);
                                        ojaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        ojaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i11 == 2 && (e = sja.e(1, arrayList4)) > 0) {
                                            qja qjaVar12 = (qja) arrayList4.get(e);
                                            ojaVar2.h = (float) Math.atan2(qjaVar12.b - ojaVar2.c, qjaVar12.a - ojaVar2.b);
                                        }
                                    }
                                    ojaVar = ojaVar2;
                                    if (e21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(ojaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(ojaVar != null ? " (template#" + i9 + " shape#" + i11 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    pl.e3(new g86(sjaVar2, ojaVar, i9, f2));
                                    sjaVar2.j.set(false);
                                }
                                ojaVar = null;
                                if (e21.a) {
                                }
                                pl.e3(new g86(sjaVar2, ojaVar, i9, f2));
                                sjaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        sja sjaVar3 = sjaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                rja rjaVar = new rja();
                                rjaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (sjaVar3.h && (string = sjaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size = sjaVar3.c.size();
                                        for (i = 0; i < split.length; i++) {
                                            rja rjaVar2 = new rja();
                                            String[] split2 = split[i].split(",");
                                            if (split2.length > 1) {
                                                rjaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i12 = 1; i12 < split2.length; i12 += 2) {
                                                    rjaVar2.b.add(new qja(Double.parseDouble(split2[i12]), Double.parseDouble(split2[i12 + 1])));
                                                }
                                                rjaVar2.c = sjaVar3.g.getInt("score" + (size + i), 0);
                                                sjaVar3.c.add(rjaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i13 = 0; i13 < read; i13++) {
                                    rjaVar.b.add(new qja((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                rjaVar.c = sjaVar3.g.getInt("score" + sjaVar3.c.size(), 0);
                                sjaVar3.c.add(rjaVar);
                            }
                            if (sjaVar3.h) {
                                split = string.split("\\|");
                                int size2 = sjaVar3.c.size();
                                while (i < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            ef4.g(e3, true);
                            return;
                        }
                }
            }
        };
        sjaVar.f = context;
        sjaVar.e = wl3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        sjaVar.g = sharedPreferences;
        sjaVar.h = sharedPreferences.getBoolean("learning", false);
        sjaVar.a = sharedPreferences.getInt("scoreall", 0);
        sja.m.postRunnable(new Runnable() { // from class: pja
            /* JADX WARN: Removed duplicated region for block: B:133:0x042c  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                oja ojaVar;
                int e;
                double d;
                long j;
                ArrayList arrayList;
                String string;
                String[] split;
                int i;
                switch (b) {
                    case 0:
                        sja sjaVar2 = sjaVar;
                        if (sjaVar2.j.get()) {
                            return;
                        }
                        sjaVar2.k.set(false);
                        sjaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (sjaVar2) {
                            if (sjaVar2.b.size() < 8) {
                                sjaVar2.j.set(false);
                            } else {
                                ArrayList f = sja.f(sjaVar2.b);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add((qja) f.get(0));
                                double d2 = 0.0d;
                                for (int i2 = 1; i2 < f.size(); i2++) {
                                    qja qjaVar = (qja) f.get(i2 - 1);
                                    qja qjaVar2 = (qja) f.get(i2);
                                    qjaVar.getClass();
                                    d2 += qjaVar.a(qjaVar2.a, qjaVar2.b);
                                }
                                double d3 = d2 / 47.0d;
                                int i3 = 1;
                                double d4 = 0.0d;
                                while (i3 < f.size()) {
                                    int i4 = i3 - 1;
                                    qja qjaVar3 = (qja) f.get(i4);
                                    qja qjaVar4 = (qja) f.get(i3);
                                    qjaVar3.getClass();
                                    ArrayList arrayList3 = arrayList2;
                                    double a = qjaVar3.a(qjaVar4.a, qjaVar4.b);
                                    double d5 = d4 + a;
                                    if (d5 >= d3) {
                                        double d6 = (d3 - d4) / a;
                                        j = currentTimeMillis;
                                        qja qjaVar5 = new qja(((((qja) f.get(i3)).a - ((qja) f.get(i4)).a) * d6) + ((qja) f.get(i4)).a, ((((qja) f.get(i3)).b - ((qja) f.get(i4)).b) * d6) + ((qja) f.get(i4)).b);
                                        arrayList = arrayList3;
                                        arrayList.add(qjaVar5);
                                        f.add(i3, qjaVar5);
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
                                    arrayList4.add((qja) a10.g(1, f));
                                }
                                ArrayList f2 = sja.f(arrayList4);
                                qja b3 = sja.b(f2);
                                double atan2 = Math.atan2(b3.b - ((qja) f2.get(0)).b, b3.a - ((qja) f2.get(0)).a);
                                qja b4 = sja.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i5 = 0;
                                while (i5 < f2.size()) {
                                    qja qjaVar6 = (qja) f2.get(i5);
                                    double d7 = qjaVar6.a;
                                    double d8 = b4.a;
                                    double d9 = d7 - d8;
                                    double d10 = sin;
                                    double d11 = qjaVar6.b;
                                    double d12 = b4.b;
                                    double d13 = d11 - d12;
                                    qjaVar6.b = (d13 * cos) + (d9 * d10) + d12;
                                    qjaVar6.a = ((d9 * cos) - (d13 * d10)) + d8;
                                    i5++;
                                    sin = d10;
                                }
                                qja b5 = sja.b(f2);
                                double d14 = -b5.a;
                                double d15 = -b5.b;
                                for (int i6 = 0; i6 < f2.size(); i6++) {
                                    qja qjaVar7 = (qja) f2.get(i6);
                                    qjaVar7.a += d14;
                                    qjaVar7.b += d15;
                                }
                                w36 a2 = sja.a(f2);
                                double d16 = a2.d - a2.b;
                                double d17 = a2.e - a2.c;
                                for (int i7 = 0; i7 < f2.size(); i7++) {
                                    qja qjaVar8 = (qja) f2.get(i7);
                                    qjaVar8.a = (250.0d / d16) * qjaVar8.a;
                                    qjaVar8.b = (250.0d / d17) * qjaVar8.b;
                                }
                                qja b6 = sja.b(f2);
                                double d18 = Double.MAX_VALUE;
                                int i8 = -1;
                                int i9 = -1;
                                for (int i10 = 0; i10 < sjaVar2.c.size(); i10++) {
                                    ArrayList arrayList5 = ((rja) sjaVar2.c.get(i10)).b;
                                    double d19 = -0.37081471193057003d;
                                    double d20 = sja.d(f2, b6, arrayList5, -0.37081471193057003d);
                                    double d21 = d18;
                                    double d22 = -1.5707963267948966d;
                                    double d23 = 1.5707963267948966d;
                                    double d24 = 0.37081471193057003d;
                                    double d25 = sja.d(f2, b6, arrayList5, 0.37081471193057003d);
                                    while (Math.abs(d23 - d22) > 0.06981317007977318d) {
                                        if (d20 < d25) {
                                            double d26 = (0.3819660112501051d * d24) + (0.6180339887498949d * d22);
                                            double d27 = sja.d(f2, b6, arrayList5, d26);
                                            d = d19;
                                            d19 = d26;
                                            d25 = d20;
                                            d20 = d27;
                                            d23 = d24;
                                        } else {
                                            double d28 = (0.6180339887498949d * d23) + (0.3819660112501051d * d19);
                                            double d29 = sja.d(f2, b6, arrayList5, d28);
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
                                        i8 = ((rja) sjaVar2.c.get(i10)).a;
                                        d18 = min;
                                        i9 = i10;
                                    } else {
                                        d18 = d21;
                                    }
                                }
                                int i11 = 1.0d - (d18 / sja.n) < 0.8d ? -1 : i8;
                                if (i11 >= 0 && i11 < t11.c.size() && arrayList4.size() >= 1) {
                                    oja ojaVar2 = new oja(t11.o(i11));
                                    if (i11 == 4) {
                                        int e2 = sja.e(0, arrayList4);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            qja qjaVar9 = (qja) arrayList4.get(e2);
                                            qja qjaVar10 = (qja) arrayList4.get(e2 / 2);
                                            qja qjaVar11 = (qja) arrayList4.get(0);
                                            ojaVar2.b = (float) qjaVar9.a;
                                            ojaVar2.c = (float) qjaVar9.b;
                                            ojaVar2.i = (float) qjaVar10.a;
                                            ojaVar2.j = (float) qjaVar10.b;
                                            ojaVar2.d = (float) qjaVar11.a;
                                            ojaVar2.e = (float) qjaVar11.b;
                                            ojaVar2.k = 16.0f;
                                        }
                                    } else {
                                        qja b7 = sja.b(arrayList4);
                                        ojaVar2.b = (float) b7.a;
                                        ojaVar2.c = (float) b7.b;
                                        w36 a3 = sja.a(arrayList4);
                                        ojaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        ojaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i11 == 2 && (e = sja.e(1, arrayList4)) > 0) {
                                            qja qjaVar12 = (qja) arrayList4.get(e);
                                            ojaVar2.h = (float) Math.atan2(qjaVar12.b - ojaVar2.c, qjaVar12.a - ojaVar2.b);
                                        }
                                    }
                                    ojaVar = ojaVar2;
                                    if (e21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(ojaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(ojaVar != null ? " (template#" + i9 + " shape#" + i11 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    pl.e3(new g86(sjaVar2, ojaVar, i9, f2));
                                    sjaVar2.j.set(false);
                                }
                                ojaVar = null;
                                if (e21.a) {
                                }
                                pl.e3(new g86(sjaVar2, ojaVar, i9, f2));
                                sjaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        sja sjaVar3 = sjaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                rja rjaVar = new rja();
                                rjaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (sjaVar3.h && (string = sjaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size2 = sjaVar3.c.size();
                                        for (i = 0; i < split.length; i++) {
                                            rja rjaVar2 = new rja();
                                            String[] split2 = split[i].split(",");
                                            if (split2.length > 1) {
                                                rjaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i12 = 1; i12 < split2.length; i12 += 2) {
                                                    rjaVar2.b.add(new qja(Double.parseDouble(split2[i12]), Double.parseDouble(split2[i12 + 1])));
                                                }
                                                rjaVar2.c = sjaVar3.g.getInt("score" + (size2 + i), 0);
                                                sjaVar3.c.add(rjaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i13 = 0; i13 < read; i13++) {
                                    rjaVar.b.add(new qja((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                rjaVar.c = sjaVar3.g.getInt("score" + sjaVar3.c.size(), 0);
                                sjaVar3.c.add(rjaVar);
                            }
                            if (sjaVar3.h) {
                                split = string.split("\\|");
                                int size22 = sjaVar3.c.size();
                                while (i < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            ef4.g(e3, true);
                            return;
                        }
                }
            }
        });
        this.s = sjaVar;
    }

    public final void a(q11 q11Var, boolean z, yg9 yg9Var) {
        dh9 dh9Var;
        if (this.l) {
            eh9 eh9Var = this.a;
            if (eh9Var.getPainting().G || this.g == null) {
                return;
            }
            u11 currentBrush = q11Var == null ? eh9Var.getCurrentBrush() : q11Var;
            if ((currentBrush instanceof p11) || (currentBrush instanceof r11)) {
                currentBrush = new s11();
            }
            u11 u11Var = currentBrush;
            this.l = false;
            if (u11Var instanceof q11) {
                eh9Var.getPainting().E = false;
            }
            u38 painting = eh9Var.getPainting();
            painting.f.f(new q38(painting, (byte) 1));
            this.n = 0;
            this.o = 0;
            this.j = false;
            this.b = false;
            if (z && (dh9Var = eh9Var.a) != null) {
                dh9Var.Q();
            }
            sta staVar = eh9Var.getPainting().g;
            in8 in8Var = this.g;
            float a = o1f.a((float) in8Var.a, (float) in8Var.b, 0.0f, 0.0f);
            in8 in8Var2 = this.g;
            float max = Math.max(a, o1f.a((float) in8Var2.a, (float) in8Var2.b, staVar.a, 0.0f));
            in8 in8Var3 = this.g;
            float a2 = o1f.a((float) in8Var3.a, (float) in8Var3.b, 0.0f, staVar.b);
            in8 in8Var4 = this.g;
            float max2 = Math.max(max, Math.max(a2, o1f.a((float) in8Var4.a, (float) in8Var4.b, staVar.a, staVar.b))) / 0.84f;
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
            in8 in8Var5 = this.g;
            in8 in8Var6 = new in8(in8Var5.a, in8Var5.b, 1.0d);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(new tw1(this, in8Var6, u11Var, max2));
            this.x.addListener(new cu5(this, in8Var6, max2, u11Var, z, yg9Var));
            this.x.setDuration(450L);
            this.x.setInterpolator(j63.h);
            this.x.start();
            if (z) {
                wx0.h.a();
            }
        }
    }

    public final void b(s78 s78Var) {
        eh9 eh9Var = this.a;
        int currentColor = eh9Var.getCurrentColor();
        float currentWeight = eh9Var.getCurrentWeight();
        u11 currentBrush = eh9Var.getCurrentBrush();
        s78Var.c = currentColor;
        s78Var.d = currentWeight;
        s78Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        s78Var.a = this.i;
        u38 painting = eh9Var.getPainting();
        boolean z = this.f;
        bu5 bu5Var = new bu5(this, s78Var, (byte) 0);
        boolean z2 = false;
        if (painting.L == null) {
            painting.f.f(new u27(painting, s78Var, z, z2, bu5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        in8[] in8VarArr = this.m;
        if (i <= 2) {
            in8[] in8VarArr2 = new in8[i];
            System.arraycopy(in8VarArr, 0, in8VarArr2, 0, i);
            b(new s78(in8VarArr2));
            return;
        }
        Vector vector = new Vector();
        in8 in8Var = in8VarArr[0];
        in8 in8Var2 = in8VarArr[1];
        in8 in8Var3 = in8VarArr[2];
        if (in8Var3 == null || in8Var2 == null || in8Var == null) {
            return;
        }
        in8 b = in8Var2.b(in8Var);
        in8 b2 = in8Var3.b(in8Var2);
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
            double d5 = (b2.a * d2) + (in8Var2.a * 2.0d * d4 * d) + (b.a * d3);
            double d6 = (b2.b * d2) + (in8Var2.b * 2.0d * d4 * d) + (b.b * d3);
            double T1 = ((((b2.c * d2) + ((in8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * pl.T1(f, 1.0f, p1f.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
            in8 in8Var4 = new in8(d5, d6, T1);
            if (this.c) {
                in8Var4.d = true;
                this.c = false;
            }
            vector.add(in8Var4);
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
        in8[] in8VarArr3 = new in8[vector.size()];
        vector.toArray(in8VarArr3);
        b(new s78(in8VarArr3));
        System.arraycopy(in8VarArr, 1, in8VarArr, 0, 2);
        if (z) {
            this.n = 0;
        } else {
            this.n = 2;
        }
    }
}
