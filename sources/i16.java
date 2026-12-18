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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class i16 {
    public static final i83 B = new i83(0.0d, 0.5d, 0.0d, 1.0d);
    public v21 A;
    public final nq9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public jw8 g;
    public jw8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final gua s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final jw8[] m = new jw8[3];
    public final float[] u = new float[2];
    public final f16 y = new f16(this, (byte) 1);

    /* JADX WARN: Type inference failed for: r3v6, types: [dua] */
    public i16(nq9 nq9Var) {
        final byte b = 1;
        this.a = nq9Var;
        Context context = nq9Var.getContext();
        gp3 gp3Var = new gp3(this, (byte) 20);
        final gua guaVar = new gua();
        guaVar.b = new ArrayList();
        guaVar.c = new ArrayList();
        guaVar.i = null;
        final byte b2 = 0;
        guaVar.j = new AtomicBoolean(false);
        guaVar.k = new AtomicBoolean(false);
        guaVar.l = new Runnable() { // from class: dua
            /* JADX WARN: Removed duplicated region for block: B:135:0x042d  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                cua cuaVar;
                int e;
                int i;
                long j;
                String string;
                String[] split;
                int i2;
                switch (b2) {
                    case 0:
                        gua guaVar2 = guaVar;
                        if (guaVar2.j.get()) {
                            return;
                        }
                        guaVar2.k.set(false);
                        guaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (guaVar2) {
                            if (guaVar2.b.size() < 8) {
                                guaVar2.j.set(false);
                            } else {
                                ArrayList f = gua.f(guaVar2.b);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add((eua) f.get(0));
                                double d = 0.0d;
                                for (int i3 = 1; i3 < f.size(); i3++) {
                                    eua euaVar = (eua) f.get(i3 - 1);
                                    eua euaVar2 = (eua) f.get(i3);
                                    euaVar.getClass();
                                    d += euaVar.a(euaVar2.a, euaVar2.b);
                                }
                                double d2 = d / 47.0d;
                                int i4 = 1;
                                double d3 = 0.0d;
                                while (i4 < f.size()) {
                                    int i5 = i4 - 1;
                                    eua euaVar3 = (eua) f.get(i5);
                                    eua euaVar4 = (eua) f.get(i4);
                                    euaVar3.getClass();
                                    int i6 = i4;
                                    double a = euaVar3.a(euaVar4.a, euaVar4.b);
                                    double d4 = d3 + a;
                                    if (d4 >= d2) {
                                        double d5 = (d2 - d3) / a;
                                        i = i6;
                                        j = currentTimeMillis;
                                        eua euaVar5 = new eua(((((eua) f.get(i)).a - ((eua) f.get(i5)).a) * d5) + ((eua) f.get(i5)).a, ((((eua) f.get(i)).b - ((eua) f.get(i5)).b) * d5) + ((eua) f.get(i5)).b);
                                        arrayList.add(euaVar5);
                                        f.add(i, euaVar5);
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
                                    arrayList.add((eua) y40.g(1, f));
                                }
                                ArrayList f2 = gua.f(arrayList);
                                eua b3 = gua.b(f2);
                                double atan2 = Math.atan2(b3.b - ((eua) f2.get(0)).b, b3.a - ((eua) f2.get(0)).a);
                                eua b4 = gua.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i7 = 0;
                                while (i7 < f2.size()) {
                                    eua euaVar6 = (eua) f2.get(i7);
                                    double d6 = euaVar6.a;
                                    double d7 = b4.a;
                                    double d8 = d6 - d7;
                                    double d9 = sin;
                                    double d10 = euaVar6.b;
                                    double d11 = b4.b;
                                    double d12 = d10 - d11;
                                    euaVar6.b = (d12 * cos) + (d8 * d9) + d11;
                                    euaVar6.a = ((d8 * cos) - (d12 * d9)) + d7;
                                    i7++;
                                    sin = d9;
                                }
                                eua b5 = gua.b(f2);
                                double d13 = -b5.a;
                                double d14 = -b5.b;
                                for (int i8 = 0; i8 < f2.size(); i8++) {
                                    eua euaVar7 = (eua) f2.get(i8);
                                    euaVar7.a += d13;
                                    euaVar7.b += d14;
                                }
                                kb6 a2 = gua.a(f2);
                                double d15 = a2.d - a2.b;
                                double d16 = a2.e - a2.c;
                                for (int i9 = 0; i9 < f2.size(); i9++) {
                                    eua euaVar8 = (eua) f2.get(i9);
                                    euaVar8.a = (250.0d / d15) * euaVar8.a;
                                    euaVar8.b = (250.0d / d16) * euaVar8.b;
                                }
                                eua b6 = gua.b(f2);
                                double d17 = Double.MAX_VALUE;
                                int i10 = 0;
                                int i11 = -1;
                                int i12 = -1;
                                while (i10 < guaVar2.c.size()) {
                                    ArrayList arrayList2 = ((fua) guaVar2.c.get(i10)).b;
                                    double d18 = -1.5707963267948966d;
                                    double d19 = 1.5707963267948966d;
                                    int i13 = i10;
                                    double d20 = d17;
                                    double d21 = gua.d(f2, b6, arrayList2, -0.37081471193057003d);
                                    double d22 = gua.d(f2, b6, arrayList2, 0.37081471193057003d);
                                    double d23 = 0.37081471193057003d;
                                    double d24 = -0.37081471193057003d;
                                    while (Math.abs(d19 - d18) > 0.06981317007977318d) {
                                        if (d21 < d22) {
                                            double d25 = (0.3819660112501051d * d23) + (0.6180339887498949d * d18);
                                            double d26 = gua.d(f2, b6, arrayList2, d25);
                                            d19 = d23;
                                            d23 = d24;
                                            d24 = d25;
                                            d22 = d21;
                                            d21 = d26;
                                        } else {
                                            double d27 = (0.6180339887498949d * d19) + (0.3819660112501051d * d24);
                                            double d28 = gua.d(f2, b6, arrayList2, d27);
                                            d18 = d24;
                                            d24 = d23;
                                            d23 = d27;
                                            d21 = d22;
                                            d22 = d28;
                                        }
                                    }
                                    double min = Math.min(d21, d22);
                                    if (min < d20) {
                                        i11 = ((fua) guaVar2.c.get(i13)).a;
                                        d17 = min;
                                        i12 = i13;
                                    } else {
                                        d17 = d20;
                                    }
                                    i10 = i13 + 1;
                                }
                                int i14 = 1.0d - (d17 / gua.n) < 0.8d ? -1 : i11;
                                if (i14 >= 0 && i14 < u21.c.size() && arrayList.size() >= 1) {
                                    cua cuaVar2 = new cua(u21.o(i14));
                                    if (i14 == 4) {
                                        int e2 = gua.e(0, arrayList);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            eua euaVar9 = (eua) arrayList.get(e2);
                                            eua euaVar10 = (eua) arrayList.get(e2 / 2);
                                            eua euaVar11 = (eua) arrayList.get(0);
                                            cuaVar2.b = (float) euaVar9.a;
                                            cuaVar2.c = (float) euaVar9.b;
                                            cuaVar2.i = (float) euaVar10.a;
                                            cuaVar2.j = (float) euaVar10.b;
                                            cuaVar2.d = (float) euaVar11.a;
                                            cuaVar2.e = (float) euaVar11.b;
                                            cuaVar2.k = 16.0f;
                                        }
                                    } else {
                                        eua b7 = gua.b(arrayList);
                                        cuaVar2.b = (float) b7.a;
                                        cuaVar2.c = (float) b7.b;
                                        kb6 a3 = gua.a(arrayList);
                                        cuaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        cuaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i14 == 2 && (e = gua.e(1, arrayList)) > 0) {
                                            eua euaVar12 = (eua) arrayList.get(e);
                                            cuaVar2.h = (float) Math.atan2(euaVar12.b - cuaVar2.c, euaVar12.a - cuaVar2.b);
                                        }
                                    }
                                    cuaVar = cuaVar2;
                                    if (g31.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(cuaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(cuaVar != null ? " (template#" + i12 + " shape#" + i14 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    cm.f3(new qta((Object) guaVar2, (Object) cuaVar, i12, (Object) f2, (byte) 1));
                                    guaVar2.j.set(false);
                                }
                                cuaVar = null;
                                if (g31.a) {
                                }
                                cm.f3(new qta((Object) guaVar2, (Object) cuaVar, i12, (Object) f2, (byte) 1));
                                guaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        gua guaVar3 = guaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                fua fuaVar = new fua();
                                fuaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (guaVar3.h && (string = guaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size = guaVar3.c.size();
                                        for (i2 = 0; i2 < split.length; i2++) {
                                            fua fuaVar2 = new fua();
                                            String[] split2 = split[i2].split(",");
                                            if (split2.length > 1) {
                                                fuaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i15 = 1; i15 < split2.length; i15 += 2) {
                                                    fuaVar2.b.add(new eua(Double.parseDouble(split2[i15]), Double.parseDouble(split2[i15 + 1])));
                                                }
                                                fuaVar2.c = guaVar3.g.getInt("score" + (size + i2), 0);
                                                guaVar3.c.add(fuaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i16 = 0; i16 < read; i16++) {
                                    fuaVar.b.add(new eua((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                fuaVar.c = guaVar3.g.getInt("score" + guaVar3.c.size(), 0);
                                guaVar3.c.add(fuaVar);
                            }
                            if (guaVar3.h) {
                                split = string.split("\\|");
                                int size2 = guaVar3.c.size();
                                while (i2 < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            pj4.g(e3, true);
                            return;
                        }
                }
            }
        };
        guaVar.f = context;
        guaVar.e = gp3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        guaVar.g = sharedPreferences;
        guaVar.h = sharedPreferences.getBoolean("learning", false);
        guaVar.a = sharedPreferences.getInt("scoreall", 0);
        gua.m.postRunnable(new Runnable() { // from class: dua
            /* JADX WARN: Removed duplicated region for block: B:135:0x042d  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                cua cuaVar;
                int e;
                int i;
                long j;
                String string;
                String[] split;
                int i2;
                switch (b) {
                    case 0:
                        gua guaVar2 = guaVar;
                        if (guaVar2.j.get()) {
                            return;
                        }
                        guaVar2.k.set(false);
                        guaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (guaVar2) {
                            if (guaVar2.b.size() < 8) {
                                guaVar2.j.set(false);
                            } else {
                                ArrayList f = gua.f(guaVar2.b);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add((eua) f.get(0));
                                double d = 0.0d;
                                for (int i3 = 1; i3 < f.size(); i3++) {
                                    eua euaVar = (eua) f.get(i3 - 1);
                                    eua euaVar2 = (eua) f.get(i3);
                                    euaVar.getClass();
                                    d += euaVar.a(euaVar2.a, euaVar2.b);
                                }
                                double d2 = d / 47.0d;
                                int i4 = 1;
                                double d3 = 0.0d;
                                while (i4 < f.size()) {
                                    int i5 = i4 - 1;
                                    eua euaVar3 = (eua) f.get(i5);
                                    eua euaVar4 = (eua) f.get(i4);
                                    euaVar3.getClass();
                                    int i6 = i4;
                                    double a = euaVar3.a(euaVar4.a, euaVar4.b);
                                    double d4 = d3 + a;
                                    if (d4 >= d2) {
                                        double d5 = (d2 - d3) / a;
                                        i = i6;
                                        j = currentTimeMillis;
                                        eua euaVar5 = new eua(((((eua) f.get(i)).a - ((eua) f.get(i5)).a) * d5) + ((eua) f.get(i5)).a, ((((eua) f.get(i)).b - ((eua) f.get(i5)).b) * d5) + ((eua) f.get(i5)).b);
                                        arrayList.add(euaVar5);
                                        f.add(i, euaVar5);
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
                                    arrayList.add((eua) y40.g(1, f));
                                }
                                ArrayList f2 = gua.f(arrayList);
                                eua b3 = gua.b(f2);
                                double atan2 = Math.atan2(b3.b - ((eua) f2.get(0)).b, b3.a - ((eua) f2.get(0)).a);
                                eua b4 = gua.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i7 = 0;
                                while (i7 < f2.size()) {
                                    eua euaVar6 = (eua) f2.get(i7);
                                    double d6 = euaVar6.a;
                                    double d7 = b4.a;
                                    double d8 = d6 - d7;
                                    double d9 = sin;
                                    double d10 = euaVar6.b;
                                    double d11 = b4.b;
                                    double d12 = d10 - d11;
                                    euaVar6.b = (d12 * cos) + (d8 * d9) + d11;
                                    euaVar6.a = ((d8 * cos) - (d12 * d9)) + d7;
                                    i7++;
                                    sin = d9;
                                }
                                eua b5 = gua.b(f2);
                                double d13 = -b5.a;
                                double d14 = -b5.b;
                                for (int i8 = 0; i8 < f2.size(); i8++) {
                                    eua euaVar7 = (eua) f2.get(i8);
                                    euaVar7.a += d13;
                                    euaVar7.b += d14;
                                }
                                kb6 a2 = gua.a(f2);
                                double d15 = a2.d - a2.b;
                                double d16 = a2.e - a2.c;
                                for (int i9 = 0; i9 < f2.size(); i9++) {
                                    eua euaVar8 = (eua) f2.get(i9);
                                    euaVar8.a = (250.0d / d15) * euaVar8.a;
                                    euaVar8.b = (250.0d / d16) * euaVar8.b;
                                }
                                eua b6 = gua.b(f2);
                                double d17 = Double.MAX_VALUE;
                                int i10 = 0;
                                int i11 = -1;
                                int i12 = -1;
                                while (i10 < guaVar2.c.size()) {
                                    ArrayList arrayList2 = ((fua) guaVar2.c.get(i10)).b;
                                    double d18 = -1.5707963267948966d;
                                    double d19 = 1.5707963267948966d;
                                    int i13 = i10;
                                    double d20 = d17;
                                    double d21 = gua.d(f2, b6, arrayList2, -0.37081471193057003d);
                                    double d22 = gua.d(f2, b6, arrayList2, 0.37081471193057003d);
                                    double d23 = 0.37081471193057003d;
                                    double d24 = -0.37081471193057003d;
                                    while (Math.abs(d19 - d18) > 0.06981317007977318d) {
                                        if (d21 < d22) {
                                            double d25 = (0.3819660112501051d * d23) + (0.6180339887498949d * d18);
                                            double d26 = gua.d(f2, b6, arrayList2, d25);
                                            d19 = d23;
                                            d23 = d24;
                                            d24 = d25;
                                            d22 = d21;
                                            d21 = d26;
                                        } else {
                                            double d27 = (0.6180339887498949d * d19) + (0.3819660112501051d * d24);
                                            double d28 = gua.d(f2, b6, arrayList2, d27);
                                            d18 = d24;
                                            d24 = d23;
                                            d23 = d27;
                                            d21 = d22;
                                            d22 = d28;
                                        }
                                    }
                                    double min = Math.min(d21, d22);
                                    if (min < d20) {
                                        i11 = ((fua) guaVar2.c.get(i13)).a;
                                        d17 = min;
                                        i12 = i13;
                                    } else {
                                        d17 = d20;
                                    }
                                    i10 = i13 + 1;
                                }
                                int i14 = 1.0d - (d17 / gua.n) < 0.8d ? -1 : i11;
                                if (i14 >= 0 && i14 < u21.c.size() && arrayList.size() >= 1) {
                                    cua cuaVar2 = new cua(u21.o(i14));
                                    if (i14 == 4) {
                                        int e2 = gua.e(0, arrayList);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            eua euaVar9 = (eua) arrayList.get(e2);
                                            eua euaVar10 = (eua) arrayList.get(e2 / 2);
                                            eua euaVar11 = (eua) arrayList.get(0);
                                            cuaVar2.b = (float) euaVar9.a;
                                            cuaVar2.c = (float) euaVar9.b;
                                            cuaVar2.i = (float) euaVar10.a;
                                            cuaVar2.j = (float) euaVar10.b;
                                            cuaVar2.d = (float) euaVar11.a;
                                            cuaVar2.e = (float) euaVar11.b;
                                            cuaVar2.k = 16.0f;
                                        }
                                    } else {
                                        eua b7 = gua.b(arrayList);
                                        cuaVar2.b = (float) b7.a;
                                        cuaVar2.c = (float) b7.b;
                                        kb6 a3 = gua.a(arrayList);
                                        cuaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        cuaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i14 == 2 && (e = gua.e(1, arrayList)) > 0) {
                                            eua euaVar12 = (eua) arrayList.get(e);
                                            cuaVar2.h = (float) Math.atan2(euaVar12.b - cuaVar2.c, euaVar12.a - cuaVar2.b);
                                        }
                                    }
                                    cuaVar = cuaVar2;
                                    if (g31.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(cuaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(cuaVar != null ? " (template#" + i12 + " shape#" + i14 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    cm.f3(new qta((Object) guaVar2, (Object) cuaVar, i12, (Object) f2, (byte) 1));
                                    guaVar2.j.set(false);
                                }
                                cuaVar = null;
                                if (g31.a) {
                                }
                                cm.f3(new qta((Object) guaVar2, (Object) cuaVar, i12, (Object) f2, (byte) 1));
                                guaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        gua guaVar3 = guaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                fua fuaVar = new fua();
                                fuaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (guaVar3.h && (string = guaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size2 = guaVar3.c.size();
                                        for (i2 = 0; i2 < split.length; i2++) {
                                            fua fuaVar2 = new fua();
                                            String[] split2 = split[i2].split(",");
                                            if (split2.length > 1) {
                                                fuaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i15 = 1; i15 < split2.length; i15 += 2) {
                                                    fuaVar2.b.add(new eua(Double.parseDouble(split2[i15]), Double.parseDouble(split2[i15 + 1])));
                                                }
                                                fuaVar2.c = guaVar3.g.getInt("score" + (size2 + i2), 0);
                                                guaVar3.c.add(fuaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i16 = 0; i16 < read; i16++) {
                                    fuaVar.b.add(new eua((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                fuaVar.c = guaVar3.g.getInt("score" + guaVar3.c.size(), 0);
                                guaVar3.c.add(fuaVar);
                            }
                            if (guaVar3.h) {
                                split = string.split("\\|");
                                int size22 = guaVar3.c.size();
                                while (i2 < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            pj4.g(e3, true);
                            return;
                        }
                }
            }
        });
        this.s = guaVar;
    }

    public final void a(r21 r21Var, boolean z, hq9 hq9Var) {
        mq9 mq9Var;
        if (this.l) {
            nq9 nq9Var = this.a;
            if (nq9Var.getPainting().G || this.g == null) {
                return;
            }
            v21 currentBrush = r21Var == null ? nq9Var.getCurrentBrush() : r21Var;
            if ((currentBrush instanceof q21) || (currentBrush instanceof s21)) {
                currentBrush = new t21();
            }
            v21 v21Var = currentBrush;
            this.l = false;
            if (v21Var instanceof r21) {
                nq9Var.getPainting().E = false;
            }
            sc8 painting = nq9Var.getPainting();
            painting.f.f(new pc8(painting, (byte) 1));
            this.n = 0;
            this.o = 0;
            this.j = false;
            this.b = false;
            if (z && (mq9Var = nq9Var.a) != null) {
                mq9Var.A0();
            }
            g4b g4bVar = nq9Var.getPainting().g;
            jw8 jw8Var = this.g;
            float a = cff.a((float) jw8Var.a, (float) jw8Var.b, 0.0f, 0.0f);
            jw8 jw8Var2 = this.g;
            float max = Math.max(a, cff.a((float) jw8Var2.a, (float) jw8Var2.b, g4bVar.a, 0.0f));
            jw8 jw8Var3 = this.g;
            float a2 = cff.a((float) jw8Var3.a, (float) jw8Var3.b, 0.0f, g4bVar.b);
            jw8 jw8Var4 = this.g;
            float max2 = Math.max(max, Math.max(a2, cff.a((float) jw8Var4.a, (float) jw8Var4.b, g4bVar.a, g4bVar.b))) / 0.84f;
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
            jw8 jw8Var5 = this.g;
            jw8 jw8Var6 = new jw8(jw8Var5.a, jw8Var5.b, 1.0d);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(new ux1(this, jw8Var6, v21Var, max2));
            this.x.addListener(new h16(this, jw8Var6, max2, v21Var, z, hq9Var));
            this.x.setDuration(450L);
            this.x.setInterpolator(i83.h);
            this.x.start();
            if (z) {
                uy0.h.a();
            }
        }
    }

    public final void b(tg8 tg8Var) {
        nq9 nq9Var = this.a;
        int currentColor = nq9Var.getCurrentColor();
        float currentWeight = nq9Var.getCurrentWeight();
        v21 currentBrush = nq9Var.getCurrentBrush();
        tg8Var.c = currentColor;
        tg8Var.d = currentWeight;
        tg8Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        tg8Var.a = this.i;
        sc8 painting = nq9Var.getPainting();
        boolean z = this.f;
        g16 g16Var = new g16(this, tg8Var, (byte) 0);
        boolean z2 = false;
        if (painting.L == null) {
            painting.f.f(new ka7(painting, tg8Var, z, z2, g16Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        jw8[] jw8VarArr = this.m;
        if (i <= 2) {
            jw8[] jw8VarArr2 = new jw8[i];
            System.arraycopy(jw8VarArr, 0, jw8VarArr2, 0, i);
            b(new tg8(jw8VarArr2));
            return;
        }
        Vector vector = new Vector();
        jw8 jw8Var = jw8VarArr[0];
        jw8 jw8Var2 = jw8VarArr[1];
        jw8 jw8Var3 = jw8VarArr[2];
        if (jw8Var3 == null || jw8Var2 == null || jw8Var == null) {
            return;
        }
        jw8 b = jw8Var2.b(jw8Var);
        jw8 b2 = jw8Var3.b(jw8Var2);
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
            double d5 = (b2.a * d2) + (jw8Var2.a * 2.0d * d4 * d) + (b.a * d3);
            double d6 = (b2.b * d2) + (jw8Var2.b * 2.0d * d4 * d) + (b.b * d3);
            double U1 = ((((b2.c * d2) + ((jw8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * cm.U1(f, 1.0f, dff.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
            jw8 jw8Var4 = new jw8(d5, d6, U1);
            if (this.c) {
                jw8Var4.d = true;
                this.c = false;
            }
            vector.add(jw8Var4);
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
        jw8[] jw8VarArr3 = new jw8[vector.size()];
        vector.toArray(jw8VarArr3);
        b(new tg8(jw8VarArr3));
        System.arraycopy(jw8VarArr, 1, jw8VarArr, 0, 2);
        if (z) {
            this.n = 0;
        } else {
            this.n = 2;
        }
    }
}
