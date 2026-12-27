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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class h26 {
    public static final d93 B = new d93(0.0d, 0.5d, 0.0d, 1.0d);
    public p31 A;
    public final zr9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public rx8 g;
    public rx8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final ova s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final rx8[] m = new rx8[3];
    public final float[] u = new float[2];
    public final e26 y = new e26(this, (byte) 1);

    /* JADX WARN: Type inference failed for: r3v6, types: [lva] */
    public h26(zr9 zr9Var) {
        final byte b = 1;
        this.a = zr9Var;
        Context context = zr9Var.getContext();
        eq3 eq3Var = new eq3(this, (byte) 20);
        final ova ovaVar = new ova();
        ovaVar.b = new ArrayList();
        ovaVar.c = new ArrayList();
        ovaVar.i = null;
        final byte b2 = 0;
        ovaVar.j = new AtomicBoolean(false);
        ovaVar.k = new AtomicBoolean(false);
        ovaVar.l = new Runnable() { // from class: lva
            /* JADX WARN: Removed duplicated region for block: B:133:0x042c  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                kva kvaVar;
                int e;
                double d;
                long j;
                ArrayList arrayList;
                String string;
                String[] split;
                int i;
                switch (b2) {
                    case 0:
                        ova ovaVar2 = ovaVar;
                        if (ovaVar2.j.get()) {
                            return;
                        }
                        ovaVar2.k.set(false);
                        ovaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (ovaVar2) {
                            if (ovaVar2.b.size() < 8) {
                                ovaVar2.j.set(false);
                            } else {
                                ArrayList f = ova.f(ovaVar2.b);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add((mva) f.get(0));
                                double d2 = 0.0d;
                                for (int i2 = 1; i2 < f.size(); i2++) {
                                    mva mvaVar = (mva) f.get(i2 - 1);
                                    mva mvaVar2 = (mva) f.get(i2);
                                    mvaVar.getClass();
                                    d2 += mvaVar.a(mvaVar2.a, mvaVar2.b);
                                }
                                double d3 = d2 / 47.0d;
                                int i3 = 1;
                                double d4 = 0.0d;
                                while (i3 < f.size()) {
                                    int i4 = i3 - 1;
                                    mva mvaVar3 = (mva) f.get(i4);
                                    mva mvaVar4 = (mva) f.get(i3);
                                    mvaVar3.getClass();
                                    ArrayList arrayList3 = arrayList2;
                                    double a = mvaVar3.a(mvaVar4.a, mvaVar4.b);
                                    double d5 = d4 + a;
                                    if (d5 >= d3) {
                                        double d6 = (d3 - d4) / a;
                                        j = currentTimeMillis;
                                        mva mvaVar5 = new mva(((((mva) f.get(i3)).a - ((mva) f.get(i4)).a) * d6) + ((mva) f.get(i4)).a, ((((mva) f.get(i3)).b - ((mva) f.get(i4)).b) * d6) + ((mva) f.get(i4)).b);
                                        arrayList = arrayList3;
                                        arrayList.add(mvaVar5);
                                        f.add(i3, mvaVar5);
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
                                    arrayList4.add((mva) w50.g(1, f));
                                }
                                ArrayList f2 = ova.f(arrayList4);
                                mva b3 = ova.b(f2);
                                double atan2 = Math.atan2(b3.b - ((mva) f2.get(0)).b, b3.a - ((mva) f2.get(0)).a);
                                mva b4 = ova.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i5 = 0;
                                while (i5 < f2.size()) {
                                    mva mvaVar6 = (mva) f2.get(i5);
                                    double d7 = mvaVar6.a;
                                    double d8 = b4.a;
                                    double d9 = d7 - d8;
                                    double d10 = sin;
                                    double d11 = mvaVar6.b;
                                    double d12 = b4.b;
                                    double d13 = d11 - d12;
                                    mvaVar6.b = (d13 * cos) + (d9 * d10) + d12;
                                    mvaVar6.a = ((d9 * cos) - (d13 * d10)) + d8;
                                    i5++;
                                    sin = d10;
                                }
                                mva b5 = ova.b(f2);
                                double d14 = -b5.a;
                                double d15 = -b5.b;
                                for (int i6 = 0; i6 < f2.size(); i6++) {
                                    mva mvaVar7 = (mva) f2.get(i6);
                                    mvaVar7.a += d14;
                                    mvaVar7.b += d15;
                                }
                                lc6 a2 = ova.a(f2);
                                double d16 = a2.d - a2.b;
                                double d17 = a2.e - a2.c;
                                for (int i7 = 0; i7 < f2.size(); i7++) {
                                    mva mvaVar8 = (mva) f2.get(i7);
                                    mvaVar8.a = (250.0d / d16) * mvaVar8.a;
                                    mvaVar8.b = (250.0d / d17) * mvaVar8.b;
                                }
                                mva b6 = ova.b(f2);
                                double d18 = Double.MAX_VALUE;
                                int i8 = -1;
                                int i9 = -1;
                                for (int i10 = 0; i10 < ovaVar2.c.size(); i10++) {
                                    ArrayList arrayList5 = ((nva) ovaVar2.c.get(i10)).b;
                                    double d19 = -0.37081471193057003d;
                                    double d20 = ova.d(f2, b6, arrayList5, -0.37081471193057003d);
                                    double d21 = d18;
                                    double d22 = -1.5707963267948966d;
                                    double d23 = 1.5707963267948966d;
                                    double d24 = 0.37081471193057003d;
                                    double d25 = ova.d(f2, b6, arrayList5, 0.37081471193057003d);
                                    while (Math.abs(d23 - d22) > 0.06981317007977318d) {
                                        if (d20 < d25) {
                                            double d26 = (0.3819660112501051d * d24) + (0.6180339887498949d * d22);
                                            double d27 = ova.d(f2, b6, arrayList5, d26);
                                            d = d19;
                                            d19 = d26;
                                            d25 = d20;
                                            d20 = d27;
                                            d23 = d24;
                                        } else {
                                            double d28 = (0.6180339887498949d * d23) + (0.3819660112501051d * d19);
                                            double d29 = ova.d(f2, b6, arrayList5, d28);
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
                                        i8 = ((nva) ovaVar2.c.get(i10)).a;
                                        d18 = min;
                                        i9 = i10;
                                    } else {
                                        d18 = d21;
                                    }
                                }
                                int i11 = 1.0d - (d18 / ova.n) < 0.8d ? -1 : i8;
                                if (i11 >= 0 && i11 < o31.c.size() && arrayList4.size() >= 1) {
                                    kva kvaVar2 = new kva(o31.o(i11));
                                    if (i11 == 4) {
                                        int e2 = ova.e(0, arrayList4);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            mva mvaVar9 = (mva) arrayList4.get(e2);
                                            mva mvaVar10 = (mva) arrayList4.get(e2 / 2);
                                            mva mvaVar11 = (mva) arrayList4.get(0);
                                            kvaVar2.b = (float) mvaVar9.a;
                                            kvaVar2.c = (float) mvaVar9.b;
                                            kvaVar2.i = (float) mvaVar10.a;
                                            kvaVar2.j = (float) mvaVar10.b;
                                            kvaVar2.d = (float) mvaVar11.a;
                                            kvaVar2.e = (float) mvaVar11.b;
                                            kvaVar2.k = 16.0f;
                                        }
                                    } else {
                                        mva b7 = ova.b(arrayList4);
                                        kvaVar2.b = (float) b7.a;
                                        kvaVar2.c = (float) b7.b;
                                        lc6 a3 = ova.a(arrayList4);
                                        kvaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        kvaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i11 == 2 && (e = ova.e(1, arrayList4)) > 0) {
                                            mva mvaVar12 = (mva) arrayList4.get(e);
                                            kvaVar2.h = (float) Math.atan2(mvaVar12.b - kvaVar2.c, mvaVar12.a - kvaVar2.b);
                                        }
                                    }
                                    kvaVar = kvaVar2;
                                    if (a41.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(kvaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(kvaVar != null ? " (template#" + i9 + " shape#" + i11 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    an.h3(new wg6(ovaVar2, kvaVar, i9, f2));
                                    ovaVar2.j.set(false);
                                }
                                kvaVar = null;
                                if (a41.a) {
                                }
                                an.h3(new wg6(ovaVar2, kvaVar, i9, f2));
                                ovaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        ova ovaVar3 = ovaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                nva nvaVar = new nva();
                                nvaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (ovaVar3.h && (string = ovaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size = ovaVar3.c.size();
                                        for (i = 0; i < split.length; i++) {
                                            nva nvaVar2 = new nva();
                                            String[] split2 = split[i].split(",");
                                            if (split2.length > 1) {
                                                nvaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i12 = 1; i12 < split2.length; i12 += 2) {
                                                    nvaVar2.b.add(new mva(Double.parseDouble(split2[i12]), Double.parseDouble(split2[i12 + 1])));
                                                }
                                                nvaVar2.c = ovaVar3.g.getInt("score" + (size + i), 0);
                                                ovaVar3.c.add(nvaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i13 = 0; i13 < read; i13++) {
                                    nvaVar.b.add(new mva((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                nvaVar.c = ovaVar3.g.getInt("score" + ovaVar3.c.size(), 0);
                                ovaVar3.c.add(nvaVar);
                            }
                            if (ovaVar3.h) {
                                split = string.split("\\|");
                                int size2 = ovaVar3.c.size();
                                while (i < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            mk4.g(e3, true);
                            return;
                        }
                }
            }
        };
        ovaVar.f = context;
        ovaVar.e = eq3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        ovaVar.g = sharedPreferences;
        ovaVar.h = sharedPreferences.getBoolean("learning", false);
        ovaVar.a = sharedPreferences.getInt("scoreall", 0);
        ova.m.postRunnable(new Runnable() { // from class: lva
            /* JADX WARN: Removed duplicated region for block: B:133:0x042c  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                kva kvaVar;
                int e;
                double d;
                long j;
                ArrayList arrayList;
                String string;
                String[] split;
                int i;
                switch (b) {
                    case 0:
                        ova ovaVar2 = ovaVar;
                        if (ovaVar2.j.get()) {
                            return;
                        }
                        ovaVar2.k.set(false);
                        ovaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (ovaVar2) {
                            if (ovaVar2.b.size() < 8) {
                                ovaVar2.j.set(false);
                            } else {
                                ArrayList f = ova.f(ovaVar2.b);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add((mva) f.get(0));
                                double d2 = 0.0d;
                                for (int i2 = 1; i2 < f.size(); i2++) {
                                    mva mvaVar = (mva) f.get(i2 - 1);
                                    mva mvaVar2 = (mva) f.get(i2);
                                    mvaVar.getClass();
                                    d2 += mvaVar.a(mvaVar2.a, mvaVar2.b);
                                }
                                double d3 = d2 / 47.0d;
                                int i3 = 1;
                                double d4 = 0.0d;
                                while (i3 < f.size()) {
                                    int i4 = i3 - 1;
                                    mva mvaVar3 = (mva) f.get(i4);
                                    mva mvaVar4 = (mva) f.get(i3);
                                    mvaVar3.getClass();
                                    ArrayList arrayList3 = arrayList2;
                                    double a = mvaVar3.a(mvaVar4.a, mvaVar4.b);
                                    double d5 = d4 + a;
                                    if (d5 >= d3) {
                                        double d6 = (d3 - d4) / a;
                                        j = currentTimeMillis;
                                        mva mvaVar5 = new mva(((((mva) f.get(i3)).a - ((mva) f.get(i4)).a) * d6) + ((mva) f.get(i4)).a, ((((mva) f.get(i3)).b - ((mva) f.get(i4)).b) * d6) + ((mva) f.get(i4)).b);
                                        arrayList = arrayList3;
                                        arrayList.add(mvaVar5);
                                        f.add(i3, mvaVar5);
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
                                    arrayList4.add((mva) w50.g(1, f));
                                }
                                ArrayList f2 = ova.f(arrayList4);
                                mva b3 = ova.b(f2);
                                double atan2 = Math.atan2(b3.b - ((mva) f2.get(0)).b, b3.a - ((mva) f2.get(0)).a);
                                mva b4 = ova.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i5 = 0;
                                while (i5 < f2.size()) {
                                    mva mvaVar6 = (mva) f2.get(i5);
                                    double d7 = mvaVar6.a;
                                    double d8 = b4.a;
                                    double d9 = d7 - d8;
                                    double d10 = sin;
                                    double d11 = mvaVar6.b;
                                    double d12 = b4.b;
                                    double d13 = d11 - d12;
                                    mvaVar6.b = (d13 * cos) + (d9 * d10) + d12;
                                    mvaVar6.a = ((d9 * cos) - (d13 * d10)) + d8;
                                    i5++;
                                    sin = d10;
                                }
                                mva b5 = ova.b(f2);
                                double d14 = -b5.a;
                                double d15 = -b5.b;
                                for (int i6 = 0; i6 < f2.size(); i6++) {
                                    mva mvaVar7 = (mva) f2.get(i6);
                                    mvaVar7.a += d14;
                                    mvaVar7.b += d15;
                                }
                                lc6 a2 = ova.a(f2);
                                double d16 = a2.d - a2.b;
                                double d17 = a2.e - a2.c;
                                for (int i7 = 0; i7 < f2.size(); i7++) {
                                    mva mvaVar8 = (mva) f2.get(i7);
                                    mvaVar8.a = (250.0d / d16) * mvaVar8.a;
                                    mvaVar8.b = (250.0d / d17) * mvaVar8.b;
                                }
                                mva b6 = ova.b(f2);
                                double d18 = Double.MAX_VALUE;
                                int i8 = -1;
                                int i9 = -1;
                                for (int i10 = 0; i10 < ovaVar2.c.size(); i10++) {
                                    ArrayList arrayList5 = ((nva) ovaVar2.c.get(i10)).b;
                                    double d19 = -0.37081471193057003d;
                                    double d20 = ova.d(f2, b6, arrayList5, -0.37081471193057003d);
                                    double d21 = d18;
                                    double d22 = -1.5707963267948966d;
                                    double d23 = 1.5707963267948966d;
                                    double d24 = 0.37081471193057003d;
                                    double d25 = ova.d(f2, b6, arrayList5, 0.37081471193057003d);
                                    while (Math.abs(d23 - d22) > 0.06981317007977318d) {
                                        if (d20 < d25) {
                                            double d26 = (0.3819660112501051d * d24) + (0.6180339887498949d * d22);
                                            double d27 = ova.d(f2, b6, arrayList5, d26);
                                            d = d19;
                                            d19 = d26;
                                            d25 = d20;
                                            d20 = d27;
                                            d23 = d24;
                                        } else {
                                            double d28 = (0.6180339887498949d * d23) + (0.3819660112501051d * d19);
                                            double d29 = ova.d(f2, b6, arrayList5, d28);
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
                                        i8 = ((nva) ovaVar2.c.get(i10)).a;
                                        d18 = min;
                                        i9 = i10;
                                    } else {
                                        d18 = d21;
                                    }
                                }
                                int i11 = 1.0d - (d18 / ova.n) < 0.8d ? -1 : i8;
                                if (i11 >= 0 && i11 < o31.c.size() && arrayList4.size() >= 1) {
                                    kva kvaVar2 = new kva(o31.o(i11));
                                    if (i11 == 4) {
                                        int e2 = ova.e(0, arrayList4);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            mva mvaVar9 = (mva) arrayList4.get(e2);
                                            mva mvaVar10 = (mva) arrayList4.get(e2 / 2);
                                            mva mvaVar11 = (mva) arrayList4.get(0);
                                            kvaVar2.b = (float) mvaVar9.a;
                                            kvaVar2.c = (float) mvaVar9.b;
                                            kvaVar2.i = (float) mvaVar10.a;
                                            kvaVar2.j = (float) mvaVar10.b;
                                            kvaVar2.d = (float) mvaVar11.a;
                                            kvaVar2.e = (float) mvaVar11.b;
                                            kvaVar2.k = 16.0f;
                                        }
                                    } else {
                                        mva b7 = ova.b(arrayList4);
                                        kvaVar2.b = (float) b7.a;
                                        kvaVar2.c = (float) b7.b;
                                        lc6 a3 = ova.a(arrayList4);
                                        kvaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        kvaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i11 == 2 && (e = ova.e(1, arrayList4)) > 0) {
                                            mva mvaVar12 = (mva) arrayList4.get(e);
                                            kvaVar2.h = (float) Math.atan2(mvaVar12.b - kvaVar2.c, mvaVar12.a - kvaVar2.b);
                                        }
                                    }
                                    kvaVar = kvaVar2;
                                    if (a41.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(kvaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(kvaVar != null ? " (template#" + i9 + " shape#" + i11 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    an.h3(new wg6(ovaVar2, kvaVar, i9, f2));
                                    ovaVar2.j.set(false);
                                }
                                kvaVar = null;
                                if (a41.a) {
                                }
                                an.h3(new wg6(ovaVar2, kvaVar, i9, f2));
                                ovaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        ova ovaVar3 = ovaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                nva nvaVar = new nva();
                                nvaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (ovaVar3.h && (string = ovaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size2 = ovaVar3.c.size();
                                        for (i = 0; i < split.length; i++) {
                                            nva nvaVar2 = new nva();
                                            String[] split2 = split[i].split(",");
                                            if (split2.length > 1) {
                                                nvaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i12 = 1; i12 < split2.length; i12 += 2) {
                                                    nvaVar2.b.add(new mva(Double.parseDouble(split2[i12]), Double.parseDouble(split2[i12 + 1])));
                                                }
                                                nvaVar2.c = ovaVar3.g.getInt("score" + (size2 + i), 0);
                                                ovaVar3.c.add(nvaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i13 = 0; i13 < read; i13++) {
                                    nvaVar.b.add(new mva((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                nvaVar.c = ovaVar3.g.getInt("score" + ovaVar3.c.size(), 0);
                                ovaVar3.c.add(nvaVar);
                            }
                            if (ovaVar3.h) {
                                split = string.split("\\|");
                                int size22 = ovaVar3.c.size();
                                while (i < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            mk4.g(e3, true);
                            return;
                        }
                }
            }
        });
        this.s = ovaVar;
    }

    public final void a(l31 l31Var, boolean z, tr9 tr9Var) {
        yr9 yr9Var;
        if (this.l) {
            zr9 zr9Var = this.a;
            if (zr9Var.getPainting().G || this.g == null) {
                return;
            }
            p31 currentBrush = l31Var == null ? zr9Var.getCurrentBrush() : l31Var;
            if ((currentBrush instanceof k31) || (currentBrush instanceof m31)) {
                currentBrush = new n31();
            }
            p31 p31Var = currentBrush;
            this.l = false;
            if (p31Var instanceof l31) {
                zr9Var.getPainting().E = false;
            }
            ce8 painting = zr9Var.getPainting();
            painting.f.f(new zd8(painting, (byte) 1));
            this.n = 0;
            this.o = 0;
            this.j = false;
            this.b = false;
            if (z && (yr9Var = zr9Var.a) != null) {
                yr9Var.L0();
            }
            v5b v5bVar = zr9Var.getPainting().g;
            rx8 rx8Var = this.g;
            float a = w0h.a((float) rx8Var.a, (float) rx8Var.b, 0.0f, 0.0f);
            rx8 rx8Var2 = this.g;
            float max = Math.max(a, w0h.a((float) rx8Var2.a, (float) rx8Var2.b, v5bVar.a, 0.0f));
            rx8 rx8Var3 = this.g;
            float a2 = w0h.a((float) rx8Var3.a, (float) rx8Var3.b, 0.0f, v5bVar.b);
            rx8 rx8Var4 = this.g;
            float max2 = Math.max(max, Math.max(a2, w0h.a((float) rx8Var4.a, (float) rx8Var4.b, v5bVar.a, v5bVar.b))) / 0.84f;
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
            rx8 rx8Var5 = this.g;
            rx8 rx8Var6 = new rx8(rx8Var5.a, rx8Var5.b, 1.0d);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(new oy1(this, rx8Var6, p31Var, max2));
            this.x.addListener(new g26(this, rx8Var6, max2, p31Var, z, tr9Var));
            this.x.setDuration(450L);
            this.x.setInterpolator(d93.h);
            this.x.start();
            if (z) {
                oz0.h.a();
            }
        }
    }

    public final void b(ai8 ai8Var) {
        zr9 zr9Var = this.a;
        int currentColor = zr9Var.getCurrentColor();
        float currentWeight = zr9Var.getCurrentWeight();
        p31 currentBrush = zr9Var.getCurrentBrush();
        ai8Var.c = currentColor;
        ai8Var.d = currentWeight;
        ai8Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        ai8Var.a = this.i;
        ce8 painting = zr9Var.getPainting();
        boolean z = this.f;
        f26 f26Var = new f26(this, ai8Var, (byte) 0);
        boolean z2 = false;
        if (painting.L == null) {
            painting.f.f(new ob7(painting, ai8Var, z, z2, f26Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        rx8[] rx8VarArr = this.m;
        if (i <= 2) {
            rx8[] rx8VarArr2 = new rx8[i];
            System.arraycopy(rx8VarArr, 0, rx8VarArr2, 0, i);
            b(new ai8(rx8VarArr2));
            return;
        }
        Vector vector = new Vector();
        rx8 rx8Var = rx8VarArr[0];
        rx8 rx8Var2 = rx8VarArr[1];
        rx8 rx8Var3 = rx8VarArr[2];
        if (rx8Var3 == null || rx8Var2 == null || rx8Var == null) {
            return;
        }
        rx8 b = rx8Var2.b(rx8Var);
        rx8 b2 = rx8Var3.b(rx8Var2);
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
            double d5 = (b2.a * d2) + (rx8Var2.a * 2.0d * d4 * d) + (b.a * d3);
            double d6 = (b2.b * d2) + (rx8Var2.b * 2.0d * d4 * d) + (b.b * d3);
            double V1 = ((((b2.c * d2) + ((rx8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * an.V1(f, 1.0f, x0h.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
            rx8 rx8Var4 = new rx8(d5, d6, V1);
            if (this.c) {
                rx8Var4.d = true;
                this.c = false;
            }
            vector.add(rx8Var4);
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
        rx8[] rx8VarArr3 = new rx8[vector.size()];
        vector.toArray(rx8VarArr3);
        b(new ai8(rx8VarArr3));
        System.arraycopy(rx8VarArr, 1, rx8VarArr, 0, 2);
        if (z) {
            this.n = 0;
        } else {
            this.n = 2;
        }
    }
}
