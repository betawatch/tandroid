// default package

import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class cl5 {
    public final nd3 a;
    public final l93 b;
    public final l93 c;
    public final mx4 d;
    public final zl5[] e;
    public final or4[] f;
    public final rd3 g;
    public final dl5 h;
    public final l9c i;
    public final List j;
    public final cn8 l;
    public boolean m;
    public ni0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public j94 s;
    public final xu4 k = new xu4((byte) 0);
    public byte[] n = dkc.b;
    public long t = -9223372036854775807L;

    public cl5(nd3 nd3Var, rd3 rd3Var, zl5[] zl5VarArr, or4[] or4VarArr, bu9 bu9Var, nac nacVar, mx4 mx4Var, List list, cn8 cn8Var) {
        this.a = nd3Var;
        this.g = rd3Var;
        this.h = rd3Var.y;
        this.e = zl5VarArr;
        this.f = or4VarArr;
        this.d = mx4Var;
        this.j = list;
        this.l = cn8Var;
        j93 j93Var = (j93) bu9Var.b;
        l93 createDataSource = j93Var.createDataSource();
        this.b = createDataSource;
        if (nacVar != null) {
            createDataSource.addTransferListener(nacVar);
        }
        this.c = j93Var.createDataSource();
        this.i = new l9c("", or4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < zl5VarArr.length; i++) {
            if ((or4VarArr[i].f & TLObject.FLAG_14) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        l9c l9cVar = this.i;
        int[] e = oye.e(arrayList);
        al5 al5Var = new al5(0, l9cVar, e);
        al5Var.h = al5Var.e(l9cVar.d[e[0]]);
        this.s = al5Var;
    }

    public static bl5 f(ol5 ol5Var, long j, int i) {
        long j2 = ol5Var.k;
        ys5 ys5Var = ol5Var.s;
        int i2 = (int) (j - j2);
        ys5 ys5Var2 = ol5Var.r;
        if (i2 == ys5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < ys5Var.size()) {
                return new bl5((ml5) ys5Var.get(i), j, i);
            }
            return null;
        }
        ll5 ll5Var = (ll5) ys5Var2.get(i2);
        if (i == -1) {
            return new bl5(ll5Var, j, -1);
        }
        if (i < ll5Var.y.size()) {
            return new bl5((ml5) ll5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < ys5Var2.size()) {
            return new bl5((ml5) ys5Var2.get(i3), j + 1, -1);
        }
        if (ys5Var.isEmpty()) {
            return null;
        }
        return new bl5((ml5) ys5Var.get(0), j + 1, 0);
    }

    public final we6 a(Uri uri) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        rd3 rd3Var = this.g;
        qd3 qd3Var = (qd3) rd3Var.d.get(uri);
        zl5 zl5Var = qd3Var != null ? qd3Var.a : null;
        zl5Var.getClass();
        HashMap hashMap = zl5Var.b;
        int size = hashMap.size();
        rhc it = kt5.q(hashMap.values()).iterator();
        boolean z = false;
        int i = 0;
        while (it.hasNext()) {
            if (rd3Var.e(elapsedRealtime, (Uri) it.next())) {
                i++;
            }
        }
        int length = this.s.length();
        dl5 dl5Var = this.h;
        if (dl5Var != null && dl5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new we6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final xq6[] b(el5 el5Var, long j) {
        List list;
        cl5 cl5Var = this;
        el5 el5Var2 = el5Var;
        int a = el5Var2 == null ? -1 : cl5Var.i.a(el5Var2.d);
        int length = cl5Var.s.length();
        xq6[] xq6VarArr = new xq6[length];
        boolean z = false;
        int i = 0;
        while (i < length) {
            int j2 = cl5Var.s.j(i);
            Uri b = cl5Var.e[j2].b();
            rd3 rd3Var = cl5Var.g;
            if (rd3Var.g(b)) {
                ol5 b2 = rd3Var.b(b, z);
                b2.getClass();
                long j3 = b2.h - rd3Var.M;
                Pair e = cl5Var.e(el5Var2, j2 != a ? true : z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                ys5 ys5Var = b2.s;
                ys5 ys5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 < 0 || ys5Var2.size() < i2) {
                    ws5 ws5Var = ys5.b;
                    list = ig9.e;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < ys5Var2.size()) {
                        if (intValue != -1) {
                            ll5 ll5Var = (ll5) ys5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(ll5Var);
                            } else if (intValue < ll5Var.y.size()) {
                                ys5 ys5Var3 = ll5Var.y;
                                arrayList.addAll(ys5Var3.subList(intValue, ys5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(ys5Var2.subList(i2, ys5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < ys5Var.size()) {
                            arrayList.addAll(ys5Var.subList(intValue, ys5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                }
                xq6VarArr[i] = new zk5(j3, list);
            } else {
                xq6VarArr[i] = xq6.z;
            }
            i++;
            cl5Var = this;
            el5Var2 = el5Var;
            z = false;
        }
        return xq6VarArr;
    }

    public final int c(el5 el5Var) {
        int i = el5Var.F;
        if (i == -1) {
            return 1;
        }
        ol5 b = this.g.b(el5Var.y, false);
        b.getClass();
        ys5 ys5Var = b.r;
        int i2 = (int) (el5Var.s - b.k);
        if (i2 < 0) {
            return 1;
        }
        ys5 ys5Var2 = i2 < ys5Var.size() ? ((ll5) ys5Var.get(i2)).y : b.s;
        if (i >= ys5Var2.size()) {
            return 2;
        }
        jl5 jl5Var = (jl5) ys5Var2.get(i);
        if (jl5Var.y) {
            return 0;
        }
        return Objects.equals(Uri.parse(yaf.c(b.a, jl5Var.a)), el5Var.b.a) ? 1 : 2;
    }

    public final int d(long j, boolean z) {
        j94 j94Var = this.s;
        int length = j94Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = j94Var.j(i2);
            zl5[] zl5VarArr = this.e;
            rd3 rd3Var = this.g;
            if (z) {
                if (!j94Var.a(i2, j) && !rd3Var.e(j, zl5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!j94Var.a(i2, j) && !rd3Var.f(zl5VarArr[j2], j)) {
                }
                i++;
            }
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d6 A[EDGE_INSN: B:58:0x00d6->B:60:0x00d6 BREAK  A[LOOP:0: B:44:0x00aa->B:48:0x00d3], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair e(el5 el5Var, boolean z, ol5 ol5Var, long j, long j2) {
        ys5 ys5Var;
        boolean z2 = true;
        if (el5Var != null) {
            long j3 = el5Var.s;
            int i = el5Var.F;
            if (!z) {
                if (!el5Var.Y) {
                    return new Pair(Long.valueOf(j3), Integer.valueOf(i));
                }
                if (i == -1) {
                    j3 = el5Var.b();
                }
                return new Pair(Long.valueOf(j3), Integer.valueOf(i != -1 ? i + 1 : -1));
            }
        }
        long j4 = ol5Var.u;
        long j5 = ol5Var.k;
        ys5 ys5Var2 = ol5Var.s;
        ys5 ys5Var3 = ol5Var.r;
        long j6 = j + j4;
        long j7 = (el5Var == null || this.r) ? j2 : el5Var.h;
        if (!ol5Var.o && j7 >= j6) {
            return new Pair(Long.valueOf(j5 + ys5Var3.size()), -1);
        }
        long j8 = j7 - j;
        Long valueOf = Long.valueOf(j8);
        rd3 rd3Var = this.g;
        int i2 = 0;
        if (rd3Var.L && el5Var != null) {
            z2 = false;
        }
        int d = dkc.d(ys5Var3, valueOf, z2);
        long j9 = d + j5;
        if (!rd3Var.L) {
            return new Pair(Long.valueOf(j9), -1);
        }
        if (d >= 0) {
            if (!ys5Var3.isEmpty()) {
                ll5 ll5Var = (ll5) ys5Var3.get(d);
                if (j8 < ll5Var.e + ll5Var.c) {
                    ys5Var = ll5Var.y;
                    while (true) {
                        if (i2 < ys5Var.size()) {
                            break;
                        }
                        jl5 jl5Var = (jl5) ys5Var.get(i2);
                        if (j8 >= jl5Var.e + jl5Var.c) {
                            i2++;
                        } else if (jl5Var.x) {
                            j9 += (ys5Var != ys5Var2 || ys5Var3.isEmpty()) ? 0L : 1L;
                            r3 = i2;
                        }
                    }
                }
            }
            ys5Var = ys5Var2;
            while (true) {
                if (i2 < ys5Var.size()) {
                }
                i2++;
            }
        }
        return new Pair(Long.valueOf(j9), Integer.valueOf(r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final yk5 g(Uri uri, int i, boolean z) {
        wu4 wu4Var = (wu4) this.k.b;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) wu4Var.remove(uri);
        if (bArr != null) {
            return null;
        }
        r93 r93Var = new r93(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        or4 or4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr2 = this.n;
        yk5 yk5Var = new yk5(this.c, r93Var, 3, or4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr2 == null) {
            bArr2 = dkc.b;
        }
        yk5Var.s = bArr2;
        return yk5Var;
    }
}
