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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ar5 {
    public static final t43 B = new t43(0.0d, 0.5d, 0.0d, 1.0d);
    public w01 A;
    public final xc9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public xi8 g;
    public xi8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final kfa s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final xi8[] m = new xi8[3];
    public final float[] u = new float[2];
    public final xq5 y = new xq5(this, (byte) 1);

    /* JADX WARN: Type inference failed for: r3v6, types: [hfa] */
    public ar5(xc9 xc9Var) {
        final byte b = 1;
        this.a = xc9Var;
        Context context = xc9Var.getContext();
        ik3 ik3Var = new ik3(this, (byte) 19);
        final kfa kfaVar = new kfa();
        kfaVar.b = new ArrayList();
        kfaVar.c = new ArrayList();
        kfaVar.i = null;
        final byte b2 = 0;
        kfaVar.j = new AtomicBoolean(false);
        kfaVar.k = new AtomicBoolean(false);
        kfaVar.l = new Runnable() { // from class: hfa
            /* JADX WARN: Removed duplicated region for block: B:133:0x042c  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                gfa gfaVar;
                int e;
                double d;
                long j;
                ArrayList arrayList;
                String string;
                String[] split;
                int i;
                switch (b2) {
                    case 0:
                        kfa kfaVar2 = kfaVar;
                        if (kfaVar2.j.get()) {
                            return;
                        }
                        kfaVar2.k.set(false);
                        kfaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (kfaVar2) {
                            if (kfaVar2.b.size() < 8) {
                                kfaVar2.j.set(false);
                            } else {
                                ArrayList f = kfa.f(kfaVar2.b);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add((ifa) f.get(0));
                                double d2 = 0.0d;
                                for (int i2 = 1; i2 < f.size(); i2++) {
                                    ifa ifaVar = (ifa) f.get(i2 - 1);
                                    ifa ifaVar2 = (ifa) f.get(i2);
                                    ifaVar.getClass();
                                    d2 += ifaVar.a(ifaVar2.a, ifaVar2.b);
                                }
                                double d3 = d2 / 47.0d;
                                int i3 = 1;
                                double d4 = 0.0d;
                                while (i3 < f.size()) {
                                    int i4 = i3 - 1;
                                    ifa ifaVar3 = (ifa) f.get(i4);
                                    ifa ifaVar4 = (ifa) f.get(i3);
                                    ifaVar3.getClass();
                                    ArrayList arrayList3 = arrayList2;
                                    double a = ifaVar3.a(ifaVar4.a, ifaVar4.b);
                                    double d5 = d4 + a;
                                    if (d5 >= d3) {
                                        double d6 = (d3 - d4) / a;
                                        j = currentTimeMillis;
                                        ifa ifaVar5 = new ifa(((((ifa) f.get(i3)).a - ((ifa) f.get(i4)).a) * d6) + ((ifa) f.get(i4)).a, ((((ifa) f.get(i3)).b - ((ifa) f.get(i4)).b) * d6) + ((ifa) f.get(i4)).b);
                                        arrayList = arrayList3;
                                        arrayList.add(ifaVar5);
                                        f.add(i3, ifaVar5);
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
                                    arrayList4.add((ifa) b00.g(1, f));
                                }
                                ArrayList f2 = kfa.f(arrayList4);
                                ifa b3 = kfa.b(f2);
                                double atan2 = Math.atan2(b3.b - ((ifa) f2.get(0)).b, b3.a - ((ifa) f2.get(0)).a);
                                ifa b4 = kfa.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i5 = 0;
                                while (i5 < f2.size()) {
                                    ifa ifaVar6 = (ifa) f2.get(i5);
                                    double d7 = ifaVar6.a;
                                    double d8 = b4.a;
                                    double d9 = d7 - d8;
                                    double d10 = sin;
                                    double d11 = ifaVar6.b;
                                    double d12 = b4.b;
                                    double d13 = d11 - d12;
                                    ifaVar6.b = (d13 * cos) + (d9 * d10) + d12;
                                    ifaVar6.a = ((d9 * cos) - (d13 * d10)) + d8;
                                    i5++;
                                    sin = d10;
                                }
                                ifa b5 = kfa.b(f2);
                                double d14 = -b5.a;
                                double d15 = -b5.b;
                                for (int i6 = 0; i6 < f2.size(); i6++) {
                                    ifa ifaVar7 = (ifa) f2.get(i6);
                                    ifaVar7.a += d14;
                                    ifaVar7.b += d15;
                                }
                                r06 a2 = kfa.a(f2);
                                double d16 = a2.d - a2.b;
                                double d17 = a2.e - a2.c;
                                for (int i7 = 0; i7 < f2.size(); i7++) {
                                    ifa ifaVar8 = (ifa) f2.get(i7);
                                    ifaVar8.a = (250.0d / d16) * ifaVar8.a;
                                    ifaVar8.b = (250.0d / d17) * ifaVar8.b;
                                }
                                ifa b6 = kfa.b(f2);
                                double d18 = Double.MAX_VALUE;
                                int i8 = -1;
                                int i9 = -1;
                                for (int i10 = 0; i10 < kfaVar2.c.size(); i10++) {
                                    ArrayList arrayList5 = ((jfa) kfaVar2.c.get(i10)).b;
                                    double d19 = -0.37081471193057003d;
                                    double d20 = kfa.d(f2, b6, arrayList5, -0.37081471193057003d);
                                    double d21 = d18;
                                    double d22 = -1.5707963267948966d;
                                    double d23 = 1.5707963267948966d;
                                    double d24 = 0.37081471193057003d;
                                    double d25 = kfa.d(f2, b6, arrayList5, 0.37081471193057003d);
                                    while (Math.abs(d23 - d22) > 0.06981317007977318d) {
                                        if (d20 < d25) {
                                            double d26 = (0.3819660112501051d * d24) + (0.6180339887498949d * d22);
                                            double d27 = kfa.d(f2, b6, arrayList5, d26);
                                            d = d19;
                                            d19 = d26;
                                            d25 = d20;
                                            d20 = d27;
                                            d23 = d24;
                                        } else {
                                            double d28 = (0.6180339887498949d * d23) + (0.3819660112501051d * d19);
                                            double d29 = kfa.d(f2, b6, arrayList5, d28);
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
                                        i8 = ((jfa) kfaVar2.c.get(i10)).a;
                                        d18 = min;
                                        i9 = i10;
                                    } else {
                                        d18 = d21;
                                    }
                                }
                                int i11 = 1.0d - (d18 / kfa.n) < 0.8d ? -1 : i8;
                                if (i11 >= 0 && i11 < v01.c.size() && arrayList4.size() >= 1) {
                                    gfa gfaVar2 = new gfa(v01.o(i11));
                                    if (i11 == 4) {
                                        int e2 = kfa.e(0, arrayList4);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            ifa ifaVar9 = (ifa) arrayList4.get(e2);
                                            ifa ifaVar10 = (ifa) arrayList4.get(e2 / 2);
                                            ifa ifaVar11 = (ifa) arrayList4.get(0);
                                            gfaVar2.b = (float) ifaVar9.a;
                                            gfaVar2.c = (float) ifaVar9.b;
                                            gfaVar2.i = (float) ifaVar10.a;
                                            gfaVar2.j = (float) ifaVar10.b;
                                            gfaVar2.d = (float) ifaVar11.a;
                                            gfaVar2.e = (float) ifaVar11.b;
                                            gfaVar2.k = 16.0f;
                                        }
                                    } else {
                                        ifa b7 = kfa.b(arrayList4);
                                        gfaVar2.b = (float) b7.a;
                                        gfaVar2.c = (float) b7.b;
                                        r06 a3 = kfa.a(arrayList4);
                                        gfaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        gfaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i11 == 2 && (e = kfa.e(1, arrayList4)) > 0) {
                                            ifa ifaVar12 = (ifa) arrayList4.get(e);
                                            gfaVar2.h = (float) Math.atan2(ifaVar12.b - gfaVar2.c, ifaVar12.a - gfaVar2.b);
                                        }
                                    }
                                    gfaVar = gfaVar2;
                                    if (g11.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(gfaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(gfaVar != null ? " (template#" + i9 + " shape#" + i11 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    gl.d3(new a56(kfaVar2, gfaVar, i9, f2));
                                    kfaVar2.j.set(false);
                                }
                                gfaVar = null;
                                if (g11.a) {
                                }
                                gl.d3(new a56(kfaVar2, gfaVar, i9, f2));
                                kfaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        kfa kfaVar3 = kfaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                jfa jfaVar = new jfa();
                                jfaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (kfaVar3.h && (string = kfaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size = kfaVar3.c.size();
                                        for (i = 0; i < split.length; i++) {
                                            jfa jfaVar2 = new jfa();
                                            String[] split2 = split[i].split(",");
                                            if (split2.length > 1) {
                                                jfaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i12 = 1; i12 < split2.length; i12 += 2) {
                                                    jfaVar2.b.add(new ifa(Double.parseDouble(split2[i12]), Double.parseDouble(split2[i12 + 1])));
                                                }
                                                jfaVar2.c = kfaVar3.g.getInt("score" + (size + i), 0);
                                                kfaVar3.c.add(jfaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i13 = 0; i13 < read; i13++) {
                                    jfaVar.b.add(new ifa((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                jfaVar.c = kfaVar3.g.getInt("score" + kfaVar3.c.size(), 0);
                                kfaVar3.c.add(jfaVar);
                            }
                            if (kfaVar3.h) {
                                split = string.split("\\|");
                                int size2 = kfaVar3.c.size();
                                while (i < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            yc4.g(e3, true);
                            return;
                        }
                }
            }
        };
        kfaVar.f = context;
        kfaVar.e = ik3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        kfaVar.g = sharedPreferences;
        kfaVar.h = sharedPreferences.getBoolean("learning", false);
        kfaVar.a = sharedPreferences.getInt("scoreall", 0);
        kfa.m.postRunnable(new Runnable() { // from class: hfa
            /* JADX WARN: Removed duplicated region for block: B:133:0x042c  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                gfa gfaVar;
                int e;
                double d;
                long j;
                ArrayList arrayList;
                String string;
                String[] split;
                int i;
                switch (b) {
                    case 0:
                        kfa kfaVar2 = kfaVar;
                        if (kfaVar2.j.get()) {
                            return;
                        }
                        kfaVar2.k.set(false);
                        kfaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (kfaVar2) {
                            if (kfaVar2.b.size() < 8) {
                                kfaVar2.j.set(false);
                            } else {
                                ArrayList f = kfa.f(kfaVar2.b);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add((ifa) f.get(0));
                                double d2 = 0.0d;
                                for (int i2 = 1; i2 < f.size(); i2++) {
                                    ifa ifaVar = (ifa) f.get(i2 - 1);
                                    ifa ifaVar2 = (ifa) f.get(i2);
                                    ifaVar.getClass();
                                    d2 += ifaVar.a(ifaVar2.a, ifaVar2.b);
                                }
                                double d3 = d2 / 47.0d;
                                int i3 = 1;
                                double d4 = 0.0d;
                                while (i3 < f.size()) {
                                    int i4 = i3 - 1;
                                    ifa ifaVar3 = (ifa) f.get(i4);
                                    ifa ifaVar4 = (ifa) f.get(i3);
                                    ifaVar3.getClass();
                                    ArrayList arrayList3 = arrayList2;
                                    double a = ifaVar3.a(ifaVar4.a, ifaVar4.b);
                                    double d5 = d4 + a;
                                    if (d5 >= d3) {
                                        double d6 = (d3 - d4) / a;
                                        j = currentTimeMillis;
                                        ifa ifaVar5 = new ifa(((((ifa) f.get(i3)).a - ((ifa) f.get(i4)).a) * d6) + ((ifa) f.get(i4)).a, ((((ifa) f.get(i3)).b - ((ifa) f.get(i4)).b) * d6) + ((ifa) f.get(i4)).b);
                                        arrayList = arrayList3;
                                        arrayList.add(ifaVar5);
                                        f.add(i3, ifaVar5);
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
                                    arrayList4.add((ifa) b00.g(1, f));
                                }
                                ArrayList f2 = kfa.f(arrayList4);
                                ifa b3 = kfa.b(f2);
                                double atan2 = Math.atan2(b3.b - ((ifa) f2.get(0)).b, b3.a - ((ifa) f2.get(0)).a);
                                ifa b4 = kfa.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i5 = 0;
                                while (i5 < f2.size()) {
                                    ifa ifaVar6 = (ifa) f2.get(i5);
                                    double d7 = ifaVar6.a;
                                    double d8 = b4.a;
                                    double d9 = d7 - d8;
                                    double d10 = sin;
                                    double d11 = ifaVar6.b;
                                    double d12 = b4.b;
                                    double d13 = d11 - d12;
                                    ifaVar6.b = (d13 * cos) + (d9 * d10) + d12;
                                    ifaVar6.a = ((d9 * cos) - (d13 * d10)) + d8;
                                    i5++;
                                    sin = d10;
                                }
                                ifa b5 = kfa.b(f2);
                                double d14 = -b5.a;
                                double d15 = -b5.b;
                                for (int i6 = 0; i6 < f2.size(); i6++) {
                                    ifa ifaVar7 = (ifa) f2.get(i6);
                                    ifaVar7.a += d14;
                                    ifaVar7.b += d15;
                                }
                                r06 a2 = kfa.a(f2);
                                double d16 = a2.d - a2.b;
                                double d17 = a2.e - a2.c;
                                for (int i7 = 0; i7 < f2.size(); i7++) {
                                    ifa ifaVar8 = (ifa) f2.get(i7);
                                    ifaVar8.a = (250.0d / d16) * ifaVar8.a;
                                    ifaVar8.b = (250.0d / d17) * ifaVar8.b;
                                }
                                ifa b6 = kfa.b(f2);
                                double d18 = Double.MAX_VALUE;
                                int i8 = -1;
                                int i9 = -1;
                                for (int i10 = 0; i10 < kfaVar2.c.size(); i10++) {
                                    ArrayList arrayList5 = ((jfa) kfaVar2.c.get(i10)).b;
                                    double d19 = -0.37081471193057003d;
                                    double d20 = kfa.d(f2, b6, arrayList5, -0.37081471193057003d);
                                    double d21 = d18;
                                    double d22 = -1.5707963267948966d;
                                    double d23 = 1.5707963267948966d;
                                    double d24 = 0.37081471193057003d;
                                    double d25 = kfa.d(f2, b6, arrayList5, 0.37081471193057003d);
                                    while (Math.abs(d23 - d22) > 0.06981317007977318d) {
                                        if (d20 < d25) {
                                            double d26 = (0.3819660112501051d * d24) + (0.6180339887498949d * d22);
                                            double d27 = kfa.d(f2, b6, arrayList5, d26);
                                            d = d19;
                                            d19 = d26;
                                            d25 = d20;
                                            d20 = d27;
                                            d23 = d24;
                                        } else {
                                            double d28 = (0.6180339887498949d * d23) + (0.3819660112501051d * d19);
                                            double d29 = kfa.d(f2, b6, arrayList5, d28);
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
                                        i8 = ((jfa) kfaVar2.c.get(i10)).a;
                                        d18 = min;
                                        i9 = i10;
                                    } else {
                                        d18 = d21;
                                    }
                                }
                                int i11 = 1.0d - (d18 / kfa.n) < 0.8d ? -1 : i8;
                                if (i11 >= 0 && i11 < v01.c.size() && arrayList4.size() >= 1) {
                                    gfa gfaVar2 = new gfa(v01.o(i11));
                                    if (i11 == 4) {
                                        int e2 = kfa.e(0, arrayList4);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            ifa ifaVar9 = (ifa) arrayList4.get(e2);
                                            ifa ifaVar10 = (ifa) arrayList4.get(e2 / 2);
                                            ifa ifaVar11 = (ifa) arrayList4.get(0);
                                            gfaVar2.b = (float) ifaVar9.a;
                                            gfaVar2.c = (float) ifaVar9.b;
                                            gfaVar2.i = (float) ifaVar10.a;
                                            gfaVar2.j = (float) ifaVar10.b;
                                            gfaVar2.d = (float) ifaVar11.a;
                                            gfaVar2.e = (float) ifaVar11.b;
                                            gfaVar2.k = 16.0f;
                                        }
                                    } else {
                                        ifa b7 = kfa.b(arrayList4);
                                        gfaVar2.b = (float) b7.a;
                                        gfaVar2.c = (float) b7.b;
                                        r06 a3 = kfa.a(arrayList4);
                                        gfaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        gfaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i11 == 2 && (e = kfa.e(1, arrayList4)) > 0) {
                                            ifa ifaVar12 = (ifa) arrayList4.get(e);
                                            gfaVar2.h = (float) Math.atan2(ifaVar12.b - gfaVar2.c, ifaVar12.a - gfaVar2.b);
                                        }
                                    }
                                    gfaVar = gfaVar2;
                                    if (g11.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(gfaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(gfaVar != null ? " (template#" + i9 + " shape#" + i11 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    gl.d3(new a56(kfaVar2, gfaVar, i9, f2));
                                    kfaVar2.j.set(false);
                                }
                                gfaVar = null;
                                if (g11.a) {
                                }
                                gl.d3(new a56(kfaVar2, gfaVar, i9, f2));
                                kfaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        kfa kfaVar3 = kfaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                jfa jfaVar = new jfa();
                                jfaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (kfaVar3.h && (string = kfaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size2 = kfaVar3.c.size();
                                        for (i = 0; i < split.length; i++) {
                                            jfa jfaVar2 = new jfa();
                                            String[] split2 = split[i].split(",");
                                            if (split2.length > 1) {
                                                jfaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i12 = 1; i12 < split2.length; i12 += 2) {
                                                    jfaVar2.b.add(new ifa(Double.parseDouble(split2[i12]), Double.parseDouble(split2[i12 + 1])));
                                                }
                                                jfaVar2.c = kfaVar3.g.getInt("score" + (size2 + i), 0);
                                                kfaVar3.c.add(jfaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i13 = 0; i13 < read; i13++) {
                                    jfaVar.b.add(new ifa((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                jfaVar.c = kfaVar3.g.getInt("score" + kfaVar3.c.size(), 0);
                                kfaVar3.c.add(jfaVar);
                            }
                            if (kfaVar3.h) {
                                split = string.split("\\|");
                                int size22 = kfaVar3.c.size();
                                while (i < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            yc4.g(e3, true);
                            return;
                        }
                }
            }
        });
        this.s = kfaVar;
    }

    public final void a(s01 s01Var, boolean z, rc9 rc9Var) {
        wc9 wc9Var;
        if (this.l) {
            xc9 xc9Var = this.a;
            if (xc9Var.getPainting().G || this.g == null) {
                return;
            }
            w01 currentBrush = s01Var == null ? xc9Var.getCurrentBrush() : s01Var;
            if ((currentBrush instanceof r01) || (currentBrush instanceof t01)) {
                currentBrush = new u01();
            }
            w01 w01Var = currentBrush;
            this.l = false;
            if (w01Var instanceof s01) {
                xc9Var.getPainting().E = false;
            }
            kz7 painting = xc9Var.getPainting();
            painting.f.f(new hz7(painting, (byte) 1));
            this.n = 0;
            this.o = 0;
            this.j = false;
            this.b = false;
            if (z && (wc9Var = xc9Var.a) != null) {
                wc9Var.R();
            }
            cpa cpaVar = xc9Var.getPainting().g;
            xi8 xi8Var = this.g;
            float a = awe.a((float) xi8Var.a, (float) xi8Var.b, 0.0f, 0.0f);
            xi8 xi8Var2 = this.g;
            float max = Math.max(a, awe.a((float) xi8Var2.a, (float) xi8Var2.b, cpaVar.a, 0.0f));
            xi8 xi8Var3 = this.g;
            float a2 = awe.a((float) xi8Var3.a, (float) xi8Var3.b, 0.0f, cpaVar.b);
            xi8 xi8Var4 = this.g;
            float max2 = Math.max(max, Math.max(a2, awe.a((float) xi8Var4.a, (float) xi8Var4.b, cpaVar.a, cpaVar.b))) / 0.84f;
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
            xi8 xi8Var5 = this.g;
            xi8 xi8Var6 = new xi8(xi8Var5.a, xi8Var5.b, 1.0d);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(new uv1(this, xi8Var6, w01Var, max2));
            this.x.addListener(new zq5(this, xi8Var6, max2, w01Var, z, rc9Var));
            this.x.setDuration(450L);
            this.x.setInterpolator(t43.h);
            this.x.start();
            if (z) {
                yw0.h.a();
            }
        }
    }

    public final void b(h38 h38Var) {
        xc9 xc9Var = this.a;
        int currentColor = xc9Var.getCurrentColor();
        float currentWeight = xc9Var.getCurrentWeight();
        w01 currentBrush = xc9Var.getCurrentBrush();
        h38Var.c = currentColor;
        h38Var.d = currentWeight;
        h38Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        h38Var.a = this.i;
        kz7 painting = xc9Var.getPainting();
        boolean z = this.f;
        yq5 yq5Var = new yq5(this, h38Var, (byte) 0);
        boolean z2 = false;
        if (painting.L == null) {
            painting.f.f(new qz6(painting, h38Var, z, z2, yq5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        xi8[] xi8VarArr = this.m;
        if (i <= 2) {
            xi8[] xi8VarArr2 = new xi8[i];
            System.arraycopy(xi8VarArr, 0, xi8VarArr2, 0, i);
            b(new h38(xi8VarArr2));
            return;
        }
        Vector vector = new Vector();
        xi8 xi8Var = xi8VarArr[0];
        xi8 xi8Var2 = xi8VarArr[1];
        xi8 xi8Var3 = xi8VarArr[2];
        if (xi8Var3 == null || xi8Var2 == null || xi8Var == null) {
            return;
        }
        xi8 b = xi8Var2.b(xi8Var);
        xi8 b2 = xi8Var3.b(xi8Var2);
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
            double d5 = (b2.a * d2) + (xi8Var2.a * 2.0d * d4 * d) + (b.a * d3);
            double d6 = (b2.b * d2) + (xi8Var2.b * 2.0d * d4 * d) + (b.b * d3);
            double S1 = ((((b2.c * d2) + ((xi8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * gl.S1(f, 1.0f, bwe.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
            xi8 xi8Var4 = new xi8(d5, d6, S1);
            if (this.c) {
                xi8Var4.d = true;
                this.c = false;
            }
            vector.add(xi8Var4);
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
        xi8[] xi8VarArr3 = new xi8[vector.size()];
        vector.toArray(xi8VarArr3);
        b(new h38(xi8VarArr3));
        System.arraycopy(xi8VarArr, 1, xi8VarArr, 0, 2);
        if (z) {
            this.n = 0;
        } else {
            this.n = 2;
        }
    }
}
