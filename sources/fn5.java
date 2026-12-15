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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fn5 {
    public final ee3 a;
    public final ca3 b;
    public final ca3 c;
    public final nx8 d;
    public final co5[] e;
    public final is4[] f;
    public final ie3 g;
    public final gn5 h;
    public final dcc i;
    public final List j;
    public final fp8 l;
    public boolean m;
    public ti0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public da4 s;
    public final w64 k = new w64((byte) 4);
    public byte[] n = smc.b;
    public long t = -9223372036854775807L;

    public fn5(ee3 ee3Var, ie3 ie3Var, co5[] co5VarArr, is4[] is4VarArr, aj9 aj9Var, fdc fdcVar, nx8 nx8Var, List list, fp8 fp8Var) {
        this.a = ee3Var;
        this.g = ie3Var;
        this.h = ie3Var.y;
        this.e = co5VarArr;
        this.f = is4VarArr;
        this.d = nx8Var;
        this.j = list;
        this.l = fp8Var;
        aa3 aa3Var = (aa3) aj9Var.a;
        ca3 createDataSource = aa3Var.createDataSource();
        this.b = createDataSource;
        if (fdcVar != null) {
            createDataSource.addTransferListener(fdcVar);
        }
        this.c = aa3Var.createDataSource();
        this.i = new dcc("", is4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < co5VarArr.length; i++) {
            if ((is4VarArr[i].f & TLObject.FLAG_14) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        dcc dccVar = this.i;
        int[] e = j1f.e(arrayList);
        dn5 dn5Var = new dn5(0, dccVar, e);
        dn5Var.h = dn5Var.e(dccVar.d[e[0]]);
        this.s = dn5Var;
    }

    public static en5 f(rn5 rn5Var, long j, int i) {
        long j2 = rn5Var.k;
        bv5 bv5Var = rn5Var.s;
        int i2 = (int) (j - j2);
        bv5 bv5Var2 = rn5Var.r;
        if (i2 == bv5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < bv5Var.size()) {
                return new en5((pn5) bv5Var.get(i), j, i);
            }
            return null;
        }
        on5 on5Var = (on5) bv5Var2.get(i2);
        if (i == -1) {
            return new en5(on5Var, j, -1);
        }
        if (i < on5Var.y.size()) {
            return new en5((pn5) on5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < bv5Var2.size()) {
            return new en5((pn5) bv5Var2.get(i3), j + 1, -1);
        }
        if (bv5Var.isEmpty()) {
            return null;
        }
        return new en5((pn5) bv5Var.get(0), j + 1, 0);
    }

    public final bh6 a(Uri uri) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ie3 ie3Var = this.g;
        he3 he3Var = (he3) ie3Var.d.get(uri);
        co5 co5Var = he3Var != null ? he3Var.a : null;
        co5Var.getClass();
        HashMap hashMap = co5Var.b;
        int size = hashMap.size();
        fkc it = nv5.q(hashMap.values()).iterator();
        boolean z = false;
        int i = 0;
        while (it.hasNext()) {
            if (ie3Var.e(elapsedRealtime, (Uri) it.next())) {
                i++;
            }
        }
        int length = this.s.length();
        gn5 gn5Var = this.h;
        if (gn5Var != null && gn5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new bh6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final bt6[] b(hn5 hn5Var, long j) {
        List list;
        fn5 fn5Var = this;
        hn5 hn5Var2 = hn5Var;
        int a = hn5Var2 == null ? -1 : fn5Var.i.a(hn5Var2.d);
        int length = fn5Var.s.length();
        bt6[] bt6VarArr = new bt6[length];
        boolean z = false;
        int i = 0;
        while (i < length) {
            int j2 = fn5Var.s.j(i);
            Uri b = fn5Var.e[j2].b();
            ie3 ie3Var = fn5Var.g;
            if (ie3Var.g(b)) {
                rn5 b2 = ie3Var.b(b, z);
                b2.getClass();
                long j3 = b2.h - ie3Var.M;
                Pair e = fn5Var.e(hn5Var2, j2 != a ? true : z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                bv5 bv5Var = b2.s;
                bv5 bv5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 < 0 || bv5Var2.size() < i2) {
                    zu5 zu5Var = bv5.b;
                    list = li9.e;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < bv5Var2.size()) {
                        if (intValue != -1) {
                            on5 on5Var = (on5) bv5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(on5Var);
                            } else if (intValue < on5Var.y.size()) {
                                bv5 bv5Var3 = on5Var.y;
                                arrayList.addAll(bv5Var3.subList(intValue, bv5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(bv5Var2.subList(i2, bv5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < bv5Var.size()) {
                            arrayList.addAll(bv5Var.subList(intValue, bv5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                }
                bt6VarArr[i] = new cn5(j3, list);
            } else {
                bt6VarArr[i] = bt6.z;
            }
            i++;
            fn5Var = this;
            hn5Var2 = hn5Var;
            z = false;
        }
        return bt6VarArr;
    }

    public final int c(hn5 hn5Var) {
        int i = hn5Var.F;
        if (i == -1) {
            return 1;
        }
        rn5 b = this.g.b(hn5Var.y, false);
        b.getClass();
        bv5 bv5Var = b.r;
        int i2 = (int) (hn5Var.s - b.k);
        if (i2 < 0) {
            return 1;
        }
        bv5 bv5Var2 = i2 < bv5Var.size() ? ((on5) bv5Var.get(i2)).y : b.s;
        if (i >= bv5Var2.size()) {
            return 2;
        }
        mn5 mn5Var = (mn5) bv5Var2.get(i);
        if (mn5Var.y) {
            return 0;
        }
        return Objects.equals(Uri.parse(sdf.c(b.a, mn5Var.a)), hn5Var.b.a) ? 1 : 2;
    }

    public final int d(long j, boolean z) {
        da4 da4Var = this.s;
        int length = da4Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = da4Var.j(i2);
            co5[] co5VarArr = this.e;
            ie3 ie3Var = this.g;
            if (z) {
                if (!da4Var.a(i2, j) && !ie3Var.e(j, co5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!da4Var.a(i2, j) && !ie3Var.f(co5VarArr[j2], j)) {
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
    public final Pair e(hn5 hn5Var, boolean z, rn5 rn5Var, long j, long j2) {
        bv5 bv5Var;
        boolean z2 = true;
        if (hn5Var != null) {
            long j3 = hn5Var.s;
            int i = hn5Var.F;
            if (!z) {
                if (!hn5Var.Y) {
                    return new Pair(Long.valueOf(j3), Integer.valueOf(i));
                }
                if (i == -1) {
                    j3 = hn5Var.b();
                }
                return new Pair(Long.valueOf(j3), Integer.valueOf(i != -1 ? i + 1 : -1));
            }
        }
        long j4 = rn5Var.u;
        long j5 = rn5Var.k;
        bv5 bv5Var2 = rn5Var.s;
        bv5 bv5Var3 = rn5Var.r;
        long j6 = j + j4;
        long j7 = (hn5Var == null || this.r) ? j2 : hn5Var.h;
        if (!rn5Var.o && j7 >= j6) {
            return new Pair(Long.valueOf(j5 + bv5Var3.size()), -1);
        }
        long j8 = j7 - j;
        Long valueOf = Long.valueOf(j8);
        ie3 ie3Var = this.g;
        int i2 = 0;
        if (ie3Var.L && hn5Var != null) {
            z2 = false;
        }
        int d = smc.d(bv5Var3, valueOf, z2);
        long j9 = d + j5;
        if (!ie3Var.L) {
            return new Pair(Long.valueOf(j9), -1);
        }
        if (d >= 0) {
            if (!bv5Var3.isEmpty()) {
                on5 on5Var = (on5) bv5Var3.get(d);
                if (j8 < on5Var.e + on5Var.c) {
                    bv5Var = on5Var.y;
                    while (true) {
                        if (i2 < bv5Var.size()) {
                            break;
                        }
                        mn5 mn5Var = (mn5) bv5Var.get(i2);
                        if (j8 >= mn5Var.e + mn5Var.c) {
                            i2++;
                        } else if (mn5Var.x) {
                            j9 += (bv5Var != bv5Var2 || bv5Var3.isEmpty()) ? 0L : 1L;
                            r3 = i2;
                        }
                    }
                }
            }
            bv5Var = bv5Var2;
            while (true) {
                if (i2 < bv5Var.size()) {
                }
                i2++;
            }
        }
        return new Pair(Long.valueOf(j9), Integer.valueOf(r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final bn5 g(Uri uri, int i, boolean z) {
        sv4 sv4Var = (sv4) this.k.a;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) sv4Var.remove(uri);
        if (bArr != null) {
            return null;
        }
        ia3 ia3Var = new ia3(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        is4 is4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr2 = this.n;
        bn5 bn5Var = new bn5(this.c, ia3Var, 3, is4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr2 == null) {
            bArr2 = smc.b;
        }
        bn5Var.s = bArr2;
        return bn5Var;
    }
}
