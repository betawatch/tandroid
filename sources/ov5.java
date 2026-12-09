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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ov5 {
    public static final t63 B = new t63(0.0d, 0.5d, 0.0d, 1.0d);
    public e21 A;
    public final si9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public wo8 g;
    public wo8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final zka s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final wo8[] m = new wo8[3];
    public final float[] u = new float[2];
    public final lv5 y = new lv5(this, (byte) 1);

    /* JADX WARN: Type inference failed for: r3v6, types: [vka] */
    public ov5(si9 si9Var) {
        final byte b = 1;
        this.a = si9Var;
        Context context = si9Var.getContext();
        gm3 gm3Var = new gm3(this, (byte) 19);
        final zka zkaVar = new zka();
        zkaVar.b = new ArrayList();
        zkaVar.c = new ArrayList();
        zkaVar.i = null;
        final byte b2 = 0;
        zkaVar.j = new AtomicBoolean(false);
        zkaVar.k = new AtomicBoolean(false);
        zkaVar.l = new Runnable() { // from class: vka
            /* JADX WARN: Removed duplicated region for block: B:135:0x042d  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                uka ukaVar;
                int e;
                int i;
                long j;
                String string;
                String[] split;
                int i2;
                switch (b2) {
                    case 0:
                        zka zkaVar2 = zkaVar;
                        if (zkaVar2.j.get()) {
                            return;
                        }
                        zkaVar2.k.set(false);
                        zkaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (zkaVar2) {
                            if (zkaVar2.b.size() < 8) {
                                zkaVar2.j.set(false);
                            } else {
                                ArrayList f = zka.f(zkaVar2.b);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add((xka) f.get(0));
                                double d = 0.0d;
                                for (int i3 = 1; i3 < f.size(); i3++) {
                                    xka xkaVar = (xka) f.get(i3 - 1);
                                    xka xkaVar2 = (xka) f.get(i3);
                                    xkaVar.getClass();
                                    d += xkaVar.a(xkaVar2.a, xkaVar2.b);
                                }
                                double d2 = d / 47.0d;
                                int i4 = 1;
                                double d3 = 0.0d;
                                while (i4 < f.size()) {
                                    int i5 = i4 - 1;
                                    xka xkaVar3 = (xka) f.get(i5);
                                    xka xkaVar4 = (xka) f.get(i4);
                                    xkaVar3.getClass();
                                    int i6 = i4;
                                    double a = xkaVar3.a(xkaVar4.a, xkaVar4.b);
                                    double d4 = d3 + a;
                                    if (d4 >= d2) {
                                        double d5 = (d2 - d3) / a;
                                        i = i6;
                                        j = currentTimeMillis;
                                        xka xkaVar5 = new xka(((((xka) f.get(i)).a - ((xka) f.get(i5)).a) * d5) + ((xka) f.get(i5)).a, ((((xka) f.get(i)).b - ((xka) f.get(i5)).b) * d5) + ((xka) f.get(i5)).b);
                                        arrayList.add(xkaVar5);
                                        f.add(i, xkaVar5);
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
                                    arrayList.add((xka) k10.g(1, f));
                                }
                                ArrayList f2 = zka.f(arrayList);
                                xka b3 = zka.b(f2);
                                double atan2 = Math.atan2(b3.b - ((xka) f2.get(0)).b, b3.a - ((xka) f2.get(0)).a);
                                xka b4 = zka.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i7 = 0;
                                while (i7 < f2.size()) {
                                    xka xkaVar6 = (xka) f2.get(i7);
                                    double d6 = xkaVar6.a;
                                    double d7 = b4.a;
                                    double d8 = d6 - d7;
                                    double d9 = sin;
                                    double d10 = xkaVar6.b;
                                    double d11 = b4.b;
                                    double d12 = d10 - d11;
                                    xkaVar6.b = (d12 * cos) + (d8 * d9) + d11;
                                    xkaVar6.a = ((d8 * cos) - (d12 * d9)) + d7;
                                    i7++;
                                    sin = d9;
                                }
                                xka b5 = zka.b(f2);
                                double d13 = -b5.a;
                                double d14 = -b5.b;
                                for (int i8 = 0; i8 < f2.size(); i8++) {
                                    xka xkaVar7 = (xka) f2.get(i8);
                                    xkaVar7.a += d13;
                                    xkaVar7.b += d14;
                                }
                                h56 a2 = zka.a(f2);
                                double d15 = a2.d - a2.b;
                                double d16 = a2.e - a2.c;
                                for (int i9 = 0; i9 < f2.size(); i9++) {
                                    xka xkaVar8 = (xka) f2.get(i9);
                                    xkaVar8.a = (250.0d / d15) * xkaVar8.a;
                                    xkaVar8.b = (250.0d / d16) * xkaVar8.b;
                                }
                                xka b6 = zka.b(f2);
                                double d17 = Double.MAX_VALUE;
                                int i10 = 0;
                                int i11 = -1;
                                int i12 = -1;
                                while (i10 < zkaVar2.c.size()) {
                                    ArrayList arrayList2 = ((yka) zkaVar2.c.get(i10)).b;
                                    double d18 = -1.5707963267948966d;
                                    double d19 = 1.5707963267948966d;
                                    int i13 = i10;
                                    double d20 = d17;
                                    double d21 = zka.d(f2, b6, arrayList2, -0.37081471193057003d);
                                    double d22 = zka.d(f2, b6, arrayList2, 0.37081471193057003d);
                                    double d23 = 0.37081471193057003d;
                                    double d24 = -0.37081471193057003d;
                                    while (Math.abs(d19 - d18) > 0.06981317007977318d) {
                                        if (d21 < d22) {
                                            double d25 = (0.3819660112501051d * d23) + (0.6180339887498949d * d18);
                                            double d26 = zka.d(f2, b6, arrayList2, d25);
                                            d19 = d23;
                                            d23 = d24;
                                            d24 = d25;
                                            d22 = d21;
                                            d21 = d26;
                                        } else {
                                            double d27 = (0.6180339887498949d * d19) + (0.3819660112501051d * d24);
                                            double d28 = zka.d(f2, b6, arrayList2, d27);
                                            d18 = d24;
                                            d24 = d23;
                                            d23 = d27;
                                            d21 = d22;
                                            d22 = d28;
                                        }
                                    }
                                    double min = Math.min(d21, d22);
                                    if (min < d20) {
                                        i11 = ((yka) zkaVar2.c.get(i13)).a;
                                        d17 = min;
                                        i12 = i13;
                                    } else {
                                        d17 = d20;
                                    }
                                    i10 = i13 + 1;
                                }
                                int i14 = 1.0d - (d17 / zka.n) < 0.8d ? -1 : i11;
                                if (i14 >= 0 && i14 < d21.c.size() && arrayList.size() >= 1) {
                                    uka ukaVar2 = new uka(d21.o(i14));
                                    if (i14 == 4) {
                                        int e2 = zka.e(0, arrayList);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            xka xkaVar9 = (xka) arrayList.get(e2);
                                            xka xkaVar10 = (xka) arrayList.get(e2 / 2);
                                            xka xkaVar11 = (xka) arrayList.get(0);
                                            ukaVar2.b = (float) xkaVar9.a;
                                            ukaVar2.c = (float) xkaVar9.b;
                                            ukaVar2.i = (float) xkaVar10.a;
                                            ukaVar2.j = (float) xkaVar10.b;
                                            ukaVar2.d = (float) xkaVar11.a;
                                            ukaVar2.e = (float) xkaVar11.b;
                                            ukaVar2.k = 16.0f;
                                        }
                                    } else {
                                        xka b7 = zka.b(arrayList);
                                        ukaVar2.b = (float) b7.a;
                                        ukaVar2.c = (float) b7.b;
                                        h56 a3 = zka.a(arrayList);
                                        ukaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        ukaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i14 == 2 && (e = zka.e(1, arrayList)) > 0) {
                                            xka xkaVar12 = (xka) arrayList.get(e);
                                            ukaVar2.h = (float) Math.atan2(xkaVar12.b - ukaVar2.c, xkaVar12.a - ukaVar2.b);
                                        }
                                    }
                                    ukaVar = ukaVar2;
                                    if (o21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(ukaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(ukaVar != null ? " (template#" + i12 + " shape#" + i14 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    bm.f3(new wka((Object) zkaVar2, (Object) ukaVar, i12, (Object) f2, (byte) 0));
                                    zkaVar2.j.set(false);
                                }
                                ukaVar = null;
                                if (o21.a) {
                                }
                                bm.f3(new wka((Object) zkaVar2, (Object) ukaVar, i12, (Object) f2, (byte) 0));
                                zkaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        zka zkaVar3 = zkaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                yka ykaVar = new yka();
                                ykaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (zkaVar3.h && (string = zkaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size = zkaVar3.c.size();
                                        for (i2 = 0; i2 < split.length; i2++) {
                                            yka ykaVar2 = new yka();
                                            String[] split2 = split[i2].split(",");
                                            if (split2.length > 1) {
                                                ykaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i15 = 1; i15 < split2.length; i15 += 2) {
                                                    ykaVar2.b.add(new xka(Double.parseDouble(split2[i15]), Double.parseDouble(split2[i15 + 1])));
                                                }
                                                ykaVar2.c = zkaVar3.g.getInt("score" + (size + i2), 0);
                                                zkaVar3.c.add(ykaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i16 = 0; i16 < read; i16++) {
                                    ykaVar.b.add(new xka((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                ykaVar.c = zkaVar3.g.getInt("score" + zkaVar3.c.size(), 0);
                                zkaVar3.c.add(ykaVar);
                            }
                            if (zkaVar3.h) {
                                split = string.split("\\|");
                                int size2 = zkaVar3.c.size();
                                while (i2 < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            mf4.g(e3, true);
                            return;
                        }
                }
            }
        };
        zkaVar.f = context;
        zkaVar.e = gm3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        zkaVar.g = sharedPreferences;
        zkaVar.h = sharedPreferences.getBoolean("learning", false);
        zkaVar.a = sharedPreferences.getInt("scoreall", 0);
        zka.m.postRunnable(new Runnable() { // from class: vka
            /* JADX WARN: Removed duplicated region for block: B:135:0x042d  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                uka ukaVar;
                int e;
                int i;
                long j;
                String string;
                String[] split;
                int i2;
                switch (b) {
                    case 0:
                        zka zkaVar2 = zkaVar;
                        if (zkaVar2.j.get()) {
                            return;
                        }
                        zkaVar2.k.set(false);
                        zkaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (zkaVar2) {
                            if (zkaVar2.b.size() < 8) {
                                zkaVar2.j.set(false);
                            } else {
                                ArrayList f = zka.f(zkaVar2.b);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add((xka) f.get(0));
                                double d = 0.0d;
                                for (int i3 = 1; i3 < f.size(); i3++) {
                                    xka xkaVar = (xka) f.get(i3 - 1);
                                    xka xkaVar2 = (xka) f.get(i3);
                                    xkaVar.getClass();
                                    d += xkaVar.a(xkaVar2.a, xkaVar2.b);
                                }
                                double d2 = d / 47.0d;
                                int i4 = 1;
                                double d3 = 0.0d;
                                while (i4 < f.size()) {
                                    int i5 = i4 - 1;
                                    xka xkaVar3 = (xka) f.get(i5);
                                    xka xkaVar4 = (xka) f.get(i4);
                                    xkaVar3.getClass();
                                    int i6 = i4;
                                    double a = xkaVar3.a(xkaVar4.a, xkaVar4.b);
                                    double d4 = d3 + a;
                                    if (d4 >= d2) {
                                        double d5 = (d2 - d3) / a;
                                        i = i6;
                                        j = currentTimeMillis;
                                        xka xkaVar5 = new xka(((((xka) f.get(i)).a - ((xka) f.get(i5)).a) * d5) + ((xka) f.get(i5)).a, ((((xka) f.get(i)).b - ((xka) f.get(i5)).b) * d5) + ((xka) f.get(i5)).b);
                                        arrayList.add(xkaVar5);
                                        f.add(i, xkaVar5);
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
                                    arrayList.add((xka) k10.g(1, f));
                                }
                                ArrayList f2 = zka.f(arrayList);
                                xka b3 = zka.b(f2);
                                double atan2 = Math.atan2(b3.b - ((xka) f2.get(0)).b, b3.a - ((xka) f2.get(0)).a);
                                xka b4 = zka.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i7 = 0;
                                while (i7 < f2.size()) {
                                    xka xkaVar6 = (xka) f2.get(i7);
                                    double d6 = xkaVar6.a;
                                    double d7 = b4.a;
                                    double d8 = d6 - d7;
                                    double d9 = sin;
                                    double d10 = xkaVar6.b;
                                    double d11 = b4.b;
                                    double d12 = d10 - d11;
                                    xkaVar6.b = (d12 * cos) + (d8 * d9) + d11;
                                    xkaVar6.a = ((d8 * cos) - (d12 * d9)) + d7;
                                    i7++;
                                    sin = d9;
                                }
                                xka b5 = zka.b(f2);
                                double d13 = -b5.a;
                                double d14 = -b5.b;
                                for (int i8 = 0; i8 < f2.size(); i8++) {
                                    xka xkaVar7 = (xka) f2.get(i8);
                                    xkaVar7.a += d13;
                                    xkaVar7.b += d14;
                                }
                                h56 a2 = zka.a(f2);
                                double d15 = a2.d - a2.b;
                                double d16 = a2.e - a2.c;
                                for (int i9 = 0; i9 < f2.size(); i9++) {
                                    xka xkaVar8 = (xka) f2.get(i9);
                                    xkaVar8.a = (250.0d / d15) * xkaVar8.a;
                                    xkaVar8.b = (250.0d / d16) * xkaVar8.b;
                                }
                                xka b6 = zka.b(f2);
                                double d17 = Double.MAX_VALUE;
                                int i10 = 0;
                                int i11 = -1;
                                int i12 = -1;
                                while (i10 < zkaVar2.c.size()) {
                                    ArrayList arrayList2 = ((yka) zkaVar2.c.get(i10)).b;
                                    double d18 = -1.5707963267948966d;
                                    double d19 = 1.5707963267948966d;
                                    int i13 = i10;
                                    double d20 = d17;
                                    double d21 = zka.d(f2, b6, arrayList2, -0.37081471193057003d);
                                    double d22 = zka.d(f2, b6, arrayList2, 0.37081471193057003d);
                                    double d23 = 0.37081471193057003d;
                                    double d24 = -0.37081471193057003d;
                                    while (Math.abs(d19 - d18) > 0.06981317007977318d) {
                                        if (d21 < d22) {
                                            double d25 = (0.3819660112501051d * d23) + (0.6180339887498949d * d18);
                                            double d26 = zka.d(f2, b6, arrayList2, d25);
                                            d19 = d23;
                                            d23 = d24;
                                            d24 = d25;
                                            d22 = d21;
                                            d21 = d26;
                                        } else {
                                            double d27 = (0.6180339887498949d * d19) + (0.3819660112501051d * d24);
                                            double d28 = zka.d(f2, b6, arrayList2, d27);
                                            d18 = d24;
                                            d24 = d23;
                                            d23 = d27;
                                            d21 = d22;
                                            d22 = d28;
                                        }
                                    }
                                    double min = Math.min(d21, d22);
                                    if (min < d20) {
                                        i11 = ((yka) zkaVar2.c.get(i13)).a;
                                        d17 = min;
                                        i12 = i13;
                                    } else {
                                        d17 = d20;
                                    }
                                    i10 = i13 + 1;
                                }
                                int i14 = 1.0d - (d17 / zka.n) < 0.8d ? -1 : i11;
                                if (i14 >= 0 && i14 < d21.c.size() && arrayList.size() >= 1) {
                                    uka ukaVar2 = new uka(d21.o(i14));
                                    if (i14 == 4) {
                                        int e2 = zka.e(0, arrayList);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            xka xkaVar9 = (xka) arrayList.get(e2);
                                            xka xkaVar10 = (xka) arrayList.get(e2 / 2);
                                            xka xkaVar11 = (xka) arrayList.get(0);
                                            ukaVar2.b = (float) xkaVar9.a;
                                            ukaVar2.c = (float) xkaVar9.b;
                                            ukaVar2.i = (float) xkaVar10.a;
                                            ukaVar2.j = (float) xkaVar10.b;
                                            ukaVar2.d = (float) xkaVar11.a;
                                            ukaVar2.e = (float) xkaVar11.b;
                                            ukaVar2.k = 16.0f;
                                        }
                                    } else {
                                        xka b7 = zka.b(arrayList);
                                        ukaVar2.b = (float) b7.a;
                                        ukaVar2.c = (float) b7.b;
                                        h56 a3 = zka.a(arrayList);
                                        ukaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        ukaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i14 == 2 && (e = zka.e(1, arrayList)) > 0) {
                                            xka xkaVar12 = (xka) arrayList.get(e);
                                            ukaVar2.h = (float) Math.atan2(xkaVar12.b - ukaVar2.c, xkaVar12.a - ukaVar2.b);
                                        }
                                    }
                                    ukaVar = ukaVar2;
                                    if (o21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(ukaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(ukaVar != null ? " (template#" + i12 + " shape#" + i14 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    bm.f3(new wka((Object) zkaVar2, (Object) ukaVar, i12, (Object) f2, (byte) 0));
                                    zkaVar2.j.set(false);
                                }
                                ukaVar = null;
                                if (o21.a) {
                                }
                                bm.f3(new wka((Object) zkaVar2, (Object) ukaVar, i12, (Object) f2, (byte) 0));
                                zkaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        zka zkaVar3 = zkaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                yka ykaVar = new yka();
                                ykaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (zkaVar3.h && (string = zkaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size2 = zkaVar3.c.size();
                                        for (i2 = 0; i2 < split.length; i2++) {
                                            yka ykaVar2 = new yka();
                                            String[] split2 = split[i2].split(",");
                                            if (split2.length > 1) {
                                                ykaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i15 = 1; i15 < split2.length; i15 += 2) {
                                                    ykaVar2.b.add(new xka(Double.parseDouble(split2[i15]), Double.parseDouble(split2[i15 + 1])));
                                                }
                                                ykaVar2.c = zkaVar3.g.getInt("score" + (size2 + i2), 0);
                                                zkaVar3.c.add(ykaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i16 = 0; i16 < read; i16++) {
                                    ykaVar.b.add(new xka((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                ykaVar.c = zkaVar3.g.getInt("score" + zkaVar3.c.size(), 0);
                                zkaVar3.c.add(ykaVar);
                            }
                            if (zkaVar3.h) {
                                split = string.split("\\|");
                                int size22 = zkaVar3.c.size();
                                while (i2 < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            mf4.g(e3, true);
                            return;
                        }
                }
            }
        });
        this.s = zkaVar;
    }

    public final void a(a21 a21Var, boolean z, mi9 mi9Var) {
        ri9 ri9Var;
        if (this.l) {
            si9 si9Var = this.a;
            if (si9Var.getPainting().G || this.g == null) {
                return;
            }
            e21 currentBrush = a21Var == null ? si9Var.getCurrentBrush() : a21Var;
            if ((currentBrush instanceof z11) || (currentBrush instanceof b21)) {
                currentBrush = new c21();
            }
            e21 e21Var = currentBrush;
            this.l = false;
            if (e21Var instanceof a21) {
                si9Var.getPainting().E = false;
            }
            i58 painting = si9Var.getPainting();
            painting.f.f(new f58(painting, (byte) 1));
            this.n = 0;
            this.o = 0;
            this.j = false;
            this.b = false;
            if (z && (ri9Var = si9Var.a) != null) {
                ri9Var.X();
            }
            cva cvaVar = si9Var.getPainting().g;
            wo8 wo8Var = this.g;
            float a = n2f.a((float) wo8Var.a, (float) wo8Var.b, 0.0f, 0.0f);
            wo8 wo8Var2 = this.g;
            float max = Math.max(a, n2f.a((float) wo8Var2.a, (float) wo8Var2.b, cvaVar.a, 0.0f));
            wo8 wo8Var3 = this.g;
            float a2 = n2f.a((float) wo8Var3.a, (float) wo8Var3.b, 0.0f, cvaVar.b);
            wo8 wo8Var4 = this.g;
            float max2 = Math.max(max, Math.max(a2, n2f.a((float) wo8Var4.a, (float) wo8Var4.b, cvaVar.a, cvaVar.b))) / 0.84f;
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
            wo8 wo8Var5 = this.g;
            wo8 wo8Var6 = new wo8(wo8Var5.a, wo8Var5.b, 1.0d);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(new cx1(this, wo8Var6, e21Var, max2));
            this.x.addListener(new nv5(this, wo8Var6, max2, e21Var, z, mi9Var));
            this.x.setDuration(450L);
            this.x.setInterpolator(t63.h);
            this.x.start();
            if (z) {
                gy0.h.a();
            }
        }
    }

    public final void b(e98 e98Var) {
        si9 si9Var = this.a;
        int currentColor = si9Var.getCurrentColor();
        float currentWeight = si9Var.getCurrentWeight();
        e21 currentBrush = si9Var.getCurrentBrush();
        e98Var.c = currentColor;
        e98Var.d = currentWeight;
        e98Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        e98Var.a = this.i;
        i58 painting = si9Var.getPainting();
        boolean z = this.f;
        mv5 mv5Var = new mv5(this, e98Var, (byte) 0);
        boolean z2 = false;
        if (painting.L == null) {
            painting.f.f(new e47(painting, e98Var, z, z2, mv5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        wo8[] wo8VarArr = this.m;
        if (i <= 2) {
            wo8[] wo8VarArr2 = new wo8[i];
            System.arraycopy(wo8VarArr, 0, wo8VarArr2, 0, i);
            b(new e98(wo8VarArr2));
            return;
        }
        Vector vector = new Vector();
        wo8 wo8Var = wo8VarArr[0];
        wo8 wo8Var2 = wo8VarArr[1];
        wo8 wo8Var3 = wo8VarArr[2];
        if (wo8Var3 == null || wo8Var2 == null || wo8Var == null) {
            return;
        }
        wo8 b = wo8Var2.b(wo8Var);
        wo8 b2 = wo8Var3.b(wo8Var2);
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
            double d5 = (b2.a * d2) + (wo8Var2.a * 2.0d * d4 * d) + (b.a * d3);
            double d6 = (b2.b * d2) + (wo8Var2.b * 2.0d * d4 * d) + (b.b * d3);
            double U1 = ((((b2.c * d2) + ((wo8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * bm.U1(f, 1.0f, r2f.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
            wo8 wo8Var4 = new wo8(d5, d6, U1);
            if (this.c) {
                wo8Var4.d = true;
                this.c = false;
            }
            vector.add(wo8Var4);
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
        wo8[] wo8VarArr3 = new wo8[vector.size()];
        vector.toArray(wo8VarArr3);
        b(new e98(wo8VarArr3));
        System.arraycopy(wo8VarArr, 1, wo8VarArr, 0, 2);
        if (z) {
            this.n = 0;
        } else {
            this.n = 2;
        }
    }
}
