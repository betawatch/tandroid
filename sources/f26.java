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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class f26 {
    public static final c93 B = new c93(0.0d, 0.5d, 0.0d, 1.0d);
    public o31 A;
    public final ar9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public rw8 g;
    public rw8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final oua s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final rw8[] m = new rw8[3];
    public final float[] u = new float[2];
    public final c26 y = new c26(this, (byte) 1);

    /* JADX WARN: Type inference failed for: r3v6, types: [lua] */
    public f26(ar9 ar9Var) {
        final byte b = 1;
        this.a = ar9Var;
        Context context = ar9Var.getContext();
        dq3 dq3Var = new dq3(this, (byte) 20);
        final oua ouaVar = new oua();
        ouaVar.b = new ArrayList();
        ouaVar.c = new ArrayList();
        ouaVar.i = null;
        final byte b2 = 0;
        ouaVar.j = new AtomicBoolean(false);
        ouaVar.k = new AtomicBoolean(false);
        ouaVar.l = new Runnable() { // from class: lua
            /* JADX WARN: Removed duplicated region for block: B:133:0x042c  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                kua kuaVar;
                int e;
                double d;
                long j;
                ArrayList arrayList;
                String string;
                String[] split;
                int i;
                switch (b2) {
                    case 0:
                        oua ouaVar2 = ouaVar;
                        if (ouaVar2.j.get()) {
                            return;
                        }
                        ouaVar2.k.set(false);
                        ouaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (ouaVar2) {
                            if (ouaVar2.b.size() < 8) {
                                ouaVar2.j.set(false);
                            } else {
                                ArrayList f = oua.f(ouaVar2.b);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add((mua) f.get(0));
                                double d2 = 0.0d;
                                for (int i2 = 1; i2 < f.size(); i2++) {
                                    mua muaVar = (mua) f.get(i2 - 1);
                                    mua muaVar2 = (mua) f.get(i2);
                                    muaVar.getClass();
                                    d2 += muaVar.a(muaVar2.a, muaVar2.b);
                                }
                                double d3 = d2 / 47.0d;
                                int i3 = 1;
                                double d4 = 0.0d;
                                while (i3 < f.size()) {
                                    int i4 = i3 - 1;
                                    mua muaVar3 = (mua) f.get(i4);
                                    mua muaVar4 = (mua) f.get(i3);
                                    muaVar3.getClass();
                                    ArrayList arrayList3 = arrayList2;
                                    double a = muaVar3.a(muaVar4.a, muaVar4.b);
                                    double d5 = d4 + a;
                                    if (d5 >= d3) {
                                        double d6 = (d3 - d4) / a;
                                        j = currentTimeMillis;
                                        mua muaVar5 = new mua(((((mua) f.get(i3)).a - ((mua) f.get(i4)).a) * d6) + ((mua) f.get(i4)).a, ((((mua) f.get(i3)).b - ((mua) f.get(i4)).b) * d6) + ((mua) f.get(i4)).b);
                                        arrayList = arrayList3;
                                        arrayList.add(muaVar5);
                                        f.add(i3, muaVar5);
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
                                    arrayList4.add((mua) w50.g(1, f));
                                }
                                ArrayList f2 = oua.f(arrayList4);
                                mua b3 = oua.b(f2);
                                double atan2 = Math.atan2(b3.b - ((mua) f2.get(0)).b, b3.a - ((mua) f2.get(0)).a);
                                mua b4 = oua.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i5 = 0;
                                while (i5 < f2.size()) {
                                    mua muaVar6 = (mua) f2.get(i5);
                                    double d7 = muaVar6.a;
                                    double d8 = b4.a;
                                    double d9 = d7 - d8;
                                    double d10 = sin;
                                    double d11 = muaVar6.b;
                                    double d12 = b4.b;
                                    double d13 = d11 - d12;
                                    muaVar6.b = (d13 * cos) + (d9 * d10) + d12;
                                    muaVar6.a = ((d9 * cos) - (d13 * d10)) + d8;
                                    i5++;
                                    sin = d10;
                                }
                                mua b5 = oua.b(f2);
                                double d14 = -b5.a;
                                double d15 = -b5.b;
                                for (int i6 = 0; i6 < f2.size(); i6++) {
                                    mua muaVar7 = (mua) f2.get(i6);
                                    muaVar7.a += d14;
                                    muaVar7.b += d15;
                                }
                                jc6 a2 = oua.a(f2);
                                double d16 = a2.d - a2.b;
                                double d17 = a2.e - a2.c;
                                for (int i7 = 0; i7 < f2.size(); i7++) {
                                    mua muaVar8 = (mua) f2.get(i7);
                                    muaVar8.a = (250.0d / d16) * muaVar8.a;
                                    muaVar8.b = (250.0d / d17) * muaVar8.b;
                                }
                                mua b6 = oua.b(f2);
                                double d18 = Double.MAX_VALUE;
                                int i8 = -1;
                                int i9 = -1;
                                for (int i10 = 0; i10 < ouaVar2.c.size(); i10++) {
                                    ArrayList arrayList5 = ((nua) ouaVar2.c.get(i10)).b;
                                    double d19 = -0.37081471193057003d;
                                    double d20 = oua.d(f2, b6, arrayList5, -0.37081471193057003d);
                                    double d21 = d18;
                                    double d22 = -1.5707963267948966d;
                                    double d23 = 1.5707963267948966d;
                                    double d24 = 0.37081471193057003d;
                                    double d25 = oua.d(f2, b6, arrayList5, 0.37081471193057003d);
                                    while (Math.abs(d23 - d22) > 0.06981317007977318d) {
                                        if (d20 < d25) {
                                            double d26 = (0.3819660112501051d * d24) + (0.6180339887498949d * d22);
                                            double d27 = oua.d(f2, b6, arrayList5, d26);
                                            d = d19;
                                            d19 = d26;
                                            d25 = d20;
                                            d20 = d27;
                                            d23 = d24;
                                        } else {
                                            double d28 = (0.6180339887498949d * d23) + (0.3819660112501051d * d19);
                                            double d29 = oua.d(f2, b6, arrayList5, d28);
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
                                        i8 = ((nua) ouaVar2.c.get(i10)).a;
                                        d18 = min;
                                        i9 = i10;
                                    } else {
                                        d18 = d21;
                                    }
                                }
                                int i11 = 1.0d - (d18 / oua.n) < 0.8d ? -1 : i8;
                                if (i11 >= 0 && i11 < n31.c.size() && arrayList4.size() >= 1) {
                                    kua kuaVar2 = new kua(n31.o(i11));
                                    if (i11 == 4) {
                                        int e2 = oua.e(0, arrayList4);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            mua muaVar9 = (mua) arrayList4.get(e2);
                                            mua muaVar10 = (mua) arrayList4.get(e2 / 2);
                                            mua muaVar11 = (mua) arrayList4.get(0);
                                            kuaVar2.b = (float) muaVar9.a;
                                            kuaVar2.c = (float) muaVar9.b;
                                            kuaVar2.i = (float) muaVar10.a;
                                            kuaVar2.j = (float) muaVar10.b;
                                            kuaVar2.d = (float) muaVar11.a;
                                            kuaVar2.e = (float) muaVar11.b;
                                            kuaVar2.k = 16.0f;
                                        }
                                    } else {
                                        mua b7 = oua.b(arrayList4);
                                        kuaVar2.b = (float) b7.a;
                                        kuaVar2.c = (float) b7.b;
                                        jc6 a3 = oua.a(arrayList4);
                                        kuaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        kuaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i11 == 2 && (e = oua.e(1, arrayList4)) > 0) {
                                            mua muaVar12 = (mua) arrayList4.get(e);
                                            kuaVar2.h = (float) Math.atan2(muaVar12.b - kuaVar2.c, muaVar12.a - kuaVar2.b);
                                        }
                                    }
                                    kuaVar = kuaVar2;
                                    if (z31.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(kuaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(kuaVar != null ? " (template#" + i9 + " shape#" + i11 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    an.h3(new ug6(ouaVar2, kuaVar, i9, f2));
                                    ouaVar2.j.set(false);
                                }
                                kuaVar = null;
                                if (z31.a) {
                                }
                                an.h3(new ug6(ouaVar2, kuaVar, i9, f2));
                                ouaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        oua ouaVar3 = ouaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                nua nuaVar = new nua();
                                nuaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (ouaVar3.h && (string = ouaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size = ouaVar3.c.size();
                                        for (i = 0; i < split.length; i++) {
                                            nua nuaVar2 = new nua();
                                            String[] split2 = split[i].split(",");
                                            if (split2.length > 1) {
                                                nuaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i12 = 1; i12 < split2.length; i12 += 2) {
                                                    nuaVar2.b.add(new mua(Double.parseDouble(split2[i12]), Double.parseDouble(split2[i12 + 1])));
                                                }
                                                nuaVar2.c = ouaVar3.g.getInt("score" + (size + i), 0);
                                                ouaVar3.c.add(nuaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i13 = 0; i13 < read; i13++) {
                                    nuaVar.b.add(new mua((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                nuaVar.c = ouaVar3.g.getInt("score" + ouaVar3.c.size(), 0);
                                ouaVar3.c.add(nuaVar);
                            }
                            if (ouaVar3.h) {
                                split = string.split("\\|");
                                int size2 = ouaVar3.c.size();
                                while (i < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            lk4.g(e3, true);
                            return;
                        }
                }
            }
        };
        ouaVar.f = context;
        ouaVar.e = dq3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        ouaVar.g = sharedPreferences;
        ouaVar.h = sharedPreferences.getBoolean("learning", false);
        ouaVar.a = sharedPreferences.getInt("scoreall", 0);
        oua.m.postRunnable(new Runnable() { // from class: lua
            /* JADX WARN: Removed duplicated region for block: B:133:0x042c  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                kua kuaVar;
                int e;
                double d;
                long j;
                ArrayList arrayList;
                String string;
                String[] split;
                int i;
                switch (b) {
                    case 0:
                        oua ouaVar2 = ouaVar;
                        if (ouaVar2.j.get()) {
                            return;
                        }
                        ouaVar2.k.set(false);
                        ouaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (ouaVar2) {
                            if (ouaVar2.b.size() < 8) {
                                ouaVar2.j.set(false);
                            } else {
                                ArrayList f = oua.f(ouaVar2.b);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add((mua) f.get(0));
                                double d2 = 0.0d;
                                for (int i2 = 1; i2 < f.size(); i2++) {
                                    mua muaVar = (mua) f.get(i2 - 1);
                                    mua muaVar2 = (mua) f.get(i2);
                                    muaVar.getClass();
                                    d2 += muaVar.a(muaVar2.a, muaVar2.b);
                                }
                                double d3 = d2 / 47.0d;
                                int i3 = 1;
                                double d4 = 0.0d;
                                while (i3 < f.size()) {
                                    int i4 = i3 - 1;
                                    mua muaVar3 = (mua) f.get(i4);
                                    mua muaVar4 = (mua) f.get(i3);
                                    muaVar3.getClass();
                                    ArrayList arrayList3 = arrayList2;
                                    double a = muaVar3.a(muaVar4.a, muaVar4.b);
                                    double d5 = d4 + a;
                                    if (d5 >= d3) {
                                        double d6 = (d3 - d4) / a;
                                        j = currentTimeMillis;
                                        mua muaVar5 = new mua(((((mua) f.get(i3)).a - ((mua) f.get(i4)).a) * d6) + ((mua) f.get(i4)).a, ((((mua) f.get(i3)).b - ((mua) f.get(i4)).b) * d6) + ((mua) f.get(i4)).b);
                                        arrayList = arrayList3;
                                        arrayList.add(muaVar5);
                                        f.add(i3, muaVar5);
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
                                    arrayList4.add((mua) w50.g(1, f));
                                }
                                ArrayList f2 = oua.f(arrayList4);
                                mua b3 = oua.b(f2);
                                double atan2 = Math.atan2(b3.b - ((mua) f2.get(0)).b, b3.a - ((mua) f2.get(0)).a);
                                mua b4 = oua.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i5 = 0;
                                while (i5 < f2.size()) {
                                    mua muaVar6 = (mua) f2.get(i5);
                                    double d7 = muaVar6.a;
                                    double d8 = b4.a;
                                    double d9 = d7 - d8;
                                    double d10 = sin;
                                    double d11 = muaVar6.b;
                                    double d12 = b4.b;
                                    double d13 = d11 - d12;
                                    muaVar6.b = (d13 * cos) + (d9 * d10) + d12;
                                    muaVar6.a = ((d9 * cos) - (d13 * d10)) + d8;
                                    i5++;
                                    sin = d10;
                                }
                                mua b5 = oua.b(f2);
                                double d14 = -b5.a;
                                double d15 = -b5.b;
                                for (int i6 = 0; i6 < f2.size(); i6++) {
                                    mua muaVar7 = (mua) f2.get(i6);
                                    muaVar7.a += d14;
                                    muaVar7.b += d15;
                                }
                                jc6 a2 = oua.a(f2);
                                double d16 = a2.d - a2.b;
                                double d17 = a2.e - a2.c;
                                for (int i7 = 0; i7 < f2.size(); i7++) {
                                    mua muaVar8 = (mua) f2.get(i7);
                                    muaVar8.a = (250.0d / d16) * muaVar8.a;
                                    muaVar8.b = (250.0d / d17) * muaVar8.b;
                                }
                                mua b6 = oua.b(f2);
                                double d18 = Double.MAX_VALUE;
                                int i8 = -1;
                                int i9 = -1;
                                for (int i10 = 0; i10 < ouaVar2.c.size(); i10++) {
                                    ArrayList arrayList5 = ((nua) ouaVar2.c.get(i10)).b;
                                    double d19 = -0.37081471193057003d;
                                    double d20 = oua.d(f2, b6, arrayList5, -0.37081471193057003d);
                                    double d21 = d18;
                                    double d22 = -1.5707963267948966d;
                                    double d23 = 1.5707963267948966d;
                                    double d24 = 0.37081471193057003d;
                                    double d25 = oua.d(f2, b6, arrayList5, 0.37081471193057003d);
                                    while (Math.abs(d23 - d22) > 0.06981317007977318d) {
                                        if (d20 < d25) {
                                            double d26 = (0.3819660112501051d * d24) + (0.6180339887498949d * d22);
                                            double d27 = oua.d(f2, b6, arrayList5, d26);
                                            d = d19;
                                            d19 = d26;
                                            d25 = d20;
                                            d20 = d27;
                                            d23 = d24;
                                        } else {
                                            double d28 = (0.6180339887498949d * d23) + (0.3819660112501051d * d19);
                                            double d29 = oua.d(f2, b6, arrayList5, d28);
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
                                        i8 = ((nua) ouaVar2.c.get(i10)).a;
                                        d18 = min;
                                        i9 = i10;
                                    } else {
                                        d18 = d21;
                                    }
                                }
                                int i11 = 1.0d - (d18 / oua.n) < 0.8d ? -1 : i8;
                                if (i11 >= 0 && i11 < n31.c.size() && arrayList4.size() >= 1) {
                                    kua kuaVar2 = new kua(n31.o(i11));
                                    if (i11 == 4) {
                                        int e2 = oua.e(0, arrayList4);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            mua muaVar9 = (mua) arrayList4.get(e2);
                                            mua muaVar10 = (mua) arrayList4.get(e2 / 2);
                                            mua muaVar11 = (mua) arrayList4.get(0);
                                            kuaVar2.b = (float) muaVar9.a;
                                            kuaVar2.c = (float) muaVar9.b;
                                            kuaVar2.i = (float) muaVar10.a;
                                            kuaVar2.j = (float) muaVar10.b;
                                            kuaVar2.d = (float) muaVar11.a;
                                            kuaVar2.e = (float) muaVar11.b;
                                            kuaVar2.k = 16.0f;
                                        }
                                    } else {
                                        mua b7 = oua.b(arrayList4);
                                        kuaVar2.b = (float) b7.a;
                                        kuaVar2.c = (float) b7.b;
                                        jc6 a3 = oua.a(arrayList4);
                                        kuaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        kuaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i11 == 2 && (e = oua.e(1, arrayList4)) > 0) {
                                            mua muaVar12 = (mua) arrayList4.get(e);
                                            kuaVar2.h = (float) Math.atan2(muaVar12.b - kuaVar2.c, muaVar12.a - kuaVar2.b);
                                        }
                                    }
                                    kuaVar = kuaVar2;
                                    if (z31.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(kuaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(kuaVar != null ? " (template#" + i9 + " shape#" + i11 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    an.h3(new ug6(ouaVar2, kuaVar, i9, f2));
                                    ouaVar2.j.set(false);
                                }
                                kuaVar = null;
                                if (z31.a) {
                                }
                                an.h3(new ug6(ouaVar2, kuaVar, i9, f2));
                                ouaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        oua ouaVar3 = ouaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                nua nuaVar = new nua();
                                nuaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (ouaVar3.h && (string = ouaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size2 = ouaVar3.c.size();
                                        for (i = 0; i < split.length; i++) {
                                            nua nuaVar2 = new nua();
                                            String[] split2 = split[i].split(",");
                                            if (split2.length > 1) {
                                                nuaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i12 = 1; i12 < split2.length; i12 += 2) {
                                                    nuaVar2.b.add(new mua(Double.parseDouble(split2[i12]), Double.parseDouble(split2[i12 + 1])));
                                                }
                                                nuaVar2.c = ouaVar3.g.getInt("score" + (size2 + i), 0);
                                                ouaVar3.c.add(nuaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i13 = 0; i13 < read; i13++) {
                                    nuaVar.b.add(new mua((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                nuaVar.c = ouaVar3.g.getInt("score" + ouaVar3.c.size(), 0);
                                ouaVar3.c.add(nuaVar);
                            }
                            if (ouaVar3.h) {
                                split = string.split("\\|");
                                int size22 = ouaVar3.c.size();
                                while (i < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            lk4.g(e3, true);
                            return;
                        }
                }
            }
        });
        this.s = ouaVar;
    }

    public final void a(k31 k31Var, boolean z, uq9 uq9Var) {
        zq9 zq9Var;
        if (this.l) {
            ar9 ar9Var = this.a;
            if (ar9Var.getPainting().G || this.g == null) {
                return;
            }
            o31 currentBrush = k31Var == null ? ar9Var.getCurrentBrush() : k31Var;
            if ((currentBrush instanceof j31) || (currentBrush instanceof l31)) {
                currentBrush = new m31();
            }
            o31 o31Var = currentBrush;
            this.l = false;
            if (o31Var instanceof k31) {
                ar9Var.getPainting().E = false;
            }
            cd8 painting = ar9Var.getPainting();
            painting.f.f(new zc8(painting, (byte) 1));
            this.n = 0;
            this.o = 0;
            this.j = false;
            this.b = false;
            if (z && (zq9Var = ar9Var.a) != null) {
                zq9Var.L0();
            }
            w4b w4bVar = ar9Var.getPainting().g;
            rw8 rw8Var = this.g;
            float a = izg.a((float) rw8Var.a, (float) rw8Var.b, 0.0f, 0.0f);
            rw8 rw8Var2 = this.g;
            float max = Math.max(a, izg.a((float) rw8Var2.a, (float) rw8Var2.b, w4bVar.a, 0.0f));
            rw8 rw8Var3 = this.g;
            float a2 = izg.a((float) rw8Var3.a, (float) rw8Var3.b, 0.0f, w4bVar.b);
            rw8 rw8Var4 = this.g;
            float max2 = Math.max(max, Math.max(a2, izg.a((float) rw8Var4.a, (float) rw8Var4.b, w4bVar.a, w4bVar.b))) / 0.84f;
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
            rw8 rw8Var5 = this.g;
            rw8 rw8Var6 = new rw8(rw8Var5.a, rw8Var5.b, 1.0d);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(new ny1(this, rw8Var6, o31Var, max2));
            this.x.addListener(new e26(this, rw8Var6, max2, o31Var, z, uq9Var));
            this.x.setDuration(450L);
            this.x.setInterpolator(c93.h);
            this.x.start();
            if (z) {
                oz0.h.a();
            }
        }
    }

    public final void b(ah8 ah8Var) {
        ar9 ar9Var = this.a;
        int currentColor = ar9Var.getCurrentColor();
        float currentWeight = ar9Var.getCurrentWeight();
        o31 currentBrush = ar9Var.getCurrentBrush();
        ah8Var.c = currentColor;
        ah8Var.d = currentWeight;
        ah8Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        ah8Var.a = this.i;
        cd8 painting = ar9Var.getPainting();
        boolean z = this.f;
        d26 d26Var = new d26(this, ah8Var, (byte) 0);
        boolean z2 = false;
        if (painting.L == null) {
            painting.f.f(new ab7(painting, ah8Var, z, z2, d26Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        rw8[] rw8VarArr = this.m;
        if (i <= 2) {
            rw8[] rw8VarArr2 = new rw8[i];
            System.arraycopy(rw8VarArr, 0, rw8VarArr2, 0, i);
            b(new ah8(rw8VarArr2));
            return;
        }
        Vector vector = new Vector();
        rw8 rw8Var = rw8VarArr[0];
        rw8 rw8Var2 = rw8VarArr[1];
        rw8 rw8Var3 = rw8VarArr[2];
        if (rw8Var3 == null || rw8Var2 == null || rw8Var == null) {
            return;
        }
        rw8 b = rw8Var2.b(rw8Var);
        rw8 b2 = rw8Var3.b(rw8Var2);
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
            double d5 = (b2.a * d2) + (rw8Var2.a * 2.0d * d4 * d) + (b.a * d3);
            double d6 = (b2.b * d2) + (rw8Var2.b * 2.0d * d4 * d) + (b.b * d3);
            double V1 = ((((b2.c * d2) + ((rw8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * an.V1(f, 1.0f, lzg.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
            rw8 rw8Var4 = new rw8(d5, d6, V1);
            if (this.c) {
                rw8Var4.d = true;
                this.c = false;
            }
            vector.add(rw8Var4);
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
        rw8[] rw8VarArr3 = new rw8[vector.size()];
        vector.toArray(rw8VarArr3);
        b(new ah8(rw8VarArr3));
        System.arraycopy(rw8VarArr, 1, rw8VarArr, 0, 2);
        if (z) {
            this.n = 0;
        } else {
            this.n = 2;
        }
    }
}
