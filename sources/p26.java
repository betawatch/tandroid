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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class p26 {
    public static final m93 B = new m93(0.0d, 0.5d, 0.0d, 1.0d);
    public v31 A;
    public final fs9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public wx8 g;
    public wx8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final wva s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final wx8[] m = new wx8[3];
    public final float[] u = new float[2];
    public final m26 y = new m26(this, (byte) 1);

    /* JADX WARN: Type inference failed for: r3v6, types: [tva] */
    public p26(fs9 fs9Var) {
        final byte b = 1;
        this.a = fs9Var;
        Context context = fs9Var.getContext();
        lq3 lq3Var = new lq3(this, (byte) 20);
        final wva wvaVar = new wva();
        wvaVar.b = new ArrayList();
        wvaVar.c = new ArrayList();
        wvaVar.i = null;
        final byte b2 = 0;
        wvaVar.j = new AtomicBoolean(false);
        wvaVar.k = new AtomicBoolean(false);
        wvaVar.l = new Runnable() { // from class: tva
            /* JADX WARN: Removed duplicated region for block: B:133:0x042c  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                sva svaVar;
                int e;
                double d;
                long j;
                ArrayList arrayList;
                String string;
                String[] split;
                int i;
                switch (b2) {
                    case 0:
                        wva wvaVar2 = wvaVar;
                        if (wvaVar2.j.get()) {
                            return;
                        }
                        wvaVar2.k.set(false);
                        wvaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (wvaVar2) {
                            if (wvaVar2.b.size() < 8) {
                                wvaVar2.j.set(false);
                            } else {
                                ArrayList f = wva.f(wvaVar2.b);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add((uva) f.get(0));
                                double d2 = 0.0d;
                                for (int i2 = 1; i2 < f.size(); i2++) {
                                    uva uvaVar = (uva) f.get(i2 - 1);
                                    uva uvaVar2 = (uva) f.get(i2);
                                    uvaVar.getClass();
                                    d2 += uvaVar.a(uvaVar2.a, uvaVar2.b);
                                }
                                double d3 = d2 / 47.0d;
                                int i3 = 1;
                                double d4 = 0.0d;
                                while (i3 < f.size()) {
                                    int i4 = i3 - 1;
                                    uva uvaVar3 = (uva) f.get(i4);
                                    uva uvaVar4 = (uva) f.get(i3);
                                    uvaVar3.getClass();
                                    ArrayList arrayList3 = arrayList2;
                                    double a = uvaVar3.a(uvaVar4.a, uvaVar4.b);
                                    double d5 = d4 + a;
                                    if (d5 >= d3) {
                                        double d6 = (d3 - d4) / a;
                                        j = currentTimeMillis;
                                        uva uvaVar5 = new uva(((((uva) f.get(i3)).a - ((uva) f.get(i4)).a) * d6) + ((uva) f.get(i4)).a, ((((uva) f.get(i3)).b - ((uva) f.get(i4)).b) * d6) + ((uva) f.get(i4)).b);
                                        arrayList = arrayList3;
                                        arrayList.add(uvaVar5);
                                        f.add(i3, uvaVar5);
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
                                    arrayList4.add((uva) y50.g(1, f));
                                }
                                ArrayList f2 = wva.f(arrayList4);
                                uva b3 = wva.b(f2);
                                double atan2 = Math.atan2(b3.b - ((uva) f2.get(0)).b, b3.a - ((uva) f2.get(0)).a);
                                uva b4 = wva.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i5 = 0;
                                while (i5 < f2.size()) {
                                    uva uvaVar6 = (uva) f2.get(i5);
                                    double d7 = uvaVar6.a;
                                    double d8 = b4.a;
                                    double d9 = d7 - d8;
                                    double d10 = sin;
                                    double d11 = uvaVar6.b;
                                    double d12 = b4.b;
                                    double d13 = d11 - d12;
                                    uvaVar6.b = (d13 * cos) + (d9 * d10) + d12;
                                    uvaVar6.a = ((d9 * cos) - (d13 * d10)) + d8;
                                    i5++;
                                    sin = d10;
                                }
                                uva b5 = wva.b(f2);
                                double d14 = -b5.a;
                                double d15 = -b5.b;
                                for (int i6 = 0; i6 < f2.size(); i6++) {
                                    uva uvaVar7 = (uva) f2.get(i6);
                                    uvaVar7.a += d14;
                                    uvaVar7.b += d15;
                                }
                                tc6 a2 = wva.a(f2);
                                double d16 = a2.d - a2.b;
                                double d17 = a2.e - a2.c;
                                for (int i7 = 0; i7 < f2.size(); i7++) {
                                    uva uvaVar8 = (uva) f2.get(i7);
                                    uvaVar8.a = (250.0d / d16) * uvaVar8.a;
                                    uvaVar8.b = (250.0d / d17) * uvaVar8.b;
                                }
                                uva b6 = wva.b(f2);
                                double d18 = Double.MAX_VALUE;
                                int i8 = -1;
                                int i9 = -1;
                                for (int i10 = 0; i10 < wvaVar2.c.size(); i10++) {
                                    ArrayList arrayList5 = ((vva) wvaVar2.c.get(i10)).b;
                                    double d19 = -0.37081471193057003d;
                                    double d20 = wva.d(f2, b6, arrayList5, -0.37081471193057003d);
                                    double d21 = d18;
                                    double d22 = -1.5707963267948966d;
                                    double d23 = 1.5707963267948966d;
                                    double d24 = 0.37081471193057003d;
                                    double d25 = wva.d(f2, b6, arrayList5, 0.37081471193057003d);
                                    while (Math.abs(d23 - d22) > 0.06981317007977318d) {
                                        if (d20 < d25) {
                                            double d26 = (0.3819660112501051d * d24) + (0.6180339887498949d * d22);
                                            double d27 = wva.d(f2, b6, arrayList5, d26);
                                            d = d19;
                                            d19 = d26;
                                            d25 = d20;
                                            d20 = d27;
                                            d23 = d24;
                                        } else {
                                            double d28 = (0.6180339887498949d * d23) + (0.3819660112501051d * d19);
                                            double d29 = wva.d(f2, b6, arrayList5, d28);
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
                                        i8 = ((vva) wvaVar2.c.get(i10)).a;
                                        d18 = min;
                                        i9 = i10;
                                    } else {
                                        d18 = d21;
                                    }
                                }
                                int i11 = 1.0d - (d18 / wva.n) < 0.8d ? -1 : i8;
                                if (i11 >= 0 && i11 < u31.c.size() && arrayList4.size() >= 1) {
                                    sva svaVar2 = new sva(u31.o(i11));
                                    if (i11 == 4) {
                                        int e2 = wva.e(0, arrayList4);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            uva uvaVar9 = (uva) arrayList4.get(e2);
                                            uva uvaVar10 = (uva) arrayList4.get(e2 / 2);
                                            uva uvaVar11 = (uva) arrayList4.get(0);
                                            svaVar2.b = (float) uvaVar9.a;
                                            svaVar2.c = (float) uvaVar9.b;
                                            svaVar2.i = (float) uvaVar10.a;
                                            svaVar2.j = (float) uvaVar10.b;
                                            svaVar2.d = (float) uvaVar11.a;
                                            svaVar2.e = (float) uvaVar11.b;
                                            svaVar2.k = 16.0f;
                                        }
                                    } else {
                                        uva b7 = wva.b(arrayList4);
                                        svaVar2.b = (float) b7.a;
                                        svaVar2.c = (float) b7.b;
                                        tc6 a3 = wva.a(arrayList4);
                                        svaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        svaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i11 == 2 && (e = wva.e(1, arrayList4)) > 0) {
                                            uva uvaVar12 = (uva) arrayList4.get(e);
                                            svaVar2.h = (float) Math.atan2(uvaVar12.b - svaVar2.c, uvaVar12.a - svaVar2.b);
                                        }
                                    }
                                    svaVar = svaVar2;
                                    if (g41.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(svaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(svaVar != null ? " (template#" + i9 + " shape#" + i11 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    cn.g3(new dh6(wvaVar2, svaVar, i9, f2));
                                    wvaVar2.j.set(false);
                                }
                                svaVar = null;
                                if (g41.a) {
                                }
                                cn.g3(new dh6(wvaVar2, svaVar, i9, f2));
                                wvaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        wva wvaVar3 = wvaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                vva vvaVar = new vva();
                                vvaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (wvaVar3.h && (string = wvaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size = wvaVar3.c.size();
                                        for (i = 0; i < split.length; i++) {
                                            vva vvaVar2 = new vva();
                                            String[] split2 = split[i].split(",");
                                            if (split2.length > 1) {
                                                vvaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i12 = 1; i12 < split2.length; i12 += 2) {
                                                    vvaVar2.b.add(new uva(Double.parseDouble(split2[i12]), Double.parseDouble(split2[i12 + 1])));
                                                }
                                                vvaVar2.c = wvaVar3.g.getInt("score" + (size + i), 0);
                                                wvaVar3.c.add(vvaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i13 = 0; i13 < read; i13++) {
                                    vvaVar.b.add(new uva((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                vvaVar.c = wvaVar3.g.getInt("score" + wvaVar3.c.size(), 0);
                                wvaVar3.c.add(vvaVar);
                            }
                            if (wvaVar3.h) {
                                split = string.split("\\|");
                                int size2 = wvaVar3.c.size();
                                while (i < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            tk4.g(e3, true);
                            return;
                        }
                }
            }
        };
        wvaVar.f = context;
        wvaVar.e = lq3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        wvaVar.g = sharedPreferences;
        wvaVar.h = sharedPreferences.getBoolean("learning", false);
        wvaVar.a = sharedPreferences.getInt("scoreall", 0);
        wva.m.postRunnable(new Runnable() { // from class: tva
            /* JADX WARN: Removed duplicated region for block: B:133:0x042c  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                sva svaVar;
                int e;
                double d;
                long j;
                ArrayList arrayList;
                String string;
                String[] split;
                int i;
                switch (b) {
                    case 0:
                        wva wvaVar2 = wvaVar;
                        if (wvaVar2.j.get()) {
                            return;
                        }
                        wvaVar2.k.set(false);
                        wvaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (wvaVar2) {
                            if (wvaVar2.b.size() < 8) {
                                wvaVar2.j.set(false);
                            } else {
                                ArrayList f = wva.f(wvaVar2.b);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add((uva) f.get(0));
                                double d2 = 0.0d;
                                for (int i2 = 1; i2 < f.size(); i2++) {
                                    uva uvaVar = (uva) f.get(i2 - 1);
                                    uva uvaVar2 = (uva) f.get(i2);
                                    uvaVar.getClass();
                                    d2 += uvaVar.a(uvaVar2.a, uvaVar2.b);
                                }
                                double d3 = d2 / 47.0d;
                                int i3 = 1;
                                double d4 = 0.0d;
                                while (i3 < f.size()) {
                                    int i4 = i3 - 1;
                                    uva uvaVar3 = (uva) f.get(i4);
                                    uva uvaVar4 = (uva) f.get(i3);
                                    uvaVar3.getClass();
                                    ArrayList arrayList3 = arrayList2;
                                    double a = uvaVar3.a(uvaVar4.a, uvaVar4.b);
                                    double d5 = d4 + a;
                                    if (d5 >= d3) {
                                        double d6 = (d3 - d4) / a;
                                        j = currentTimeMillis;
                                        uva uvaVar5 = new uva(((((uva) f.get(i3)).a - ((uva) f.get(i4)).a) * d6) + ((uva) f.get(i4)).a, ((((uva) f.get(i3)).b - ((uva) f.get(i4)).b) * d6) + ((uva) f.get(i4)).b);
                                        arrayList = arrayList3;
                                        arrayList.add(uvaVar5);
                                        f.add(i3, uvaVar5);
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
                                    arrayList4.add((uva) y50.g(1, f));
                                }
                                ArrayList f2 = wva.f(arrayList4);
                                uva b3 = wva.b(f2);
                                double atan2 = Math.atan2(b3.b - ((uva) f2.get(0)).b, b3.a - ((uva) f2.get(0)).a);
                                uva b4 = wva.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i5 = 0;
                                while (i5 < f2.size()) {
                                    uva uvaVar6 = (uva) f2.get(i5);
                                    double d7 = uvaVar6.a;
                                    double d8 = b4.a;
                                    double d9 = d7 - d8;
                                    double d10 = sin;
                                    double d11 = uvaVar6.b;
                                    double d12 = b4.b;
                                    double d13 = d11 - d12;
                                    uvaVar6.b = (d13 * cos) + (d9 * d10) + d12;
                                    uvaVar6.a = ((d9 * cos) - (d13 * d10)) + d8;
                                    i5++;
                                    sin = d10;
                                }
                                uva b5 = wva.b(f2);
                                double d14 = -b5.a;
                                double d15 = -b5.b;
                                for (int i6 = 0; i6 < f2.size(); i6++) {
                                    uva uvaVar7 = (uva) f2.get(i6);
                                    uvaVar7.a += d14;
                                    uvaVar7.b += d15;
                                }
                                tc6 a2 = wva.a(f2);
                                double d16 = a2.d - a2.b;
                                double d17 = a2.e - a2.c;
                                for (int i7 = 0; i7 < f2.size(); i7++) {
                                    uva uvaVar8 = (uva) f2.get(i7);
                                    uvaVar8.a = (250.0d / d16) * uvaVar8.a;
                                    uvaVar8.b = (250.0d / d17) * uvaVar8.b;
                                }
                                uva b6 = wva.b(f2);
                                double d18 = Double.MAX_VALUE;
                                int i8 = -1;
                                int i9 = -1;
                                for (int i10 = 0; i10 < wvaVar2.c.size(); i10++) {
                                    ArrayList arrayList5 = ((vva) wvaVar2.c.get(i10)).b;
                                    double d19 = -0.37081471193057003d;
                                    double d20 = wva.d(f2, b6, arrayList5, -0.37081471193057003d);
                                    double d21 = d18;
                                    double d22 = -1.5707963267948966d;
                                    double d23 = 1.5707963267948966d;
                                    double d24 = 0.37081471193057003d;
                                    double d25 = wva.d(f2, b6, arrayList5, 0.37081471193057003d);
                                    while (Math.abs(d23 - d22) > 0.06981317007977318d) {
                                        if (d20 < d25) {
                                            double d26 = (0.3819660112501051d * d24) + (0.6180339887498949d * d22);
                                            double d27 = wva.d(f2, b6, arrayList5, d26);
                                            d = d19;
                                            d19 = d26;
                                            d25 = d20;
                                            d20 = d27;
                                            d23 = d24;
                                        } else {
                                            double d28 = (0.6180339887498949d * d23) + (0.3819660112501051d * d19);
                                            double d29 = wva.d(f2, b6, arrayList5, d28);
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
                                        i8 = ((vva) wvaVar2.c.get(i10)).a;
                                        d18 = min;
                                        i9 = i10;
                                    } else {
                                        d18 = d21;
                                    }
                                }
                                int i11 = 1.0d - (d18 / wva.n) < 0.8d ? -1 : i8;
                                if (i11 >= 0 && i11 < u31.c.size() && arrayList4.size() >= 1) {
                                    sva svaVar2 = new sva(u31.o(i11));
                                    if (i11 == 4) {
                                        int e2 = wva.e(0, arrayList4);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            uva uvaVar9 = (uva) arrayList4.get(e2);
                                            uva uvaVar10 = (uva) arrayList4.get(e2 / 2);
                                            uva uvaVar11 = (uva) arrayList4.get(0);
                                            svaVar2.b = (float) uvaVar9.a;
                                            svaVar2.c = (float) uvaVar9.b;
                                            svaVar2.i = (float) uvaVar10.a;
                                            svaVar2.j = (float) uvaVar10.b;
                                            svaVar2.d = (float) uvaVar11.a;
                                            svaVar2.e = (float) uvaVar11.b;
                                            svaVar2.k = 16.0f;
                                        }
                                    } else {
                                        uva b7 = wva.b(arrayList4);
                                        svaVar2.b = (float) b7.a;
                                        svaVar2.c = (float) b7.b;
                                        tc6 a3 = wva.a(arrayList4);
                                        svaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        svaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i11 == 2 && (e = wva.e(1, arrayList4)) > 0) {
                                            uva uvaVar12 = (uva) arrayList4.get(e);
                                            svaVar2.h = (float) Math.atan2(uvaVar12.b - svaVar2.c, uvaVar12.a - svaVar2.b);
                                        }
                                    }
                                    svaVar = svaVar2;
                                    if (g41.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(svaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(svaVar != null ? " (template#" + i9 + " shape#" + i11 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    cn.g3(new dh6(wvaVar2, svaVar, i9, f2));
                                    wvaVar2.j.set(false);
                                }
                                svaVar = null;
                                if (g41.a) {
                                }
                                cn.g3(new dh6(wvaVar2, svaVar, i9, f2));
                                wvaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        wva wvaVar3 = wvaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                vva vvaVar = new vva();
                                vvaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (wvaVar3.h && (string = wvaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size2 = wvaVar3.c.size();
                                        for (i = 0; i < split.length; i++) {
                                            vva vvaVar2 = new vva();
                                            String[] split2 = split[i].split(",");
                                            if (split2.length > 1) {
                                                vvaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i12 = 1; i12 < split2.length; i12 += 2) {
                                                    vvaVar2.b.add(new uva(Double.parseDouble(split2[i12]), Double.parseDouble(split2[i12 + 1])));
                                                }
                                                vvaVar2.c = wvaVar3.g.getInt("score" + (size2 + i), 0);
                                                wvaVar3.c.add(vvaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i13 = 0; i13 < read; i13++) {
                                    vvaVar.b.add(new uva((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                vvaVar.c = wvaVar3.g.getInt("score" + wvaVar3.c.size(), 0);
                                wvaVar3.c.add(vvaVar);
                            }
                            if (wvaVar3.h) {
                                split = string.split("\\|");
                                int size22 = wvaVar3.c.size();
                                while (i < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            tk4.g(e3, true);
                            return;
                        }
                }
            }
        });
        this.s = wvaVar;
    }

    public final void a(r31 r31Var, boolean z, zr9 zr9Var) {
        es9 es9Var;
        if (this.l) {
            fs9 fs9Var = this.a;
            if (fs9Var.getPainting().G || this.g == null) {
                return;
            }
            v31 currentBrush = r31Var == null ? fs9Var.getCurrentBrush() : r31Var;
            if ((currentBrush instanceof q31) || (currentBrush instanceof s31)) {
                currentBrush = new t31();
            }
            v31 v31Var = currentBrush;
            this.l = false;
            if (v31Var instanceof r31) {
                fs9Var.getPainting().E = false;
            }
            he8 painting = fs9Var.getPainting();
            painting.f.f(new ee8(painting, (byte) 1));
            this.n = 0;
            this.o = 0;
            this.j = false;
            this.b = false;
            if (z && (es9Var = fs9Var.a) != null) {
                es9Var.u0();
            }
            c6b c6bVar = fs9Var.getPainting().g;
            wx8 wx8Var = this.g;
            float a = phf.a((float) wx8Var.a, (float) wx8Var.b, 0.0f, 0.0f);
            wx8 wx8Var2 = this.g;
            float max = Math.max(a, phf.a((float) wx8Var2.a, (float) wx8Var2.b, c6bVar.a, 0.0f));
            wx8 wx8Var3 = this.g;
            float a2 = phf.a((float) wx8Var3.a, (float) wx8Var3.b, 0.0f, c6bVar.b);
            wx8 wx8Var4 = this.g;
            float max2 = Math.max(max, Math.max(a2, phf.a((float) wx8Var4.a, (float) wx8Var4.b, c6bVar.a, c6bVar.b))) / 0.84f;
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
            wx8 wx8Var5 = this.g;
            wx8 wx8Var6 = new wx8(wx8Var5.a, wx8Var5.b, 1.0d);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(new vy1(this, wx8Var6, v31Var, max2));
            this.x.addListener(new o26(this, wx8Var6, max2, v31Var, z, zr9Var));
            this.x.setDuration(450L);
            this.x.setInterpolator(m93.h);
            this.x.start();
            if (z) {
                tz0.h.a();
            }
        }
    }

    public final void b(fi8 fi8Var) {
        fs9 fs9Var = this.a;
        int currentColor = fs9Var.getCurrentColor();
        float currentWeight = fs9Var.getCurrentWeight();
        v31 currentBrush = fs9Var.getCurrentBrush();
        fi8Var.c = currentColor;
        fi8Var.d = currentWeight;
        fi8Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        fi8Var.a = this.i;
        he8 painting = fs9Var.getPainting();
        boolean z = this.f;
        n26 n26Var = new n26(this, fi8Var, (byte) 0);
        boolean z2 = false;
        if (painting.L == null) {
            painting.f.f(new wb7(painting, fi8Var, z, z2, n26Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        wx8[] wx8VarArr = this.m;
        if (i <= 2) {
            wx8[] wx8VarArr2 = new wx8[i];
            System.arraycopy(wx8VarArr, 0, wx8VarArr2, 0, i);
            b(new fi8(wx8VarArr2));
            return;
        }
        Vector vector = new Vector();
        wx8 wx8Var = wx8VarArr[0];
        wx8 wx8Var2 = wx8VarArr[1];
        wx8 wx8Var3 = wx8VarArr[2];
        if (wx8Var3 == null || wx8Var2 == null || wx8Var == null) {
            return;
        }
        wx8 b = wx8Var2.b(wx8Var);
        wx8 b2 = wx8Var3.b(wx8Var2);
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
            double d5 = (b2.a * d2) + (wx8Var2.a * 2.0d * d4 * d) + (b.a * d3);
            double d6 = (b2.b * d2) + (wx8Var2.b * 2.0d * d4 * d) + (b.b * d3);
            double V1 = ((((b2.c * d2) + ((wx8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * cn.V1(f, 1.0f, qhf.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
            wx8 wx8Var4 = new wx8(d5, d6, V1);
            if (this.c) {
                wx8Var4.d = true;
                this.c = false;
            }
            vector.add(wx8Var4);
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
        wx8[] wx8VarArr3 = new wx8[vector.size()];
        vector.toArray(wx8VarArr3);
        b(new fi8(wx8VarArr3));
        System.arraycopy(wx8VarArr, 1, wx8VarArr, 0, 2);
        if (z) {
            this.n = 0;
        } else {
            this.n = 2;
        }
    }
}
