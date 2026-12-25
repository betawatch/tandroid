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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class l26 {
    public static final k93 B = new k93(0.0d, 0.5d, 0.0d, 1.0d);
    public t31 A;
    public final fr9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public ww8 g;
    public ww8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final wua s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final ww8[] m = new ww8[3];
    public final float[] u = new float[2];
    public final i26 y = new i26(this, (byte) 1);

    /* JADX WARN: Type inference failed for: r3v6, types: [tua] */
    public l26(fr9 fr9Var) {
        final byte b = 1;
        this.a = fr9Var;
        Context context = fr9Var.getContext();
        jq3 jq3Var = new jq3(this, (byte) 20);
        final wua wuaVar = new wua();
        wuaVar.b = new ArrayList();
        wuaVar.c = new ArrayList();
        wuaVar.i = null;
        final byte b2 = 0;
        wuaVar.j = new AtomicBoolean(false);
        wuaVar.k = new AtomicBoolean(false);
        wuaVar.l = new Runnable() { // from class: tua
            /* JADX WARN: Removed duplicated region for block: B:133:0x042c  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                sua suaVar;
                int e;
                double d;
                long j;
                ArrayList arrayList;
                String string;
                String[] split;
                int i;
                switch (b2) {
                    case 0:
                        wua wuaVar2 = wuaVar;
                        if (wuaVar2.j.get()) {
                            return;
                        }
                        wuaVar2.k.set(false);
                        wuaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (wuaVar2) {
                            if (wuaVar2.b.size() < 8) {
                                wuaVar2.j.set(false);
                            } else {
                                ArrayList f = wua.f(wuaVar2.b);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add((uua) f.get(0));
                                double d2 = 0.0d;
                                for (int i2 = 1; i2 < f.size(); i2++) {
                                    uua uuaVar = (uua) f.get(i2 - 1);
                                    uua uuaVar2 = (uua) f.get(i2);
                                    uuaVar.getClass();
                                    d2 += uuaVar.a(uuaVar2.a, uuaVar2.b);
                                }
                                double d3 = d2 / 47.0d;
                                int i3 = 1;
                                double d4 = 0.0d;
                                while (i3 < f.size()) {
                                    int i4 = i3 - 1;
                                    uua uuaVar3 = (uua) f.get(i4);
                                    uua uuaVar4 = (uua) f.get(i3);
                                    uuaVar3.getClass();
                                    ArrayList arrayList3 = arrayList2;
                                    double a = uuaVar3.a(uuaVar4.a, uuaVar4.b);
                                    double d5 = d4 + a;
                                    if (d5 >= d3) {
                                        double d6 = (d3 - d4) / a;
                                        j = currentTimeMillis;
                                        uua uuaVar5 = new uua(((((uua) f.get(i3)).a - ((uua) f.get(i4)).a) * d6) + ((uua) f.get(i4)).a, ((((uua) f.get(i3)).b - ((uua) f.get(i4)).b) * d6) + ((uua) f.get(i4)).b);
                                        arrayList = arrayList3;
                                        arrayList.add(uuaVar5);
                                        f.add(i3, uuaVar5);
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
                                    arrayList4.add((uua) y50.g(1, f));
                                }
                                ArrayList f2 = wua.f(arrayList4);
                                uua b3 = wua.b(f2);
                                double atan2 = Math.atan2(b3.b - ((uua) f2.get(0)).b, b3.a - ((uua) f2.get(0)).a);
                                uua b4 = wua.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i5 = 0;
                                while (i5 < f2.size()) {
                                    uua uuaVar6 = (uua) f2.get(i5);
                                    double d7 = uuaVar6.a;
                                    double d8 = b4.a;
                                    double d9 = d7 - d8;
                                    double d10 = sin;
                                    double d11 = uuaVar6.b;
                                    double d12 = b4.b;
                                    double d13 = d11 - d12;
                                    uuaVar6.b = (d13 * cos) + (d9 * d10) + d12;
                                    uuaVar6.a = ((d9 * cos) - (d13 * d10)) + d8;
                                    i5++;
                                    sin = d10;
                                }
                                uua b5 = wua.b(f2);
                                double d14 = -b5.a;
                                double d15 = -b5.b;
                                for (int i6 = 0; i6 < f2.size(); i6++) {
                                    uua uuaVar7 = (uua) f2.get(i6);
                                    uuaVar7.a += d14;
                                    uuaVar7.b += d15;
                                }
                                qc6 a2 = wua.a(f2);
                                double d16 = a2.d - a2.b;
                                double d17 = a2.e - a2.c;
                                for (int i7 = 0; i7 < f2.size(); i7++) {
                                    uua uuaVar8 = (uua) f2.get(i7);
                                    uuaVar8.a = (250.0d / d16) * uuaVar8.a;
                                    uuaVar8.b = (250.0d / d17) * uuaVar8.b;
                                }
                                uua b6 = wua.b(f2);
                                double d18 = Double.MAX_VALUE;
                                int i8 = -1;
                                int i9 = -1;
                                for (int i10 = 0; i10 < wuaVar2.c.size(); i10++) {
                                    ArrayList arrayList5 = ((vua) wuaVar2.c.get(i10)).b;
                                    double d19 = -0.37081471193057003d;
                                    double d20 = wua.d(f2, b6, arrayList5, -0.37081471193057003d);
                                    double d21 = d18;
                                    double d22 = -1.5707963267948966d;
                                    double d23 = 1.5707963267948966d;
                                    double d24 = 0.37081471193057003d;
                                    double d25 = wua.d(f2, b6, arrayList5, 0.37081471193057003d);
                                    while (Math.abs(d23 - d22) > 0.06981317007977318d) {
                                        if (d20 < d25) {
                                            double d26 = (0.3819660112501051d * d24) + (0.6180339887498949d * d22);
                                            double d27 = wua.d(f2, b6, arrayList5, d26);
                                            d = d19;
                                            d19 = d26;
                                            d25 = d20;
                                            d20 = d27;
                                            d23 = d24;
                                        } else {
                                            double d28 = (0.6180339887498949d * d23) + (0.3819660112501051d * d19);
                                            double d29 = wua.d(f2, b6, arrayList5, d28);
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
                                        i8 = ((vua) wuaVar2.c.get(i10)).a;
                                        d18 = min;
                                        i9 = i10;
                                    } else {
                                        d18 = d21;
                                    }
                                }
                                int i11 = 1.0d - (d18 / wua.n) < 0.8d ? -1 : i8;
                                if (i11 >= 0 && i11 < s31.c.size() && arrayList4.size() >= 1) {
                                    sua suaVar2 = new sua(s31.o(i11));
                                    if (i11 == 4) {
                                        int e2 = wua.e(0, arrayList4);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            uua uuaVar9 = (uua) arrayList4.get(e2);
                                            uua uuaVar10 = (uua) arrayList4.get(e2 / 2);
                                            uua uuaVar11 = (uua) arrayList4.get(0);
                                            suaVar2.b = (float) uuaVar9.a;
                                            suaVar2.c = (float) uuaVar9.b;
                                            suaVar2.i = (float) uuaVar10.a;
                                            suaVar2.j = (float) uuaVar10.b;
                                            suaVar2.d = (float) uuaVar11.a;
                                            suaVar2.e = (float) uuaVar11.b;
                                            suaVar2.k = 16.0f;
                                        }
                                    } else {
                                        uua b7 = wua.b(arrayList4);
                                        suaVar2.b = (float) b7.a;
                                        suaVar2.c = (float) b7.b;
                                        qc6 a3 = wua.a(arrayList4);
                                        suaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        suaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i11 == 2 && (e = wua.e(1, arrayList4)) > 0) {
                                            uua uuaVar12 = (uua) arrayList4.get(e);
                                            suaVar2.h = (float) Math.atan2(uuaVar12.b - suaVar2.c, uuaVar12.a - suaVar2.b);
                                        }
                                    }
                                    suaVar = suaVar2;
                                    if (e41.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(suaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(suaVar != null ? " (template#" + i9 + " shape#" + i11 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    cn.g3(new bh6(wuaVar2, suaVar, i9, f2));
                                    wuaVar2.j.set(false);
                                }
                                suaVar = null;
                                if (e41.a) {
                                }
                                cn.g3(new bh6(wuaVar2, suaVar, i9, f2));
                                wuaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        wua wuaVar3 = wuaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                vua vuaVar = new vua();
                                vuaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (wuaVar3.h && (string = wuaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size = wuaVar3.c.size();
                                        for (i = 0; i < split.length; i++) {
                                            vua vuaVar2 = new vua();
                                            String[] split2 = split[i].split(",");
                                            if (split2.length > 1) {
                                                vuaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i12 = 1; i12 < split2.length; i12 += 2) {
                                                    vuaVar2.b.add(new uua(Double.parseDouble(split2[i12]), Double.parseDouble(split2[i12 + 1])));
                                                }
                                                vuaVar2.c = wuaVar3.g.getInt("score" + (size + i), 0);
                                                wuaVar3.c.add(vuaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i13 = 0; i13 < read; i13++) {
                                    vuaVar.b.add(new uua((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                vuaVar.c = wuaVar3.g.getInt("score" + wuaVar3.c.size(), 0);
                                wuaVar3.c.add(vuaVar);
                            }
                            if (wuaVar3.h) {
                                split = string.split("\\|");
                                int size2 = wuaVar3.c.size();
                                while (i < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            rk4.g(e3, true);
                            return;
                        }
                }
            }
        };
        wuaVar.f = context;
        wuaVar.e = jq3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        wuaVar.g = sharedPreferences;
        wuaVar.h = sharedPreferences.getBoolean("learning", false);
        wuaVar.a = sharedPreferences.getInt("scoreall", 0);
        wua.m.postRunnable(new Runnable() { // from class: tua
            /* JADX WARN: Removed duplicated region for block: B:133:0x042c  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                sua suaVar;
                int e;
                double d;
                long j;
                ArrayList arrayList;
                String string;
                String[] split;
                int i;
                switch (b) {
                    case 0:
                        wua wuaVar2 = wuaVar;
                        if (wuaVar2.j.get()) {
                            return;
                        }
                        wuaVar2.k.set(false);
                        wuaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (wuaVar2) {
                            if (wuaVar2.b.size() < 8) {
                                wuaVar2.j.set(false);
                            } else {
                                ArrayList f = wua.f(wuaVar2.b);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add((uua) f.get(0));
                                double d2 = 0.0d;
                                for (int i2 = 1; i2 < f.size(); i2++) {
                                    uua uuaVar = (uua) f.get(i2 - 1);
                                    uua uuaVar2 = (uua) f.get(i2);
                                    uuaVar.getClass();
                                    d2 += uuaVar.a(uuaVar2.a, uuaVar2.b);
                                }
                                double d3 = d2 / 47.0d;
                                int i3 = 1;
                                double d4 = 0.0d;
                                while (i3 < f.size()) {
                                    int i4 = i3 - 1;
                                    uua uuaVar3 = (uua) f.get(i4);
                                    uua uuaVar4 = (uua) f.get(i3);
                                    uuaVar3.getClass();
                                    ArrayList arrayList3 = arrayList2;
                                    double a = uuaVar3.a(uuaVar4.a, uuaVar4.b);
                                    double d5 = d4 + a;
                                    if (d5 >= d3) {
                                        double d6 = (d3 - d4) / a;
                                        j = currentTimeMillis;
                                        uua uuaVar5 = new uua(((((uua) f.get(i3)).a - ((uua) f.get(i4)).a) * d6) + ((uua) f.get(i4)).a, ((((uua) f.get(i3)).b - ((uua) f.get(i4)).b) * d6) + ((uua) f.get(i4)).b);
                                        arrayList = arrayList3;
                                        arrayList.add(uuaVar5);
                                        f.add(i3, uuaVar5);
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
                                    arrayList4.add((uua) y50.g(1, f));
                                }
                                ArrayList f2 = wua.f(arrayList4);
                                uua b3 = wua.b(f2);
                                double atan2 = Math.atan2(b3.b - ((uua) f2.get(0)).b, b3.a - ((uua) f2.get(0)).a);
                                uua b4 = wua.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i5 = 0;
                                while (i5 < f2.size()) {
                                    uua uuaVar6 = (uua) f2.get(i5);
                                    double d7 = uuaVar6.a;
                                    double d8 = b4.a;
                                    double d9 = d7 - d8;
                                    double d10 = sin;
                                    double d11 = uuaVar6.b;
                                    double d12 = b4.b;
                                    double d13 = d11 - d12;
                                    uuaVar6.b = (d13 * cos) + (d9 * d10) + d12;
                                    uuaVar6.a = ((d9 * cos) - (d13 * d10)) + d8;
                                    i5++;
                                    sin = d10;
                                }
                                uua b5 = wua.b(f2);
                                double d14 = -b5.a;
                                double d15 = -b5.b;
                                for (int i6 = 0; i6 < f2.size(); i6++) {
                                    uua uuaVar7 = (uua) f2.get(i6);
                                    uuaVar7.a += d14;
                                    uuaVar7.b += d15;
                                }
                                qc6 a2 = wua.a(f2);
                                double d16 = a2.d - a2.b;
                                double d17 = a2.e - a2.c;
                                for (int i7 = 0; i7 < f2.size(); i7++) {
                                    uua uuaVar8 = (uua) f2.get(i7);
                                    uuaVar8.a = (250.0d / d16) * uuaVar8.a;
                                    uuaVar8.b = (250.0d / d17) * uuaVar8.b;
                                }
                                uua b6 = wua.b(f2);
                                double d18 = Double.MAX_VALUE;
                                int i8 = -1;
                                int i9 = -1;
                                for (int i10 = 0; i10 < wuaVar2.c.size(); i10++) {
                                    ArrayList arrayList5 = ((vua) wuaVar2.c.get(i10)).b;
                                    double d19 = -0.37081471193057003d;
                                    double d20 = wua.d(f2, b6, arrayList5, -0.37081471193057003d);
                                    double d21 = d18;
                                    double d22 = -1.5707963267948966d;
                                    double d23 = 1.5707963267948966d;
                                    double d24 = 0.37081471193057003d;
                                    double d25 = wua.d(f2, b6, arrayList5, 0.37081471193057003d);
                                    while (Math.abs(d23 - d22) > 0.06981317007977318d) {
                                        if (d20 < d25) {
                                            double d26 = (0.3819660112501051d * d24) + (0.6180339887498949d * d22);
                                            double d27 = wua.d(f2, b6, arrayList5, d26);
                                            d = d19;
                                            d19 = d26;
                                            d25 = d20;
                                            d20 = d27;
                                            d23 = d24;
                                        } else {
                                            double d28 = (0.6180339887498949d * d23) + (0.3819660112501051d * d19);
                                            double d29 = wua.d(f2, b6, arrayList5, d28);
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
                                        i8 = ((vua) wuaVar2.c.get(i10)).a;
                                        d18 = min;
                                        i9 = i10;
                                    } else {
                                        d18 = d21;
                                    }
                                }
                                int i11 = 1.0d - (d18 / wua.n) < 0.8d ? -1 : i8;
                                if (i11 >= 0 && i11 < s31.c.size() && arrayList4.size() >= 1) {
                                    sua suaVar2 = new sua(s31.o(i11));
                                    if (i11 == 4) {
                                        int e2 = wua.e(0, arrayList4);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            uua uuaVar9 = (uua) arrayList4.get(e2);
                                            uua uuaVar10 = (uua) arrayList4.get(e2 / 2);
                                            uua uuaVar11 = (uua) arrayList4.get(0);
                                            suaVar2.b = (float) uuaVar9.a;
                                            suaVar2.c = (float) uuaVar9.b;
                                            suaVar2.i = (float) uuaVar10.a;
                                            suaVar2.j = (float) uuaVar10.b;
                                            suaVar2.d = (float) uuaVar11.a;
                                            suaVar2.e = (float) uuaVar11.b;
                                            suaVar2.k = 16.0f;
                                        }
                                    } else {
                                        uua b7 = wua.b(arrayList4);
                                        suaVar2.b = (float) b7.a;
                                        suaVar2.c = (float) b7.b;
                                        qc6 a3 = wua.a(arrayList4);
                                        suaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        suaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i11 == 2 && (e = wua.e(1, arrayList4)) > 0) {
                                            uua uuaVar12 = (uua) arrayList4.get(e);
                                            suaVar2.h = (float) Math.atan2(uuaVar12.b - suaVar2.c, uuaVar12.a - suaVar2.b);
                                        }
                                    }
                                    suaVar = suaVar2;
                                    if (e41.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(suaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(suaVar != null ? " (template#" + i9 + " shape#" + i11 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    cn.g3(new bh6(wuaVar2, suaVar, i9, f2));
                                    wuaVar2.j.set(false);
                                }
                                suaVar = null;
                                if (e41.a) {
                                }
                                cn.g3(new bh6(wuaVar2, suaVar, i9, f2));
                                wuaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        wua wuaVar3 = wuaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                vua vuaVar = new vua();
                                vuaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (wuaVar3.h && (string = wuaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size2 = wuaVar3.c.size();
                                        for (i = 0; i < split.length; i++) {
                                            vua vuaVar2 = new vua();
                                            String[] split2 = split[i].split(",");
                                            if (split2.length > 1) {
                                                vuaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i12 = 1; i12 < split2.length; i12 += 2) {
                                                    vuaVar2.b.add(new uua(Double.parseDouble(split2[i12]), Double.parseDouble(split2[i12 + 1])));
                                                }
                                                vuaVar2.c = wuaVar3.g.getInt("score" + (size2 + i), 0);
                                                wuaVar3.c.add(vuaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i13 = 0; i13 < read; i13++) {
                                    vuaVar.b.add(new uua((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                vuaVar.c = wuaVar3.g.getInt("score" + wuaVar3.c.size(), 0);
                                wuaVar3.c.add(vuaVar);
                            }
                            if (wuaVar3.h) {
                                split = string.split("\\|");
                                int size22 = wuaVar3.c.size();
                                while (i < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            rk4.g(e3, true);
                            return;
                        }
                }
            }
        });
        this.s = wuaVar;
    }

    public final void a(p31 p31Var, boolean z, zq9 zq9Var) {
        er9 er9Var;
        if (this.l) {
            fr9 fr9Var = this.a;
            if (fr9Var.getPainting().G || this.g == null) {
                return;
            }
            t31 currentBrush = p31Var == null ? fr9Var.getCurrentBrush() : p31Var;
            if ((currentBrush instanceof o31) || (currentBrush instanceof q31)) {
                currentBrush = new r31();
            }
            t31 t31Var = currentBrush;
            this.l = false;
            if (t31Var instanceof p31) {
                fr9Var.getPainting().E = false;
            }
            hd8 painting = fr9Var.getPainting();
            painting.f.f(new ed8(painting, (byte) 1));
            this.n = 0;
            this.o = 0;
            this.j = false;
            this.b = false;
            if (z && (er9Var = fr9Var.a) != null) {
                er9Var.t0();
            }
            d5b d5bVar = fr9Var.getPainting().g;
            ww8 ww8Var = this.g;
            float a = hgf.a((float) ww8Var.a, (float) ww8Var.b, 0.0f, 0.0f);
            ww8 ww8Var2 = this.g;
            float max = Math.max(a, hgf.a((float) ww8Var2.a, (float) ww8Var2.b, d5bVar.a, 0.0f));
            ww8 ww8Var3 = this.g;
            float a2 = hgf.a((float) ww8Var3.a, (float) ww8Var3.b, 0.0f, d5bVar.b);
            ww8 ww8Var4 = this.g;
            float max2 = Math.max(max, Math.max(a2, hgf.a((float) ww8Var4.a, (float) ww8Var4.b, d5bVar.a, d5bVar.b))) / 0.84f;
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
            ww8 ww8Var5 = this.g;
            ww8 ww8Var6 = new ww8(ww8Var5.a, ww8Var5.b, 1.0d);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(new ty1(this, ww8Var6, t31Var, max2));
            this.x.addListener(new k26(this, ww8Var6, max2, t31Var, z, zq9Var));
            this.x.setDuration(450L);
            this.x.setInterpolator(k93.h);
            this.x.start();
            if (z) {
                sz0.h.a();
            }
        }
    }

    public final void b(fh8 fh8Var) {
        fr9 fr9Var = this.a;
        int currentColor = fr9Var.getCurrentColor();
        float currentWeight = fr9Var.getCurrentWeight();
        t31 currentBrush = fr9Var.getCurrentBrush();
        fh8Var.c = currentColor;
        fh8Var.d = currentWeight;
        fh8Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        fh8Var.a = this.i;
        hd8 painting = fr9Var.getPainting();
        boolean z = this.f;
        j26 j26Var = new j26(this, fh8Var, (byte) 0);
        boolean z2 = false;
        if (painting.L == null) {
            painting.f.f(new hb7(painting, fh8Var, z, z2, j26Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        ww8[] ww8VarArr = this.m;
        if (i <= 2) {
            ww8[] ww8VarArr2 = new ww8[i];
            System.arraycopy(ww8VarArr, 0, ww8VarArr2, 0, i);
            b(new fh8(ww8VarArr2));
            return;
        }
        Vector vector = new Vector();
        ww8 ww8Var = ww8VarArr[0];
        ww8 ww8Var2 = ww8VarArr[1];
        ww8 ww8Var3 = ww8VarArr[2];
        if (ww8Var3 == null || ww8Var2 == null || ww8Var == null) {
            return;
        }
        ww8 b = ww8Var2.b(ww8Var);
        ww8 b2 = ww8Var3.b(ww8Var2);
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
            double d5 = (b2.a * d2) + (ww8Var2.a * 2.0d * d4 * d) + (b.a * d3);
            double d6 = (b2.b * d2) + (ww8Var2.b * 2.0d * d4 * d) + (b.b * d3);
            double V1 = ((((b2.c * d2) + ((ww8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * cn.V1(f, 1.0f, igf.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
            ww8 ww8Var4 = new ww8(d5, d6, V1);
            if (this.c) {
                ww8Var4.d = true;
                this.c = false;
            }
            vector.add(ww8Var4);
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
        ww8[] ww8VarArr3 = new ww8[vector.size()];
        vector.toArray(ww8VarArr3);
        b(new fh8(ww8VarArr3));
        System.arraycopy(ww8VarArr, 1, ww8VarArr, 0, 2);
        if (z) {
            this.n = 0;
        } else {
            this.n = 2;
        }
    }
}
