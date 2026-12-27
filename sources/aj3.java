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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class aj3 {
    public static final s98 l = new wt2(new u43((byte) 4));
    public ce4 a;
    public pf3 b;
    public s35 c;
    public final Context d;
    public final gph e;
    public vi3 f;
    public vi3 g;
    public volatile Thread h;
    public r6b i;
    public c20 j;
    public Boolean k;

    public aj3(Context context, gph gphVar) {
        vi3 vi3Var = vi3.F0;
        this.d = context != null ? context.getApplicationContext() : null;
        this.e = gphVar;
        if (vi3Var == null) {
            vi3Var.getClass();
            ui3 ui3Var = new ui3(vi3Var);
            ui3Var.d(vi3Var);
            vi3Var = new vi3(ui3Var);
        }
        this.f = vi3Var;
        this.g = vi3Var;
        this.j = c20.i;
        if (vi3Var.A0 && context == null) {
            flf.g("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void a(s35 s35Var, vi3 vi3Var, ee4[] ee4VarArr) {
        int i = s35Var.a;
        for (int i2 = 0; i2 < i; i2++) {
            j4e j4eVar = ((j4e[]) s35Var.c)[i2];
            Map map = (Map) vi3Var.D0.get(i2);
            if (map != null && map.containsKey(j4eVar)) {
                Map map2 = (Map) vi3Var.D0.get(i2);
                if (map2 != null && map2.get(j4eVar) != null) {
                    mvd.f();
                    return;
                }
                ee4VarArr[i2] = null;
            }
        }
    }

    public static void b(s35 s35Var, vi3 vi3Var, ee4[] ee4VarArr) {
        for (int i = 0; i < s35Var.a; i++) {
            int i2 = ((int[]) s35Var.b)[i];
            if (vi3Var.E0.get(i) || vi3Var.I.contains(Integer.valueOf(i2))) {
                ee4VarArr[i] = null;
            }
        }
    }

    public static void c(s35 s35Var, vi3 vi3Var, ee4[] ee4VarArr) {
        int i = s35Var.a;
        j4e[] j4eVarArr = (j4e[]) s35Var.c;
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            d(j4eVarArr[i2], vi3Var, hashMap);
        }
        d((j4e) s35Var.f, vi3Var, hashMap);
        for (int i3 = 0; i3 < i; i3++) {
            o4e o4eVar = (o4e) hashMap.get(Integer.valueOf(((int[]) s35Var.b)[i3]));
            if (o4eVar != null) {
                i4e i4eVar = o4eVar.a;
                r06 r06Var = o4eVar.b;
                ee4VarArr[i3] = (r06Var.isEmpty() || j4eVarArr[i3].b(i4eVar) == -1) ? null : new ee4(i4eVar, lwg.f(r06Var));
            }
        }
    }

    public static void d(j4e j4eVar, vi3 vi3Var, HashMap hashMap) {
        for (int i = 0; i < j4eVar.a; i++) {
            o4e o4eVar = (o4e) vi3Var.H.get(j4eVar.a(i));
            if (o4eVar != null) {
                i4e i4eVar = o4eVar.a;
                o4e o4eVar2 = (o4e) hashMap.get(Integer.valueOf(i4eVar.c));
                if (o4eVar2 == null || (o4eVar2.b.isEmpty() && !o4eVar.b.isEmpty())) {
                    hashMap.put(Integer.valueOf(i4eVar.c), o4eVar);
                }
            }
        }
    }

    public static Pair e(ee4[] ee4VarArr, int i) {
        for (int i2 = 0; i2 < ee4VarArr.length; i2++) {
            ee4 ee4Var = ee4VarArr[i2];
            if (ee4Var != null && ee4Var.a.c == i) {
                return Pair.create(ee4Var, Integer.valueOf(i2));
            }
        }
        return null;
    }

    public static int f(bx4 bx4Var, up9 up9Var) {
        for (int i = 0; i < up9Var.d; i++) {
            for (int i2 = 0; i2 < bx4Var.c.size(); i2++) {
                if (((qb6) bx4Var.c.get(i2)).b.equals(up9Var.get(i))) {
                    return i;
                }
            }
        }
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public static int g(bx4 bx4Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(bx4Var.d)) {
            return 4;
        }
        String h = h(str);
        String h2 = h(bx4Var.d);
        if (h2 == null || h == null) {
            return (z && h2 == null) ? 1 : 0;
        }
        if (h2.startsWith(h) || h.startsWith(h2)) {
            return 3;
        }
        String str2 = ufe.a;
        return h2.split("-", 2)[0].equals(h.split("-", 2)[0]) ? 2 : 0;
    }

    public static String h(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    public static boolean j(vi3 vi3Var, int i, bx4 bx4Var) {
        if ((i & 3584) == 0) {
            return false;
        }
        p4e p4eVar = vi3Var.w;
        if (p4eVar.c && (i & 2048) == 0) {
            return false;
        }
        if (p4eVar.b) {
            boolean z = (bx4Var.R == 0 && bx4Var.S == 0) ? false : true;
            boolean z2 = (i & 1024) != 0;
            if (z && !z2) {
                return false;
            }
        }
        return true;
    }

    public static ee4 k(j4e j4eVar, int[][] iArr, vi3 vi3Var) {
        if (vi3Var.w.a != 2) {
            int i = 0;
            i4e i4eVar = null;
            ti3 ti3Var = null;
            for (int i2 = 0; i2 < j4eVar.a; i2++) {
                i4e a = j4eVar.a(i2);
                int[] iArr2 = iArr[i2];
                for (int i3 = 0; i3 < a.a; i3++) {
                    if (dd9.c(iArr2[i3], vi3Var.B0)) {
                        ti3 ti3Var2 = new ti3(iArr2[i3], a.d[i3]);
                        if (ti3Var != null) {
                            if (zt2.a.d(ti3Var2.b, ti3Var.b).d(ti3Var2.a, ti3Var.a).f() <= 0) {
                            }
                        }
                        i4eVar = a;
                        i = i3;
                        ti3Var = ti3Var2;
                    }
                }
            }
            if (i4eVar != null) {
                return new ee4(i4eVar, i);
            }
        }
        return null;
    }

    public static Pair l(int i, s35 s35Var, int[][][] iArr, xi3 xi3Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccess;
        s35 s35Var2 = s35Var;
        ArrayList arrayList = new ArrayList();
        int i3 = s35Var2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == ((int[]) s35Var2.b)[i4]) {
                j4e j4eVar = ((j4e[]) s35Var2.c)[i4];
                for (int i5 = 0; i5 < j4eVar.a; i5++) {
                    i4e a = j4eVar.a(i5);
                    up9 e = xi3Var.e(i4, a, iArr[i4][i5]);
                    int i6 = a.a;
                    boolean[] zArr = new boolean[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        yi3 yi3Var = (yi3) e.get(i7);
                        int a2 = yi3Var.a();
                        if (zArr[i7] || a2 == 0) {
                            i2 = i3;
                        } else {
                            if (a2 == 1) {
                                randomAccess = r06.u(yi3Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(yi3Var);
                                int i8 = i7 + 1;
                                while (i8 < i6) {
                                    yi3 yi3Var2 = (yi3) e.get(i8);
                                    int i9 = i3;
                                    if (yi3Var2.a() == 2 && yi3Var.b(yi3Var2)) {
                                        arrayList2.add(yi3Var2);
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
            s35Var2 = s35Var;
            i3 = i3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr2[i10] = ((yi3) list.get(i10)).c;
        }
        yi3 yi3Var3 = (yi3) list.get(0);
        return Pair.create(new ee4(yi3Var3.b, iArr2), Integer.valueOf(yi3Var3.a));
    }

    public final void i(r4e r4eVar) {
        if (r4eVar == null) {
            return;
        }
        if (r4eVar instanceof vi3) {
            this.g = (vi3) r4eVar;
            return;
        }
        ui3 ui3Var = new ui3(this.g);
        ui3Var.d(r4eVar);
        this.g = new vi3(ui3Var);
    }

    public final void m(r4e r4eVar) {
        if (r4eVar instanceof vi3) {
            n((vi3) r4eVar);
        }
        ui3 ui3Var = new ui3(this.f);
        ui3Var.d(r4eVar);
        n(new vi3(ui3Var));
    }

    public final void n(vi3 vi3Var) {
        boolean equals = this.f.equals(vi3Var);
        this.f = vi3Var;
        if (equals) {
            return;
        }
        if (vi3Var.A0 && this.d == null) {
            flf.g("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        ce4 ce4Var = this.a;
        if (ce4Var != null) {
            ce4Var.h.c(10, vi3Var).b();
        }
    }

    public aj3(Context context) {
        this(context, new gph((byte) 13));
    }
}
