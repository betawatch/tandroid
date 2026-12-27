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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ts5 {
    public final ug3 a;
    public final dc3 b;
    public final dc3 c;
    public final g35 d;
    public final qt5[] e;
    public final bx4[] f;
    public final yg3 g;
    public final us5 h;
    public final i4e i;
    public final List j;
    public final ew8 l;
    public boolean m;
    public ck0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public fe4 s;
    public final yo4 k = new yo4((byte) 3);
    public byte[] n = ufe.b;
    public long t = -9223372036854775807L;

    public ts5(ug3 ug3Var, yg3 yg3Var, qt5[] qt5VarArr, bx4[] bx4VarArr, vv6 vv6Var, k5e k5eVar, g35 g35Var, List list, ew8 ew8Var) {
        this.a = ug3Var;
        this.g = yg3Var;
        this.h = yg3Var.y;
        this.e = qt5VarArr;
        this.f = bx4VarArr;
        this.d = g35Var;
        this.j = list;
        this.l = ew8Var;
        bc3 bc3Var = (bc3) vv6Var.a;
        dc3 createDataSource = bc3Var.createDataSource();
        this.b = createDataSource;
        if (k5eVar != null) {
            createDataSource.addTransferListener(k5eVar);
        }
        this.c = bc3Var.createDataSource();
        this.i = new i4e("", bx4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < qt5VarArr.length; i++) {
            if ((bx4VarArr[i].f & TLObject.FLAG_14) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        i4e i4eVar = this.i;
        int[] f = lwg.f(arrayList);
        rs5 rs5Var = new rs5(0, i4eVar, f);
        rs5Var.h = rs5Var.e(i4eVar.d[f[0]]);
        this.s = rs5Var;
    }

    public static ss5 f(ft5 ft5Var, long j, int i) {
        long j2 = ft5Var.k;
        r06 r06Var = ft5Var.s;
        int i2 = (int) (j - j2);
        r06 r06Var2 = ft5Var.r;
        if (i2 == r06Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < r06Var.size()) {
                return new ss5((dt5) r06Var.get(i), j, i);
            }
            return null;
        }
        ct5 ct5Var = (ct5) r06Var2.get(i2);
        if (i == -1) {
            return new ss5(ct5Var, j, -1);
        }
        if (i < ct5Var.y.size()) {
            return new ss5((dt5) ct5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < r06Var2.size()) {
            return new ss5((dt5) r06Var2.get(i3), j + 1, -1);
        }
        if (r06Var.isEmpty()) {
            return null;
        }
        return new ss5((dt5) r06Var.get(0), j + 1, 0);
    }

    public final fn6 a(Uri uri) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        yg3 yg3Var = this.g;
        xg3 xg3Var = (xg3) yg3Var.d.get(uri);
        qt5 qt5Var = xg3Var != null ? xg3Var.a : null;
        qt5Var.getClass();
        HashMap hashMap = qt5Var.b;
        int size = hashMap.size();
        xce it = d16.q(hashMap.values()).iterator();
        boolean z = false;
        int i = 0;
        while (it.hasNext()) {
            if (yg3Var.e(elapsedRealtime, (Uri) it.next())) {
                i++;
            }
        }
        int length = this.s.length();
        us5 us5Var = this.h;
        if (us5Var != null && us5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new fn6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final lz6[] b(vs5 vs5Var, long j) {
        List list;
        ts5 ts5Var = this;
        vs5 vs5Var2 = vs5Var;
        int a = vs5Var2 == null ? -1 : ts5Var.i.a(vs5Var2.d);
        int length = ts5Var.s.length();
        lz6[] lz6VarArr = new lz6[length];
        boolean z = false;
        int i = 0;
        while (i < length) {
            int j2 = ts5Var.s.j(i);
            Uri b = ts5Var.e[j2].b();
            yg3 yg3Var = ts5Var.g;
            if (yg3Var.g(b)) {
                ft5 b2 = yg3Var.b(b, z);
                b2.getClass();
                long j3 = b2.h - yg3Var.P;
                Pair e = ts5Var.e(vs5Var2, j2 != a ? true : z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                r06 r06Var = b2.s;
                r06 r06Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 < 0 || r06Var2.size() < i2) {
                    uv4 uv4Var = r06.b;
                    list = up9.e;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < r06Var2.size()) {
                        if (intValue != -1) {
                            ct5 ct5Var = (ct5) r06Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(ct5Var);
                            } else if (intValue < ct5Var.y.size()) {
                                r06 r06Var3 = ct5Var.y;
                                arrayList.addAll(r06Var3.subList(intValue, r06Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(r06Var2.subList(i2, r06Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < r06Var.size()) {
                            arrayList.addAll(r06Var.subList(intValue, r06Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                }
                lz6VarArr[i] = new qs5(j3, list);
            } else {
                lz6VarArr[i] = lz6.z;
            }
            i++;
            ts5Var = this;
            vs5Var2 = vs5Var;
            z = false;
        }
        return lz6VarArr;
    }

    public final int c(vs5 vs5Var) {
        int i = vs5Var.I;
        if (i == -1) {
            return 1;
        }
        ft5 b = this.g.b(vs5Var.y, false);
        b.getClass();
        r06 r06Var = b.r;
        int i2 = (int) (vs5Var.s - b.k);
        if (i2 < 0) {
            return 1;
        }
        r06 r06Var2 = i2 < r06Var.size() ? ((ct5) r06Var.get(i2)).y : b.s;
        if (i >= r06Var2.size()) {
            return 2;
        }
        at5 at5Var = (at5) r06Var2.get(i);
        if (at5Var.y) {
            return 0;
        }
        return Objects.equals(Uri.parse(b9h.c(b.a, at5Var.a)), vs5Var.b.a) ? 1 : 2;
    }

    public final int d(long j, boolean z) {
        fe4 fe4Var = this.s;
        int length = fe4Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = fe4Var.j(i2);
            qt5[] qt5VarArr = this.e;
            yg3 yg3Var = this.g;
            if (z) {
                if (!fe4Var.a(i2, j) && !yg3Var.e(j, qt5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!fe4Var.a(i2, j) && !yg3Var.f(qt5VarArr[j2], j)) {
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
    public final Pair e(vs5 vs5Var, boolean z, ft5 ft5Var, long j, long j2) {
        r06 r06Var;
        boolean z2 = true;
        if (vs5Var != null) {
            long j3 = vs5Var.s;
            int i = vs5Var.I;
            if (!z) {
                if (!vs5Var.b0) {
                    return new Pair(Long.valueOf(j3), Integer.valueOf(i));
                }
                if (i == -1) {
                    j3 = vs5Var.b();
                }
                return new Pair(Long.valueOf(j3), Integer.valueOf(i != -1 ? i + 1 : -1));
            }
        }
        long j4 = ft5Var.u;
        long j5 = ft5Var.k;
        r06 r06Var2 = ft5Var.s;
        r06 r06Var3 = ft5Var.r;
        long j6 = j + j4;
        long j7 = (vs5Var == null || this.r) ? j2 : vs5Var.h;
        if (!ft5Var.o && j7 >= j6) {
            return new Pair(Long.valueOf(j5 + r06Var3.size()), -1);
        }
        long j8 = j7 - j;
        Long valueOf = Long.valueOf(j8);
        yg3 yg3Var = this.g;
        int i2 = 0;
        if (yg3Var.O && vs5Var != null) {
            z2 = false;
        }
        int d = ufe.d(r06Var3, valueOf, z2);
        long j9 = d + j5;
        if (!yg3Var.O) {
            return new Pair(Long.valueOf(j9), -1);
        }
        if (d >= 0) {
            if (!r06Var3.isEmpty()) {
                ct5 ct5Var = (ct5) r06Var3.get(d);
                if (j8 < ct5Var.e + ct5Var.c) {
                    r06Var = ct5Var.y;
                    while (true) {
                        if (i2 < r06Var.size()) {
                            break;
                        }
                        at5 at5Var = (at5) r06Var.get(i2);
                        if (j8 >= at5Var.e + at5Var.c) {
                            i2++;
                        } else if (at5Var.x) {
                            j9 += (r06Var != r06Var2 || r06Var3.isEmpty()) ? 0L : 1L;
                            r3 = i2;
                        }
                    }
                }
            }
            r06Var = r06Var2;
            while (true) {
                if (i2 < r06Var.size()) {
                }
                i2++;
            }
        }
        return new Pair(Long.valueOf(j9), Integer.valueOf(r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ps5 g(Uri uri, int i, boolean z) {
        s05 s05Var = (s05) this.k.b;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) s05Var.remove(uri);
        if (bArr != null) {
            return null;
        }
        jc3 jc3Var = new jc3(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        bx4 bx4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr2 = this.n;
        ps5 ps5Var = new ps5(this.c, jc3Var, 3, bx4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr2 == null) {
            bArr2 = ufe.b;
        }
        ps5Var.s = bArr2;
        return ps5Var;
    }
}
