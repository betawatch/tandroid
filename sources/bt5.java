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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class bt5 {
    public static final q53 B = new q53(0.0d, 0.5d, 0.0d, 1.0d);
    public h11 A;
    public final if9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public kl8 g;
    public kl8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final uha s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final kl8[] m = new kl8[3];
    public final float[] u = new float[2];
    public final ys5 y = new ys5(this, (byte) 1);

    /* JADX WARN: Type inference failed for: r3v6, types: [rha] */
    public bt5(if9 if9Var) {
        final byte b = 1;
        this.a = if9Var;
        Context context = if9Var.getContext();
        dl3 dl3Var = new dl3(this, (byte) 19);
        final uha uhaVar = new uha();
        uhaVar.b = new ArrayList();
        uhaVar.c = new ArrayList();
        uhaVar.i = null;
        final byte b2 = 0;
        uhaVar.j = new AtomicBoolean(false);
        uhaVar.k = new AtomicBoolean(false);
        uhaVar.l = new Runnable() { // from class: rha
            /* JADX WARN: Removed duplicated region for block: B:133:0x042c  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                qha qhaVar;
                int e;
                double d;
                long j;
                ArrayList arrayList;
                String string;
                String[] split;
                int i;
                switch (b2) {
                    case 0:
                        uha uhaVar2 = uhaVar;
                        if (uhaVar2.j.get()) {
                            return;
                        }
                        uhaVar2.k.set(false);
                        uhaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (uhaVar2) {
                            if (uhaVar2.b.size() < 8) {
                                uhaVar2.j.set(false);
                            } else {
                                ArrayList f = uha.f(uhaVar2.b);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add((sha) f.get(0));
                                double d2 = 0.0d;
                                for (int i2 = 1; i2 < f.size(); i2++) {
                                    sha shaVar = (sha) f.get(i2 - 1);
                                    sha shaVar2 = (sha) f.get(i2);
                                    shaVar.getClass();
                                    d2 += shaVar.a(shaVar2.a, shaVar2.b);
                                }
                                double d3 = d2 / 47.0d;
                                int i3 = 1;
                                double d4 = 0.0d;
                                while (i3 < f.size()) {
                                    int i4 = i3 - 1;
                                    sha shaVar3 = (sha) f.get(i4);
                                    sha shaVar4 = (sha) f.get(i3);
                                    shaVar3.getClass();
                                    ArrayList arrayList3 = arrayList2;
                                    double a = shaVar3.a(shaVar4.a, shaVar4.b);
                                    double d5 = d4 + a;
                                    if (d5 >= d3) {
                                        double d6 = (d3 - d4) / a;
                                        j = currentTimeMillis;
                                        sha shaVar5 = new sha(((((sha) f.get(i3)).a - ((sha) f.get(i4)).a) * d6) + ((sha) f.get(i4)).a, ((((sha) f.get(i3)).b - ((sha) f.get(i4)).b) * d6) + ((sha) f.get(i4)).b);
                                        arrayList = arrayList3;
                                        arrayList.add(shaVar5);
                                        f.add(i3, shaVar5);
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
                                    arrayList4.add((sha) m00.g(1, f));
                                }
                                ArrayList f2 = uha.f(arrayList4);
                                sha b3 = uha.b(f2);
                                double atan2 = Math.atan2(b3.b - ((sha) f2.get(0)).b, b3.a - ((sha) f2.get(0)).a);
                                sha b4 = uha.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i5 = 0;
                                while (i5 < f2.size()) {
                                    sha shaVar6 = (sha) f2.get(i5);
                                    double d7 = shaVar6.a;
                                    double d8 = b4.a;
                                    double d9 = d7 - d8;
                                    double d10 = sin;
                                    double d11 = shaVar6.b;
                                    double d12 = b4.b;
                                    double d13 = d11 - d12;
                                    shaVar6.b = (d13 * cos) + (d9 * d10) + d12;
                                    shaVar6.a = ((d9 * cos) - (d13 * d10)) + d8;
                                    i5++;
                                    sin = d10;
                                }
                                sha b5 = uha.b(f2);
                                double d14 = -b5.a;
                                double d15 = -b5.b;
                                for (int i6 = 0; i6 < f2.size(); i6++) {
                                    sha shaVar7 = (sha) f2.get(i6);
                                    shaVar7.a += d14;
                                    shaVar7.b += d15;
                                }
                                s26 a2 = uha.a(f2);
                                double d16 = a2.d - a2.b;
                                double d17 = a2.e - a2.c;
                                for (int i7 = 0; i7 < f2.size(); i7++) {
                                    sha shaVar8 = (sha) f2.get(i7);
                                    shaVar8.a = (250.0d / d16) * shaVar8.a;
                                    shaVar8.b = (250.0d / d17) * shaVar8.b;
                                }
                                sha b6 = uha.b(f2);
                                double d18 = Double.MAX_VALUE;
                                int i8 = -1;
                                int i9 = -1;
                                for (int i10 = 0; i10 < uhaVar2.c.size(); i10++) {
                                    ArrayList arrayList5 = ((tha) uhaVar2.c.get(i10)).b;
                                    double d19 = -0.37081471193057003d;
                                    double d20 = uha.d(f2, b6, arrayList5, -0.37081471193057003d);
                                    double d21 = d18;
                                    double d22 = -1.5707963267948966d;
                                    double d23 = 1.5707963267948966d;
                                    double d24 = 0.37081471193057003d;
                                    double d25 = uha.d(f2, b6, arrayList5, 0.37081471193057003d);
                                    while (Math.abs(d23 - d22) > 0.06981317007977318d) {
                                        if (d20 < d25) {
                                            double d26 = (0.3819660112501051d * d24) + (0.6180339887498949d * d22);
                                            double d27 = uha.d(f2, b6, arrayList5, d26);
                                            d = d19;
                                            d19 = d26;
                                            d25 = d20;
                                            d20 = d27;
                                            d23 = d24;
                                        } else {
                                            double d28 = (0.6180339887498949d * d23) + (0.3819660112501051d * d19);
                                            double d29 = uha.d(f2, b6, arrayList5, d28);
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
                                        i8 = ((tha) uhaVar2.c.get(i10)).a;
                                        d18 = min;
                                        i9 = i10;
                                    } else {
                                        d18 = d21;
                                    }
                                }
                                int i11 = 1.0d - (d18 / uha.n) < 0.8d ? -1 : i8;
                                if (i11 >= 0 && i11 < g11.c.size() && arrayList4.size() >= 1) {
                                    qha qhaVar2 = new qha(g11.o(i11));
                                    if (i11 == 4) {
                                        int e2 = uha.e(0, arrayList4);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            sha shaVar9 = (sha) arrayList4.get(e2);
                                            sha shaVar10 = (sha) arrayList4.get(e2 / 2);
                                            sha shaVar11 = (sha) arrayList4.get(0);
                                            qhaVar2.b = (float) shaVar9.a;
                                            qhaVar2.c = (float) shaVar9.b;
                                            qhaVar2.i = (float) shaVar10.a;
                                            qhaVar2.j = (float) shaVar10.b;
                                            qhaVar2.d = (float) shaVar11.a;
                                            qhaVar2.e = (float) shaVar11.b;
                                            qhaVar2.k = 16.0f;
                                        }
                                    } else {
                                        sha b7 = uha.b(arrayList4);
                                        qhaVar2.b = (float) b7.a;
                                        qhaVar2.c = (float) b7.b;
                                        s26 a3 = uha.a(arrayList4);
                                        qhaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        qhaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i11 == 2 && (e = uha.e(1, arrayList4)) > 0) {
                                            sha shaVar12 = (sha) arrayList4.get(e);
                                            qhaVar2.h = (float) Math.atan2(shaVar12.b - qhaVar2.c, shaVar12.a - qhaVar2.b);
                                        }
                                    }
                                    qhaVar = qhaVar2;
                                    if (r11.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(qhaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(qhaVar != null ? " (template#" + i9 + " shape#" + i11 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    gl.d3(new b76(uhaVar2, qhaVar, i9, f2));
                                    uhaVar2.j.set(false);
                                }
                                qhaVar = null;
                                if (r11.a) {
                                }
                                gl.d3(new b76(uhaVar2, qhaVar, i9, f2));
                                uhaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        uha uhaVar3 = uhaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                tha thaVar = new tha();
                                thaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (uhaVar3.h && (string = uhaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size = uhaVar3.c.size();
                                        for (i = 0; i < split.length; i++) {
                                            tha thaVar2 = new tha();
                                            String[] split2 = split[i].split(",");
                                            if (split2.length > 1) {
                                                thaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i12 = 1; i12 < split2.length; i12 += 2) {
                                                    thaVar2.b.add(new sha(Double.parseDouble(split2[i12]), Double.parseDouble(split2[i12 + 1])));
                                                }
                                                thaVar2.c = uhaVar3.g.getInt("score" + (size + i), 0);
                                                uhaVar3.c.add(thaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i13 = 0; i13 < read; i13++) {
                                    thaVar.b.add(new sha((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                thaVar.c = uhaVar3.g.getInt("score" + uhaVar3.c.size(), 0);
                                uhaVar3.c.add(thaVar);
                            }
                            if (uhaVar3.h) {
                                split = string.split("\\|");
                                int size2 = uhaVar3.c.size();
                                while (i < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            ae4.g(e3, true);
                            return;
                        }
                }
            }
        };
        uhaVar.f = context;
        uhaVar.e = dl3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        uhaVar.g = sharedPreferences;
        uhaVar.h = sharedPreferences.getBoolean("learning", false);
        uhaVar.a = sharedPreferences.getInt("scoreall", 0);
        uha.m.postRunnable(new Runnable() { // from class: rha
            /* JADX WARN: Removed duplicated region for block: B:133:0x042c  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                qha qhaVar;
                int e;
                double d;
                long j;
                ArrayList arrayList;
                String string;
                String[] split;
                int i;
                switch (b) {
                    case 0:
                        uha uhaVar2 = uhaVar;
                        if (uhaVar2.j.get()) {
                            return;
                        }
                        uhaVar2.k.set(false);
                        uhaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (uhaVar2) {
                            if (uhaVar2.b.size() < 8) {
                                uhaVar2.j.set(false);
                            } else {
                                ArrayList f = uha.f(uhaVar2.b);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add((sha) f.get(0));
                                double d2 = 0.0d;
                                for (int i2 = 1; i2 < f.size(); i2++) {
                                    sha shaVar = (sha) f.get(i2 - 1);
                                    sha shaVar2 = (sha) f.get(i2);
                                    shaVar.getClass();
                                    d2 += shaVar.a(shaVar2.a, shaVar2.b);
                                }
                                double d3 = d2 / 47.0d;
                                int i3 = 1;
                                double d4 = 0.0d;
                                while (i3 < f.size()) {
                                    int i4 = i3 - 1;
                                    sha shaVar3 = (sha) f.get(i4);
                                    sha shaVar4 = (sha) f.get(i3);
                                    shaVar3.getClass();
                                    ArrayList arrayList3 = arrayList2;
                                    double a = shaVar3.a(shaVar4.a, shaVar4.b);
                                    double d5 = d4 + a;
                                    if (d5 >= d3) {
                                        double d6 = (d3 - d4) / a;
                                        j = currentTimeMillis;
                                        sha shaVar5 = new sha(((((sha) f.get(i3)).a - ((sha) f.get(i4)).a) * d6) + ((sha) f.get(i4)).a, ((((sha) f.get(i3)).b - ((sha) f.get(i4)).b) * d6) + ((sha) f.get(i4)).b);
                                        arrayList = arrayList3;
                                        arrayList.add(shaVar5);
                                        f.add(i3, shaVar5);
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
                                    arrayList4.add((sha) m00.g(1, f));
                                }
                                ArrayList f2 = uha.f(arrayList4);
                                sha b3 = uha.b(f2);
                                double atan2 = Math.atan2(b3.b - ((sha) f2.get(0)).b, b3.a - ((sha) f2.get(0)).a);
                                sha b4 = uha.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i5 = 0;
                                while (i5 < f2.size()) {
                                    sha shaVar6 = (sha) f2.get(i5);
                                    double d7 = shaVar6.a;
                                    double d8 = b4.a;
                                    double d9 = d7 - d8;
                                    double d10 = sin;
                                    double d11 = shaVar6.b;
                                    double d12 = b4.b;
                                    double d13 = d11 - d12;
                                    shaVar6.b = (d13 * cos) + (d9 * d10) + d12;
                                    shaVar6.a = ((d9 * cos) - (d13 * d10)) + d8;
                                    i5++;
                                    sin = d10;
                                }
                                sha b5 = uha.b(f2);
                                double d14 = -b5.a;
                                double d15 = -b5.b;
                                for (int i6 = 0; i6 < f2.size(); i6++) {
                                    sha shaVar7 = (sha) f2.get(i6);
                                    shaVar7.a += d14;
                                    shaVar7.b += d15;
                                }
                                s26 a2 = uha.a(f2);
                                double d16 = a2.d - a2.b;
                                double d17 = a2.e - a2.c;
                                for (int i7 = 0; i7 < f2.size(); i7++) {
                                    sha shaVar8 = (sha) f2.get(i7);
                                    shaVar8.a = (250.0d / d16) * shaVar8.a;
                                    shaVar8.b = (250.0d / d17) * shaVar8.b;
                                }
                                sha b6 = uha.b(f2);
                                double d18 = Double.MAX_VALUE;
                                int i8 = -1;
                                int i9 = -1;
                                for (int i10 = 0; i10 < uhaVar2.c.size(); i10++) {
                                    ArrayList arrayList5 = ((tha) uhaVar2.c.get(i10)).b;
                                    double d19 = -0.37081471193057003d;
                                    double d20 = uha.d(f2, b6, arrayList5, -0.37081471193057003d);
                                    double d21 = d18;
                                    double d22 = -1.5707963267948966d;
                                    double d23 = 1.5707963267948966d;
                                    double d24 = 0.37081471193057003d;
                                    double d25 = uha.d(f2, b6, arrayList5, 0.37081471193057003d);
                                    while (Math.abs(d23 - d22) > 0.06981317007977318d) {
                                        if (d20 < d25) {
                                            double d26 = (0.3819660112501051d * d24) + (0.6180339887498949d * d22);
                                            double d27 = uha.d(f2, b6, arrayList5, d26);
                                            d = d19;
                                            d19 = d26;
                                            d25 = d20;
                                            d20 = d27;
                                            d23 = d24;
                                        } else {
                                            double d28 = (0.6180339887498949d * d23) + (0.3819660112501051d * d19);
                                            double d29 = uha.d(f2, b6, arrayList5, d28);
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
                                        i8 = ((tha) uhaVar2.c.get(i10)).a;
                                        d18 = min;
                                        i9 = i10;
                                    } else {
                                        d18 = d21;
                                    }
                                }
                                int i11 = 1.0d - (d18 / uha.n) < 0.8d ? -1 : i8;
                                if (i11 >= 0 && i11 < g11.c.size() && arrayList4.size() >= 1) {
                                    qha qhaVar2 = new qha(g11.o(i11));
                                    if (i11 == 4) {
                                        int e2 = uha.e(0, arrayList4);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            sha shaVar9 = (sha) arrayList4.get(e2);
                                            sha shaVar10 = (sha) arrayList4.get(e2 / 2);
                                            sha shaVar11 = (sha) arrayList4.get(0);
                                            qhaVar2.b = (float) shaVar9.a;
                                            qhaVar2.c = (float) shaVar9.b;
                                            qhaVar2.i = (float) shaVar10.a;
                                            qhaVar2.j = (float) shaVar10.b;
                                            qhaVar2.d = (float) shaVar11.a;
                                            qhaVar2.e = (float) shaVar11.b;
                                            qhaVar2.k = 16.0f;
                                        }
                                    } else {
                                        sha b7 = uha.b(arrayList4);
                                        qhaVar2.b = (float) b7.a;
                                        qhaVar2.c = (float) b7.b;
                                        s26 a3 = uha.a(arrayList4);
                                        qhaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        qhaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i11 == 2 && (e = uha.e(1, arrayList4)) > 0) {
                                            sha shaVar12 = (sha) arrayList4.get(e);
                                            qhaVar2.h = (float) Math.atan2(shaVar12.b - qhaVar2.c, shaVar12.a - qhaVar2.b);
                                        }
                                    }
                                    qhaVar = qhaVar2;
                                    if (r11.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(qhaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(qhaVar != null ? " (template#" + i9 + " shape#" + i11 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    gl.d3(new b76(uhaVar2, qhaVar, i9, f2));
                                    uhaVar2.j.set(false);
                                }
                                qhaVar = null;
                                if (r11.a) {
                                }
                                gl.d3(new b76(uhaVar2, qhaVar, i9, f2));
                                uhaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        uha uhaVar3 = uhaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                tha thaVar = new tha();
                                thaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (uhaVar3.h && (string = uhaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size2 = uhaVar3.c.size();
                                        for (i = 0; i < split.length; i++) {
                                            tha thaVar2 = new tha();
                                            String[] split2 = split[i].split(",");
                                            if (split2.length > 1) {
                                                thaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i12 = 1; i12 < split2.length; i12 += 2) {
                                                    thaVar2.b.add(new sha(Double.parseDouble(split2[i12]), Double.parseDouble(split2[i12 + 1])));
                                                }
                                                thaVar2.c = uhaVar3.g.getInt("score" + (size2 + i), 0);
                                                uhaVar3.c.add(thaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i13 = 0; i13 < read; i13++) {
                                    thaVar.b.add(new sha((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                thaVar.c = uhaVar3.g.getInt("score" + uhaVar3.c.size(), 0);
                                uhaVar3.c.add(thaVar);
                            }
                            if (uhaVar3.h) {
                                split = string.split("\\|");
                                int size22 = uhaVar3.c.size();
                                while (i < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            ae4.g(e3, true);
                            return;
                        }
                }
            }
        });
        this.s = uhaVar;
    }

    public final void a(d11 d11Var, boolean z, cf9 cf9Var) {
        hf9 hf9Var;
        if (this.l) {
            if9 if9Var = this.a;
            if (if9Var.getPainting().G || this.g == null) {
                return;
            }
            h11 currentBrush = d11Var == null ? if9Var.getCurrentBrush() : d11Var;
            if ((currentBrush instanceof c11) || (currentBrush instanceof e11)) {
                currentBrush = new f11();
            }
            h11 h11Var = currentBrush;
            this.l = false;
            if (h11Var instanceof d11) {
                if9Var.getPainting().E = false;
            }
            v18 painting = if9Var.getPainting();
            painting.f.f(new s18(painting, (byte) 1));
            this.n = 0;
            this.o = 0;
            this.j = false;
            this.b = false;
            if (z && (hf9Var = if9Var.a) != null) {
                hf9Var.w();
            }
            pra praVar = if9Var.getPainting().g;
            kl8 kl8Var = this.g;
            float a = zye.a((float) kl8Var.a, (float) kl8Var.b, 0.0f, 0.0f);
            kl8 kl8Var2 = this.g;
            float max = Math.max(a, zye.a((float) kl8Var2.a, (float) kl8Var2.b, praVar.a, 0.0f));
            kl8 kl8Var3 = this.g;
            float a2 = zye.a((float) kl8Var3.a, (float) kl8Var3.b, 0.0f, praVar.b);
            kl8 kl8Var4 = this.g;
            float max2 = Math.max(max, Math.max(a2, zye.a((float) kl8Var4.a, (float) kl8Var4.b, praVar.a, praVar.b))) / 0.84f;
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
            kl8 kl8Var5 = this.g;
            kl8 kl8Var6 = new kl8(kl8Var5.a, kl8Var5.b, 1.0d);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(new gw1(this, kl8Var6, h11Var, max2));
            this.x.addListener(new at5(this, kl8Var6, max2, h11Var, z, cf9Var));
            this.x.setDuration(450L);
            this.x.setInterpolator(q53.h);
            this.x.start();
            if (z) {
                jx0.h.a();
            }
        }
    }

    public final void b(r58 r58Var) {
        if9 if9Var = this.a;
        int currentColor = if9Var.getCurrentColor();
        float currentWeight = if9Var.getCurrentWeight();
        h11 currentBrush = if9Var.getCurrentBrush();
        r58Var.c = currentColor;
        r58Var.d = currentWeight;
        r58Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        r58Var.a = this.i;
        v18 painting = if9Var.getPainting();
        boolean z = this.f;
        zs5 zs5Var = new zs5(this, r58Var, (byte) 0);
        boolean z2 = false;
        if (painting.L == null) {
            painting.f.f(new q17(painting, r58Var, z, z2, zs5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        kl8[] kl8VarArr = this.m;
        if (i <= 2) {
            kl8[] kl8VarArr2 = new kl8[i];
            System.arraycopy(kl8VarArr, 0, kl8VarArr2, 0, i);
            b(new r58(kl8VarArr2));
            return;
        }
        Vector vector = new Vector();
        kl8 kl8Var = kl8VarArr[0];
        kl8 kl8Var2 = kl8VarArr[1];
        kl8 kl8Var3 = kl8VarArr[2];
        if (kl8Var3 == null || kl8Var2 == null || kl8Var == null) {
            return;
        }
        kl8 b = kl8Var2.b(kl8Var);
        kl8 b2 = kl8Var3.b(kl8Var2);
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
            double d5 = (b2.a * d2) + (kl8Var2.a * 2.0d * d4 * d) + (b.a * d3);
            double d6 = (b2.b * d2) + (kl8Var2.b * 2.0d * d4 * d) + (b.b * d3);
            double S1 = ((((b2.c * d2) + ((kl8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * gl.S1(f, 1.0f, aze.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
            kl8 kl8Var4 = new kl8(d5, d6, S1);
            if (this.c) {
                kl8Var4.d = true;
                this.c = false;
            }
            vector.add(kl8Var4);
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
        kl8[] kl8VarArr3 = new kl8[vector.size()];
        vector.toArray(kl8VarArr3);
        b(new r58(kl8VarArr3));
        System.arraycopy(kl8VarArr, 1, kl8VarArr, 0, 2);
        if (z) {
            this.n = 0;
        } else {
            this.n = 2;
        }
    }
}
