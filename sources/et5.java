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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class et5 {
    public final dh3 a;
    public final mc3 b;
    public final mc3 c;
    public final eg9 d;
    public final bu5[] e;
    public final ix4[] f;
    public final hh3 g;
    public final ft5 h;
    public final rmc i;
    public final List j;
    public final jx8 l;
    public boolean m;
    public fk0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public ne4 s;
    public final ei3 k = new ei3((byte) 8);
    public byte[] n = ayc.b;
    public long t = -9223372036854775807L;

    public et5(dh3 dh3Var, hh3 hh3Var, bu5[] bu5VarArr, ix4[] ix4VarArr, qb5 qb5Var, snc sncVar, eg9 eg9Var, List list, jx8 jx8Var) {
        this.a = dh3Var;
        this.g = hh3Var;
        this.h = hh3Var.y;
        this.e = bu5VarArr;
        this.f = ix4VarArr;
        this.d = eg9Var;
        this.j = list;
        this.l = jx8Var;
        kc3 kc3Var = (kc3) qb5Var.a;
        mc3 createDataSource = kc3Var.createDataSource();
        this.b = createDataSource;
        if (sncVar != null) {
            createDataSource.addTransferListener(sncVar);
        }
        this.c = kc3Var.createDataSource();
        this.i = new rmc("", ix4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < bu5VarArr.length; i++) {
            if ((ix4VarArr[i].f & TLObject.FLAG_14) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        rmc rmcVar = this.i;
        int[] f = oef.f(arrayList);
        ct5 ct5Var = new ct5(0, rmcVar, f);
        ct5Var.h = ct5Var.e(rmcVar.d[f[0]]);
        this.s = ct5Var;
    }

    public static dt5 f(qt5 qt5Var, long j, int i) {
        long j2 = qt5Var.k;
        b16 b16Var = qt5Var.s;
        int i2 = (int) (j - j2);
        b16 b16Var2 = qt5Var.r;
        if (i2 == b16Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < b16Var.size()) {
                return new dt5((ot5) b16Var.get(i), j, i);
            }
            return null;
        }
        nt5 nt5Var = (nt5) b16Var2.get(i2);
        if (i == -1) {
            return new dt5(nt5Var, j, -1);
        }
        if (i < nt5Var.y.size()) {
            return new dt5((ot5) nt5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < b16Var2.size()) {
            return new dt5((ot5) b16Var2.get(i3), j + 1, -1);
        }
        if (b16Var.isEmpty()) {
            return null;
        }
        return new dt5((ot5) b16Var.get(0), j + 1, 0);
    }

    public final on6 a(Uri uri) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        hh3 hh3Var = this.g;
        gh3 gh3Var = (gh3) hh3Var.d.get(uri);
        bu5 bu5Var = gh3Var != null ? gh3Var.a : null;
        bu5Var.getClass();
        HashMap hashMap = bu5Var.b;
        int size = hashMap.size();
        fvc it = n16.q(hashMap.values()).iterator();
        boolean z = false;
        int i = 0;
        while (it.hasNext()) {
            if (hh3Var.e(elapsedRealtime, (Uri) it.next())) {
                i++;
            }
        }
        int length = this.s.length();
        ft5 ft5Var = this.h;
        if (ft5Var != null && ft5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new on6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final h07[] b(gt5 gt5Var, long j) {
        List list;
        et5 et5Var = this;
        gt5 gt5Var2 = gt5Var;
        int a = gt5Var2 == null ? -1 : et5Var.i.a(gt5Var2.d);
        int length = et5Var.s.length();
        h07[] h07VarArr = new h07[length];
        boolean z = false;
        int i = 0;
        while (i < length) {
            int j2 = et5Var.s.j(i);
            Uri b = et5Var.e[j2].b();
            hh3 hh3Var = et5Var.g;
            if (hh3Var.g(b)) {
                qt5 b2 = hh3Var.b(b, z);
                b2.getClass();
                long j3 = b2.h - hh3Var.P;
                Pair e = et5Var.e(gt5Var2, j2 != a ? true : z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                b16 b16Var = b2.s;
                b16 b16Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 < 0 || b16Var2.size() < i2) {
                    bw4 bw4Var = b16.b;
                    list = zq9.e;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < b16Var2.size()) {
                        if (intValue != -1) {
                            nt5 nt5Var = (nt5) b16Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(nt5Var);
                            } else if (intValue < nt5Var.y.size()) {
                                b16 b16Var3 = nt5Var.y;
                                arrayList.addAll(b16Var3.subList(intValue, b16Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(b16Var2.subList(i2, b16Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < b16Var.size()) {
                            arrayList.addAll(b16Var.subList(intValue, b16Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                }
                h07VarArr[i] = new bt5(j3, list);
            } else {
                h07VarArr[i] = h07.z;
            }
            i++;
            et5Var = this;
            gt5Var2 = gt5Var;
            z = false;
        }
        return h07VarArr;
    }

    public final int c(gt5 gt5Var) {
        int i = gt5Var.I;
        if (i == -1) {
            return 1;
        }
        qt5 b = this.g.b(gt5Var.y, false);
        b.getClass();
        b16 b16Var = b.r;
        int i2 = (int) (gt5Var.s - b.k);
        if (i2 < 0) {
            return 1;
        }
        b16 b16Var2 = i2 < b16Var.size() ? ((nt5) b16Var.get(i2)).y : b.s;
        if (i >= b16Var2.size()) {
            return 2;
        }
        lt5 lt5Var = (lt5) b16Var2.get(i);
        if (lt5Var.y) {
            return 0;
        }
        return Objects.equals(Uri.parse(brf.c(b.a, lt5Var.a)), gt5Var.b.a) ? 1 : 2;
    }

    public final int d(long j, boolean z) {
        ne4 ne4Var = this.s;
        int length = ne4Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = ne4Var.j(i2);
            bu5[] bu5VarArr = this.e;
            hh3 hh3Var = this.g;
            if (z) {
                if (!ne4Var.a(i2, j) && !hh3Var.e(j, bu5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!ne4Var.a(i2, j) && !hh3Var.f(bu5VarArr[j2], j)) {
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
    public final Pair e(gt5 gt5Var, boolean z, qt5 qt5Var, long j, long j2) {
        b16 b16Var;
        boolean z2 = true;
        if (gt5Var != null) {
            long j3 = gt5Var.s;
            int i = gt5Var.I;
            if (!z) {
                if (!gt5Var.b0) {
                    return new Pair(Long.valueOf(j3), Integer.valueOf(i));
                }
                if (i == -1) {
                    j3 = gt5Var.b();
                }
                return new Pair(Long.valueOf(j3), Integer.valueOf(i != -1 ? i + 1 : -1));
            }
        }
        long j4 = qt5Var.u;
        long j5 = qt5Var.k;
        b16 b16Var2 = qt5Var.s;
        b16 b16Var3 = qt5Var.r;
        long j6 = j + j4;
        long j7 = (gt5Var == null || this.r) ? j2 : gt5Var.h;
        if (!qt5Var.o && j7 >= j6) {
            return new Pair(Long.valueOf(j5 + b16Var3.size()), -1);
        }
        long j8 = j7 - j;
        Long valueOf = Long.valueOf(j8);
        hh3 hh3Var = this.g;
        int i2 = 0;
        if (hh3Var.O && gt5Var != null) {
            z2 = false;
        }
        int d = ayc.d(b16Var3, valueOf, z2);
        long j9 = d + j5;
        if (!hh3Var.O) {
            return new Pair(Long.valueOf(j9), -1);
        }
        if (d >= 0) {
            if (!b16Var3.isEmpty()) {
                nt5 nt5Var = (nt5) b16Var3.get(d);
                if (j8 < nt5Var.e + nt5Var.c) {
                    b16Var = nt5Var.y;
                    while (true) {
                        if (i2 < b16Var.size()) {
                            break;
                        }
                        lt5 lt5Var = (lt5) b16Var.get(i2);
                        if (j8 >= lt5Var.e + lt5Var.c) {
                            i2++;
                        } else if (lt5Var.x) {
                            j9 += (b16Var != b16Var2 || b16Var3.isEmpty()) ? 0L : 1L;
                            r3 = i2;
                        }
                    }
                }
            }
            b16Var = b16Var2;
            while (true) {
                if (i2 < b16Var.size()) {
                }
                i2++;
            }
        }
        return new Pair(Long.valueOf(j9), Integer.valueOf(r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final at5 g(Uri uri, int i, boolean z) {
        z05 z05Var = (z05) this.k.a;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) z05Var.remove(uri);
        if (bArr != null) {
            return null;
        }
        sc3 sc3Var = new sc3(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        ix4 ix4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr2 = this.n;
        at5 at5Var = new at5(this.c, sc3Var, 3, ix4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr2 == null) {
            bArr2 = ayc.b;
        }
        at5Var.s = bArr2;
        return at5Var;
    }
}
