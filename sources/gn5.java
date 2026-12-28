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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class gn5 {
    public final zd3 a;
    public final h93 b;
    public final h93 c;
    public final afe d;
    public final do5[] e;
    public final dt4[] f;
    public final ee3 g;
    public final hn5 h;
    public final wwe i;
    public final List j;
    public final uo8 l;
    public boolean m;
    public jj0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public ra4 s;
    public final ae3 k = new ae3((byte) 8);
    public byte[] n = t7f.b;
    public long t = -9223372036854775807L;

    public gn5(zd3 zd3Var, ee3 ee3Var, do5[] do5VarArr, dt4[] dt4VarArr, yd3 yd3Var, yxe yxeVar, afe afeVar, List list, uo8 uo8Var) {
        this.a = zd3Var;
        this.g = ee3Var;
        this.h = ee3Var.y;
        this.e = do5VarArr;
        this.f = dt4VarArr;
        this.d = afeVar;
        this.j = list;
        this.l = uo8Var;
        f93 f93Var = (f93) yd3Var.b;
        h93 createDataSource = f93Var.createDataSource();
        this.b = createDataSource;
        if (yxeVar != null) {
            createDataSource.addTransferListener(yxeVar);
        }
        this.c = f93Var.createDataSource();
        this.i = new wwe("", dt4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < do5VarArr.length; i++) {
            if ((dt4VarArr[i].f & TLObject.FLAG_14) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        wwe wweVar = this.i;
        int[] f = eph.f(arrayList);
        en5 en5Var = new en5(0, wweVar, f);
        en5Var.h = en5Var.e(wweVar.d[f[0]]);
        this.s = en5Var;
    }

    public static fn5 f(sn5 sn5Var, long j, int i) {
        long j2 = sn5Var.k;
        dv5 dv5Var = sn5Var.s;
        int i2 = (int) (j - j2);
        dv5 dv5Var2 = sn5Var.r;
        if (i2 == dv5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < dv5Var.size()) {
                return new fn5((qn5) dv5Var.get(i), j, i);
            }
            return null;
        }
        pn5 pn5Var = (pn5) dv5Var2.get(i2);
        if (i == -1) {
            return new fn5(pn5Var, j, -1);
        }
        if (i < pn5Var.y.size()) {
            return new fn5((qn5) pn5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < dv5Var2.size()) {
            return new fn5((qn5) dv5Var2.get(i3), j + 1, -1);
        }
        if (dv5Var.isEmpty()) {
            return null;
        }
        return new fn5((qn5) dv5Var.get(0), j + 1, 0);
    }

    public final bh6 a(Uri uri) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ee3 ee3Var = this.g;
        de3 de3Var = (de3) ee3Var.d.get(uri);
        do5 do5Var = de3Var != null ? de3Var.a : null;
        do5Var.getClass();
        HashMap hashMap = do5Var.b;
        int size = hashMap.size();
        b5f it = pv5.q(hashMap.values()).iterator();
        boolean z = false;
        int i = 0;
        while (it.hasNext()) {
            if (ee3Var.e(elapsedRealtime, (Uri) it.next())) {
                i++;
            }
        }
        int length = this.s.length();
        hn5 hn5Var = this.h;
        if (hn5Var != null && hn5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new bh6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final bt6[] b(in5 in5Var, long j) {
        List list;
        gn5 gn5Var = this;
        in5 in5Var2 = in5Var;
        int a = in5Var2 == null ? -1 : gn5Var.i.a(in5Var2.d);
        int length = gn5Var.s.length();
        bt6[] bt6VarArr = new bt6[length];
        boolean z = false;
        int i = 0;
        while (i < length) {
            int j2 = gn5Var.s.j(i);
            Uri b = gn5Var.e[j2].b();
            ee3 ee3Var = gn5Var.g;
            if (ee3Var.g(b)) {
                sn5 b2 = ee3Var.b(b, z);
                b2.getClass();
                long j3 = b2.h - ee3Var.P;
                Pair e = gn5Var.e(in5Var2, j2 != a ? true : z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                dv5 dv5Var = b2.s;
                dv5 dv5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 < 0 || dv5Var2.size() < i2) {
                    xr4 xr4Var = dv5.b;
                    list = oh9.e;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < dv5Var2.size()) {
                        if (intValue != -1) {
                            pn5 pn5Var = (pn5) dv5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(pn5Var);
                            } else if (intValue < pn5Var.y.size()) {
                                dv5 dv5Var3 = pn5Var.y;
                                arrayList.addAll(dv5Var3.subList(intValue, dv5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(dv5Var2.subList(i2, dv5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < dv5Var.size()) {
                            arrayList.addAll(dv5Var.subList(intValue, dv5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                }
                bt6VarArr[i] = new dn5(j3, list);
            } else {
                bt6VarArr[i] = bt6.z;
            }
            i++;
            gn5Var = this;
            in5Var2 = in5Var;
            z = false;
        }
        return bt6VarArr;
    }

    public final int c(in5 in5Var) {
        int i = in5Var.I;
        if (i == -1) {
            return 1;
        }
        sn5 b = this.g.b(in5Var.y, false);
        b.getClass();
        dv5 dv5Var = b.r;
        int i2 = (int) (in5Var.s - b.k);
        if (i2 < 0) {
            return 1;
        }
        dv5 dv5Var2 = i2 < dv5Var.size() ? ((pn5) dv5Var.get(i2)).y : b.s;
        if (i >= dv5Var2.size()) {
            return 2;
        }
        nn5 nn5Var = (nn5) dv5Var2.get(i);
        if (nn5Var.y) {
            return 0;
        }
        return Objects.equals(Uri.parse(m1i.c(b.a, nn5Var.a)), in5Var.b.a) ? 1 : 2;
    }

    public final int d(long j, boolean z) {
        ra4 ra4Var = this.s;
        int length = ra4Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = ra4Var.j(i2);
            do5[] do5VarArr = this.e;
            ee3 ee3Var = this.g;
            if (z) {
                if (!ra4Var.a(i2, j) && !ee3Var.e(j, do5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!ra4Var.a(i2, j) && !ee3Var.f(do5VarArr[j2], j)) {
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
    public final Pair e(in5 in5Var, boolean z, sn5 sn5Var, long j, long j2) {
        dv5 dv5Var;
        boolean z2 = true;
        if (in5Var != null) {
            long j3 = in5Var.s;
            int i = in5Var.I;
            if (!z) {
                if (!in5Var.b0) {
                    return new Pair(Long.valueOf(j3), Integer.valueOf(i));
                }
                if (i == -1) {
                    j3 = in5Var.b();
                }
                return new Pair(Long.valueOf(j3), Integer.valueOf(i != -1 ? i + 1 : -1));
            }
        }
        long j4 = sn5Var.u;
        long j5 = sn5Var.k;
        dv5 dv5Var2 = sn5Var.s;
        dv5 dv5Var3 = sn5Var.r;
        long j6 = j + j4;
        long j7 = (in5Var == null || this.r) ? j2 : in5Var.h;
        if (!sn5Var.o && j7 >= j6) {
            return new Pair(Long.valueOf(j5 + dv5Var3.size()), -1);
        }
        long j8 = j7 - j;
        Long valueOf = Long.valueOf(j8);
        ee3 ee3Var = this.g;
        int i2 = 0;
        if (ee3Var.O && in5Var != null) {
            z2 = false;
        }
        int d = t7f.d(dv5Var3, valueOf, z2);
        long j9 = d + j5;
        if (!ee3Var.O) {
            return new Pair(Long.valueOf(j9), -1);
        }
        if (d >= 0) {
            if (!dv5Var3.isEmpty()) {
                pn5 pn5Var = (pn5) dv5Var3.get(d);
                if (j8 < pn5Var.e + pn5Var.c) {
                    dv5Var = pn5Var.y;
                    while (true) {
                        if (i2 < dv5Var.size()) {
                            break;
                        }
                        nn5 nn5Var = (nn5) dv5Var.get(i2);
                        if (j8 >= nn5Var.e + nn5Var.c) {
                            i2++;
                        } else if (nn5Var.x) {
                            j9 += (dv5Var != dv5Var2 || dv5Var3.isEmpty()) ? 0L : 1L;
                            r3 = i2;
                        }
                    }
                }
            }
            dv5Var = dv5Var2;
            while (true) {
                if (i2 < dv5Var.size()) {
                }
                i2++;
            }
        }
        return new Pair(Long.valueOf(j9), Integer.valueOf(r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final cn5 g(Uri uri, int i, boolean z) {
        tw4 tw4Var = (tw4) this.k.b;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) tw4Var.remove(uri);
        if (bArr != null) {
            return null;
        }
        n93 n93Var = new n93(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        dt4 dt4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr2 = this.n;
        cn5 cn5Var = new cn5(this.c, n93Var, 3, dt4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr2 == null) {
            bArr2 = t7f.b;
        }
        cn5Var.s = bArr2;
        return cn5Var;
    }
}
