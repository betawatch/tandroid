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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class tw5 {
    public static final i63 B = new i63(0.0d, 0.5d, 0.0d, 1.0d);
    public o21 A;
    public final mk9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public zq8 g;
    public zq8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final ana s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final zq8[] m = new zq8[3];
    public final float[] u = new float[2];
    public final qw5 y = new qw5(this, (byte) 1);

    /* JADX WARN: Type inference failed for: r3v6, types: [wma] */
    public tw5(mk9 mk9Var) {
        final byte b = 1;
        this.a = mk9Var;
        Context context = mk9Var.getContext();
        fn3 fn3Var = new fn3(this, (byte) 20);
        final ana anaVar = new ana();
        anaVar.b = new ArrayList();
        anaVar.c = new ArrayList();
        anaVar.i = null;
        final byte b2 = 0;
        anaVar.j = new AtomicBoolean(false);
        anaVar.k = new AtomicBoolean(false);
        anaVar.l = new Runnable() { // from class: wma
            /* JADX WARN: Removed duplicated region for block: B:135:0x042d  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                vma vmaVar;
                int e;
                int i;
                long j;
                String string;
                String[] split;
                int i2;
                switch (b2) {
                    case 0:
                        ana anaVar2 = anaVar;
                        if (anaVar2.j.get()) {
                            return;
                        }
                        anaVar2.k.set(false);
                        anaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (anaVar2) {
                            if (anaVar2.b.size() < 8) {
                                anaVar2.j.set(false);
                            } else {
                                ArrayList f = ana.f(anaVar2.b);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add((yma) f.get(0));
                                double d = 0.0d;
                                for (int i3 = 1; i3 < f.size(); i3++) {
                                    yma ymaVar = (yma) f.get(i3 - 1);
                                    yma ymaVar2 = (yma) f.get(i3);
                                    ymaVar.getClass();
                                    d += ymaVar.a(ymaVar2.a, ymaVar2.b);
                                }
                                double d2 = d / 47.0d;
                                int i4 = 1;
                                double d3 = 0.0d;
                                while (i4 < f.size()) {
                                    int i5 = i4 - 1;
                                    yma ymaVar3 = (yma) f.get(i5);
                                    yma ymaVar4 = (yma) f.get(i4);
                                    ymaVar3.getClass();
                                    int i6 = i4;
                                    double a = ymaVar3.a(ymaVar4.a, ymaVar4.b);
                                    double d4 = d3 + a;
                                    if (d4 >= d2) {
                                        double d5 = (d2 - d3) / a;
                                        i = i6;
                                        j = currentTimeMillis;
                                        yma ymaVar5 = new yma(((((yma) f.get(i)).a - ((yma) f.get(i5)).a) * d5) + ((yma) f.get(i5)).a, ((((yma) f.get(i)).b - ((yma) f.get(i5)).b) * d5) + ((yma) f.get(i5)).b);
                                        arrayList.add(ymaVar5);
                                        f.add(i, ymaVar5);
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
                                    arrayList.add((yma) h50.g(1, f));
                                }
                                ArrayList f2 = ana.f(arrayList);
                                yma b3 = ana.b(f2);
                                double atan2 = Math.atan2(b3.b - ((yma) f2.get(0)).b, b3.a - ((yma) f2.get(0)).a);
                                yma b4 = ana.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i7 = 0;
                                while (i7 < f2.size()) {
                                    yma ymaVar6 = (yma) f2.get(i7);
                                    double d6 = ymaVar6.a;
                                    double d7 = b4.a;
                                    double d8 = d6 - d7;
                                    double d9 = sin;
                                    double d10 = ymaVar6.b;
                                    double d11 = b4.b;
                                    double d12 = d10 - d11;
                                    ymaVar6.b = (d12 * cos) + (d8 * d9) + d11;
                                    ymaVar6.a = ((d8 * cos) - (d12 * d9)) + d7;
                                    i7++;
                                    sin = d9;
                                }
                                yma b5 = ana.b(f2);
                                double d13 = -b5.a;
                                double d14 = -b5.b;
                                for (int i8 = 0; i8 < f2.size(); i8++) {
                                    yma ymaVar7 = (yma) f2.get(i8);
                                    ymaVar7.a += d13;
                                    ymaVar7.b += d14;
                                }
                                q66 a2 = ana.a(f2);
                                double d15 = a2.d - a2.b;
                                double d16 = a2.e - a2.c;
                                for (int i9 = 0; i9 < f2.size(); i9++) {
                                    yma ymaVar8 = (yma) f2.get(i9);
                                    ymaVar8.a = (250.0d / d15) * ymaVar8.a;
                                    ymaVar8.b = (250.0d / d16) * ymaVar8.b;
                                }
                                yma b6 = ana.b(f2);
                                double d17 = Double.MAX_VALUE;
                                int i10 = 0;
                                int i11 = -1;
                                int i12 = -1;
                                while (i10 < anaVar2.c.size()) {
                                    ArrayList arrayList2 = ((zma) anaVar2.c.get(i10)).b;
                                    double d18 = -1.5707963267948966d;
                                    double d19 = 1.5707963267948966d;
                                    int i13 = i10;
                                    double d20 = d17;
                                    double d21 = ana.d(f2, b6, arrayList2, -0.37081471193057003d);
                                    double d22 = ana.d(f2, b6, arrayList2, 0.37081471193057003d);
                                    double d23 = 0.37081471193057003d;
                                    double d24 = -0.37081471193057003d;
                                    while (Math.abs(d19 - d18) > 0.06981317007977318d) {
                                        if (d21 < d22) {
                                            double d25 = (0.3819660112501051d * d23) + (0.6180339887498949d * d18);
                                            double d26 = ana.d(f2, b6, arrayList2, d25);
                                            d19 = d23;
                                            d23 = d24;
                                            d24 = d25;
                                            d22 = d21;
                                            d21 = d26;
                                        } else {
                                            double d27 = (0.6180339887498949d * d19) + (0.3819660112501051d * d24);
                                            double d28 = ana.d(f2, b6, arrayList2, d27);
                                            d18 = d24;
                                            d24 = d23;
                                            d23 = d27;
                                            d21 = d22;
                                            d22 = d28;
                                        }
                                    }
                                    double min = Math.min(d21, d22);
                                    if (min < d20) {
                                        i11 = ((zma) anaVar2.c.get(i13)).a;
                                        d17 = min;
                                        i12 = i13;
                                    } else {
                                        d17 = d20;
                                    }
                                    i10 = i13 + 1;
                                }
                                int i14 = 1.0d - (d17 / ana.n) < 0.8d ? -1 : i11;
                                if (i14 >= 0 && i14 < n21.c.size() && arrayList.size() >= 1) {
                                    vma vmaVar2 = new vma(n21.o(i14));
                                    if (i14 == 4) {
                                        int e2 = ana.e(0, arrayList);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            yma ymaVar9 = (yma) arrayList.get(e2);
                                            yma ymaVar10 = (yma) arrayList.get(e2 / 2);
                                            yma ymaVar11 = (yma) arrayList.get(0);
                                            vmaVar2.b = (float) ymaVar9.a;
                                            vmaVar2.c = (float) ymaVar9.b;
                                            vmaVar2.i = (float) ymaVar10.a;
                                            vmaVar2.j = (float) ymaVar10.b;
                                            vmaVar2.d = (float) ymaVar11.a;
                                            vmaVar2.e = (float) ymaVar11.b;
                                            vmaVar2.k = 16.0f;
                                        }
                                    } else {
                                        yma b7 = ana.b(arrayList);
                                        vmaVar2.b = (float) b7.a;
                                        vmaVar2.c = (float) b7.b;
                                        q66 a3 = ana.a(arrayList);
                                        vmaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        vmaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i14 == 2 && (e = ana.e(1, arrayList)) > 0) {
                                            yma ymaVar12 = (yma) arrayList.get(e);
                                            vmaVar2.h = (float) Math.atan2(ymaVar12.b - vmaVar2.c, ymaVar12.a - vmaVar2.b);
                                        }
                                    }
                                    vmaVar = vmaVar2;
                                    if (z21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(vmaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(vmaVar != null ? " (template#" + i12 + " shape#" + i14 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    nm.h3(new xma((Object) anaVar2, (Object) vmaVar, i12, (Object) f2, (byte) 0));
                                    anaVar2.j.set(false);
                                }
                                vmaVar = null;
                                if (z21.a) {
                                }
                                nm.h3(new xma((Object) anaVar2, (Object) vmaVar, i12, (Object) f2, (byte) 0));
                                anaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        ana anaVar3 = anaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                zma zmaVar = new zma();
                                zmaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (anaVar3.h && (string = anaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size = anaVar3.c.size();
                                        for (i2 = 0; i2 < split.length; i2++) {
                                            zma zmaVar2 = new zma();
                                            String[] split2 = split[i2].split(",");
                                            if (split2.length > 1) {
                                                zmaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i15 = 1; i15 < split2.length; i15 += 2) {
                                                    zmaVar2.b.add(new yma(Double.parseDouble(split2[i15]), Double.parseDouble(split2[i15 + 1])));
                                                }
                                                zmaVar2.c = anaVar3.g.getInt("score" + (size + i2), 0);
                                                anaVar3.c.add(zmaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i16 = 0; i16 < read; i16++) {
                                    zmaVar.b.add(new yma((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                zmaVar.c = anaVar3.g.getInt("score" + anaVar3.c.size(), 0);
                                anaVar3.c.add(zmaVar);
                            }
                            if (anaVar3.h) {
                                split = string.split("\\|");
                                int size2 = anaVar3.c.size();
                                while (i2 < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            ug4.g(e3, true);
                            return;
                        }
                }
            }
        };
        anaVar.f = context;
        anaVar.e = fn3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        anaVar.g = sharedPreferences;
        anaVar.h = sharedPreferences.getBoolean("learning", false);
        anaVar.a = sharedPreferences.getInt("scoreall", 0);
        ana.m.postRunnable(new Runnable() { // from class: wma
            /* JADX WARN: Removed duplicated region for block: B:135:0x042d  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                vma vmaVar;
                int e;
                int i;
                long j;
                String string;
                String[] split;
                int i2;
                switch (b) {
                    case 0:
                        ana anaVar2 = anaVar;
                        if (anaVar2.j.get()) {
                            return;
                        }
                        anaVar2.k.set(false);
                        anaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (anaVar2) {
                            if (anaVar2.b.size() < 8) {
                                anaVar2.j.set(false);
                            } else {
                                ArrayList f = ana.f(anaVar2.b);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add((yma) f.get(0));
                                double d = 0.0d;
                                for (int i3 = 1; i3 < f.size(); i3++) {
                                    yma ymaVar = (yma) f.get(i3 - 1);
                                    yma ymaVar2 = (yma) f.get(i3);
                                    ymaVar.getClass();
                                    d += ymaVar.a(ymaVar2.a, ymaVar2.b);
                                }
                                double d2 = d / 47.0d;
                                int i4 = 1;
                                double d3 = 0.0d;
                                while (i4 < f.size()) {
                                    int i5 = i4 - 1;
                                    yma ymaVar3 = (yma) f.get(i5);
                                    yma ymaVar4 = (yma) f.get(i4);
                                    ymaVar3.getClass();
                                    int i6 = i4;
                                    double a = ymaVar3.a(ymaVar4.a, ymaVar4.b);
                                    double d4 = d3 + a;
                                    if (d4 >= d2) {
                                        double d5 = (d2 - d3) / a;
                                        i = i6;
                                        j = currentTimeMillis;
                                        yma ymaVar5 = new yma(((((yma) f.get(i)).a - ((yma) f.get(i5)).a) * d5) + ((yma) f.get(i5)).a, ((((yma) f.get(i)).b - ((yma) f.get(i5)).b) * d5) + ((yma) f.get(i5)).b);
                                        arrayList.add(ymaVar5);
                                        f.add(i, ymaVar5);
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
                                    arrayList.add((yma) h50.g(1, f));
                                }
                                ArrayList f2 = ana.f(arrayList);
                                yma b3 = ana.b(f2);
                                double atan2 = Math.atan2(b3.b - ((yma) f2.get(0)).b, b3.a - ((yma) f2.get(0)).a);
                                yma b4 = ana.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i7 = 0;
                                while (i7 < f2.size()) {
                                    yma ymaVar6 = (yma) f2.get(i7);
                                    double d6 = ymaVar6.a;
                                    double d7 = b4.a;
                                    double d8 = d6 - d7;
                                    double d9 = sin;
                                    double d10 = ymaVar6.b;
                                    double d11 = b4.b;
                                    double d12 = d10 - d11;
                                    ymaVar6.b = (d12 * cos) + (d8 * d9) + d11;
                                    ymaVar6.a = ((d8 * cos) - (d12 * d9)) + d7;
                                    i7++;
                                    sin = d9;
                                }
                                yma b5 = ana.b(f2);
                                double d13 = -b5.a;
                                double d14 = -b5.b;
                                for (int i8 = 0; i8 < f2.size(); i8++) {
                                    yma ymaVar7 = (yma) f2.get(i8);
                                    ymaVar7.a += d13;
                                    ymaVar7.b += d14;
                                }
                                q66 a2 = ana.a(f2);
                                double d15 = a2.d - a2.b;
                                double d16 = a2.e - a2.c;
                                for (int i9 = 0; i9 < f2.size(); i9++) {
                                    yma ymaVar8 = (yma) f2.get(i9);
                                    ymaVar8.a = (250.0d / d15) * ymaVar8.a;
                                    ymaVar8.b = (250.0d / d16) * ymaVar8.b;
                                }
                                yma b6 = ana.b(f2);
                                double d17 = Double.MAX_VALUE;
                                int i10 = 0;
                                int i11 = -1;
                                int i12 = -1;
                                while (i10 < anaVar2.c.size()) {
                                    ArrayList arrayList2 = ((zma) anaVar2.c.get(i10)).b;
                                    double d18 = -1.5707963267948966d;
                                    double d19 = 1.5707963267948966d;
                                    int i13 = i10;
                                    double d20 = d17;
                                    double d21 = ana.d(f2, b6, arrayList2, -0.37081471193057003d);
                                    double d22 = ana.d(f2, b6, arrayList2, 0.37081471193057003d);
                                    double d23 = 0.37081471193057003d;
                                    double d24 = -0.37081471193057003d;
                                    while (Math.abs(d19 - d18) > 0.06981317007977318d) {
                                        if (d21 < d22) {
                                            double d25 = (0.3819660112501051d * d23) + (0.6180339887498949d * d18);
                                            double d26 = ana.d(f2, b6, arrayList2, d25);
                                            d19 = d23;
                                            d23 = d24;
                                            d24 = d25;
                                            d22 = d21;
                                            d21 = d26;
                                        } else {
                                            double d27 = (0.6180339887498949d * d19) + (0.3819660112501051d * d24);
                                            double d28 = ana.d(f2, b6, arrayList2, d27);
                                            d18 = d24;
                                            d24 = d23;
                                            d23 = d27;
                                            d21 = d22;
                                            d22 = d28;
                                        }
                                    }
                                    double min = Math.min(d21, d22);
                                    if (min < d20) {
                                        i11 = ((zma) anaVar2.c.get(i13)).a;
                                        d17 = min;
                                        i12 = i13;
                                    } else {
                                        d17 = d20;
                                    }
                                    i10 = i13 + 1;
                                }
                                int i14 = 1.0d - (d17 / ana.n) < 0.8d ? -1 : i11;
                                if (i14 >= 0 && i14 < n21.c.size() && arrayList.size() >= 1) {
                                    vma vmaVar2 = new vma(n21.o(i14));
                                    if (i14 == 4) {
                                        int e2 = ana.e(0, arrayList);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            yma ymaVar9 = (yma) arrayList.get(e2);
                                            yma ymaVar10 = (yma) arrayList.get(e2 / 2);
                                            yma ymaVar11 = (yma) arrayList.get(0);
                                            vmaVar2.b = (float) ymaVar9.a;
                                            vmaVar2.c = (float) ymaVar9.b;
                                            vmaVar2.i = (float) ymaVar10.a;
                                            vmaVar2.j = (float) ymaVar10.b;
                                            vmaVar2.d = (float) ymaVar11.a;
                                            vmaVar2.e = (float) ymaVar11.b;
                                            vmaVar2.k = 16.0f;
                                        }
                                    } else {
                                        yma b7 = ana.b(arrayList);
                                        vmaVar2.b = (float) b7.a;
                                        vmaVar2.c = (float) b7.b;
                                        q66 a3 = ana.a(arrayList);
                                        vmaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        vmaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i14 == 2 && (e = ana.e(1, arrayList)) > 0) {
                                            yma ymaVar12 = (yma) arrayList.get(e);
                                            vmaVar2.h = (float) Math.atan2(ymaVar12.b - vmaVar2.c, ymaVar12.a - vmaVar2.b);
                                        }
                                    }
                                    vmaVar = vmaVar2;
                                    if (z21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(vmaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(vmaVar != null ? " (template#" + i12 + " shape#" + i14 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    nm.h3(new xma((Object) anaVar2, (Object) vmaVar, i12, (Object) f2, (byte) 0));
                                    anaVar2.j.set(false);
                                }
                                vmaVar = null;
                                if (z21.a) {
                                }
                                nm.h3(new xma((Object) anaVar2, (Object) vmaVar, i12, (Object) f2, (byte) 0));
                                anaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        ana anaVar3 = anaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                zma zmaVar = new zma();
                                zmaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (anaVar3.h && (string = anaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size2 = anaVar3.c.size();
                                        for (i2 = 0; i2 < split.length; i2++) {
                                            zma zmaVar2 = new zma();
                                            String[] split2 = split[i2].split(",");
                                            if (split2.length > 1) {
                                                zmaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i15 = 1; i15 < split2.length; i15 += 2) {
                                                    zmaVar2.b.add(new yma(Double.parseDouble(split2[i15]), Double.parseDouble(split2[i15 + 1])));
                                                }
                                                zmaVar2.c = anaVar3.g.getInt("score" + (size2 + i2), 0);
                                                anaVar3.c.add(zmaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i16 = 0; i16 < read; i16++) {
                                    zmaVar.b.add(new yma((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                zmaVar.c = anaVar3.g.getInt("score" + anaVar3.c.size(), 0);
                                anaVar3.c.add(zmaVar);
                            }
                            if (anaVar3.h) {
                                split = string.split("\\|");
                                int size22 = anaVar3.c.size();
                                while (i2 < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            ug4.g(e3, true);
                            return;
                        }
                }
            }
        });
        this.s = anaVar;
    }

    public final void a(k21 k21Var, boolean z, gk9 gk9Var) {
        lk9 lk9Var;
        if (this.l) {
            mk9 mk9Var = this.a;
            if (mk9Var.getPainting().G || this.g == null) {
                return;
            }
            o21 currentBrush = k21Var == null ? mk9Var.getCurrentBrush() : k21Var;
            if ((currentBrush instanceof j21) || (currentBrush instanceof l21)) {
                currentBrush = new m21();
            }
            o21 o21Var = currentBrush;
            this.l = false;
            if (o21Var instanceof k21) {
                mk9Var.getPainting().E = false;
            }
            a88 painting = mk9Var.getPainting();
            painting.f.f(new x78(painting, (byte) 1));
            this.n = 0;
            this.o = 0;
            this.j = false;
            this.b = false;
            if (z && (lk9Var = mk9Var.a) != null) {
                lk9Var.N0();
            }
            owa owaVar = mk9Var.getPainting().g;
            zq8 zq8Var = this.g;
            float a = lvh.a((float) zq8Var.a, (float) zq8Var.b, 0.0f, 0.0f);
            zq8 zq8Var2 = this.g;
            float max = Math.max(a, lvh.a((float) zq8Var2.a, (float) zq8Var2.b, owaVar.a, 0.0f));
            zq8 zq8Var3 = this.g;
            float a2 = lvh.a((float) zq8Var3.a, (float) zq8Var3.b, 0.0f, owaVar.b);
            zq8 zq8Var4 = this.g;
            float max2 = Math.max(max, Math.max(a2, lvh.a((float) zq8Var4.a, (float) zq8Var4.b, owaVar.a, owaVar.b))) / 0.84f;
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
            zq8 zq8Var5 = this.g;
            zq8 zq8Var6 = new zq8(zq8Var5.a, zq8Var5.b, 1.0d);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(new uw1(this, zq8Var6, o21Var, max2));
            this.x.addListener(new sw5(this, zq8Var6, max2, o21Var, z, gk9Var));
            this.x.setDuration(450L);
            this.x.setInterpolator(i63.h);
            this.x.start();
            if (z) {
                oy0.h.a();
            }
        }
    }

    public final void b(ub8 ub8Var) {
        mk9 mk9Var = this.a;
        int currentColor = mk9Var.getCurrentColor();
        float currentWeight = mk9Var.getCurrentWeight();
        o21 currentBrush = mk9Var.getCurrentBrush();
        ub8Var.c = currentColor;
        ub8Var.d = currentWeight;
        ub8Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        ub8Var.a = this.i;
        a88 painting = mk9Var.getPainting();
        boolean z = this.f;
        rw5 rw5Var = new rw5(this, ub8Var, (byte) 0);
        boolean z2 = false;
        if (painting.L == null) {
            painting.f.f(new a67(painting, ub8Var, z, z2, rw5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        zq8[] zq8VarArr = this.m;
        if (i <= 2) {
            zq8[] zq8VarArr2 = new zq8[i];
            System.arraycopy(zq8VarArr, 0, zq8VarArr2, 0, i);
            b(new ub8(zq8VarArr2));
            return;
        }
        Vector vector = new Vector();
        zq8 zq8Var = zq8VarArr[0];
        zq8 zq8Var2 = zq8VarArr[1];
        zq8 zq8Var3 = zq8VarArr[2];
        if (zq8Var3 == null || zq8Var2 == null || zq8Var == null) {
            return;
        }
        zq8 b = zq8Var2.b(zq8Var);
        zq8 b2 = zq8Var3.b(zq8Var2);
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
            double d5 = (b2.a * d2) + (zq8Var2.a * 2.0d * d4 * d) + (b.a * d3);
            double d6 = (b2.b * d2) + (zq8Var2.b * 2.0d * d4 * d) + (b.b * d3);
            double V1 = ((((b2.c * d2) + ((zq8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * nm.V1(f, 1.0f, mvh.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
            zq8 zq8Var4 = new zq8(d5, d6, V1);
            if (this.c) {
                zq8Var4.d = true;
                this.c = false;
            }
            vector.add(zq8Var4);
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
        zq8[] zq8VarArr3 = new zq8[vector.size()];
        vector.toArray(zq8VarArr3);
        b(new ub8(zq8VarArr3));
        System.arraycopy(zq8VarArr, 1, zq8VarArr, 0, 2);
        if (z) {
            this.n = 0;
        } else {
            this.n = 2;
        }
    }
}
