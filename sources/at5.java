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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class at5 {
    public static final q53 B = new q53(0.0d, 0.5d, 0.0d, 1.0d);
    public h11 A;
    public final jf9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public ll8 g;
    public ll8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final vha s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final ll8[] m = new ll8[3];
    public final float[] u = new float[2];
    public final xs5 y = new xs5(this, (byte) 1);

    /* JADX WARN: Type inference failed for: r3v6, types: [sha] */
    public at5(jf9 jf9Var) {
        final byte b = 1;
        this.a = jf9Var;
        Context context = jf9Var.getContext();
        dl3 dl3Var = new dl3(this, (byte) 19);
        final vha vhaVar = new vha();
        vhaVar.b = new ArrayList();
        vhaVar.c = new ArrayList();
        vhaVar.i = null;
        final byte b2 = 0;
        vhaVar.j = new AtomicBoolean(false);
        vhaVar.k = new AtomicBoolean(false);
        vhaVar.l = new Runnable() { // from class: sha
            /* JADX WARN: Removed duplicated region for block: B:133:0x042c  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                rha rhaVar;
                int e;
                double d;
                long j;
                ArrayList arrayList;
                String string;
                String[] split;
                int i;
                switch (b2) {
                    case 0:
                        vha vhaVar2 = vhaVar;
                        if (vhaVar2.j.get()) {
                            return;
                        }
                        vhaVar2.k.set(false);
                        vhaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (vhaVar2) {
                            if (vhaVar2.b.size() < 8) {
                                vhaVar2.j.set(false);
                            } else {
                                ArrayList f = vha.f(vhaVar2.b);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add((tha) f.get(0));
                                double d2 = 0.0d;
                                for (int i2 = 1; i2 < f.size(); i2++) {
                                    tha thaVar = (tha) f.get(i2 - 1);
                                    tha thaVar2 = (tha) f.get(i2);
                                    thaVar.getClass();
                                    d2 += thaVar.a(thaVar2.a, thaVar2.b);
                                }
                                double d3 = d2 / 47.0d;
                                int i3 = 1;
                                double d4 = 0.0d;
                                while (i3 < f.size()) {
                                    int i4 = i3 - 1;
                                    tha thaVar3 = (tha) f.get(i4);
                                    tha thaVar4 = (tha) f.get(i3);
                                    thaVar3.getClass();
                                    ArrayList arrayList3 = arrayList2;
                                    double a = thaVar3.a(thaVar4.a, thaVar4.b);
                                    double d5 = d4 + a;
                                    if (d5 >= d3) {
                                        double d6 = (d3 - d4) / a;
                                        j = currentTimeMillis;
                                        tha thaVar5 = new tha(((((tha) f.get(i3)).a - ((tha) f.get(i4)).a) * d6) + ((tha) f.get(i4)).a, ((((tha) f.get(i3)).b - ((tha) f.get(i4)).b) * d6) + ((tha) f.get(i4)).b);
                                        arrayList = arrayList3;
                                        arrayList.add(thaVar5);
                                        f.add(i3, thaVar5);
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
                                    arrayList4.add((tha) m00.g(1, f));
                                }
                                ArrayList f2 = vha.f(arrayList4);
                                tha b3 = vha.b(f2);
                                double atan2 = Math.atan2(b3.b - ((tha) f2.get(0)).b, b3.a - ((tha) f2.get(0)).a);
                                tha b4 = vha.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i5 = 0;
                                while (i5 < f2.size()) {
                                    tha thaVar6 = (tha) f2.get(i5);
                                    double d7 = thaVar6.a;
                                    double d8 = b4.a;
                                    double d9 = d7 - d8;
                                    double d10 = sin;
                                    double d11 = thaVar6.b;
                                    double d12 = b4.b;
                                    double d13 = d11 - d12;
                                    thaVar6.b = (d13 * cos) + (d9 * d10) + d12;
                                    thaVar6.a = ((d9 * cos) - (d13 * d10)) + d8;
                                    i5++;
                                    sin = d10;
                                }
                                tha b5 = vha.b(f2);
                                double d14 = -b5.a;
                                double d15 = -b5.b;
                                for (int i6 = 0; i6 < f2.size(); i6++) {
                                    tha thaVar7 = (tha) f2.get(i6);
                                    thaVar7.a += d14;
                                    thaVar7.b += d15;
                                }
                                r26 a2 = vha.a(f2);
                                double d16 = a2.d - a2.b;
                                double d17 = a2.e - a2.c;
                                for (int i7 = 0; i7 < f2.size(); i7++) {
                                    tha thaVar8 = (tha) f2.get(i7);
                                    thaVar8.a = (250.0d / d16) * thaVar8.a;
                                    thaVar8.b = (250.0d / d17) * thaVar8.b;
                                }
                                tha b6 = vha.b(f2);
                                double d18 = Double.MAX_VALUE;
                                int i8 = -1;
                                int i9 = -1;
                                for (int i10 = 0; i10 < vhaVar2.c.size(); i10++) {
                                    ArrayList arrayList5 = ((uha) vhaVar2.c.get(i10)).b;
                                    double d19 = -0.37081471193057003d;
                                    double d20 = vha.d(f2, b6, arrayList5, -0.37081471193057003d);
                                    double d21 = d18;
                                    double d22 = -1.5707963267948966d;
                                    double d23 = 1.5707963267948966d;
                                    double d24 = 0.37081471193057003d;
                                    double d25 = vha.d(f2, b6, arrayList5, 0.37081471193057003d);
                                    while (Math.abs(d23 - d22) > 0.06981317007977318d) {
                                        if (d20 < d25) {
                                            double d26 = (0.3819660112501051d * d24) + (0.6180339887498949d * d22);
                                            double d27 = vha.d(f2, b6, arrayList5, d26);
                                            d = d19;
                                            d19 = d26;
                                            d25 = d20;
                                            d20 = d27;
                                            d23 = d24;
                                        } else {
                                            double d28 = (0.6180339887498949d * d23) + (0.3819660112501051d * d19);
                                            double d29 = vha.d(f2, b6, arrayList5, d28);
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
                                        i8 = ((uha) vhaVar2.c.get(i10)).a;
                                        d18 = min;
                                        i9 = i10;
                                    } else {
                                        d18 = d21;
                                    }
                                }
                                int i11 = 1.0d - (d18 / vha.n) < 0.8d ? -1 : i8;
                                if (i11 >= 0 && i11 < g11.c.size() && arrayList4.size() >= 1) {
                                    rha rhaVar2 = new rha(g11.o(i11));
                                    if (i11 == 4) {
                                        int e2 = vha.e(0, arrayList4);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            tha thaVar9 = (tha) arrayList4.get(e2);
                                            tha thaVar10 = (tha) arrayList4.get(e2 / 2);
                                            tha thaVar11 = (tha) arrayList4.get(0);
                                            rhaVar2.b = (float) thaVar9.a;
                                            rhaVar2.c = (float) thaVar9.b;
                                            rhaVar2.i = (float) thaVar10.a;
                                            rhaVar2.j = (float) thaVar10.b;
                                            rhaVar2.d = (float) thaVar11.a;
                                            rhaVar2.e = (float) thaVar11.b;
                                            rhaVar2.k = 16.0f;
                                        }
                                    } else {
                                        tha b7 = vha.b(arrayList4);
                                        rhaVar2.b = (float) b7.a;
                                        rhaVar2.c = (float) b7.b;
                                        r26 a3 = vha.a(arrayList4);
                                        rhaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        rhaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i11 == 2 && (e = vha.e(1, arrayList4)) > 0) {
                                            tha thaVar12 = (tha) arrayList4.get(e);
                                            rhaVar2.h = (float) Math.atan2(thaVar12.b - rhaVar2.c, thaVar12.a - rhaVar2.b);
                                        }
                                    }
                                    rhaVar = rhaVar2;
                                    if (r11.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(rhaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(rhaVar != null ? " (template#" + i9 + " shape#" + i11 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    gl.d3(new a76(vhaVar2, rhaVar, i9, f2));
                                    vhaVar2.j.set(false);
                                }
                                rhaVar = null;
                                if (r11.a) {
                                }
                                gl.d3(new a76(vhaVar2, rhaVar, i9, f2));
                                vhaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        vha vhaVar3 = vhaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                uha uhaVar = new uha();
                                uhaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (vhaVar3.h && (string = vhaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size = vhaVar3.c.size();
                                        for (i = 0; i < split.length; i++) {
                                            uha uhaVar2 = new uha();
                                            String[] split2 = split[i].split(",");
                                            if (split2.length > 1) {
                                                uhaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i12 = 1; i12 < split2.length; i12 += 2) {
                                                    uhaVar2.b.add(new tha(Double.parseDouble(split2[i12]), Double.parseDouble(split2[i12 + 1])));
                                                }
                                                uhaVar2.c = vhaVar3.g.getInt("score" + (size + i), 0);
                                                vhaVar3.c.add(uhaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i13 = 0; i13 < read; i13++) {
                                    uhaVar.b.add(new tha((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                uhaVar.c = vhaVar3.g.getInt("score" + vhaVar3.c.size(), 0);
                                vhaVar3.c.add(uhaVar);
                            }
                            if (vhaVar3.h) {
                                split = string.split("\\|");
                                int size2 = vhaVar3.c.size();
                                while (i < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            zd4.g(e3, true);
                            return;
                        }
                }
            }
        };
        vhaVar.f = context;
        vhaVar.e = dl3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        vhaVar.g = sharedPreferences;
        vhaVar.h = sharedPreferences.getBoolean("learning", false);
        vhaVar.a = sharedPreferences.getInt("scoreall", 0);
        vha.m.postRunnable(new Runnable() { // from class: sha
            /* JADX WARN: Removed duplicated region for block: B:133:0x042c  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                rha rhaVar;
                int e;
                double d;
                long j;
                ArrayList arrayList;
                String string;
                String[] split;
                int i;
                switch (b) {
                    case 0:
                        vha vhaVar2 = vhaVar;
                        if (vhaVar2.j.get()) {
                            return;
                        }
                        vhaVar2.k.set(false);
                        vhaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (vhaVar2) {
                            if (vhaVar2.b.size() < 8) {
                                vhaVar2.j.set(false);
                            } else {
                                ArrayList f = vha.f(vhaVar2.b);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add((tha) f.get(0));
                                double d2 = 0.0d;
                                for (int i2 = 1; i2 < f.size(); i2++) {
                                    tha thaVar = (tha) f.get(i2 - 1);
                                    tha thaVar2 = (tha) f.get(i2);
                                    thaVar.getClass();
                                    d2 += thaVar.a(thaVar2.a, thaVar2.b);
                                }
                                double d3 = d2 / 47.0d;
                                int i3 = 1;
                                double d4 = 0.0d;
                                while (i3 < f.size()) {
                                    int i4 = i3 - 1;
                                    tha thaVar3 = (tha) f.get(i4);
                                    tha thaVar4 = (tha) f.get(i3);
                                    thaVar3.getClass();
                                    ArrayList arrayList3 = arrayList2;
                                    double a = thaVar3.a(thaVar4.a, thaVar4.b);
                                    double d5 = d4 + a;
                                    if (d5 >= d3) {
                                        double d6 = (d3 - d4) / a;
                                        j = currentTimeMillis;
                                        tha thaVar5 = new tha(((((tha) f.get(i3)).a - ((tha) f.get(i4)).a) * d6) + ((tha) f.get(i4)).a, ((((tha) f.get(i3)).b - ((tha) f.get(i4)).b) * d6) + ((tha) f.get(i4)).b);
                                        arrayList = arrayList3;
                                        arrayList.add(thaVar5);
                                        f.add(i3, thaVar5);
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
                                    arrayList4.add((tha) m00.g(1, f));
                                }
                                ArrayList f2 = vha.f(arrayList4);
                                tha b3 = vha.b(f2);
                                double atan2 = Math.atan2(b3.b - ((tha) f2.get(0)).b, b3.a - ((tha) f2.get(0)).a);
                                tha b4 = vha.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i5 = 0;
                                while (i5 < f2.size()) {
                                    tha thaVar6 = (tha) f2.get(i5);
                                    double d7 = thaVar6.a;
                                    double d8 = b4.a;
                                    double d9 = d7 - d8;
                                    double d10 = sin;
                                    double d11 = thaVar6.b;
                                    double d12 = b4.b;
                                    double d13 = d11 - d12;
                                    thaVar6.b = (d13 * cos) + (d9 * d10) + d12;
                                    thaVar6.a = ((d9 * cos) - (d13 * d10)) + d8;
                                    i5++;
                                    sin = d10;
                                }
                                tha b5 = vha.b(f2);
                                double d14 = -b5.a;
                                double d15 = -b5.b;
                                for (int i6 = 0; i6 < f2.size(); i6++) {
                                    tha thaVar7 = (tha) f2.get(i6);
                                    thaVar7.a += d14;
                                    thaVar7.b += d15;
                                }
                                r26 a2 = vha.a(f2);
                                double d16 = a2.d - a2.b;
                                double d17 = a2.e - a2.c;
                                for (int i7 = 0; i7 < f2.size(); i7++) {
                                    tha thaVar8 = (tha) f2.get(i7);
                                    thaVar8.a = (250.0d / d16) * thaVar8.a;
                                    thaVar8.b = (250.0d / d17) * thaVar8.b;
                                }
                                tha b6 = vha.b(f2);
                                double d18 = Double.MAX_VALUE;
                                int i8 = -1;
                                int i9 = -1;
                                for (int i10 = 0; i10 < vhaVar2.c.size(); i10++) {
                                    ArrayList arrayList5 = ((uha) vhaVar2.c.get(i10)).b;
                                    double d19 = -0.37081471193057003d;
                                    double d20 = vha.d(f2, b6, arrayList5, -0.37081471193057003d);
                                    double d21 = d18;
                                    double d22 = -1.5707963267948966d;
                                    double d23 = 1.5707963267948966d;
                                    double d24 = 0.37081471193057003d;
                                    double d25 = vha.d(f2, b6, arrayList5, 0.37081471193057003d);
                                    while (Math.abs(d23 - d22) > 0.06981317007977318d) {
                                        if (d20 < d25) {
                                            double d26 = (0.3819660112501051d * d24) + (0.6180339887498949d * d22);
                                            double d27 = vha.d(f2, b6, arrayList5, d26);
                                            d = d19;
                                            d19 = d26;
                                            d25 = d20;
                                            d20 = d27;
                                            d23 = d24;
                                        } else {
                                            double d28 = (0.6180339887498949d * d23) + (0.3819660112501051d * d19);
                                            double d29 = vha.d(f2, b6, arrayList5, d28);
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
                                        i8 = ((uha) vhaVar2.c.get(i10)).a;
                                        d18 = min;
                                        i9 = i10;
                                    } else {
                                        d18 = d21;
                                    }
                                }
                                int i11 = 1.0d - (d18 / vha.n) < 0.8d ? -1 : i8;
                                if (i11 >= 0 && i11 < g11.c.size() && arrayList4.size() >= 1) {
                                    rha rhaVar2 = new rha(g11.o(i11));
                                    if (i11 == 4) {
                                        int e2 = vha.e(0, arrayList4);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            tha thaVar9 = (tha) arrayList4.get(e2);
                                            tha thaVar10 = (tha) arrayList4.get(e2 / 2);
                                            tha thaVar11 = (tha) arrayList4.get(0);
                                            rhaVar2.b = (float) thaVar9.a;
                                            rhaVar2.c = (float) thaVar9.b;
                                            rhaVar2.i = (float) thaVar10.a;
                                            rhaVar2.j = (float) thaVar10.b;
                                            rhaVar2.d = (float) thaVar11.a;
                                            rhaVar2.e = (float) thaVar11.b;
                                            rhaVar2.k = 16.0f;
                                        }
                                    } else {
                                        tha b7 = vha.b(arrayList4);
                                        rhaVar2.b = (float) b7.a;
                                        rhaVar2.c = (float) b7.b;
                                        r26 a3 = vha.a(arrayList4);
                                        rhaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        rhaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i11 == 2 && (e = vha.e(1, arrayList4)) > 0) {
                                            tha thaVar12 = (tha) arrayList4.get(e);
                                            rhaVar2.h = (float) Math.atan2(thaVar12.b - rhaVar2.c, thaVar12.a - rhaVar2.b);
                                        }
                                    }
                                    rhaVar = rhaVar2;
                                    if (r11.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(rhaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(rhaVar != null ? " (template#" + i9 + " shape#" + i11 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    gl.d3(new a76(vhaVar2, rhaVar, i9, f2));
                                    vhaVar2.j.set(false);
                                }
                                rhaVar = null;
                                if (r11.a) {
                                }
                                gl.d3(new a76(vhaVar2, rhaVar, i9, f2));
                                vhaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        vha vhaVar3 = vhaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                uha uhaVar = new uha();
                                uhaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (vhaVar3.h && (string = vhaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size2 = vhaVar3.c.size();
                                        for (i = 0; i < split.length; i++) {
                                            uha uhaVar2 = new uha();
                                            String[] split2 = split[i].split(",");
                                            if (split2.length > 1) {
                                                uhaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i12 = 1; i12 < split2.length; i12 += 2) {
                                                    uhaVar2.b.add(new tha(Double.parseDouble(split2[i12]), Double.parseDouble(split2[i12 + 1])));
                                                }
                                                uhaVar2.c = vhaVar3.g.getInt("score" + (size2 + i), 0);
                                                vhaVar3.c.add(uhaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i13 = 0; i13 < read; i13++) {
                                    uhaVar.b.add(new tha((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                uhaVar.c = vhaVar3.g.getInt("score" + vhaVar3.c.size(), 0);
                                vhaVar3.c.add(uhaVar);
                            }
                            if (vhaVar3.h) {
                                split = string.split("\\|");
                                int size22 = vhaVar3.c.size();
                                while (i < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            zd4.g(e3, true);
                            return;
                        }
                }
            }
        });
        this.s = vhaVar;
    }

    public final void a(d11 d11Var, boolean z, df9 df9Var) {
        if9 if9Var;
        if (this.l) {
            jf9 jf9Var = this.a;
            if (jf9Var.getPainting().G || this.g == null) {
                return;
            }
            h11 currentBrush = d11Var == null ? jf9Var.getCurrentBrush() : d11Var;
            if ((currentBrush instanceof c11) || (currentBrush instanceof e11)) {
                currentBrush = new f11();
            }
            h11 h11Var = currentBrush;
            this.l = false;
            if (h11Var instanceof d11) {
                jf9Var.getPainting().E = false;
            }
            w18 painting = jf9Var.getPainting();
            painting.f.f(new t18(painting, (byte) 1));
            this.n = 0;
            this.o = 0;
            this.j = false;
            this.b = false;
            if (z && (if9Var = jf9Var.a) != null) {
                if9Var.w();
            }
            qra qraVar = jf9Var.getPainting().g;
            ll8 ll8Var = this.g;
            float a = aze.a((float) ll8Var.a, (float) ll8Var.b, 0.0f, 0.0f);
            ll8 ll8Var2 = this.g;
            float max = Math.max(a, aze.a((float) ll8Var2.a, (float) ll8Var2.b, qraVar.a, 0.0f));
            ll8 ll8Var3 = this.g;
            float a2 = aze.a((float) ll8Var3.a, (float) ll8Var3.b, 0.0f, qraVar.b);
            ll8 ll8Var4 = this.g;
            float max2 = Math.max(max, Math.max(a2, aze.a((float) ll8Var4.a, (float) ll8Var4.b, qraVar.a, qraVar.b))) / 0.84f;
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
            ll8 ll8Var5 = this.g;
            ll8 ll8Var6 = new ll8(ll8Var5.a, ll8Var5.b, 1.0d);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(new gw1(this, ll8Var6, h11Var, max2));
            this.x.addListener(new zs5(this, ll8Var6, max2, h11Var, z, df9Var));
            this.x.setDuration(450L);
            this.x.setInterpolator(q53.h);
            this.x.start();
            if (z) {
                jx0.h.a();
            }
        }
    }

    public final void b(t58 t58Var) {
        jf9 jf9Var = this.a;
        int currentColor = jf9Var.getCurrentColor();
        float currentWeight = jf9Var.getCurrentWeight();
        h11 currentBrush = jf9Var.getCurrentBrush();
        t58Var.c = currentColor;
        t58Var.d = currentWeight;
        t58Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        t58Var.a = this.i;
        w18 painting = jf9Var.getPainting();
        boolean z = this.f;
        ys5 ys5Var = new ys5(this, t58Var, (byte) 0);
        boolean z2 = false;
        if (painting.L == null) {
            painting.f.f(new p17(painting, t58Var, z, z2, ys5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        ll8[] ll8VarArr = this.m;
        if (i <= 2) {
            ll8[] ll8VarArr2 = new ll8[i];
            System.arraycopy(ll8VarArr, 0, ll8VarArr2, 0, i);
            b(new t58(ll8VarArr2));
            return;
        }
        Vector vector = new Vector();
        ll8 ll8Var = ll8VarArr[0];
        ll8 ll8Var2 = ll8VarArr[1];
        ll8 ll8Var3 = ll8VarArr[2];
        if (ll8Var3 == null || ll8Var2 == null || ll8Var == null) {
            return;
        }
        ll8 b = ll8Var2.b(ll8Var);
        ll8 b2 = ll8Var3.b(ll8Var2);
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
            double d5 = (b2.a * d2) + (ll8Var2.a * 2.0d * d4 * d) + (b.a * d3);
            double d6 = (b2.b * d2) + (ll8Var2.b * 2.0d * d4 * d) + (b.b * d3);
            double S1 = ((((b2.c * d2) + ((ll8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * gl.S1(f, 1.0f, bze.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
            ll8 ll8Var4 = new ll8(d5, d6, S1);
            if (this.c) {
                ll8Var4.d = true;
                this.c = false;
            }
            vector.add(ll8Var4);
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
        ll8[] ll8VarArr3 = new ll8[vector.size()];
        vector.toArray(ll8VarArr3);
        b(new t58(ll8VarArr3));
        System.arraycopy(ll8VarArr, 1, ll8VarArr, 0, 2);
        if (z) {
            this.n = 0;
        } else {
            this.n = 2;
        }
    }
}
