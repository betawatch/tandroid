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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lr5 {
    public static final q33 B = new q33(0.0d, 0.5d, 0.0d, 1.0d);
    public x11 A;
    public final jb9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public lj8 g;
    public lj8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final bca s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final lj8[] m = new lj8[3];
    public final float[] u = new float[2];
    public final ir5 y = new ir5(this, (byte) 1);

    /* JADX WARN: Type inference failed for: r3v6, types: [xba] */
    public lr5(jb9 jb9Var) {
        final byte b = 1;
        this.a = jb9Var;
        Context context = jb9Var.getContext();
        ik3 ik3Var = new ik3(this, (byte) 20);
        final bca bcaVar = new bca();
        bcaVar.b = new ArrayList();
        bcaVar.c = new ArrayList();
        bcaVar.i = null;
        final byte b2 = 0;
        bcaVar.j = new AtomicBoolean(false);
        bcaVar.k = new AtomicBoolean(false);
        bcaVar.l = new Runnable() { // from class: xba
            /* JADX WARN: Removed duplicated region for block: B:135:0x042d  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                wba wbaVar;
                int e;
                int i;
                long j;
                String string;
                String[] split;
                int i2;
                switch (b2) {
                    case 0:
                        bca bcaVar2 = bcaVar;
                        if (bcaVar2.j.get()) {
                            return;
                        }
                        bcaVar2.k.set(false);
                        bcaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (bcaVar2) {
                            if (bcaVar2.b.size() < 8) {
                                bcaVar2.j.set(false);
                            } else {
                                ArrayList f = bca.f(bcaVar2.b);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add((zba) f.get(0));
                                double d = 0.0d;
                                for (int i3 = 1; i3 < f.size(); i3++) {
                                    zba zbaVar = (zba) f.get(i3 - 1);
                                    zba zbaVar2 = (zba) f.get(i3);
                                    zbaVar.getClass();
                                    d += zbaVar.a(zbaVar2.a, zbaVar2.b);
                                }
                                double d2 = d / 47.0d;
                                int i4 = 1;
                                double d3 = 0.0d;
                                while (i4 < f.size()) {
                                    int i5 = i4 - 1;
                                    zba zbaVar3 = (zba) f.get(i5);
                                    zba zbaVar4 = (zba) f.get(i4);
                                    zbaVar3.getClass();
                                    int i6 = i4;
                                    double a = zbaVar3.a(zbaVar4.a, zbaVar4.b);
                                    double d4 = d3 + a;
                                    if (d4 >= d2) {
                                        double d5 = (d2 - d3) / a;
                                        i = i6;
                                        j = currentTimeMillis;
                                        zba zbaVar5 = new zba(((((zba) f.get(i)).a - ((zba) f.get(i5)).a) * d5) + ((zba) f.get(i5)).a, ((((zba) f.get(i)).b - ((zba) f.get(i5)).b) * d5) + ((zba) f.get(i5)).b);
                                        arrayList.add(zbaVar5);
                                        f.add(i, zbaVar5);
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
                                    arrayList.add((zba) b50.g(1, f));
                                }
                                ArrayList f2 = bca.f(arrayList);
                                zba b3 = bca.b(f2);
                                double atan2 = Math.atan2(b3.b - ((zba) f2.get(0)).b, b3.a - ((zba) f2.get(0)).a);
                                zba b4 = bca.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i7 = 0;
                                while (i7 < f2.size()) {
                                    zba zbaVar6 = (zba) f2.get(i7);
                                    double d6 = zbaVar6.a;
                                    double d7 = b4.a;
                                    double d8 = d6 - d7;
                                    double d9 = sin;
                                    double d10 = zbaVar6.b;
                                    double d11 = b4.b;
                                    double d12 = d10 - d11;
                                    zbaVar6.b = (d12 * cos) + (d8 * d9) + d11;
                                    zbaVar6.a = ((d8 * cos) - (d12 * d9)) + d7;
                                    i7++;
                                    sin = d9;
                                }
                                zba b5 = bca.b(f2);
                                double d13 = -b5.a;
                                double d14 = -b5.b;
                                for (int i8 = 0; i8 < f2.size(); i8++) {
                                    zba zbaVar7 = (zba) f2.get(i8);
                                    zbaVar7.a += d13;
                                    zbaVar7.b += d14;
                                }
                                b16 a2 = bca.a(f2);
                                double d15 = a2.d - a2.b;
                                double d16 = a2.e - a2.c;
                                for (int i9 = 0; i9 < f2.size(); i9++) {
                                    zba zbaVar8 = (zba) f2.get(i9);
                                    zbaVar8.a = (250.0d / d15) * zbaVar8.a;
                                    zbaVar8.b = (250.0d / d16) * zbaVar8.b;
                                }
                                zba b6 = bca.b(f2);
                                double d17 = Double.MAX_VALUE;
                                int i10 = 0;
                                int i11 = -1;
                                int i12 = -1;
                                while (i10 < bcaVar2.c.size()) {
                                    ArrayList arrayList2 = ((aca) bcaVar2.c.get(i10)).b;
                                    double d18 = -1.5707963267948966d;
                                    double d19 = 1.5707963267948966d;
                                    int i13 = i10;
                                    double d20 = d17;
                                    double d21 = bca.d(f2, b6, arrayList2, -0.37081471193057003d);
                                    double d22 = bca.d(f2, b6, arrayList2, 0.37081471193057003d);
                                    double d23 = 0.37081471193057003d;
                                    double d24 = -0.37081471193057003d;
                                    while (Math.abs(d19 - d18) > 0.06981317007977318d) {
                                        if (d21 < d22) {
                                            double d25 = (0.3819660112501051d * d23) + (0.6180339887498949d * d18);
                                            double d26 = bca.d(f2, b6, arrayList2, d25);
                                            d19 = d23;
                                            d23 = d24;
                                            d24 = d25;
                                            d22 = d21;
                                            d21 = d26;
                                        } else {
                                            double d27 = (0.6180339887498949d * d19) + (0.3819660112501051d * d24);
                                            double d28 = bca.d(f2, b6, arrayList2, d27);
                                            d18 = d24;
                                            d24 = d23;
                                            d23 = d27;
                                            d21 = d22;
                                            d22 = d28;
                                        }
                                    }
                                    double min = Math.min(d21, d22);
                                    if (min < d20) {
                                        i11 = ((aca) bcaVar2.c.get(i13)).a;
                                        d17 = min;
                                        i12 = i13;
                                    } else {
                                        d17 = d20;
                                    }
                                    i10 = i13 + 1;
                                }
                                int i14 = 1.0d - (d17 / bca.n) < 0.8d ? -1 : i11;
                                if (i14 >= 0 && i14 < w11.c.size() && arrayList.size() >= 1) {
                                    wba wbaVar2 = new wba(w11.o(i14));
                                    if (i14 == 4) {
                                        int e2 = bca.e(0, arrayList);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            zba zbaVar9 = (zba) arrayList.get(e2);
                                            zba zbaVar10 = (zba) arrayList.get(e2 / 2);
                                            zba zbaVar11 = (zba) arrayList.get(0);
                                            wbaVar2.b = (float) zbaVar9.a;
                                            wbaVar2.c = (float) zbaVar9.b;
                                            wbaVar2.i = (float) zbaVar10.a;
                                            wbaVar2.j = (float) zbaVar10.b;
                                            wbaVar2.d = (float) zbaVar11.a;
                                            wbaVar2.e = (float) zbaVar11.b;
                                            wbaVar2.k = 16.0f;
                                        }
                                    } else {
                                        zba b7 = bca.b(arrayList);
                                        wbaVar2.b = (float) b7.a;
                                        wbaVar2.c = (float) b7.b;
                                        b16 a3 = bca.a(arrayList);
                                        wbaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        wbaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i14 == 2 && (e = bca.e(1, arrayList)) > 0) {
                                            zba zbaVar12 = (zba) arrayList.get(e);
                                            wbaVar2.h = (float) Math.atan2(zbaVar12.b - wbaVar2.c, zbaVar12.a - wbaVar2.b);
                                        }
                                    }
                                    wbaVar = wbaVar2;
                                    if (i21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(wbaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(wbaVar != null ? " (template#" + i12 + " shape#" + i14 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    pm.h3(new yba((Object) bcaVar2, (Object) wbaVar, i12, (Object) f2, (byte) 0));
                                    bcaVar2.j.set(false);
                                }
                                wbaVar = null;
                                if (i21.a) {
                                }
                                pm.h3(new yba((Object) bcaVar2, (Object) wbaVar, i12, (Object) f2, (byte) 0));
                                bcaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        bca bcaVar3 = bcaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                aca acaVar = new aca();
                                acaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (bcaVar3.h && (string = bcaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size = bcaVar3.c.size();
                                        for (i2 = 0; i2 < split.length; i2++) {
                                            aca acaVar2 = new aca();
                                            String[] split2 = split[i2].split(",");
                                            if (split2.length > 1) {
                                                acaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i15 = 1; i15 < split2.length; i15 += 2) {
                                                    acaVar2.b.add(new zba(Double.parseDouble(split2[i15]), Double.parseDouble(split2[i15 + 1])));
                                                }
                                                acaVar2.c = bcaVar3.g.getInt("score" + (size + i2), 0);
                                                bcaVar3.c.add(acaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i16 = 0; i16 < read; i16++) {
                                    acaVar.b.add(new zba((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                acaVar.c = bcaVar3.g.getInt("score" + bcaVar3.c.size(), 0);
                                bcaVar3.c.add(acaVar);
                            }
                            if (bcaVar3.h) {
                                split = string.split("\\|");
                                int size2 = bcaVar3.c.size();
                                while (i2 < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            xc4.g(e3, true);
                            return;
                        }
                }
            }
        };
        bcaVar.f = context;
        bcaVar.e = ik3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        bcaVar.g = sharedPreferences;
        bcaVar.h = sharedPreferences.getBoolean("learning", false);
        bcaVar.a = sharedPreferences.getInt("scoreall", 0);
        bca.m.postRunnable(new Runnable() { // from class: xba
            /* JADX WARN: Removed duplicated region for block: B:135:0x042d  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                wba wbaVar;
                int e;
                int i;
                long j;
                String string;
                String[] split;
                int i2;
                switch (b) {
                    case 0:
                        bca bcaVar2 = bcaVar;
                        if (bcaVar2.j.get()) {
                            return;
                        }
                        bcaVar2.k.set(false);
                        bcaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (bcaVar2) {
                            if (bcaVar2.b.size() < 8) {
                                bcaVar2.j.set(false);
                            } else {
                                ArrayList f = bca.f(bcaVar2.b);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add((zba) f.get(0));
                                double d = 0.0d;
                                for (int i3 = 1; i3 < f.size(); i3++) {
                                    zba zbaVar = (zba) f.get(i3 - 1);
                                    zba zbaVar2 = (zba) f.get(i3);
                                    zbaVar.getClass();
                                    d += zbaVar.a(zbaVar2.a, zbaVar2.b);
                                }
                                double d2 = d / 47.0d;
                                int i4 = 1;
                                double d3 = 0.0d;
                                while (i4 < f.size()) {
                                    int i5 = i4 - 1;
                                    zba zbaVar3 = (zba) f.get(i5);
                                    zba zbaVar4 = (zba) f.get(i4);
                                    zbaVar3.getClass();
                                    int i6 = i4;
                                    double a = zbaVar3.a(zbaVar4.a, zbaVar4.b);
                                    double d4 = d3 + a;
                                    if (d4 >= d2) {
                                        double d5 = (d2 - d3) / a;
                                        i = i6;
                                        j = currentTimeMillis;
                                        zba zbaVar5 = new zba(((((zba) f.get(i)).a - ((zba) f.get(i5)).a) * d5) + ((zba) f.get(i5)).a, ((((zba) f.get(i)).b - ((zba) f.get(i5)).b) * d5) + ((zba) f.get(i5)).b);
                                        arrayList.add(zbaVar5);
                                        f.add(i, zbaVar5);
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
                                    arrayList.add((zba) b50.g(1, f));
                                }
                                ArrayList f2 = bca.f(arrayList);
                                zba b3 = bca.b(f2);
                                double atan2 = Math.atan2(b3.b - ((zba) f2.get(0)).b, b3.a - ((zba) f2.get(0)).a);
                                zba b4 = bca.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i7 = 0;
                                while (i7 < f2.size()) {
                                    zba zbaVar6 = (zba) f2.get(i7);
                                    double d6 = zbaVar6.a;
                                    double d7 = b4.a;
                                    double d8 = d6 - d7;
                                    double d9 = sin;
                                    double d10 = zbaVar6.b;
                                    double d11 = b4.b;
                                    double d12 = d10 - d11;
                                    zbaVar6.b = (d12 * cos) + (d8 * d9) + d11;
                                    zbaVar6.a = ((d8 * cos) - (d12 * d9)) + d7;
                                    i7++;
                                    sin = d9;
                                }
                                zba b5 = bca.b(f2);
                                double d13 = -b5.a;
                                double d14 = -b5.b;
                                for (int i8 = 0; i8 < f2.size(); i8++) {
                                    zba zbaVar7 = (zba) f2.get(i8);
                                    zbaVar7.a += d13;
                                    zbaVar7.b += d14;
                                }
                                b16 a2 = bca.a(f2);
                                double d15 = a2.d - a2.b;
                                double d16 = a2.e - a2.c;
                                for (int i9 = 0; i9 < f2.size(); i9++) {
                                    zba zbaVar8 = (zba) f2.get(i9);
                                    zbaVar8.a = (250.0d / d15) * zbaVar8.a;
                                    zbaVar8.b = (250.0d / d16) * zbaVar8.b;
                                }
                                zba b6 = bca.b(f2);
                                double d17 = Double.MAX_VALUE;
                                int i10 = 0;
                                int i11 = -1;
                                int i12 = -1;
                                while (i10 < bcaVar2.c.size()) {
                                    ArrayList arrayList2 = ((aca) bcaVar2.c.get(i10)).b;
                                    double d18 = -1.5707963267948966d;
                                    double d19 = 1.5707963267948966d;
                                    int i13 = i10;
                                    double d20 = d17;
                                    double d21 = bca.d(f2, b6, arrayList2, -0.37081471193057003d);
                                    double d22 = bca.d(f2, b6, arrayList2, 0.37081471193057003d);
                                    double d23 = 0.37081471193057003d;
                                    double d24 = -0.37081471193057003d;
                                    while (Math.abs(d19 - d18) > 0.06981317007977318d) {
                                        if (d21 < d22) {
                                            double d25 = (0.3819660112501051d * d23) + (0.6180339887498949d * d18);
                                            double d26 = bca.d(f2, b6, arrayList2, d25);
                                            d19 = d23;
                                            d23 = d24;
                                            d24 = d25;
                                            d22 = d21;
                                            d21 = d26;
                                        } else {
                                            double d27 = (0.6180339887498949d * d19) + (0.3819660112501051d * d24);
                                            double d28 = bca.d(f2, b6, arrayList2, d27);
                                            d18 = d24;
                                            d24 = d23;
                                            d23 = d27;
                                            d21 = d22;
                                            d22 = d28;
                                        }
                                    }
                                    double min = Math.min(d21, d22);
                                    if (min < d20) {
                                        i11 = ((aca) bcaVar2.c.get(i13)).a;
                                        d17 = min;
                                        i12 = i13;
                                    } else {
                                        d17 = d20;
                                    }
                                    i10 = i13 + 1;
                                }
                                int i14 = 1.0d - (d17 / bca.n) < 0.8d ? -1 : i11;
                                if (i14 >= 0 && i14 < w11.c.size() && arrayList.size() >= 1) {
                                    wba wbaVar2 = new wba(w11.o(i14));
                                    if (i14 == 4) {
                                        int e2 = bca.e(0, arrayList);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            zba zbaVar9 = (zba) arrayList.get(e2);
                                            zba zbaVar10 = (zba) arrayList.get(e2 / 2);
                                            zba zbaVar11 = (zba) arrayList.get(0);
                                            wbaVar2.b = (float) zbaVar9.a;
                                            wbaVar2.c = (float) zbaVar9.b;
                                            wbaVar2.i = (float) zbaVar10.a;
                                            wbaVar2.j = (float) zbaVar10.b;
                                            wbaVar2.d = (float) zbaVar11.a;
                                            wbaVar2.e = (float) zbaVar11.b;
                                            wbaVar2.k = 16.0f;
                                        }
                                    } else {
                                        zba b7 = bca.b(arrayList);
                                        wbaVar2.b = (float) b7.a;
                                        wbaVar2.c = (float) b7.b;
                                        b16 a3 = bca.a(arrayList);
                                        wbaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        wbaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i14 == 2 && (e = bca.e(1, arrayList)) > 0) {
                                            zba zbaVar12 = (zba) arrayList.get(e);
                                            wbaVar2.h = (float) Math.atan2(zbaVar12.b - wbaVar2.c, zbaVar12.a - wbaVar2.b);
                                        }
                                    }
                                    wbaVar = wbaVar2;
                                    if (i21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(wbaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(wbaVar != null ? " (template#" + i12 + " shape#" + i14 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    pm.h3(new yba((Object) bcaVar2, (Object) wbaVar, i12, (Object) f2, (byte) 0));
                                    bcaVar2.j.set(false);
                                }
                                wbaVar = null;
                                if (i21.a) {
                                }
                                pm.h3(new yba((Object) bcaVar2, (Object) wbaVar, i12, (Object) f2, (byte) 0));
                                bcaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        bca bcaVar3 = bcaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                aca acaVar = new aca();
                                acaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (bcaVar3.h && (string = bcaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size2 = bcaVar3.c.size();
                                        for (i2 = 0; i2 < split.length; i2++) {
                                            aca acaVar2 = new aca();
                                            String[] split2 = split[i2].split(",");
                                            if (split2.length > 1) {
                                                acaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i15 = 1; i15 < split2.length; i15 += 2) {
                                                    acaVar2.b.add(new zba(Double.parseDouble(split2[i15]), Double.parseDouble(split2[i15 + 1])));
                                                }
                                                acaVar2.c = bcaVar3.g.getInt("score" + (size2 + i2), 0);
                                                bcaVar3.c.add(acaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i16 = 0; i16 < read; i16++) {
                                    acaVar.b.add(new zba((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                acaVar.c = bcaVar3.g.getInt("score" + bcaVar3.c.size(), 0);
                                bcaVar3.c.add(acaVar);
                            }
                            if (bcaVar3.h) {
                                split = string.split("\\|");
                                int size22 = bcaVar3.c.size();
                                while (i2 < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            xc4.g(e3, true);
                            return;
                        }
                }
            }
        });
        this.s = bcaVar;
    }

    public final void a(t11 t11Var, boolean z, db9 db9Var) {
        ib9 ib9Var;
        if (this.l) {
            jb9 jb9Var = this.a;
            if (jb9Var.getPainting().G || this.g == null) {
                return;
            }
            x11 currentBrush = t11Var == null ? jb9Var.getCurrentBrush() : t11Var;
            if ((currentBrush instanceof s11) || (currentBrush instanceof u11)) {
                currentBrush = new v11();
            }
            x11 x11Var = currentBrush;
            this.l = false;
            if (x11Var instanceof t11) {
                jb9Var.getPainting().E = false;
            }
            a18 painting = jb9Var.getPainting();
            painting.f.f(new x08(painting, (byte) 1));
            this.n = 0;
            this.o = 0;
            this.j = false;
            this.b = false;
            if (z && (ib9Var = jb9Var.a) != null) {
                ib9Var.u1();
            }
            ala alaVar = jb9Var.getPainting().g;
            lj8 lj8Var = this.g;
            float a = o3i.a((float) lj8Var.a, (float) lj8Var.b, 0.0f, 0.0f);
            lj8 lj8Var2 = this.g;
            float max = Math.max(a, o3i.a((float) lj8Var2.a, (float) lj8Var2.b, alaVar.a, 0.0f));
            lj8 lj8Var3 = this.g;
            float a2 = o3i.a((float) lj8Var3.a, (float) lj8Var3.b, 0.0f, alaVar.b);
            lj8 lj8Var4 = this.g;
            float max2 = Math.max(max, Math.max(a2, o3i.a((float) lj8Var4.a, (float) lj8Var4.b, alaVar.a, alaVar.b))) / 0.84f;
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
            lj8 lj8Var5 = this.g;
            lj8 lj8Var6 = new lj8(lj8Var5.a, lj8Var5.b, 1.0d);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(new gv1(this, lj8Var6, x11Var, max2));
            this.x.addListener(new kr5(this, lj8Var6, max2, x11Var, z, db9Var));
            this.x.setDuration(450L);
            this.x.setInterpolator(q33.h);
            this.x.start();
            if (z) {
                yx0.h.a();
            }
        }
    }

    public final void b(p48 p48Var) {
        jb9 jb9Var = this.a;
        int currentColor = jb9Var.getCurrentColor();
        float currentWeight = jb9Var.getCurrentWeight();
        x11 currentBrush = jb9Var.getCurrentBrush();
        p48Var.c = currentColor;
        p48Var.d = currentWeight;
        p48Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        p48Var.a = this.i;
        a18 painting = jb9Var.getPainting();
        boolean z = this.f;
        jr5 jr5Var = new jr5(this, p48Var, (byte) 0);
        boolean z2 = false;
        if (painting.L == null) {
            painting.f.f(new vz6(painting, p48Var, z, z2, jr5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        lj8[] lj8VarArr = this.m;
        if (i <= 2) {
            lj8[] lj8VarArr2 = new lj8[i];
            System.arraycopy(lj8VarArr, 0, lj8VarArr2, 0, i);
            b(new p48(lj8VarArr2));
            return;
        }
        Vector vector = new Vector();
        lj8 lj8Var = lj8VarArr[0];
        lj8 lj8Var2 = lj8VarArr[1];
        lj8 lj8Var3 = lj8VarArr[2];
        if (lj8Var3 == null || lj8Var2 == null || lj8Var == null) {
            return;
        }
        lj8 b = lj8Var2.b(lj8Var);
        lj8 b2 = lj8Var3.b(lj8Var2);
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
            double d5 = (b2.a * d2) + (lj8Var2.a * 2.0d * d4 * d) + (b.a * d3);
            double d6 = (b2.b * d2) + (lj8Var2.b * 2.0d * d4 * d) + (b.b * d3);
            double V1 = ((((b2.c * d2) + ((lj8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * pm.V1(f, 1.0f, s3i.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
            lj8 lj8Var4 = new lj8(d5, d6, V1);
            if (this.c) {
                lj8Var4.d = true;
                this.c = false;
            }
            vector.add(lj8Var4);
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
        lj8[] lj8VarArr3 = new lj8[vector.size()];
        vector.toArray(lj8VarArr3);
        b(new p48(lj8VarArr3));
        System.arraycopy(lj8VarArr, 1, lj8VarArr, 0, 2);
        if (z) {
            this.n = 0;
        } else {
            this.n = 2;
        }
    }
}
