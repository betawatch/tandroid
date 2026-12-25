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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class at5 {
    public final bh3 a;
    public final kc3 b;
    public final kc3 c;
    public final ef9 d;
    public final xt5[] e;
    public final gx4[] f;
    public final fh3 g;
    public final bt5 h;
    public final hlc i;
    public final List j;
    public final jw8 l;
    public boolean m;
    public fk0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public le4 s;
    public final ci3 k = new ci3((byte) 8);
    public byte[] n = swc.b;
    public long t = -9223372036854775807L;

    public at5(bh3 bh3Var, fh3 fh3Var, xt5[] xt5VarArr, gx4[] gx4VarArr, ob5 ob5Var, kmc kmcVar, ef9 ef9Var, List list, jw8 jw8Var) {
        this.a = bh3Var;
        this.g = fh3Var;
        this.h = fh3Var.y;
        this.e = xt5VarArr;
        this.f = gx4VarArr;
        this.d = ef9Var;
        this.j = list;
        this.l = jw8Var;
        ic3 ic3Var = (ic3) ob5Var.a;
        kc3 createDataSource = ic3Var.createDataSource();
        this.b = createDataSource;
        if (kmcVar != null) {
            createDataSource.addTransferListener(kmcVar);
        }
        this.c = ic3Var.createDataSource();
        this.i = new hlc("", gx4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < xt5VarArr.length; i++) {
            if ((gx4VarArr[i].f & TLObject.FLAG_14) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        hlc hlcVar = this.i;
        int[] f = hdf.f(arrayList);
        ys5 ys5Var = new ys5(0, hlcVar, f);
        ys5Var.h = ys5Var.e(hlcVar.d[f[0]]);
        this.s = ys5Var;
    }

    public static zs5 f(mt5 mt5Var, long j, int i) {
        long j2 = mt5Var.k;
        x06 x06Var = mt5Var.s;
        int i2 = (int) (j - j2);
        x06 x06Var2 = mt5Var.r;
        if (i2 == x06Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < x06Var.size()) {
                return new zs5((kt5) x06Var.get(i), j, i);
            }
            return null;
        }
        jt5 jt5Var = (jt5) x06Var2.get(i2);
        if (i == -1) {
            return new zs5(jt5Var, j, -1);
        }
        if (i < jt5Var.y.size()) {
            return new zs5((kt5) jt5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < x06Var2.size()) {
            return new zs5((kt5) x06Var2.get(i3), j + 1, -1);
        }
        if (x06Var.isEmpty()) {
            return null;
        }
        return new zs5((kt5) x06Var.get(0), j + 1, 0);
    }

    public final ln6 a(Uri uri) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        fh3 fh3Var = this.g;
        eh3 eh3Var = (eh3) fh3Var.d.get(uri);
        xt5 xt5Var = eh3Var != null ? eh3Var.a : null;
        xt5Var.getClass();
        HashMap hashMap = xt5Var.b;
        int size = hashMap.size();
        wtc it = j16.q(hashMap.values()).iterator();
        boolean z = false;
        int i = 0;
        while (it.hasNext()) {
            if (fh3Var.e(elapsedRealtime, (Uri) it.next())) {
                i++;
            }
        }
        int length = this.s.length();
        bt5 bt5Var = this.h;
        if (bt5Var != null && bt5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new ln6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final sz6[] b(ct5 ct5Var, long j) {
        List list;
        at5 at5Var = this;
        ct5 ct5Var2 = ct5Var;
        int a = ct5Var2 == null ? -1 : at5Var.i.a(ct5Var2.d);
        int length = at5Var.s.length();
        sz6[] sz6VarArr = new sz6[length];
        boolean z = false;
        int i = 0;
        while (i < length) {
            int j2 = at5Var.s.j(i);
            Uri b = at5Var.e[j2].b();
            fh3 fh3Var = at5Var.g;
            if (fh3Var.g(b)) {
                mt5 b2 = fh3Var.b(b, z);
                b2.getClass();
                long j3 = b2.h - fh3Var.P;
                Pair e = at5Var.e(ct5Var2, j2 != a ? true : z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                x06 x06Var = b2.s;
                x06 x06Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 < 0 || x06Var2.size() < i2) {
                    zv4 zv4Var = x06.b;
                    list = zp9.e;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < x06Var2.size()) {
                        if (intValue != -1) {
                            jt5 jt5Var = (jt5) x06Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(jt5Var);
                            } else if (intValue < jt5Var.y.size()) {
                                x06 x06Var3 = jt5Var.y;
                                arrayList.addAll(x06Var3.subList(intValue, x06Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(x06Var2.subList(i2, x06Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < x06Var.size()) {
                            arrayList.addAll(x06Var.subList(intValue, x06Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                }
                sz6VarArr[i] = new xs5(j3, list);
            } else {
                sz6VarArr[i] = sz6.z;
            }
            i++;
            at5Var = this;
            ct5Var2 = ct5Var;
            z = false;
        }
        return sz6VarArr;
    }

    public final int c(ct5 ct5Var) {
        int i = ct5Var.I;
        if (i == -1) {
            return 1;
        }
        mt5 b = this.g.b(ct5Var.y, false);
        b.getClass();
        x06 x06Var = b.r;
        int i2 = (int) (ct5Var.s - b.k);
        if (i2 < 0) {
            return 1;
        }
        x06 x06Var2 = i2 < x06Var.size() ? ((jt5) x06Var.get(i2)).y : b.s;
        if (i >= x06Var2.size()) {
            return 2;
        }
        ht5 ht5Var = (ht5) x06Var2.get(i);
        if (ht5Var.y) {
            return 0;
        }
        return Objects.equals(Uri.parse(tpf.c(b.a, ht5Var.a)), ct5Var.b.a) ? 1 : 2;
    }

    public final int d(long j, boolean z) {
        le4 le4Var = this.s;
        int length = le4Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = le4Var.j(i2);
            xt5[] xt5VarArr = this.e;
            fh3 fh3Var = this.g;
            if (z) {
                if (!le4Var.a(i2, j) && !fh3Var.e(j, xt5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!le4Var.a(i2, j) && !fh3Var.f(xt5VarArr[j2], j)) {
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
    public final Pair e(ct5 ct5Var, boolean z, mt5 mt5Var, long j, long j2) {
        x06 x06Var;
        boolean z2 = true;
        if (ct5Var != null) {
            long j3 = ct5Var.s;
            int i = ct5Var.I;
            if (!z) {
                if (!ct5Var.b0) {
                    return new Pair(Long.valueOf(j3), Integer.valueOf(i));
                }
                if (i == -1) {
                    j3 = ct5Var.b();
                }
                return new Pair(Long.valueOf(j3), Integer.valueOf(i != -1 ? i + 1 : -1));
            }
        }
        long j4 = mt5Var.u;
        long j5 = mt5Var.k;
        x06 x06Var2 = mt5Var.s;
        x06 x06Var3 = mt5Var.r;
        long j6 = j + j4;
        long j7 = (ct5Var == null || this.r) ? j2 : ct5Var.h;
        if (!mt5Var.o && j7 >= j6) {
            return new Pair(Long.valueOf(j5 + x06Var3.size()), -1);
        }
        long j8 = j7 - j;
        Long valueOf = Long.valueOf(j8);
        fh3 fh3Var = this.g;
        int i2 = 0;
        if (fh3Var.O && ct5Var != null) {
            z2 = false;
        }
        int d = swc.d(x06Var3, valueOf, z2);
        long j9 = d + j5;
        if (!fh3Var.O) {
            return new Pair(Long.valueOf(j9), -1);
        }
        if (d >= 0) {
            if (!x06Var3.isEmpty()) {
                jt5 jt5Var = (jt5) x06Var3.get(d);
                if (j8 < jt5Var.e + jt5Var.c) {
                    x06Var = jt5Var.y;
                    while (true) {
                        if (i2 < x06Var.size()) {
                            break;
                        }
                        ht5 ht5Var = (ht5) x06Var.get(i2);
                        if (j8 >= ht5Var.e + ht5Var.c) {
                            i2++;
                        } else if (ht5Var.x) {
                            j9 += (x06Var != x06Var2 || x06Var3.isEmpty()) ? 0L : 1L;
                            r3 = i2;
                        }
                    }
                }
            }
            x06Var = x06Var2;
            while (true) {
                if (i2 < x06Var.size()) {
                }
                i2++;
            }
        }
        return new Pair(Long.valueOf(j9), Integer.valueOf(r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ws5 g(Uri uri, int i, boolean z) {
        x05 x05Var = (x05) this.k.a;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) x05Var.remove(uri);
        if (bArr != null) {
            return null;
        }
        qc3 qc3Var = new qc3(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        gx4 gx4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr2 = this.n;
        ws5 ws5Var = new ws5(this.c, qc3Var, 3, gx4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr2 == null) {
            bArr2 = swc.b;
        }
        ws5Var.s = bArr2;
        return ws5Var;
    }
}
