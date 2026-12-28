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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rw5 {
    public static final h63 B = new h63(0.0d, 0.5d, 0.0d, 1.0d);
    public n21 A;
    public final ui9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public hp8 g;
    public hp8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final ela s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final hp8[] m = new hp8[3];
    public final float[] u = new float[2];
    public final ow5 y = new ow5(this, (byte) 1);

    /* JADX WARN: Type inference failed for: r3v6, types: [bla] */
    public rw5(ui9 ui9Var) {
        final byte b = 1;
        this.a = ui9Var;
        Context context = ui9Var.getContext();
        en3 en3Var = new en3(this, (byte) 20);
        final ela elaVar = new ela();
        elaVar.b = new ArrayList();
        elaVar.c = new ArrayList();
        elaVar.i = null;
        final byte b2 = 0;
        elaVar.j = new AtomicBoolean(false);
        elaVar.k = new AtomicBoolean(false);
        elaVar.l = new Runnable() { // from class: bla
            /* JADX WARN: Removed duplicated region for block: B:133:0x042c  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                ala alaVar;
                int e;
                double d;
                long j;
                ArrayList arrayList;
                String string;
                String[] split;
                int i;
                switch (b2) {
                    case 0:
                        ela elaVar2 = elaVar;
                        if (elaVar2.j.get()) {
                            return;
                        }
                        elaVar2.k.set(false);
                        elaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (elaVar2) {
                            if (elaVar2.b.size() < 8) {
                                elaVar2.j.set(false);
                            } else {
                                ArrayList f = ela.f(elaVar2.b);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add((cla) f.get(0));
                                double d2 = 0.0d;
                                for (int i2 = 1; i2 < f.size(); i2++) {
                                    cla claVar = (cla) f.get(i2 - 1);
                                    cla claVar2 = (cla) f.get(i2);
                                    claVar.getClass();
                                    d2 += claVar.a(claVar2.a, claVar2.b);
                                }
                                double d3 = d2 / 47.0d;
                                int i3 = 1;
                                double d4 = 0.0d;
                                while (i3 < f.size()) {
                                    int i4 = i3 - 1;
                                    cla claVar3 = (cla) f.get(i4);
                                    cla claVar4 = (cla) f.get(i3);
                                    claVar3.getClass();
                                    ArrayList arrayList3 = arrayList2;
                                    double a = claVar3.a(claVar4.a, claVar4.b);
                                    double d5 = d4 + a;
                                    if (d5 >= d3) {
                                        double d6 = (d3 - d4) / a;
                                        j = currentTimeMillis;
                                        cla claVar5 = new cla(((((cla) f.get(i3)).a - ((cla) f.get(i4)).a) * d6) + ((cla) f.get(i4)).a, ((((cla) f.get(i3)).b - ((cla) f.get(i4)).b) * d6) + ((cla) f.get(i4)).b);
                                        arrayList = arrayList3;
                                        arrayList.add(claVar5);
                                        f.add(i3, claVar5);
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
                                    arrayList4.add((cla) h50.g(1, f));
                                }
                                ArrayList f2 = ela.f(arrayList4);
                                cla b3 = ela.b(f2);
                                double atan2 = Math.atan2(b3.b - ((cla) f2.get(0)).b, b3.a - ((cla) f2.get(0)).a);
                                cla b4 = ela.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i5 = 0;
                                while (i5 < f2.size()) {
                                    cla claVar6 = (cla) f2.get(i5);
                                    double d7 = claVar6.a;
                                    double d8 = b4.a;
                                    double d9 = d7 - d8;
                                    double d10 = sin;
                                    double d11 = claVar6.b;
                                    double d12 = b4.b;
                                    double d13 = d11 - d12;
                                    claVar6.b = (d13 * cos) + (d9 * d10) + d12;
                                    claVar6.a = ((d9 * cos) - (d13 * d10)) + d8;
                                    i5++;
                                    sin = d10;
                                }
                                cla b5 = ela.b(f2);
                                double d14 = -b5.a;
                                double d15 = -b5.b;
                                for (int i6 = 0; i6 < f2.size(); i6++) {
                                    cla claVar7 = (cla) f2.get(i6);
                                    claVar7.a += d14;
                                    claVar7.b += d15;
                                }
                                n66 a2 = ela.a(f2);
                                double d16 = a2.d - a2.b;
                                double d17 = a2.e - a2.c;
                                for (int i7 = 0; i7 < f2.size(); i7++) {
                                    cla claVar8 = (cla) f2.get(i7);
                                    claVar8.a = (250.0d / d16) * claVar8.a;
                                    claVar8.b = (250.0d / d17) * claVar8.b;
                                }
                                cla b6 = ela.b(f2);
                                double d18 = Double.MAX_VALUE;
                                int i8 = -1;
                                int i9 = -1;
                                for (int i10 = 0; i10 < elaVar2.c.size(); i10++) {
                                    ArrayList arrayList5 = ((dla) elaVar2.c.get(i10)).b;
                                    double d19 = -0.37081471193057003d;
                                    double d20 = ela.d(f2, b6, arrayList5, -0.37081471193057003d);
                                    double d21 = d18;
                                    double d22 = -1.5707963267948966d;
                                    double d23 = 1.5707963267948966d;
                                    double d24 = 0.37081471193057003d;
                                    double d25 = ela.d(f2, b6, arrayList5, 0.37081471193057003d);
                                    while (Math.abs(d23 - d22) > 0.06981317007977318d) {
                                        if (d20 < d25) {
                                            double d26 = (0.3819660112501051d * d24) + (0.6180339887498949d * d22);
                                            double d27 = ela.d(f2, b6, arrayList5, d26);
                                            d = d19;
                                            d19 = d26;
                                            d25 = d20;
                                            d20 = d27;
                                            d23 = d24;
                                        } else {
                                            double d28 = (0.6180339887498949d * d23) + (0.3819660112501051d * d19);
                                            double d29 = ela.d(f2, b6, arrayList5, d28);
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
                                        i8 = ((dla) elaVar2.c.get(i10)).a;
                                        d18 = min;
                                        i9 = i10;
                                    } else {
                                        d18 = d21;
                                    }
                                }
                                int i11 = 1.0d - (d18 / ela.n) < 0.8d ? -1 : i8;
                                if (i11 >= 0 && i11 < m21.c.size() && arrayList4.size() >= 1) {
                                    ala alaVar2 = new ala(m21.o(i11));
                                    if (i11 == 4) {
                                        int e2 = ela.e(0, arrayList4);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            cla claVar9 = (cla) arrayList4.get(e2);
                                            cla claVar10 = (cla) arrayList4.get(e2 / 2);
                                            cla claVar11 = (cla) arrayList4.get(0);
                                            alaVar2.b = (float) claVar9.a;
                                            alaVar2.c = (float) claVar9.b;
                                            alaVar2.i = (float) claVar10.a;
                                            alaVar2.j = (float) claVar10.b;
                                            alaVar2.d = (float) claVar11.a;
                                            alaVar2.e = (float) claVar11.b;
                                            alaVar2.k = 16.0f;
                                        }
                                    } else {
                                        cla b7 = ela.b(arrayList4);
                                        alaVar2.b = (float) b7.a;
                                        alaVar2.c = (float) b7.b;
                                        n66 a3 = ela.a(arrayList4);
                                        alaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        alaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i11 == 2 && (e = ela.e(1, arrayList4)) > 0) {
                                            cla claVar12 = (cla) arrayList4.get(e);
                                            alaVar2.h = (float) Math.atan2(claVar12.b - alaVar2.c, claVar12.a - alaVar2.b);
                                        }
                                    }
                                    alaVar = alaVar2;
                                    if (y21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(alaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(alaVar != null ? " (template#" + i9 + " shape#" + i11 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    nm.h3(new ua6(elaVar2, alaVar, i9, f2));
                                    elaVar2.j.set(false);
                                }
                                alaVar = null;
                                if (y21.a) {
                                }
                                nm.h3(new ua6(elaVar2, alaVar, i9, f2));
                                elaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        ela elaVar3 = elaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                dla dlaVar = new dla();
                                dlaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (elaVar3.h && (string = elaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size = elaVar3.c.size();
                                        for (i = 0; i < split.length; i++) {
                                            dla dlaVar2 = new dla();
                                            String[] split2 = split[i].split(",");
                                            if (split2.length > 1) {
                                                dlaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i12 = 1; i12 < split2.length; i12 += 2) {
                                                    dlaVar2.b.add(new cla(Double.parseDouble(split2[i12]), Double.parseDouble(split2[i12 + 1])));
                                                }
                                                dlaVar2.c = elaVar3.g.getInt("score" + (size + i), 0);
                                                elaVar3.c.add(dlaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i13 = 0; i13 < read; i13++) {
                                    dlaVar.b.add(new cla((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                dlaVar.c = elaVar3.g.getInt("score" + elaVar3.c.size(), 0);
                                elaVar3.c.add(dlaVar);
                            }
                            if (elaVar3.h) {
                                split = string.split("\\|");
                                int size2 = elaVar3.c.size();
                                while (i < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            tg4.g(e3, true);
                            return;
                        }
                }
            }
        };
        elaVar.f = context;
        elaVar.e = en3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        elaVar.g = sharedPreferences;
        elaVar.h = sharedPreferences.getBoolean("learning", false);
        elaVar.a = sharedPreferences.getInt("scoreall", 0);
        ela.m.postRunnable(new Runnable() { // from class: bla
            /* JADX WARN: Removed duplicated region for block: B:133:0x042c  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                ala alaVar;
                int e;
                double d;
                long j;
                ArrayList arrayList;
                String string;
                String[] split;
                int i;
                switch (b) {
                    case 0:
                        ela elaVar2 = elaVar;
                        if (elaVar2.j.get()) {
                            return;
                        }
                        elaVar2.k.set(false);
                        elaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (elaVar2) {
                            if (elaVar2.b.size() < 8) {
                                elaVar2.j.set(false);
                            } else {
                                ArrayList f = ela.f(elaVar2.b);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add((cla) f.get(0));
                                double d2 = 0.0d;
                                for (int i2 = 1; i2 < f.size(); i2++) {
                                    cla claVar = (cla) f.get(i2 - 1);
                                    cla claVar2 = (cla) f.get(i2);
                                    claVar.getClass();
                                    d2 += claVar.a(claVar2.a, claVar2.b);
                                }
                                double d3 = d2 / 47.0d;
                                int i3 = 1;
                                double d4 = 0.0d;
                                while (i3 < f.size()) {
                                    int i4 = i3 - 1;
                                    cla claVar3 = (cla) f.get(i4);
                                    cla claVar4 = (cla) f.get(i3);
                                    claVar3.getClass();
                                    ArrayList arrayList3 = arrayList2;
                                    double a = claVar3.a(claVar4.a, claVar4.b);
                                    double d5 = d4 + a;
                                    if (d5 >= d3) {
                                        double d6 = (d3 - d4) / a;
                                        j = currentTimeMillis;
                                        cla claVar5 = new cla(((((cla) f.get(i3)).a - ((cla) f.get(i4)).a) * d6) + ((cla) f.get(i4)).a, ((((cla) f.get(i3)).b - ((cla) f.get(i4)).b) * d6) + ((cla) f.get(i4)).b);
                                        arrayList = arrayList3;
                                        arrayList.add(claVar5);
                                        f.add(i3, claVar5);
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
                                    arrayList4.add((cla) h50.g(1, f));
                                }
                                ArrayList f2 = ela.f(arrayList4);
                                cla b3 = ela.b(f2);
                                double atan2 = Math.atan2(b3.b - ((cla) f2.get(0)).b, b3.a - ((cla) f2.get(0)).a);
                                cla b4 = ela.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i5 = 0;
                                while (i5 < f2.size()) {
                                    cla claVar6 = (cla) f2.get(i5);
                                    double d7 = claVar6.a;
                                    double d8 = b4.a;
                                    double d9 = d7 - d8;
                                    double d10 = sin;
                                    double d11 = claVar6.b;
                                    double d12 = b4.b;
                                    double d13 = d11 - d12;
                                    claVar6.b = (d13 * cos) + (d9 * d10) + d12;
                                    claVar6.a = ((d9 * cos) - (d13 * d10)) + d8;
                                    i5++;
                                    sin = d10;
                                }
                                cla b5 = ela.b(f2);
                                double d14 = -b5.a;
                                double d15 = -b5.b;
                                for (int i6 = 0; i6 < f2.size(); i6++) {
                                    cla claVar7 = (cla) f2.get(i6);
                                    claVar7.a += d14;
                                    claVar7.b += d15;
                                }
                                n66 a2 = ela.a(f2);
                                double d16 = a2.d - a2.b;
                                double d17 = a2.e - a2.c;
                                for (int i7 = 0; i7 < f2.size(); i7++) {
                                    cla claVar8 = (cla) f2.get(i7);
                                    claVar8.a = (250.0d / d16) * claVar8.a;
                                    claVar8.b = (250.0d / d17) * claVar8.b;
                                }
                                cla b6 = ela.b(f2);
                                double d18 = Double.MAX_VALUE;
                                int i8 = -1;
                                int i9 = -1;
                                for (int i10 = 0; i10 < elaVar2.c.size(); i10++) {
                                    ArrayList arrayList5 = ((dla) elaVar2.c.get(i10)).b;
                                    double d19 = -0.37081471193057003d;
                                    double d20 = ela.d(f2, b6, arrayList5, -0.37081471193057003d);
                                    double d21 = d18;
                                    double d22 = -1.5707963267948966d;
                                    double d23 = 1.5707963267948966d;
                                    double d24 = 0.37081471193057003d;
                                    double d25 = ela.d(f2, b6, arrayList5, 0.37081471193057003d);
                                    while (Math.abs(d23 - d22) > 0.06981317007977318d) {
                                        if (d20 < d25) {
                                            double d26 = (0.3819660112501051d * d24) + (0.6180339887498949d * d22);
                                            double d27 = ela.d(f2, b6, arrayList5, d26);
                                            d = d19;
                                            d19 = d26;
                                            d25 = d20;
                                            d20 = d27;
                                            d23 = d24;
                                        } else {
                                            double d28 = (0.6180339887498949d * d23) + (0.3819660112501051d * d19);
                                            double d29 = ela.d(f2, b6, arrayList5, d28);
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
                                        i8 = ((dla) elaVar2.c.get(i10)).a;
                                        d18 = min;
                                        i9 = i10;
                                    } else {
                                        d18 = d21;
                                    }
                                }
                                int i11 = 1.0d - (d18 / ela.n) < 0.8d ? -1 : i8;
                                if (i11 >= 0 && i11 < m21.c.size() && arrayList4.size() >= 1) {
                                    ala alaVar2 = new ala(m21.o(i11));
                                    if (i11 == 4) {
                                        int e2 = ela.e(0, arrayList4);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            cla claVar9 = (cla) arrayList4.get(e2);
                                            cla claVar10 = (cla) arrayList4.get(e2 / 2);
                                            cla claVar11 = (cla) arrayList4.get(0);
                                            alaVar2.b = (float) claVar9.a;
                                            alaVar2.c = (float) claVar9.b;
                                            alaVar2.i = (float) claVar10.a;
                                            alaVar2.j = (float) claVar10.b;
                                            alaVar2.d = (float) claVar11.a;
                                            alaVar2.e = (float) claVar11.b;
                                            alaVar2.k = 16.0f;
                                        }
                                    } else {
                                        cla b7 = ela.b(arrayList4);
                                        alaVar2.b = (float) b7.a;
                                        alaVar2.c = (float) b7.b;
                                        n66 a3 = ela.a(arrayList4);
                                        alaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        alaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i11 == 2 && (e = ela.e(1, arrayList4)) > 0) {
                                            cla claVar12 = (cla) arrayList4.get(e);
                                            alaVar2.h = (float) Math.atan2(claVar12.b - alaVar2.c, claVar12.a - alaVar2.b);
                                        }
                                    }
                                    alaVar = alaVar2;
                                    if (y21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(alaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(alaVar != null ? " (template#" + i9 + " shape#" + i11 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    nm.h3(new ua6(elaVar2, alaVar, i9, f2));
                                    elaVar2.j.set(false);
                                }
                                alaVar = null;
                                if (y21.a) {
                                }
                                nm.h3(new ua6(elaVar2, alaVar, i9, f2));
                                elaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        ela elaVar3 = elaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                dla dlaVar = new dla();
                                dlaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (elaVar3.h && (string = elaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size2 = elaVar3.c.size();
                                        for (i = 0; i < split.length; i++) {
                                            dla dlaVar2 = new dla();
                                            String[] split2 = split[i].split(",");
                                            if (split2.length > 1) {
                                                dlaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i12 = 1; i12 < split2.length; i12 += 2) {
                                                    dlaVar2.b.add(new cla(Double.parseDouble(split2[i12]), Double.parseDouble(split2[i12 + 1])));
                                                }
                                                dlaVar2.c = elaVar3.g.getInt("score" + (size2 + i), 0);
                                                elaVar3.c.add(dlaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i13 = 0; i13 < read; i13++) {
                                    dlaVar.b.add(new cla((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                dlaVar.c = elaVar3.g.getInt("score" + elaVar3.c.size(), 0);
                                elaVar3.c.add(dlaVar);
                            }
                            if (elaVar3.h) {
                                split = string.split("\\|");
                                int size22 = elaVar3.c.size();
                                while (i < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            tg4.g(e3, true);
                            return;
                        }
                }
            }
        });
        this.s = elaVar;
    }

    public final void a(j21 j21Var, boolean z, oi9 oi9Var) {
        ti9 ti9Var;
        if (this.l) {
            ui9 ui9Var = this.a;
            if (ui9Var.getPainting().G || this.g == null) {
                return;
            }
            n21 currentBrush = j21Var == null ? ui9Var.getCurrentBrush() : j21Var;
            if ((currentBrush instanceof i21) || (currentBrush instanceof k21)) {
                currentBrush = new l21();
            }
            n21 n21Var = currentBrush;
            this.l = false;
            if (n21Var instanceof j21) {
                ui9Var.getPainting().E = false;
            }
            i68 painting = ui9Var.getPainting();
            painting.f.f(new f68(painting, (byte) 1));
            this.n = 0;
            this.o = 0;
            this.j = false;
            this.b = false;
            if (z && (ti9Var = ui9Var.a) != null) {
                ti9Var.N0();
            }
            uua uuaVar = ui9Var.getPainting().g;
            hp8 hp8Var = this.g;
            float a = srh.a((float) hp8Var.a, (float) hp8Var.b, 0.0f, 0.0f);
            hp8 hp8Var2 = this.g;
            float max = Math.max(a, srh.a((float) hp8Var2.a, (float) hp8Var2.b, uuaVar.a, 0.0f));
            hp8 hp8Var3 = this.g;
            float a2 = srh.a((float) hp8Var3.a, (float) hp8Var3.b, 0.0f, uuaVar.b);
            hp8 hp8Var4 = this.g;
            float max2 = Math.max(max, Math.max(a2, srh.a((float) hp8Var4.a, (float) hp8Var4.b, uuaVar.a, uuaVar.b))) / 0.84f;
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
            hp8 hp8Var5 = this.g;
            hp8 hp8Var6 = new hp8(hp8Var5.a, hp8Var5.b, 1.0d);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(new uw1(this, hp8Var6, n21Var, max2));
            this.x.addListener(new qw5(this, hp8Var6, max2, n21Var, z, oi9Var));
            this.x.setDuration(450L);
            this.x.setInterpolator(h63.h);
            this.x.start();
            if (z) {
                oy0.h.a();
            }
        }
    }

    public final void b(ca8 ca8Var) {
        ui9 ui9Var = this.a;
        int currentColor = ui9Var.getCurrentColor();
        float currentWeight = ui9Var.getCurrentWeight();
        n21 currentBrush = ui9Var.getCurrentBrush();
        ca8Var.c = currentColor;
        ca8Var.d = currentWeight;
        ca8Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        ca8Var.a = this.i;
        i68 painting = ui9Var.getPainting();
        boolean z = this.f;
        pw5 pw5Var = new pw5(this, ca8Var, (byte) 0);
        boolean z2 = false;
        if (painting.L == null) {
            painting.f.f(new r47(painting, ca8Var, z, z2, pw5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        hp8[] hp8VarArr = this.m;
        if (i <= 2) {
            hp8[] hp8VarArr2 = new hp8[i];
            System.arraycopy(hp8VarArr, 0, hp8VarArr2, 0, i);
            b(new ca8(hp8VarArr2));
            return;
        }
        Vector vector = new Vector();
        hp8 hp8Var = hp8VarArr[0];
        hp8 hp8Var2 = hp8VarArr[1];
        hp8 hp8Var3 = hp8VarArr[2];
        if (hp8Var3 == null || hp8Var2 == null || hp8Var == null) {
            return;
        }
        hp8 b = hp8Var2.b(hp8Var);
        hp8 b2 = hp8Var3.b(hp8Var2);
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
            double d5 = (b2.a * d2) + (hp8Var2.a * 2.0d * d4 * d) + (b.a * d3);
            double d6 = (b2.b * d2) + (hp8Var2.b * 2.0d * d4 * d) + (b.b * d3);
            double V1 = ((((b2.c * d2) + ((hp8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * nm.V1(f, 1.0f, trh.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
            hp8 hp8Var4 = new hp8(d5, d6, V1);
            if (this.c) {
                hp8Var4.d = true;
                this.c = false;
            }
            vector.add(hp8Var4);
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
        hp8[] hp8VarArr3 = new hp8[vector.size()];
        vector.toArray(hp8VarArr3);
        b(new ca8(hp8VarArr3));
        System.arraycopy(hp8VarArr, 1, hp8VarArr, 0, 2);
        if (z) {
            this.n = 0;
        } else {
            this.n = 2;
        }
    }
}
