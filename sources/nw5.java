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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nw5 {
    public static final f73 B = new f73(0.0d, 0.5d, 0.0d, 1.0d);
    public e21 A;
    public final rj9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public sp8 g;
    public sp8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final ima s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final sp8[] m = new sp8[3];
    public final float[] u = new float[2];
    public final kw5 y = new kw5(this, (byte) 1);

    /* JADX WARN: Type inference failed for: r3v6, types: [fma] */
    public nw5(rj9 rj9Var) {
        final byte b = 1;
        this.a = rj9Var;
        Context context = rj9Var.getContext();
        bi3 bi3Var = new bi3(this, (byte) 21);
        final ima imaVar = new ima();
        imaVar.b = new ArrayList();
        imaVar.c = new ArrayList();
        imaVar.i = null;
        final byte b2 = 0;
        imaVar.j = new AtomicBoolean(false);
        imaVar.k = new AtomicBoolean(false);
        imaVar.l = new Runnable() { // from class: fma
            /* JADX WARN: Removed duplicated region for block: B:135:0x042d  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                ema emaVar;
                int e;
                int i;
                long j;
                String string;
                String[] split;
                int i2;
                switch (b2) {
                    case 0:
                        ima imaVar2 = imaVar;
                        if (imaVar2.j.get()) {
                            return;
                        }
                        imaVar2.k.set(false);
                        imaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (imaVar2) {
                            if (imaVar2.b.size() < 8) {
                                imaVar2.j.set(false);
                            } else {
                                ArrayList f = ima.f(imaVar2.b);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add((gma) f.get(0));
                                double d = 0.0d;
                                for (int i3 = 1; i3 < f.size(); i3++) {
                                    gma gmaVar = (gma) f.get(i3 - 1);
                                    gma gmaVar2 = (gma) f.get(i3);
                                    gmaVar.getClass();
                                    d += gmaVar.a(gmaVar2.a, gmaVar2.b);
                                }
                                double d2 = d / 47.0d;
                                int i4 = 1;
                                double d3 = 0.0d;
                                while (i4 < f.size()) {
                                    int i5 = i4 - 1;
                                    gma gmaVar3 = (gma) f.get(i5);
                                    gma gmaVar4 = (gma) f.get(i4);
                                    gmaVar3.getClass();
                                    int i6 = i4;
                                    double a = gmaVar3.a(gmaVar4.a, gmaVar4.b);
                                    double d4 = d3 + a;
                                    if (d4 >= d2) {
                                        double d5 = (d2 - d3) / a;
                                        i = i6;
                                        j = currentTimeMillis;
                                        gma gmaVar5 = new gma(((((gma) f.get(i)).a - ((gma) f.get(i5)).a) * d5) + ((gma) f.get(i5)).a, ((((gma) f.get(i)).b - ((gma) f.get(i5)).b) * d5) + ((gma) f.get(i5)).b);
                                        arrayList.add(gmaVar5);
                                        f.add(i, gmaVar5);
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
                                    arrayList.add((gma) o40.h(1, f));
                                }
                                ArrayList f2 = ima.f(arrayList);
                                gma b3 = ima.b(f2);
                                double atan2 = Math.atan2(b3.b - ((gma) f2.get(0)).b, b3.a - ((gma) f2.get(0)).a);
                                gma b4 = ima.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i7 = 0;
                                while (i7 < f2.size()) {
                                    gma gmaVar6 = (gma) f2.get(i7);
                                    double d6 = gmaVar6.a;
                                    double d7 = b4.a;
                                    double d8 = d6 - d7;
                                    double d9 = sin;
                                    double d10 = gmaVar6.b;
                                    double d11 = b4.b;
                                    double d12 = d10 - d11;
                                    gmaVar6.b = (d12 * cos) + (d8 * d9) + d11;
                                    gmaVar6.a = ((d8 * cos) - (d12 * d9)) + d7;
                                    i7++;
                                    sin = d9;
                                }
                                gma b5 = ima.b(f2);
                                double d13 = -b5.a;
                                double d14 = -b5.b;
                                for (int i8 = 0; i8 < f2.size(); i8++) {
                                    gma gmaVar7 = (gma) f2.get(i8);
                                    gmaVar7.a += d13;
                                    gmaVar7.b += d14;
                                }
                                f66 a2 = ima.a(f2);
                                double d15 = a2.d - a2.b;
                                double d16 = a2.e - a2.c;
                                for (int i9 = 0; i9 < f2.size(); i9++) {
                                    gma gmaVar8 = (gma) f2.get(i9);
                                    gmaVar8.a = (250.0d / d15) * gmaVar8.a;
                                    gmaVar8.b = (250.0d / d16) * gmaVar8.b;
                                }
                                gma b6 = ima.b(f2);
                                double d17 = Double.MAX_VALUE;
                                int i10 = 0;
                                int i11 = -1;
                                int i12 = -1;
                                while (i10 < imaVar2.c.size()) {
                                    ArrayList arrayList2 = ((hma) imaVar2.c.get(i10)).b;
                                    double d18 = -1.5707963267948966d;
                                    double d19 = 1.5707963267948966d;
                                    int i13 = i10;
                                    double d20 = d17;
                                    double d21 = ima.d(f2, b6, arrayList2, -0.37081471193057003d);
                                    double d22 = ima.d(f2, b6, arrayList2, 0.37081471193057003d);
                                    double d23 = 0.37081471193057003d;
                                    double d24 = -0.37081471193057003d;
                                    while (Math.abs(d19 - d18) > 0.06981317007977318d) {
                                        if (d21 < d22) {
                                            double d25 = (0.3819660112501051d * d23) + (0.6180339887498949d * d18);
                                            double d26 = ima.d(f2, b6, arrayList2, d25);
                                            d19 = d23;
                                            d23 = d24;
                                            d24 = d25;
                                            d22 = d21;
                                            d21 = d26;
                                        } else {
                                            double d27 = (0.6180339887498949d * d19) + (0.3819660112501051d * d24);
                                            double d28 = ima.d(f2, b6, arrayList2, d27);
                                            d18 = d24;
                                            d24 = d23;
                                            d23 = d27;
                                            d21 = d22;
                                            d22 = d28;
                                        }
                                    }
                                    double min = Math.min(d21, d22);
                                    if (min < d20) {
                                        i11 = ((hma) imaVar2.c.get(i13)).a;
                                        d17 = min;
                                        i12 = i13;
                                    } else {
                                        d17 = d20;
                                    }
                                    i10 = i13 + 1;
                                }
                                int i14 = 1.0d - (d17 / ima.n) < 0.8d ? -1 : i11;
                                if (i14 >= 0 && i14 < d21.c.size() && arrayList.size() >= 1) {
                                    ema emaVar2 = new ema(d21.o(i14));
                                    if (i14 == 4) {
                                        int e2 = ima.e(0, arrayList);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            gma gmaVar9 = (gma) arrayList.get(e2);
                                            gma gmaVar10 = (gma) arrayList.get(e2 / 2);
                                            gma gmaVar11 = (gma) arrayList.get(0);
                                            emaVar2.b = (float) gmaVar9.a;
                                            emaVar2.c = (float) gmaVar9.b;
                                            emaVar2.i = (float) gmaVar10.a;
                                            emaVar2.j = (float) gmaVar10.b;
                                            emaVar2.d = (float) gmaVar11.a;
                                            emaVar2.e = (float) gmaVar11.b;
                                            emaVar2.k = 16.0f;
                                        }
                                    } else {
                                        gma b7 = ima.b(arrayList);
                                        emaVar2.b = (float) b7.a;
                                        emaVar2.c = (float) b7.b;
                                        f66 a3 = ima.a(arrayList);
                                        emaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        emaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i14 == 2 && (e = ima.e(1, arrayList)) > 0) {
                                            gma gmaVar12 = (gma) arrayList.get(e);
                                            emaVar2.h = (float) Math.atan2(gmaVar12.b - emaVar2.c, gmaVar12.a - emaVar2.b);
                                        }
                                    }
                                    emaVar = emaVar2;
                                    if (o21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(emaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(emaVar != null ? " (template#" + i12 + " shape#" + i14 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    bm.f3(new sla((Object) imaVar2, (Object) emaVar, i12, (Object) f2, (byte) 1));
                                    imaVar2.j.set(false);
                                }
                                emaVar = null;
                                if (o21.a) {
                                }
                                bm.f3(new sla((Object) imaVar2, (Object) emaVar, i12, (Object) f2, (byte) 1));
                                imaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        ima imaVar3 = imaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                hma hmaVar = new hma();
                                hmaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (imaVar3.h && (string = imaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size = imaVar3.c.size();
                                        for (i2 = 0; i2 < split.length; i2++) {
                                            hma hmaVar2 = new hma();
                                            String[] split2 = split[i2].split(",");
                                            if (split2.length > 1) {
                                                hmaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i15 = 1; i15 < split2.length; i15 += 2) {
                                                    hmaVar2.b.add(new gma(Double.parseDouble(split2[i15]), Double.parseDouble(split2[i15 + 1])));
                                                }
                                                hmaVar2.c = imaVar3.g.getInt("score" + (size + i2), 0);
                                                imaVar3.c.add(hmaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i16 = 0; i16 < read; i16++) {
                                    hmaVar.b.add(new gma((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                hmaVar.c = imaVar3.g.getInt("score" + imaVar3.c.size(), 0);
                                imaVar3.c.add(hmaVar);
                            }
                            if (imaVar3.h) {
                                split = string.split("\\|");
                                int size2 = imaVar3.c.size();
                                while (i2 < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            cg4.g(e3, true);
                            return;
                        }
                }
            }
        };
        imaVar.f = context;
        imaVar.e = bi3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        imaVar.g = sharedPreferences;
        imaVar.h = sharedPreferences.getBoolean("learning", false);
        imaVar.a = sharedPreferences.getInt("scoreall", 0);
        ima.m.postRunnable(new Runnable() { // from class: fma
            /* JADX WARN: Removed duplicated region for block: B:135:0x042d  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                ema emaVar;
                int e;
                int i;
                long j;
                String string;
                String[] split;
                int i2;
                switch (b) {
                    case 0:
                        ima imaVar2 = imaVar;
                        if (imaVar2.j.get()) {
                            return;
                        }
                        imaVar2.k.set(false);
                        imaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (imaVar2) {
                            if (imaVar2.b.size() < 8) {
                                imaVar2.j.set(false);
                            } else {
                                ArrayList f = ima.f(imaVar2.b);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add((gma) f.get(0));
                                double d = 0.0d;
                                for (int i3 = 1; i3 < f.size(); i3++) {
                                    gma gmaVar = (gma) f.get(i3 - 1);
                                    gma gmaVar2 = (gma) f.get(i3);
                                    gmaVar.getClass();
                                    d += gmaVar.a(gmaVar2.a, gmaVar2.b);
                                }
                                double d2 = d / 47.0d;
                                int i4 = 1;
                                double d3 = 0.0d;
                                while (i4 < f.size()) {
                                    int i5 = i4 - 1;
                                    gma gmaVar3 = (gma) f.get(i5);
                                    gma gmaVar4 = (gma) f.get(i4);
                                    gmaVar3.getClass();
                                    int i6 = i4;
                                    double a = gmaVar3.a(gmaVar4.a, gmaVar4.b);
                                    double d4 = d3 + a;
                                    if (d4 >= d2) {
                                        double d5 = (d2 - d3) / a;
                                        i = i6;
                                        j = currentTimeMillis;
                                        gma gmaVar5 = new gma(((((gma) f.get(i)).a - ((gma) f.get(i5)).a) * d5) + ((gma) f.get(i5)).a, ((((gma) f.get(i)).b - ((gma) f.get(i5)).b) * d5) + ((gma) f.get(i5)).b);
                                        arrayList.add(gmaVar5);
                                        f.add(i, gmaVar5);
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
                                    arrayList.add((gma) o40.h(1, f));
                                }
                                ArrayList f2 = ima.f(arrayList);
                                gma b3 = ima.b(f2);
                                double atan2 = Math.atan2(b3.b - ((gma) f2.get(0)).b, b3.a - ((gma) f2.get(0)).a);
                                gma b4 = ima.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i7 = 0;
                                while (i7 < f2.size()) {
                                    gma gmaVar6 = (gma) f2.get(i7);
                                    double d6 = gmaVar6.a;
                                    double d7 = b4.a;
                                    double d8 = d6 - d7;
                                    double d9 = sin;
                                    double d10 = gmaVar6.b;
                                    double d11 = b4.b;
                                    double d12 = d10 - d11;
                                    gmaVar6.b = (d12 * cos) + (d8 * d9) + d11;
                                    gmaVar6.a = ((d8 * cos) - (d12 * d9)) + d7;
                                    i7++;
                                    sin = d9;
                                }
                                gma b5 = ima.b(f2);
                                double d13 = -b5.a;
                                double d14 = -b5.b;
                                for (int i8 = 0; i8 < f2.size(); i8++) {
                                    gma gmaVar7 = (gma) f2.get(i8);
                                    gmaVar7.a += d13;
                                    gmaVar7.b += d14;
                                }
                                f66 a2 = ima.a(f2);
                                double d15 = a2.d - a2.b;
                                double d16 = a2.e - a2.c;
                                for (int i9 = 0; i9 < f2.size(); i9++) {
                                    gma gmaVar8 = (gma) f2.get(i9);
                                    gmaVar8.a = (250.0d / d15) * gmaVar8.a;
                                    gmaVar8.b = (250.0d / d16) * gmaVar8.b;
                                }
                                gma b6 = ima.b(f2);
                                double d17 = Double.MAX_VALUE;
                                int i10 = 0;
                                int i11 = -1;
                                int i12 = -1;
                                while (i10 < imaVar2.c.size()) {
                                    ArrayList arrayList2 = ((hma) imaVar2.c.get(i10)).b;
                                    double d18 = -1.5707963267948966d;
                                    double d19 = 1.5707963267948966d;
                                    int i13 = i10;
                                    double d20 = d17;
                                    double d21 = ima.d(f2, b6, arrayList2, -0.37081471193057003d);
                                    double d22 = ima.d(f2, b6, arrayList2, 0.37081471193057003d);
                                    double d23 = 0.37081471193057003d;
                                    double d24 = -0.37081471193057003d;
                                    while (Math.abs(d19 - d18) > 0.06981317007977318d) {
                                        if (d21 < d22) {
                                            double d25 = (0.3819660112501051d * d23) + (0.6180339887498949d * d18);
                                            double d26 = ima.d(f2, b6, arrayList2, d25);
                                            d19 = d23;
                                            d23 = d24;
                                            d24 = d25;
                                            d22 = d21;
                                            d21 = d26;
                                        } else {
                                            double d27 = (0.6180339887498949d * d19) + (0.3819660112501051d * d24);
                                            double d28 = ima.d(f2, b6, arrayList2, d27);
                                            d18 = d24;
                                            d24 = d23;
                                            d23 = d27;
                                            d21 = d22;
                                            d22 = d28;
                                        }
                                    }
                                    double min = Math.min(d21, d22);
                                    if (min < d20) {
                                        i11 = ((hma) imaVar2.c.get(i13)).a;
                                        d17 = min;
                                        i12 = i13;
                                    } else {
                                        d17 = d20;
                                    }
                                    i10 = i13 + 1;
                                }
                                int i14 = 1.0d - (d17 / ima.n) < 0.8d ? -1 : i11;
                                if (i14 >= 0 && i14 < d21.c.size() && arrayList.size() >= 1) {
                                    ema emaVar2 = new ema(d21.o(i14));
                                    if (i14 == 4) {
                                        int e2 = ima.e(0, arrayList);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            gma gmaVar9 = (gma) arrayList.get(e2);
                                            gma gmaVar10 = (gma) arrayList.get(e2 / 2);
                                            gma gmaVar11 = (gma) arrayList.get(0);
                                            emaVar2.b = (float) gmaVar9.a;
                                            emaVar2.c = (float) gmaVar9.b;
                                            emaVar2.i = (float) gmaVar10.a;
                                            emaVar2.j = (float) gmaVar10.b;
                                            emaVar2.d = (float) gmaVar11.a;
                                            emaVar2.e = (float) gmaVar11.b;
                                            emaVar2.k = 16.0f;
                                        }
                                    } else {
                                        gma b7 = ima.b(arrayList);
                                        emaVar2.b = (float) b7.a;
                                        emaVar2.c = (float) b7.b;
                                        f66 a3 = ima.a(arrayList);
                                        emaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        emaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i14 == 2 && (e = ima.e(1, arrayList)) > 0) {
                                            gma gmaVar12 = (gma) arrayList.get(e);
                                            emaVar2.h = (float) Math.atan2(gmaVar12.b - emaVar2.c, gmaVar12.a - emaVar2.b);
                                        }
                                    }
                                    emaVar = emaVar2;
                                    if (o21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(emaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(emaVar != null ? " (template#" + i12 + " shape#" + i14 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    bm.f3(new sla((Object) imaVar2, (Object) emaVar, i12, (Object) f2, (byte) 1));
                                    imaVar2.j.set(false);
                                }
                                emaVar = null;
                                if (o21.a) {
                                }
                                bm.f3(new sla((Object) imaVar2, (Object) emaVar, i12, (Object) f2, (byte) 1));
                                imaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        ima imaVar3 = imaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                hma hmaVar = new hma();
                                hmaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (imaVar3.h && (string = imaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size2 = imaVar3.c.size();
                                        for (i2 = 0; i2 < split.length; i2++) {
                                            hma hmaVar2 = new hma();
                                            String[] split2 = split[i2].split(",");
                                            if (split2.length > 1) {
                                                hmaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i15 = 1; i15 < split2.length; i15 += 2) {
                                                    hmaVar2.b.add(new gma(Double.parseDouble(split2[i15]), Double.parseDouble(split2[i15 + 1])));
                                                }
                                                hmaVar2.c = imaVar3.g.getInt("score" + (size2 + i2), 0);
                                                imaVar3.c.add(hmaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i16 = 0; i16 < read; i16++) {
                                    hmaVar.b.add(new gma((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                hmaVar.c = imaVar3.g.getInt("score" + imaVar3.c.size(), 0);
                                imaVar3.c.add(hmaVar);
                            }
                            if (imaVar3.h) {
                                split = string.split("\\|");
                                int size22 = imaVar3.c.size();
                                while (i2 < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            cg4.g(e3, true);
                            return;
                        }
                }
            }
        });
        this.s = imaVar;
    }

    public final void a(a21 a21Var, boolean z, lj9 lj9Var) {
        qj9 qj9Var;
        if (this.l) {
            rj9 rj9Var = this.a;
            if (rj9Var.getPainting().G || this.g == null) {
                return;
            }
            e21 currentBrush = a21Var == null ? rj9Var.getCurrentBrush() : a21Var;
            if ((currentBrush instanceof z11) || (currentBrush instanceof b21)) {
                currentBrush = new c21();
            }
            e21 e21Var = currentBrush;
            this.l = false;
            if (e21Var instanceof a21) {
                rj9Var.getPainting().E = false;
            }
            e68 painting = rj9Var.getPainting();
            painting.f.f(new b68(painting, (byte) 1));
            this.n = 0;
            this.o = 0;
            this.j = false;
            this.b = false;
            if (z && (qj9Var = rj9Var.a) != null) {
                qj9Var.h0();
            }
            kwa kwaVar = rj9Var.getPainting().g;
            sp8 sp8Var = this.g;
            float a = p4f.a((float) sp8Var.a, (float) sp8Var.b, 0.0f, 0.0f);
            sp8 sp8Var2 = this.g;
            float max = Math.max(a, p4f.a((float) sp8Var2.a, (float) sp8Var2.b, kwaVar.a, 0.0f));
            sp8 sp8Var3 = this.g;
            float a2 = p4f.a((float) sp8Var3.a, (float) sp8Var3.b, 0.0f, kwaVar.b);
            sp8 sp8Var4 = this.g;
            float max2 = Math.max(max, Math.max(a2, p4f.a((float) sp8Var4.a, (float) sp8Var4.b, kwaVar.a, kwaVar.b))) / 0.84f;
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
            sp8 sp8Var5 = this.g;
            sp8 sp8Var6 = new sp8(sp8Var5.a, sp8Var5.b, 1.0d);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(new ax1(this, sp8Var6, e21Var, max2));
            this.x.addListener(new mw5(this, sp8Var6, max2, e21Var, z, lj9Var));
            this.x.setDuration(450L);
            this.x.setInterpolator(f73.h);
            this.x.start();
            if (z) {
                gy0.h.a();
            }
        }
    }

    public final void b(ca8 ca8Var) {
        rj9 rj9Var = this.a;
        int currentColor = rj9Var.getCurrentColor();
        float currentWeight = rj9Var.getCurrentWeight();
        e21 currentBrush = rj9Var.getCurrentBrush();
        ca8Var.c = currentColor;
        ca8Var.d = currentWeight;
        ca8Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        ca8Var.a = this.i;
        e68 painting = rj9Var.getPainting();
        boolean z = this.f;
        lw5 lw5Var = new lw5(this, ca8Var, (byte) 0);
        boolean z2 = false;
        if (painting.L == null) {
            painting.f.f(new u47(painting, ca8Var, z, z2, lw5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        sp8[] sp8VarArr = this.m;
        if (i <= 2) {
            sp8[] sp8VarArr2 = new sp8[i];
            System.arraycopy(sp8VarArr, 0, sp8VarArr2, 0, i);
            b(new ca8(sp8VarArr2));
            return;
        }
        Vector vector = new Vector();
        sp8 sp8Var = sp8VarArr[0];
        sp8 sp8Var2 = sp8VarArr[1];
        sp8 sp8Var3 = sp8VarArr[2];
        if (sp8Var3 == null || sp8Var2 == null || sp8Var == null) {
            return;
        }
        sp8 b = sp8Var2.b(sp8Var);
        sp8 b2 = sp8Var3.b(sp8Var2);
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
            double d5 = (b2.a * d2) + (sp8Var2.a * 2.0d * d4 * d) + (b.a * d3);
            double d6 = (b2.b * d2) + (sp8Var2.b * 2.0d * d4 * d) + (b.b * d3);
            double U1 = ((((b2.c * d2) + ((sp8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * bm.U1(f, 1.0f, q4f.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
            sp8 sp8Var4 = new sp8(d5, d6, U1);
            if (this.c) {
                sp8Var4.d = true;
                this.c = false;
            }
            vector.add(sp8Var4);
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
        sp8[] sp8VarArr3 = new sp8[vector.size()];
        vector.toArray(sp8VarArr3);
        b(new ca8(sp8VarArr3));
        System.arraycopy(sp8VarArr, 1, sp8VarArr, 0, 2);
        if (z) {
            this.n = 0;
        } else {
            this.n = 2;
        }
    }
}
