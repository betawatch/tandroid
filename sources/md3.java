// default package

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class md3 {
    public static final qx7 l = new xo2(new mz2((byte) 4));
    public w64 a;
    public aa3 b;
    public jv4 c;
    public final Context d;
    public final asi e;
    public hd3 f;
    public hd3 g;
    public volatile Thread h;
    public vma i;
    public h10 j;
    public Boolean k;

    public md3(Context context, asi asiVar) {
        hd3 hd3Var = hd3.F0;
        this.d = context != null ? context.getApplicationContext() : null;
        this.e = asiVar;
        if (hd3Var == null) {
            hd3Var.getClass();
            gd3 gd3Var = new gd3(hd3Var);
            gd3Var.d(hd3Var);
            hd3Var = new hd3(gd3Var);
        }
        this.f = hd3Var;
        this.g = hd3Var;
        this.j = h10.i;
        if (hd3Var.A0 && context == null) {
            dog.g("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void a(jv4 jv4Var, hd3 hd3Var, y64[] y64VarArr) {
        int i = jv4Var.a;
        for (int i2 = 0; i2 < i; i2++) {
            m8f m8fVar = ((m8f[]) jv4Var.c)[i2];
            Map map = (Map) hd3Var.D0.get(i2);
            if (map != null && map.containsKey(m8fVar)) {
                Map map2 = (Map) hd3Var.D0.get(i2);
                if (map2 != null && map2.get(m8fVar) != null) {
                    o7f.e();
                    return;
                }
                y64VarArr[i2] = null;
            }
        }
    }

    public static void b(jv4 jv4Var, hd3 hd3Var, y64[] y64VarArr) {
        for (int i = 0; i < jv4Var.a; i++) {
            int i2 = ((int[]) jv4Var.b)[i];
            if (hd3Var.E0.get(i) || hd3Var.I.contains(Integer.valueOf(i2))) {
                y64VarArr[i] = null;
            }
        }
    }

    public static void c(jv4 jv4Var, hd3 hd3Var, y64[] y64VarArr) {
        int i = jv4Var.a;
        m8f[] m8fVarArr = (m8f[]) jv4Var.c;
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            d(m8fVarArr[i2], hd3Var, hashMap);
        }
        d((m8f) jv4Var.f, hd3Var, hashMap);
        for (int i3 = 0; i3 < i; i3++) {
            r8f r8fVar = (r8f) hashMap.get(Integer.valueOf(((int[]) jv4Var.b)[i3]));
            if (r8fVar != null) {
                l8f l8fVar = r8fVar.a;
                xp5 xp5Var = r8fVar.b;
                y64VarArr[i3] = (xp5Var.isEmpty() || m8fVarArr[i3].b(l8fVar) == -1) ? null : new y64(l8fVar, k1i.f(xp5Var));
            }
        }
    }

    public static void d(m8f m8fVar, hd3 hd3Var, HashMap hashMap) {
        for (int i = 0; i < m8fVar.a; i++) {
            r8f r8fVar = (r8f) hd3Var.H.get(m8fVar.a(i));
            if (r8fVar != null) {
                l8f l8fVar = r8fVar.a;
                r8f r8fVar2 = (r8f) hashMap.get(Integer.valueOf(l8fVar.c));
                if (r8fVar2 == null || (r8fVar2.b.isEmpty() && !r8fVar.b.isEmpty())) {
                    hashMap.put(Integer.valueOf(l8fVar.c), r8fVar);
                }
            }
        }
    }

    public static Pair e(y64[] y64VarArr, int i) {
        for (int i2 = 0; i2 < y64VarArr.length; i2++) {
            y64 y64Var = y64VarArr[i2];
            if (y64Var != null && y64Var.a.c == i) {
                return Pair.create(y64Var, Integer.valueOf(i2));
            }
        }
        return null;
    }

    public static int f(wo4 wo4Var, da9 da9Var) {
        for (int i = 0; i < da9Var.d; i++) {
            for (int i2 = 0; i2 < wo4Var.c.size(); i2++) {
                if (((h06) wo4Var.c.get(i2)).b.equals(da9Var.get(i))) {
                    return i;
                }
            }
        }
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public static int g(wo4 wo4Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(wo4Var.d)) {
            return 4;
        }
        String h = h(str);
        String h2 = h(wo4Var.d);
        if (h2 == null || h == null) {
            return (z && h2 == null) ? 1 : 0;
        }
        if (h2.startsWith(h) || h.startsWith(h2)) {
            return 3;
        }
        String str2 = ojf.a;
        return h2.split("-", 2)[0].equals(h.split("-", 2)[0]) ? 2 : 0;
    }

    public static String h(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    public static boolean j(hd3 hd3Var, int i, wo4 wo4Var) {
        if ((i & 3584) == 0) {
            return false;
        }
        s8f s8fVar = hd3Var.w;
        if (s8fVar.c && (i & 2048) == 0) {
            return false;
        }
        if (s8fVar.b) {
            boolean z = (wo4Var.R == 0 && wo4Var.S == 0) ? false : true;
            boolean z2 = (i & 1024) != 0;
            if (z && !z2) {
                return false;
            }
        }
        return true;
    }

    public static y64 k(m8f m8fVar, int[][] iArr, hd3 hd3Var) {
        if (hd3Var.w.a != 2) {
            int i = 0;
            l8f l8fVar = null;
            fd3 fd3Var = null;
            for (int i2 = 0; i2 < m8fVar.a; i2++) {
                l8f a = m8fVar.a(i2);
                int[] iArr2 = iArr[i2];
                for (int i3 = 0; i3 < a.a; i3++) {
                    if (s98.c(iArr2[i3], hd3Var.B0)) {
                        fd3 fd3Var2 = new fd3(iArr2[i3], a.d[i3]);
                        if (fd3Var != null) {
                            if (ap2.a.d(fd3Var2.b, fd3Var.b).d(fd3Var2.a, fd3Var.a).f() <= 0) {
                            }
                        }
                        l8fVar = a;
                        i = i3;
                        fd3Var = fd3Var2;
                    }
                }
            }
            if (l8fVar != null) {
                return new y64(l8fVar, i);
            }
        }
        return null;
    }

    public static Pair l(int i, jv4 jv4Var, int[][][] iArr, jd3 jd3Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccess;
        jv4 jv4Var2 = jv4Var;
        ArrayList arrayList = new ArrayList();
        int i3 = jv4Var2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == ((int[]) jv4Var2.b)[i4]) {
                m8f m8fVar = ((m8f[]) jv4Var2.c)[i4];
                for (int i5 = 0; i5 < m8fVar.a; i5++) {
                    l8f a = m8fVar.a(i5);
                    da9 e = jd3Var.e(i4, a, iArr[i4][i5]);
                    int i6 = a.a;
                    boolean[] zArr = new boolean[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        kd3 kd3Var = (kd3) e.get(i7);
                        int a2 = kd3Var.a();
                        if (zArr[i7] || a2 == 0) {
                            i2 = i3;
                        } else {
                            if (a2 == 1) {
                                randomAccess = xp5.u(kd3Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(kd3Var);
                                int i8 = i7 + 1;
                                while (i8 < i6) {
                                    kd3 kd3Var2 = (kd3) e.get(i8);
                                    int i9 = i3;
                                    if (kd3Var2.a() == 2 && kd3Var.b(kd3Var2)) {
                                        arrayList2.add(kd3Var2);
                                        zArr[i8] = true;
                                    }
                                    i8++;
                                    i3 = i9;
                                }
                                randomAccess = arrayList2;
                            }
                            i2 = i3;
                            arrayList.add(randomAccess);
                        }
                        i7++;
                        i3 = i2;
                    }
                }
            }
            i4++;
            jv4Var2 = jv4Var;
            i3 = i3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr2[i10] = ((kd3) list.get(i10)).c;
        }
        kd3 kd3Var3 = (kd3) list.get(0);
        return Pair.create(new y64(kd3Var3.b, iArr2), Integer.valueOf(kd3Var3.a));
    }

    public final void i(u8f u8fVar) {
        if (u8fVar == null) {
            return;
        }
        if (u8fVar instanceof hd3) {
            this.g = (hd3) u8fVar;
            return;
        }
        gd3 gd3Var = new gd3(this.g);
        gd3Var.d(u8fVar);
        this.g = new hd3(gd3Var);
    }

    public final void m(u8f u8fVar) {
        if (u8fVar instanceof hd3) {
            n((hd3) u8fVar);
        }
        gd3 gd3Var = new gd3(this.f);
        gd3Var.d(u8fVar);
        n(new hd3(gd3Var));
    }

    public final void n(hd3 hd3Var) {
        boolean equals = this.f.equals(hd3Var);
        this.f = hd3Var;
        if (equals) {
            return;
        }
        if (hd3Var.A0 && this.d == null) {
            dog.g("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        w64 w64Var = this.a;
        if (w64Var != null) {
            w64Var.h.c(10, hd3Var).b();
        }
    }

    public md3(Context context) {
        this(context, new asi((byte) 13));
    }
}
